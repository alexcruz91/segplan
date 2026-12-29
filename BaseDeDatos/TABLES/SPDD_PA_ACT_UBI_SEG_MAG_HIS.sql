--------------------------------------------------------
--  DDL for Table SPDD_PA_ACT_UBI_SEG_MAG_HIS
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS" ("ID_UBI_SEG" NUMBER(10,0), "ID_PA_UBICACION" NUMBER(10,0), "OBSERVACION" VARCHAR2(1500 BYTE), "MAGNITUD_CONT" NUMBER(20,2), "COMPROMISO" NUMBER(20,2), "GIRO" NUMBER(20,2), "VERSION" NUMBER(4,0), "ID_PLANIFICACION" NUMBER(5,0), "YEAR_FINANCIACION" NUMBER(4,0), "ID_ARCHIVO" NUMBER, "VERSION_UBI" NUMBER(4,0)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."ID_UBI_SEG" IS 'Identificador unico del registro'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."ID_PA_UBICACION" IS 'Identificador de la ubicacion a la cual se le realiza el seguimiento.'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."OBSERVACION" IS 'Campo en el cual los usuarios aniaden las observaciones cuando no ingresan mas magnitudes o recursos'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."MAGNITUD_CONT" IS 'Campo valido solo para alcaldias locales, donde se ingresa el avance de la Magnitud segun lo contratado'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."COMPROMISO" IS 'Campo valido solo para alcaldias locales para ingresar los recursos comprometidos con relacion al avance de la Magnitud Contratada en la fecha del Reporte'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."GIRO" IS 'Campo valido solo para alcaldias locales para ingresar los giros monetarios realizados para el pago de la Magnitud pactada en la fecha del Reporte'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."VERSION" IS 'Identificador del plan validacion asociado'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."ID_PLANIFICACION" IS 'Fecha en la cual se realiza el reporte'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."YEAR_FINANCIACION" IS 'Vigencia de la informacion registrada'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."ID_ARCHIVO" IS 'Fk con la Tabla SPDD_ARCHIVO_PROCESADO'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"."VERSION_UBI" IS 'Identificador de la ubicación histórica'
   COMMENT ON TABLE "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS"  IS 'Tabla en la cual se almacena el seguimiento a la Magnitud y Recursos para realizar Seguimiento al Plan de Accion. (NHSPDD_PA_CUS126_SEG-Agregar Seguimiento)'
  GRANT SELECT ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_HIS" TO "SPDD_CONSULTA"
