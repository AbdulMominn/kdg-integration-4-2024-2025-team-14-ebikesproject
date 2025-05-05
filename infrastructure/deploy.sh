#!/bin/bash

# exit immediately if any command fails.
set -e

echo "Starting deployment..."

APP_NAME="eVALeBike_Project"
JAR_FILE=$(ls -t build/libs/*.jar | grep -v 'plain' | head -n 1)  # Excludes *-plain.jar

if [ ! -f "$JAR_FILE" ]; then
  echo "Error: JAR file not found!"
  exit 1
fi

echo "Setting up FTPS connection details..."

echo "$AZURE_WEBAPP_FTP_HOST"
FTP_HOST=$AZURE_WEBAPP_FTP_HOST
echo "$AZURE_WEBAPP_FTP_USER"
FTP_USER=$AZURE_WEBAPP_FTP_USER
FTP_PASS=$AZURE_WEBAPP_FTP_PASSWORD

echo "Checking FTPS"
lftp -u $FTP_USER,$FTP_PASS -e "ls" $FTP_HOST || { echo "Error: FTPS connection failed!"; exit 1; }

echo "Uploading application JAR to Azure Web App via FTP..."
# Use lftp to upload the JAR file to Azure Web App
lftp -u $FTP_USER,$FTP_PASS -e "mirror -R $JAR_FILE /site/wwwroot/test; quit" $FTP_HOST || { echo "Error: File upload failed!"; exit 1; }

echo "Deployment complete."