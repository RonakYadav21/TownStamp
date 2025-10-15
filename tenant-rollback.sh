#!/bin/bash

# Load environment variables from .env file
if [ -f .env ]; then
  export $(grep -v '^#' .env | xargs)
else
  echo "❌ .env file not found!"
  exit 1
fi

# Help function
show_help() {
  echo "Usage: $0 <rollback-count>"
  echo "By Default : rollback-count=1"
  echo "Arguments:"
  echo "  rollback-count  ie. Number of changesets to rollback"
  echo ""
  echo "Example:"
  echo "  $0 2"
  exit 0
}

# Handle help flag
if [[ "$1" == "--help" || "$1" == "-h" ]]; then
  show_help
fi

# Set rollback count
if [ -z "$1" ]; then
  ROLL_BACK_COUNT=1
else
  ROLL_BACK_COUNT=$1
fi

# Validate required vars
if [ -z "$DB_USER" ] || [ -z "$DB_NAME" ] || [ -z "$DB_HOST" ]; then
  echo "❌ Missing required environment variables (DB_USER, DB_NAME, DB_HOST)"
  exit 1
fi

# Get schema names
schemas=$(psql -U "$DB_USER" -h "$DB_HOST" -p "$DB_PORT" -d "$DB_NAME" -t -c "SELECT 'schema_' || organization_id FROM public.organization;" | xargs)

# Loop through schemas and apply rollback using Maven
for schema in $schemas
do
  echo "🔁 Rolling back latest $ROLL_BACK_COUNT change(s) for schema: $schema"
  mvn liquibase:rollback \
    -Dliquibase.propertyFile=liquibase.properties \
    -Dliquibase.changeLogFile="src/main/resources/db/changelog/tenants/tenants-changelog-master.xml" \
    -Dliquibase.defaultSchemaName="$schema" \
    -Dliquibase.rollbackCount="$ROLL_BACK_COUNT"
done
