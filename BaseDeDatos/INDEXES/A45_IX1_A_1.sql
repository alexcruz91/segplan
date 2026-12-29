--------------------------------------------------------
--  DDL for Index A45_IX1_A
--------------------------------------------------------

  CREATE INDEX "SPDD"."A45_IX1_A" ON "SPDD"."A88" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS= 2461:60101230443 ST_SRID = 300003 ST_COMMIT_ROWS = 10000 PCTFREE 0 INITRANS 4 ')
