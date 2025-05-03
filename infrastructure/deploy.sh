#!/bin/bash

# exit immediately if any command fails.
set -e

echo "Starting deployment..."

APP_NAME="eVALeBike_Project"
JAR_FILE=$(ls -t build/libs/*.jar | grep -v 'plain' | head -n 1)  # Excludes *-plain.jar

echo "Setting SSH key permissions..."
chmod 600 "$AZURE_SSH_KEY"

echo "Uploading application JAR to Azure VM..."
scp -i $AZURE_SSH_KEY "$JAR_FILE" $AZURE_USER@$AZURE_HOST:/home/$AZURE_USER/eVALeBike.jar

echo "Connecting via SSH to restart app..."
ssh -i $AZURE_SSH_KEY $AZURE_USER@$AZURE_HOST <<EOF
  sudo systemctl stop $APP_NAME || true
  nohup java -jar /home/$AZURE_USER/eVALeBike.jar --spring.datasource.url=$AZURE_DB_CONNECTION > eVALeBike.log 2>&1 &
  sudo systemctl start $APP_NAME
EOF

echo "Deployment complete."