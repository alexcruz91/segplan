--------------------------------------------------------
--  DDL for Table SPDD_BP_APORTE_CIUDADANO
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_BP_APORTE_CIUDADANO" ("ID_APORTE" NUMBER(10,0), "CONSECUTIVO" NUMBER(10,0), "ACCION" VARCHAR2(1500 BYTE), "FUENTE" VARCHAR2(200 BYTE), "ID_NIVEL_PDD" NUMBER(10,0), "ID_ARCHIVO" NUMBER(10,0)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_BP_APORTE_CIUDADANO"."ID_APORTE" IS 'Identificador único del registro.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_APORTE_CIUDADANO"."CONSECUTIVO" IS 'Consecutivo de la participacion ciudadana en el archivo plano'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_APORTE_CIUDADANO"."ACCION" IS 'Descripcion de los aportes ciudadanos, accion de cambio.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_APORTE_CIUDADANO"."FUENTE" IS 'Fuente del aporte ciudadano'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_APORTE_CIUDADANO"."ID_NIVEL_PDD" IS 'Identificador del nivel del PDD al cual está asociado el aporte, este debe ser buscado según lo recibido en el archivo plano.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_APORTE_CIUDADANO"."ID_ARCHIVO" IS 'Identificador del archivo por medio del cual se cargó el aporte ciudadano. Cuando este campo está vacío el aporte ciudadano es añadido de forma manual y no por medio del cargue de archivos.'
   COMMENT ON TABLE "SPDD"."SPDD_BP_APORTE_CIUDADANO"  IS 'Tabla en la cual se almacenan los aportes ciudadanos relacionados al Plan Distrital de Desarrollo. Es cargada desde AFS por medio del procesamiento de un archivo plano.(NHSPDD_BP_CUS036_ Archivo Plano de Aportes Ciudadanos)'
  GRANT SELECT ON "SPDD"."SPDD_BP_APORTE_CIUDADANO" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_BP_APORTE_CIUDADANO" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_BP_APORTE_CIUDADANO" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_BP_APORTE_CIUDADANO" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_BP_APORTE_CIUDADANO" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_BP_APORTE_CIUDADANO" TO "SPDD_CONSULTA"
