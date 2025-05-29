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
KUDU_HOST="wa-integration4-gsf5geeha4fkgag6.scm.northeurope-01.azurewebsites.net"

echo "Using Kudu host: $KUDU_HOST"
echo "Using FTP host: $AZURE_WEBAPP_FTP_HOST"

STATUS_JSON=$(curl -s -u "$FTP_USER:$FTP_PASS" "https://$KUDU_HOST/api/app/status" || true)
if echo "$STATUS_JSON" | jq empty > /dev/null 2>&1; then
  echo "DEBUG: Raw JSON from Kudu:"
  echo "$STATUS_JSON" | jq .
  STATUS=$(echo "$STATUS_JSON" | jq -r '.processState')
  RUN=true
  echo "JSON is valid: $STATUS , starting deployment."
else
  echo "Error: Received non-JSON from Kudu API, which means the Web App is probably stopped."
  echo "$STATUS_JSON"
  RUN=false
fi

if [[ "$RUN" == true && "$STATUS" != "Stopped" ]]; then
  # Stop the app via Kudu API
  echo "Stopping the app..."
  curl -X POST -u "$FTP_USER:$FTP_PASS" "https://$KUDU_HOST/api/app/off"

  # Wait a few seconds for app to stop
  for i in {1..10}; do
    STATUS_JSON=$(curl -s -u "$FTP_USER:$FTP_PASS" "https://$KUDU_HOST/api/app/status")
    if echo "$STATUS_JSON" | jq empty > /dev/null 2>&1; then
      STATUS=$(echo "$STATUS_JSON" | jq -r '.processState')
    else
      echo "Error: Received non-JSON from Kudu API:"
      echo "$STATUS_JSON"
      exit 1
    fi

    echo "App status: $STATUS"
    if [[ "$STATUS" == "Stopped" ]]; then
      break
    fi
    sleep 3
  done
fi

# Upload the JAR via lftp
echo "Uploading application JAR to Azure Web App via FTP..."
lftp -u $FTP_USER,$FTP_PASS -e "cd /site/wwwroot; put $JAR_FILE; quit" $AZURE_WEBAPP_FTP_HOST || { echo "Error: Upload failed!"; exit 1; }

if [[ "$RUN" == true ]]; then
  # Start the app via Kudu API
  echo "Starting the app..."
  curl -X POST -u "$FTP_USER:$FTP_PASS" "https://$KUDU_HOST/api/app/on"
fi

echo "Deployment complete."