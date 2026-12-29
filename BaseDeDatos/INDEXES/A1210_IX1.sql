--------------------------------------------------------
--  DDL for Index A1210_IX1
--------------------------------------------------------

  CREATE INDEX "SPDD"."A1210_IX1" ON "SPDD"."SPDD_GEO_UBICACION_PT" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS = 3531,95331151909 ST_SRID = 300004 ST_COMMIT_ROWS = 10000  PCTFREE 0 INITRANS 4')
