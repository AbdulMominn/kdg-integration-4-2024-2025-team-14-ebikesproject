#!/bin/bash

set -e

echo "Starting deployment..."

RESOURCE_GROUP="$AZURE_RESOURCE_GROUP"
APP_NAME=$AZURE_APP_NAME
JAR_FILE=$(ls -t build/libs/*.jar | grep -v 'plain' | head -n 1)

DEPLOYMENT_SLOT="staging"

if [ ! -f "$JAR_FILE" ]; then
  echo "Error: JAR file not found!"
  exit 1
fi

# Login to Azure using service principal
echo "Logging into Azure..."
az login --service-principal \
  --username "$AZURE_CLIENT_ID" \
  --password "$AZURE_CLIENT_SECRET" \
  --tenant "$AZURE_TENANT_ID" \
  > /dev/null

az account set --subscription "$AZURE_SUBSCRIPTION_ID"

# Confirm Azure CLI is logged in
if ! az account show &> /dev/null; then
  echo "Error: Not logged in to Azure CLI."
  exit 1
fi

# Check current state of the app
echo "Checking current app state..."
APP_STATE=$(az webapp show --resource-group "$RESOURCE_GROUP" --name "$APP_NAME" --query "state" -o tsv)
echo "Current app state: $APP_STATE"

if [[ "$APP_STATE" == "Running" ]]; then
  echo "App is running — using 'az webapp deploy' for deployment."

  echo "Ensuring deployment slot '$DEPLOYMENT_SLOT' exists..."
  if ! az webapp deployment slot list --resource-group "$RESOURCE_GROUP" --name "$APP_NAME" --query "[?name=='$DEPLOYMENT_SLOT']" | grep -q "$DEPLOYMENT_SLOT"; then
    echo "Creating deployment slot '$DEPLOYMENT_SLOT'..."
    az webapp deployment slot create \
      --name "$APP_NAME" \
      --resource-group "$RESOURCE_GROUP" \
      --slot "$DEPLOYMENT_SLOT"
  else
    echo "Slot '$DEPLOYMENT_SLOT' already exists."
  fi

  echo "Deploying to slot '$DEPLOYMENT_SLOT'..."
  az webapp deploy \
    --resource-group "$RESOURCE_GROUP" \
    --name "$APP_NAME" \
    --slot "$DEPLOYMENT_SLOT" \
    --src-path "$JAR_FILE" \
    --type jar

  echo "Swapping slots..."
  az webapp deployment slot swap \
    --resource-group "$RESOURCE_GROUP" \
    --name "$APP_NAME" \
    --slot "$DEPLOYMENT_SLOT"

  echo "Deployment via slot completed."

else
  echo "App is not running — using FTPS for deployment."

    echo "Setting up FTPS connection details..."
    FTP_USER="$AZURE_WEBAPP_FTP_USERNAME\\\$$AZURE_WEBAPP_FTP_HOSTNAME"

    echo "Checking FTPS..."
    lftp -u "$FTP_USER","$FTP_PASS" -e "ls" "$FTP_HOST" || { echo "Error: FTPS connection failed!"; exit 1; }

    echo "Uploading JAR file via FTPS..."
    lftp -u "$FTP_USER","$FTP_PASS" -e "cd /site/wwwroot; put $JAR_FILE; quit" "$FTP_HOST" || { echo "Error: File upload failed!"; exit 1; }

    echo "FTPS deployment complete."
fi

echo "Deployment finished."