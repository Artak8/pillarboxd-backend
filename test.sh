#!/usr/bin/env bash

set -e

# Navigate to the project directory
PROJECT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$PROJECT_DIR"

# Ask which environment to test
echo "Which environment do you want to test?"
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

# Run tests
echo
echo "Running Pillarboxd tests ($ENVIRONMENT)..."
echo

if ./mvnw test; then
    echo
    echo "All tests passed!"
else
    echo
    echo "Tests failed!"
    exit 1
fi