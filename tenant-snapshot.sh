#!/bin/bash

# Load environment variables from .env file
if [ -f .env ]; then
  export $(grep -v '^#' .env | xargs)
else
  echo "❌ .env file not found!"
  exit 1
fi

# Validate required vars
if [ -z "$DB_USER" ] || [ -z "$DB_NAME" ] || [ -z "$DB_HOST" ]; then
  echo "❌ Missing required environment variables (DB_USER, DB_NAME, DB_HOST)"
  exit 1
fi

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

# Delete existing snapshot if present
if [ -f "$SNAPSHOT_FILE" ]; then
  echo "🗑️ Existing snapshot file found. Deleting: $SNAPSHOT_FILE"
  rm "$SNAPSHOT_FILE"
fi

# Use password safely for pg_dump
export PGPASSWORD="$DB_PASSWORD"

# Dump schema (CREATE TABLE statements only)
pg_dump -U "$DB_USER" -h "$DB_HOST" -p "$DB_PORT" -d "$DB_NAME" -n "$SCHEMA" -s \
  --no-owner --no-privileges --no-comments |
  sed -n '/^CREATE TABLE/,/^);/p' > "$SNAPSHOT_FILE"

if [ $? -eq 0 ]; then
  echo "✅ SQL table snapshot created at: $SNAPSHOT_FILE"
else
  echo "❌ Failed to create SQL snapshot."
fi
