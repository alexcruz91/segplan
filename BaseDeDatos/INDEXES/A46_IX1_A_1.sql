--------------------------------------------------------
--  DDL for Index A46_IX1_A
--------------------------------------------------------

  CREATE INDEX "SPDD"."A46_IX1_A" ON "SPDD"."A89" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS= 130000 ST_SRID = 300003 ST_COMMIT_ROWS = 10000 PCTFREE 0 INITRANS 4 ')
