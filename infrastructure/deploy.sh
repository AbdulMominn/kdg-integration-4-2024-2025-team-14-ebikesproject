#!/bin/bash

set -e

echo "Starting deployment..."

RESOURCE_GROUP="$AZURE_RESOURCE_GROUP"
APP_NAME=$AZURE_APP_NAME
JAR_FILE=$(ls -t build/libs/*.jar | grep -v 'plain' | head -n 1)

AZURE_SUBSCRIPTION_ID="$AZURE_SUBSCRIPTION_ID"
AZURE_CLIENT_ID="$AZURE_CLIENT_ID"
AZURE_CLIENT_SECRET="$AZURE_CLIENT_SECRET"
AZURE_TENANT_ID="$AZURE_TENANT_ID"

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

SHOULD_RESTART=false
if [[ "$APP_STATE" == "Running" ]]; then
  SHOULD_RESTART=true
  echo "App is currently running — it will be restarted after deployment."
  echo "Stopping web app..."
  az webapp stop --resource-group "$RESOURCE_GROUP" --name "$APP_NAME"
  sleep 10
else
  echo "App is already stopped — will not restart after deployment."
fi

###

echo "Setting up FTPS connection details..."

FTP_USER='wa-integration4\$wa-integration4'
###"$AZURE_WEBAPP_FTP_USERNAME\\\$$AZURE_WEBAPP_FTP_HOSTNAME"
FTP_HOST="ftps://waws-prod-db3-141.ftp.azurewebsites.windows.net/site/wwwroot"
FTP_PASS="rNnkw5GHCdvS8lBPRo86hD3ao97W4ucoxASJTSnvcYCwpYGkzDftSLr6bsB3"

echo "Checking FTPS"
lftp -u $FTP_USER,$FTP_PASS -e "ls" $FTP_HOST || { echo "Error: FTPS connection failed!"; exit 1; }

echo "Uploading application JAR to Azure Web App via FTP..."
# Use lftp to upload the JAR file to Azure Web App
lftp -u $FTP_USER,$FTP_PASS -e "cd /site/wwwroot; put $JAR_FILE; quit" $FTP_HOST || { echo "Error: File upload failed!"; exit 1; }

echo "FTPS complete."
###

# Start the app again if it was running before
if [[ "$SHOULD_RESTART" == true ]]; then
  echo "Starting web app..."
  az webapp start --resource-group "$RESOURCE_GROUP" --name "$APP_NAME"
fi

echo "Deployment complete."
