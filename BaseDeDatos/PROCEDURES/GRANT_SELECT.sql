--------------------------------------------------------
--  DDL for Procedure GRANT_SELECT
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."GRANT_SELECT" (
    username VARCHAR2, 
    grantee VARCHAR2)
AS   
BEGIN
    FOR r IN (
        SELECT owner, table_name 
        FROM all_tables 
        WHERE owner = username
    )
    LOOP
        EXECUTE IMMEDIATE 
           -- 'GRANT SELECT, INSERT, UPDATE, INDEX, ALTER, DELETE ON '||r.owner||'.'||r.table_name||' to ' || grantee;
            'GRANT SELECT ON '||r.owner||'.'||r.table_name||' to ' || grantee;
    END LOOP;
END;
  GRANT EXECUTE ON "SPDD"."GRANT_SELECT" TO "SPDD_ADMIN"
