--------------------------------------------------------
--  DDL for Index D90_PK
--------------------------------------------------------

  CREATE UNIQUE INDEX "SPDD"."D90_PK" ON "SPDD"."D90" ("DELETED_AT", "SDE_DELETES_ROW_ID", "SDE_STATE_ID") PCTFREE 10 INITRANS 4 MAXTRANS 255 COMPUTE STATISTICS  STORAGE( INITIAL 65536 NEXT 1048576 MAXEXTENTS 2147483645) TABLESPACE "USERS"
