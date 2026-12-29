--------------------------------------------------------
--  DDL for Index A665_IX1_A
--------------------------------------------------------

  CREATE INDEX "SPDD"."A665_IX1_A" ON "SPDD"."A731" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS = 240000 ST_SRID = 300004 ST_COMMIT_ROWS = 10000  PCTFREE 0 INITRANS 4')
