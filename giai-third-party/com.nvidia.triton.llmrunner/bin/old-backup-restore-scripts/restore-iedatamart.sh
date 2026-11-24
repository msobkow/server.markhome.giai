#!/bin/bash
#SCRIPTNAME=/mnt/VMShare/dbbackups/v11_docker_iedatamart.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/snapshot-2024-02-v11.1/iedatamart-20240215-v11_1.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/snapshot-2024-03-29/iedatamart-20240329-v11_1.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/snapshot-2024-04-22/iedatamart-20240422-v11_1.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/snapshot-2024-04-23/iedatamart-20240423-v11_2.sql.gz
SCRIPTNAME=/home/msobkow/dbbackups/snapshot-v12.2qa-2024-04-26/2024-04-26-iedatamart.sql.gz

DBNAME="iedatamart"
export PGPASSWORD='#s0ftc0m'
echo "Dropping $DBNAME..."
psql --command="DROP DATABASE $DBNAME" --host localhost -U postgres
echo "Creating empty $DBNAME..."
psql --command="CREATE DATABASE $DBNAME" --host localhost -U postgres
echo "Restoring $SCRIPTNAME..."
gunzip -c $SCRIPTNAME | psql -h localhost -U postgres -f - $DBNAME
echo "Done."
