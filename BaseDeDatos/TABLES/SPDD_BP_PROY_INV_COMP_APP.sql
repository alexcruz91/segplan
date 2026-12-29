--------------------------------------------------------
--  DDL for Table SPDD_BP_PROY_INV_COMP_APP
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_BP_PROY_INV_COMP_APP" ("ID_COMP_APP" NUMBER(10,0), "CAPEX" NUMBER(22,2), "OPEX" NUMBER(22,2), "PLAZO_INICIAL" NUMBER(2,0), "ID_PROY_INVERSION" NUMBER(10,0), "GUARDADO" NUMBER(1,0)) SEGMENT CREATION DEFERRED PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROY_INV_COMP_APP"."ID_COMP_APP" IS 'Identificador único del registro'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROY_INV_COMP_APP"."CAPEX" IS 'Valor del capex para el registro ingresado.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROY_INV_COMP_APP"."OPEX" IS 'Valor del opex para el registro ingresado.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROY_INV_COMP_APP"."PLAZO_INICIAL" IS 'El numero de anio que permite ingresar es hasta el numero 30. El numero maximo debe ser un parametro del sistema.'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROY_INV_COMP_APP"."ID_PROY_INVERSION" IS 'Identificador del proyecto de inversion'
   COMMENT ON COLUMN "SPDD"."SPDD_BP_PROY_INV_COMP_APP"."GUARDADO" IS 'Bandera para indicar si el registro ya ha sido guardado por pantalla 1 si 0 no'
   COMMENT ON TABLE "SPDD"."SPDD_BP_PROY_INV_COMP_APP"  IS 'Tabla en la cual se almacenan los componentes de inversión asociados al proyecto de inversión cuando es tipo APP.  (NHSPDD_BP_CUS014 Agregar Componentes de Inversión)'
  GRANT SELECT ON "SPDD"."SPDD_BP_PROY_INV_COMP_APP" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_BP_PROY_INV_COMP_APP" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_BP_PROY_INV_COMP_APP" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_BP_PROY_INV_COMP_APP" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_BP_PROY_INV_COMP_APP" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_BP_PROY_INV_COMP_APP" TO "SPDD_CONSULTA"
