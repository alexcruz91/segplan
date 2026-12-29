--------------------------------------------------------
--  DDL for Table SPDD_PDD_ARMONIZACION_PROY
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_PDD_ARMONIZACION_PROY" ("ID_ARMONIZA_PROY" NUMBER(10,0), "COD_PROYECTO" NUMBER(10,0), "PRESUPUESTO" NUMBER(22,2), "EJECUCION" NUMBER(22,2), "DENOMINACION" VARCHAR2(520 BYTE), "SALDO" NUMBER(22,2), "CONTINUA" NUMBER(1,0), "JUSTIFICACION" VARCHAR2(2000 BYTE), "ID_ENT_ARMONIZA" NUMBER(5,0), "PROY_NUEVO" NUMBER(1,0), "PRESUPUESTO_ASIGNADO" NUMBER(22,2)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."ID_ARMONIZA_PROY" IS 'Identificador único del registro'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."COD_PROYECTO" IS 'Codigo del proyecto al cual se realiza el proceso de armonización'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."PRESUPUESTO" IS 'presupuesto definitivo con corte a la fecha final registrada en el plan de desarrollo saliente o finalizado de los proyectos de inversión de dicho plan'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."EJECUCION" IS 'Ejecucion presupuestal con corte a la fecha final registrada en el plan de desarrollo saliente o finalizado de los proyectos de inversión de dicho plan'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."DENOMINACION" IS 'Nombre del proyecto de inversión'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."SALDO" IS 'es la diferencia entre el presupuesto definitivo y la ejecición presupuestal. Saldo libre de afectación = Presupuesto Definitivo - Ejecución presupuestal'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."CONTINUA" IS 'Campo donde se define si el proyecto continua en el siguiente plan de desarrollo 1 si 0 no'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."JUSTIFICACION" IS 'Campo para añadir la justificacion de la selección del proyecto'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."ID_ENT_ARMONIZA" IS 'Identificador de la entidad de armonizacion'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."PROY_NUEVO" IS 'Indica si es proyecto nuevo'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_ARMONIZACION_PROY"."PRESUPUESTO_ASIGNADO" IS 'Presupuesto asignado'
   COMMENT ON TABLE "SPDD"."SPDD_PDD_ARMONIZACION_PROY"  IS 'Tabla en la cual se almacena el saldo libre de afectación luego de ejecutar el proceso en la armonizacion presupuestal para cada proyecto de cada entidad en el sistema. (NHSPDD_IP_CUS082_Consultar Saldo Libre Afect)'
  GRANT SELECT ON "SPDD"."SPDD_PDD_ARMONIZACION_PROY" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_PDD_ARMONIZACION_PROY" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_PDD_ARMONIZACION_PROY" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PDD_ARMONIZACION_PROY" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_PDD_ARMONIZACION_PROY" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PDD_ARMONIZACION_PROY" TO "SPDD_CONSULTA"
