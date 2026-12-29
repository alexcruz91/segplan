--------------------------------------------------------
--  DDL for Index DIAGRAMS_NAME_IDX
--------------------------------------------------------

  CREATE INDEX "SPDD"."DIAGRAMS_NAME_IDX" ON "SPDD"."DMRS_DIAGRAMS" ("OVID", "DIAGRAM_NAME", "DIAGRAM_TYPE", "IS_DISPLAY") PCTFREE 10 INITRANS 2 MAXTRANS 255 COMPUTE STATISTICS NOLOGGING  TABLESPACE "USERS"
