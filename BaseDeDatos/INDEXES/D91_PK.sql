--------------------------------------------------------
--  DDL for Index D91_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SPDD"."D91_PK" ON "SPDD"."D91" ("DELETED_AT", "SDE_DELETES_ROW_ID", "SDE_STATE_ID") PCTFREE 10 INITRANS 4 MAXTRANS 255 COMPUTE STATISTICS  STORAGE( INITIAL 65536 NEXT 1048576 MAXEXTENTS 2147483645) TABLESPACE "USERS"
