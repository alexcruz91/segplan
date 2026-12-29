--------------------------------------------------------
--  DDL for Index A671_IX1
--------------------------------------------------------

  CREATE INDEX "SPDD"."A671_IX1" ON "SPDD"."SPDD_GEO_VC_UBICACION_PG_100M" ("SHAPE")  INDEXTYPE IS "SDE"."ST_SPATIAL_INDEX"  PARAMETERS ('ST_GRIDS = 240000 ST_SRID = 300004 ST_COMMIT_ROWS = 10000  PCTFREE 0 INITRANS 4')
