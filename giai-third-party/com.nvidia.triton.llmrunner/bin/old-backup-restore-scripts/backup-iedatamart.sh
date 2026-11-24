#!/bin/bash
SCRIPTNAME=/home/msobkow/dbbackups/snapshot-2024-04-23/iedatamart-20240423-v11_2.sql.gz
DBNAME="iedatamart"
echo "Backing up to $SCRIPTNAME..."
export PGPASSWORD='#s0ftc0m'
pg_dump --host localhost -U postgres iedatamart | gzip -c - >$SCRIPTNAME
echo "Done."
