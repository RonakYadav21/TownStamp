#!/bin/bash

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

if [ -z "$1" ]; then
  ROLL_BACK_COUNT=1
else
  ROLL_BACK_COUNT=$1
fi


# Database credentials
DB_USER=postgres
DB_NAME=aim
DB_PASSWORD=NewStrongPassword123
DB_HOST=townstamp-db.c3muaeemy5r3.eu-north-1.rds.amazonaws.com
DB_PORT=5432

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
