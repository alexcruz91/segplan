--------------------------------------------------------
--  DDL for Index A1054_IX1
--------------------------------------------------------

  CREATE INDEX "SPDD"."A1054_IX1" ON "SPDD"."SPDD_GEO_VC_UBICACION_PL" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS = 4200 ST_SRID = 300015 ST_COMMIT_ROWS = 10000  PCTFREE 0 INITRANS 4')
