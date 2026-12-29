--------------------------------------------------------
--  DDL for Index A49_IX1_A
--------------------------------------------------------

  CREATE INDEX "SPDD"."A49_IX1_A" ON "SPDD"."A92" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS= 530000 ST_SRID = 300003 ST_COMMIT_ROWS = 10000 PCTFREE 0 INITRANS 4 ')
