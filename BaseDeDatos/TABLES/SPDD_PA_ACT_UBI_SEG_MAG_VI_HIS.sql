--------------------------------------------------------
--  DDL for Table SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS" ("ID_SEG_MAG_VIG" NUMBER(10,0), "VIGENCIA" NUMBER(4,0), "MAGNITUD_CONT" NUMBER(24,2), "MAGNITUD_ENT" NUMBER(24,2), "RECURSOS" NUMBER(24,2), "GIROS" NUMBER(24,2), "ID_LS_CONDICION" NUMBER(5,0), "ID_UBI_SEG" NUMBER(10,0), "VERSION" NUMBER(4,0), "VERSION_SEG_MAG" NUMBER(4,0)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."ID_SEG_MAG_VIG" IS 'Identificador de la tabla'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."VIGENCIA" IS 'Vigencia en la cual se va a aniadir el seguimiento'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."MAGNITUD_CONT" IS 'Campo para ingresar valor con referencia a la magnitud contratada tanto para la vigencia anterior como para la vigencia actual, se permite ingresar como valor cero'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."MAGNITUD_ENT" IS 'Campo para ingresar valor Magnitud Entregada en concordancia a la Magnitud Contratada tanto para la vigencia anterior como para la vigencia actual, se permite ingresar como valor cero.  Campo valido tambi?n para alcald?as locales.'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."RECURSOS" IS 'Campo para ingresar valor de los Recurso Ejecutados correspondientes a compromisos tanto para la vigencia anterior como en la vigencia actual, no debe superar el valor programado'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."GIROS" IS 'Campo para ingresar valor del Giro tanto en la vigencia anterior como la vigencia actual'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."ID_LS_CONDICION" IS 'Identificador del argumento de la lista simple condicion la cual tiene las opciones Completo o Incompleto'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."ID_UBI_SEG" IS 'Identificador de la tabla PA_UBI_SEG_MAG'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."VERSION" IS 'Identificador del plan validacion asociado'
   COMMENT ON COLUMN "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"."VERSION_SEG_MAG" IS 'Identificador de seg mag historico'
   COMMENT ON TABLE "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS"  IS 'Tabla en la cual se almacena el seguimiento a la Magnitud y Recursos para realizar Seguimiento al Plan de Accion. (NHSPDD_PA_CUS126_SEG-Agregar Seguimiento)'
  GRANT SELECT ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS" TO "CON_BDG"
  GRANT SELECT ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS" TO "SPDD_CONSULTA"
  GRANT DELETE ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS" TO "SPDD_ADMIN"
