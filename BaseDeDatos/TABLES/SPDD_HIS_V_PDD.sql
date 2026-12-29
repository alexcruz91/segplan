--------------------------------------------------------
--  DDL for Table SPDD_HIS_V_PDD
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_HIS_V_PDD" ("ID_PLAN_DESARROLLO" NUMBER(5,0), "NOMBRE_PLAN" VARCHAR2(200 BYTE), "SIGLA_PLAN" VARCHAR2(10 BYTE), "ID_LS_ADOPTADO" NUMBER(5,0), "ACTO_ADMINISTRATIVO" VARCHAR2(50 BYTE), "FECHA_ACTO" DATE, "YEAR_INICIO" VARCHAR2(4 BYTE), "ID_LS_NIVELES" NUMBER(5,0), "ID_LS_ESTADO_PLAN" NUMBER(5,0), "NOMBRE_ALCALDE" VARCHAR2(100 BYTE), "CORREO_ALCALDE" VARCHAR2(100 BYTE), "PROGRAMA_GOBIERNO" VARCHAR2(300 BYTE), "ID_LS_AVANCE_SGR" NUMBER(5,0), "YEAR_FINAL" VARCHAR2(4 BYTE), "ID_HIS_PLAN_DESARROLLO" NUMBER(5,0), "VERSION" VARCHAR2(5 BYTE), "BLOQUEO_CARGA" NUMBER(1,0), "ESTADO_PG" NUMBER(1,0)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."ID_PLAN_DESARROLLO" IS 'Identificador único del plan de desarrollo'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."NOMBRE_PLAN" IS 'Nombre del plan de desarrollo'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."SIGLA_PLAN" IS 'Sigla del plan de desarrollo'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."ID_LS_ADOPTADO" IS 'Lista básica en la cual se define si fue adopato por acuerdo o por decreto'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."ACTO_ADMINISTRATIVO" IS 'Número del acto administrativo asociado a la creación del plan distrital de desarrollo.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."FECHA_ACTO" IS 'Fecha del acto administrativo asociado a la creación del plan distrital de desarrollo.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."YEAR_INICIO" IS 'Año de inicio del plan distrital de desarrollo.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."ID_LS_NIVELES" IS 'Número de niveles asociados al plan, proviene de una lista básica.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."ID_LS_ESTADO_PLAN" IS 'Estado del plan, asociado a una lista básica.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."NOMBRE_ALCALDE" IS 'Nombre del alcalde.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."CORREO_ALCALDE" IS 'Correo del alcalde'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."PROGRAMA_GOBIERNO" IS 'Programa de gobierno.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."ID_LS_AVANCE_SGR" IS 'Campo asociado a lista básica.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."YEAR_FINAL" IS 'Año final del plan distrital de desarrollo.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."ID_HIS_PLAN_DESARROLLO" IS 'Identificador del registro autogenerado por secuencia '
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."VERSION" IS 'Version'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."BLOQUEO_CARGA" IS 'Campo en el cual se almacena si se realizará el bloqueo de carga de información a las entidades en el momento de realizar la formulación del PDD y cerrar version. 1 Bloqueado 0 desbloqueado'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD"."ESTADO_PG" IS 'Estado PG'
   COMMENT ON TABLE "SPDD"."SPDD_HIS_V_PDD"  IS 'Tabla donde se almacena el histórico de las versiones de los planes de desarrollo.'
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_HIS_V_PDD" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_HIS_V_PDD" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_HIS_V_PDD" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD" TO "SPDD_CONSULTA"
