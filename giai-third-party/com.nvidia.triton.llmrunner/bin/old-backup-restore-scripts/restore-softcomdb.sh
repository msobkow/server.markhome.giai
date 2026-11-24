#!/bin/bash
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20221008-v10.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20221012-v10.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20221024-v10.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/v10_2_docker_demo_softcomdb.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20221204-v11.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20221208-v11.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20230412-v11.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20230519-v11-installer.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20230519-v11-updatedmodel.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20230523-v11-charttestdata.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20230614-v11-gold.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/softcomdb-20230730-v11-withtestdata.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/snapshot-2024-02-v11.1/softcomdb-20240215-v11_1.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/snapshot-2024-03-29/softcomdb-20240329-v11_1.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/snapshot-2024-04-22/softcomdb-20240422-v11_1.sql.gz
#SCRIPTNAME=/mnt/VMShare/dbbackups/snapshot-2024-04-23/softcomdb-20240423-v11_2.sql.gz
SCRIPTNAME=/home/msobkow/dbbackups/snapshot-v12.2qa-2024-04-26/2024-04-26-softcomdb.sql.gz
DBNAME="softcomdb"
export PGPASSWORD='#s0ftc0m'
echo "Dropping $DBNAME..."
psql --command="DROP DATABASE $DBNAME" --host localhost -U postgres
echo "Creating empty $DBNAME..."
psql --command="CREATE DATABASE $DBNAME" --host localhost -U postgres
echo "Restoring $SCRIPTNAME..."
gunzip -c $SCRIPTNAME | psql -h localhost -U postgres -f - $DBNAME
#pg_restore -h localhost -U postgres --file=$SCRIPTNAME
echo "Done."
