--------------------------------------------------------
--  DDL for Index A660_IX1_A
--------------------------------------------------------

  CREATE INDEX "SPDD"."A660_IX1_A" ON "SPDD"."A726" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS = 2852,44606048768 ST_SRID = 300004 ST_COMMIT_ROWS = 10000  PCTFREE 0 INITRANS 4')
