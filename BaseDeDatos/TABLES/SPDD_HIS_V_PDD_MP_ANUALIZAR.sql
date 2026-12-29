--------------------------------------------------------
--  DDL for Table SPDD_HIS_V_PDD_MP_ANUALIZAR
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR" ("ID_ANUALIZAR" NUMBER(10,0), "ID_META_PRODUCTO" NUMBER(10,0), "VIGENCIA" VARCHAR2(4 BYTE), "MAGNITUD" NUMBER(22,2), "RECURSOS" NUMBER(22,2), "VERSION" VARCHAR2(5 BYTE)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR"."ID_ANUALIZAR" IS 'Identificador único del registro.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR"."ID_META_PRODUCTO" IS 'Identificador de la meta producto asociada a la anualización.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR"."VIGENCIA" IS 'Año de vigencia del plan de desarrollo al cual pertenece la meta producto.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR"."MAGNITUD" IS 'Campo asignado para cada una de las vigencias del programa de gobierno. Todos los campos de magnitud deben ir con dos decimales a la derecha alineados hacia la derecha.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR"."RECURSOS" IS 'Campo asignado para cada una de las vigencias del programa de gobierno. Todos los campos de recursos deben ir con dos decimales a la derecha alineados hacia la derecha'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR"."VERSION" IS 'Version'
   COMMENT ON TABLE "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR"  IS 'Tabla donde se almacena el histórico de las versiones de la anualización de las metas de producto en la formulación del plan de desarrollo.'
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD_MP_ANUALIZAR" TO "SPDD_CONSULTA"
