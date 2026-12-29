--------------------------------------------------------
--  DDL for Index A661_IX1_A
--------------------------------------------------------

  CREATE INDEX "SPDD"."A661_IX1_A" ON "SPDD"."A727" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS = 5100 ST_SRID = 300004 ST_COMMIT_ROWS = 10000  PCTFREE 0 INITRANS 4')
