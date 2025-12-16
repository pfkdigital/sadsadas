#!/bin/bash
set -e

psql -v ON_ERROR_STOP=1 --username "$POSTGRES_USER" --dbname "$POSTGRES_DB" <<-EOSQL
    CREATE DATABASE order_api_db;
    CREATE DATABASE order_processor_db;
    GRANT ALL PRIVILEGES ON DATABASE order_api_db TO $POSTGRES_USER;
    GRANT ALL PRIVILEGES ON DATABASE order_processor_db TO $POSTGRES_USER;
EOSQL