#!/bin/bash

# exit immediately if any command fails.
set -e

echo "Starting deployment..."

RESOURCE_GROUP="$AZURE_RESOURCE_GROUP"
APP_NAME="wa-integration4"
JAR_FILE=$(ls -t build/libs/*.jar | grep -v 'plain' | head -n 1)

AZURE_SUBSCRIPTION_ID="9371c62c-a2ba-4406-85e4-a7caa57a6df3"
AZURE_CLIENT_ID="a0bb2a8c-ea5c-4fbd-b0a2-30de1ccdc419"
AZURE_CLIENT_SECRET="igA8Q~p4fQEe8j1aKZtywgWEr8cG1pjGTx_pac4G"
AZURE_TENANT_ID="ed1fc57f-8a97-47e7-9de1-9302dfd786ae"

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
else
  echo "App is already stopped — will not restart after deployment."
fi

# Prepare ZIP for deployment
echo "Preparing ZIP..."
cp "$JAR_FILE" app.jar
zip -q deploy.zip app.jar
rm app.jar

# Stop the web app
echo "Stopping web app..."
az webapp stop --resource-group "$RESOURCE_GROUP" --name "$APP_NAME"

# Deploy ZIP
echo "Deploying ZIP to Azure Web App..."
az webapp deployment source config-zip \
  --resource-group "$RESOURCE_GROUP" \
  --name "$APP_NAME" \
  --src deploy.zip

rm -f deploy.zip

# Set startup command to run the JAR
echo "Setting startup command..."
az webapp config set \
  --resource-group "$RESOURCE_GROUP" \
  --name "$APP_NAME" \
  --startup-file "java -jar app.jar"

# Start the app again if it was running before
if [[ "$SHOULD_RESTART" == true ]]; then
  echo "Starting web app..."
  az webapp start --resource-group "$RESOURCE_GROUP" --name "$APP_NAME"
fi

echo "Deployment complete."