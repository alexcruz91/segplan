--------------------------------------------------------
--  DDL for Table SPDD_PDD_NIVEL_ATRIB_PPI
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI" ("ID_NIVEL_PPI" NUMBER(10,0), "VIGENCIA" NUMBER(4,0), "MONTO" NUMBER(22,2), "ID_ATRIBUTO" NUMBER(10,0)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI"."ID_NIVEL_PPI" IS 'Identificador único del registro'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI"."VIGENCIA" IS 'Anio de la vigencia del PDD en la cual se asocian los recursos al nivel'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI"."MONTO" IS 'Monto asignado a la vigencia para el nivel, campo en el cual se van a sumar los recursos asignados.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI"."ID_ATRIBUTO" IS 'Identificador del nivel atributo PDD'
   COMMENT ON TABLE "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI"  IS 'Tabla en la cual se almacenara el prosupuesto asignado a los niveles presupuestales del plan de desarrollo y al último nivel de asociación, esta será actualizada por medio de triggers al ser asignados recursos a las diferentes entidades asignadas a las metas de producto.'
  GRANT SELECT ON "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PDD_NIVEL_ATRIB_PPI" TO "SPDD_CONSULTA"
