#!/usr/bin/env bash

set -e

# Navigate to the project directory
PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$PROJECT_DIR"

# Ask which environment to run
echo "Which environment do you want to run?"
echo
echo "1) dev"
echo "2) prod"
echo

read -rp "Select (dev/prod) [dev]: " ENVIRONMENT

ENVIRONMENT="${ENVIRONMENT:-dev}"

# Select environment file
case "$ENVIRONMENT" in
    dev)
        ENV_FILE=".env.development"
        ;;
    prod)
        ENV_FILE=".env.production"
        ;;
    *)
        echo "Error: Invalid environment. Choose 'dev' or 'prod'."
        exit 1
        ;;
esac

# Check environment file exists
if [ ! -f "$ENV_FILE" ]; then
    echo "Error: $ENV_FILE not found!"
    exit 1
fi

# Load environment variables
set -a
source "$ENV_FILE"
set +a

# Start application
echo
echo "Starting Pillarboxd..."
echo

if [ "$ENVIRONMENT" = "dev" ]; then
    ./mvnw spring-boot:run
else
    JAR_FILE=$(find target -maxdepth 1 -type f -name "pillarboxd-*.jar" ! -name "*.original" | head -n 1)

    if [ -z "$JAR_FILE" ]; then
        echo "Error: Application JAR not found."
        echo "Run ./mvnw clean package first."
        exit 1
    fi

    java -jar "$JAR_FILE"
fi