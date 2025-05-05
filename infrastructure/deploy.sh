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

FTP_USER="$AZURE_WEBAPP_FTP_USERNAME\\\$$AZURE_WEBAPP_FTP_HOSTNAME"
FTP_HOST=$AZURE_WEBAPP_FTP_HOST
FTP_PASS=$AZURE_WEBAPP_FTP_PASSWORD

echo "Checking FTPS"
lftp -u $FTP_USER,$FTP_PASS -e "ls" $FTP_HOST || { echo "Error: FTPS connection failed!"; exit 1; }

TIMESTAMP=$(date +%Y%m%d%H%M%S)
REMOTE_DIR="/site/wwwroot/test"
BACKUP_DIR="/site/wwwroot/backup"
REMOTE_JAR_NAME=$(basename "$JAR_FILE")

echo "Uploading application JAR to Azure Web App via FTP..."

lftp -u $FTP_USER,$FTP_PASS $FTP_HOST <<EOF
set ftp:ssl-allow true
cd $REMOTE_DIR

# Create backup dir if not exists
mkdir -p $BACKUP_DIR

# Check if the remote JAR file exists and back it up
cls -1 | grep -w $REMOTE_JAR_NAME && mv $REMOTE_JAR_NAME $BACKUP_DIR/$BACKUP_JAR_NAME

# Upload the new JAR
put $JAR_FILE

quit
EOF

echo "Deployment complete."