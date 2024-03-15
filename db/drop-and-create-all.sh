PGPASSWORD=postgres psql -h localhost -U postgres -d invoice-db -f drop-all.sql
PGPASSWORD=postgres psql -h localhost -U postgres -d invoice-db -f createtable.sql
PGPASSWORD=postgres psql -h localhost -U postgres -d invoice-db -f defaultvalues.sql
