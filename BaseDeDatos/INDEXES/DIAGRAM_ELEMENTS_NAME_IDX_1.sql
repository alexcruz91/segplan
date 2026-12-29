--------------------------------------------------------
--  DDL for Index DIAGRAM_ELEMENTS_NAME_IDX
--------------------------------------------------------

  CREATE INDEX "SPDD"."DIAGRAM_ELEMENTS_NAME_IDX" ON "SPDD"."DMRS_DIAGRAM_ELEMENTS" ("NAME", "OVID", "TYPE", "MODEL_OVID", "DIAGRAM_OVID") PCTFREE 10 INITRANS 2 MAXTRANS 255 COMPUTE STATISTICS NOLOGGING  TABLESPACE "USERS"
