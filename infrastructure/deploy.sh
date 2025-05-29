#!/bin/bash

# exit immediately if any command fails.
set -e

echo "Starting deployment..."

APP_NAME="eVALeBike_Project"
JAR_FILE=$(ls -t build/libs/*.jar | grep -v 'plain' | head -n 1)

if [ ! -f "$JAR_FILE" ]; then
  echo "Error: JAR file not found!"
  exit 1
fi

FTP_USER="$AZURE_WEBAPP_FTP_USERNAME"
FTP_PASS="$AZURE_WEBAPP_FTP_PASSWORD"
KUDU_HOST="wa-integration4-gsf5geeha4fkgag6.northeurope-01.azurewebsites.net"

# Stop the app via Kudu API
#echo "Stopping the app..."
#curl -X POST -u "$FTP_USER:$FTP_PASS" "https://$KUDU_HOST/api/app/off"

STATUS_JSON=$(curl -s -u "$FTP_USER:$FTP_PASS" "https://$KUDU_HOST/api/app/status")
echo "Raw response from Kudu API: $STATUS_JSON"
STATUS=$(echo "$STATUS_JSON" | jq -r '.processState')

echo "Using Kudu host: $KUDU_HOST"
echo "Using FTP host: $AZURE_WEBAPP_FTP_HOST"

# Wait a few seconds for app to stop
for i in {1..10}; do
  STATUS=$(curl -s -u "$FTP_USER:$FTP_PASS" "https://$KUDU_HOST/api/app/status" | jq -r '.processState')
  echo "App status: $STATUS"
  if [[ "$STATUS" == "Stopped" ]]; then
    break
  fi
  sleep 3
done

# Upload the JAR via lftp
echo "Uploading application JAR to Azure Web App via FTP..."
lftp -u $FTP_USER,$FTP_PASS -e "cd /site/wwwroot; put $JAR_FILE; quit" $AZURE_WEBAPP_FTP_HOST || { echo "Error: Upload failed!"; exit 1; }

# Start the app via Kudu API
#echo "Starting the app..."
#curl -X POST -u "$FTP_USER:$FTP_PASS" "https://$KUDU_HOST/api/app/on"

echo "Deployment complete."