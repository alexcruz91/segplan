--------------------------------------------------------
--  DDL for Table SPDD_PA_PROY_INV_ASOCIADO
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_PA_PROY_INV_ASOCIADO" ("ID_PA_PROY_INV" NUMBER(10,0), "VERSION" NUMBER(5,0), "PONDERACION" NUMBER(12,2), "CODIGO" NUMBER(10,0), "ID_PROY_INVERSION" NUMBER(5,0), "SUM_POND" NUMBER(12,2), "CODIGO_ENTIDAD" VARCHAR2(5 BYTE), "ID_PLAN_DESARROLLO" NUMBER(5,0), "ID_PLAN_LOCAL" NUMBER(5,0), "VERSION_SEGUIMIENTO" NUMBER(5,0)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."ID_PA_PROY_INV" IS 'Identificador unico del registro'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."VERSION" IS 'Version de la ficha EBI del proyecto de inversion asociado al plan de accion'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."PONDERACION" IS 'Ponderacion almacenada en la pantalla de consulta del proyecto asociado en plan de accion.'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."CODIGO" IS 'Codigo de proyecto el cual se asocia al plan de accion'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."ID_PROY_INVERSION" IS 'Identificador del proyecto de inversion el cual se asocia al plan de accion'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."SUM_POND" IS 'Campo en el cual se almacena la suma de la ponderacion de las actividades relacionadas al proyecto de inversion, asociadas al plan de accion.'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."CODIGO_ENTIDAD" IS 'Codigo de la entidad a la cual pertenece el proyecto'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."ID_PLAN_DESARROLLO" IS 'Identificador del PDD'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."ID_PLAN_LOCAL" IS 'Identificador del plan de desarrollo local al cual pertenece el proyecto de inversion'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"."VERSION_SEGUIMIENTO" IS 'Versión de la ficha EBI del proyecto de inversión asociado al plan de acción hasta donde se traspasó la información a Seguimiento'
   COMMENT ON TABLE "SPDD"."SPDD_PA_PROY_INV_ASOCIADO"  IS 'Tabla en la cual se almacena el proyecto de inversion asociado al plan de accion, ademas se guarda la version de la ficha EBI asociada al plan de accion.'
  GRANT SELECT ON "SPDD"."SPDD_PA_PROY_INV_ASOCIADO" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_PA_PROY_INV_ASOCIADO" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_PA_PROY_INV_ASOCIADO" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PA_PROY_INV_ASOCIADO" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_PA_PROY_INV_ASOCIADO" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PA_PROY_INV_ASOCIADO" TO "SPDD_CONSULTA"
