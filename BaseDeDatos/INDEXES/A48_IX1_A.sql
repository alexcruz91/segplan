--------------------------------------------------------
--  DDL for Index A48_IX1_A
--------------------------------------------------------

  CREATE INDEX "SPDD"."A48_IX1_A" ON "SPDD"."A91" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS= 2828:71990591428 ST_SRID = 300003 ST_COMMIT_ROWS = 10000 PCTFREE 0 INITRANS 4 ')
