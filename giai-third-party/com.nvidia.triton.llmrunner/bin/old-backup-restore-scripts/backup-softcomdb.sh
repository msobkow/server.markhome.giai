#!/bin/bash
SCRIPTNAME=/home/msobkow/dbbackups/snapshot-2024-04-23/softcomdb-20240423-v11_2.sql.gz
DBNAME="softcomdb"
echo "Backing up to $SCRIPTNAME..."
export PGPASSWORD='#s0ftc0m'
pg_dump --host localhost -U postgres softcomdb | gzip -c - >$SCRIPTNAME
echo "Done."
