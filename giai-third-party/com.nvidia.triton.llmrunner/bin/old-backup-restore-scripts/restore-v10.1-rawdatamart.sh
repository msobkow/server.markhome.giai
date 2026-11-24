#!/bin/bash
SCRIPTNAME=/mnt/VMShare/dbbackups/rawdatamart-2023-05-30_00-15-00.85.pgdump
DBNAME="rawdatamart"
export PGPASSWORD='#s0ftc0m'
echo "Dropping $DBNAME..."
psql --command="DROP DATABASE $DBNAME" --host localhost -U postgres
echo "Creating empty $DBNAME..."
psql --command="CREATE DATABASE $DBNAME" --host localhost -U postgres
echo "Restoring $SCRIPTNAME..."
pg_restore -h localhost -U postgres -d $DBNAME $SCRIPTNAME
#pg_restore -h localhost -U postgres -d $DBNAME --clean mdp_model-2023-05-19-v11-installer.sql
echo "Done."
