#!/bin/bash

# Database credentials
DB_USER=postgres
DB_NAME=aim
DB_PASSWORD=NewStrongPassword123
DB_HOST=townstamp-db.c3muaeemy5r3.eu-north-1.rds.amazonaws.com
DB_PORT=5432

# Output directory and file
SNAPSHOT_DIR="src/main/resources/db/changelog/tenants/snapshot"
mkdir -p "$SNAPSHOT_DIR"

# Get first schema name from the organization table
SCHEMA=$(psql -U "$DB_USER" -h "$DB_HOST" -p "$DB_PORT" -d "$DB_NAME" -t -c "SELECT 'schema_' || organization_id FROM public.organization LIMIT 1;" | xargs)

if [ -z "$SCHEMA" ]; then
  echo "❌ No schema found!"
  exit 1
fi

SNAPSHOT_FILE="$SNAPSHOT_DIR/${SCHEMA}_snapshot.sql"
echo "📸 Creating SQL snapshot for schema: $SCHEMA"

if [ -f "$SNAPSHOT_FILE" ]; then
  echo "🗑️ Existing snapshot file found. Deleting: $SNAPSHOT_FILE"
  rm "$SNAPSHOT_FILE"
fi

# Dump the schema with pg_dump, keeping only CREATE TABLE statements
export PGPASSWORD="$DB_PASSWORD"
pg_dump -U "$DB_USER" -h "$DB_HOST" -p "$DB_PORT" -d "$DB_NAME" -n "$SCHEMA" -s \
  --no-owner --no-privileges --no-comments |
  sed -n '/^CREATE TABLE/,/^);/p' > "$SNAPSHOT_FILE"

if [ $? -eq 0 ]; then
  echo "✅ SQL table snapshot created at: $SNAPSHOT_FILE"
else
  echo "❌ Failed to create SQL snapshot."
fi
