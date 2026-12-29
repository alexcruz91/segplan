--------------------------------------------------------
--  DDL for Index A50_IX1_A
--------------------------------------------------------

  CREATE INDEX "SPDD"."A50_IX1_A" ON "SPDD"."A93" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS= 2600 ST_SRID = 300003 ST_COMMIT_ROWS = 10000 PCTFREE 0 INITRANS 4 ')
