#!/bin/bash
set -e

echo "Destroying Azure resources..."

az login --service-principal -u $AZURE_CLIENT_ID -p $AZURE_CLIENT_SECRET --tenant $AZURE_TENANT_ID
az group delete --name $AZURE_RESOURCE_GROUP --yes --no-wait

echo "Azure resource group deletion initiated."