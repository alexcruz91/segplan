--------------------------------------------------------
--  DDL for Index A1089_IX1
--------------------------------------------------------

  CREATE INDEX "SPDD"."A1089_IX1" ON "SPDD"."SPDD_GEO_VC_UBICACION_FILTROS" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS = 1460,14732392627 ST_SRID = 300015 ST_COMMIT_ROWS = 10000  PCTFREE 0 INITRANS 4')
