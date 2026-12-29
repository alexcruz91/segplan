--------------------------------------------------------
--  DDL for Index A662_IX1
--------------------------------------------------------

  CREATE INDEX "SPDD"."A662_IX1" ON "SPDD"."SPDD_GEO_UBICACION_TEMP_PL" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS = 12000 ST_SRID = 300004 ST_COMMIT_ROWS = 10000  PCTFREE 0 INITRANS 4')
