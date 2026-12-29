--------------------------------------------------------
--  DDL for Table SPDD_PDD_PRB_VALORACION
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_PDD_PRB_VALORACION" ("ID_VALORACION" NUMBER(10,0), "GRAVEDAD" NUMBER(2,0), "DURACION" NUMBER(2,0), "IMPACTO" NUMBER(2,0), "DEBILIDAD" NUMBER(2,0), "BALANCE_INICIAL" VARCHAR2(50 BYTE), "OBSERVACIONES" VARCHAR2(1500 BYTE), "ID_LS_SECTOR" NUMBER(5,0), "ID_LS_COMPETENCIA_1" NUMBER(5,0), "ID_LS_COMPETENCIA_2" NUMBER(5,0), "ID_LS_DIMENSION" NUMBER(5,0), "ID_PROBLEMATICA" NUMBER(10,0), "MOMENTO" NUMBER(1,0) DEFAULT 1, "AGRAVA" NUMBER(2,0), "CONTRARRESTA" NUMBER(2,0)) SEGMENT CREATION IMMEDIATE PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING STORAGE(INITIAL 65536 NEXT 1048576 MINEXTENTS 1 MAXEXTENTS 2147483645 PCTINCREASE 0 FREELISTS 1 FREELIST GROUPS 1 BUFFER_POOL DEFAULT FLASH_CACHE DEFAULT CELL_FLASH_CACHE DEFAULT) TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."ID_VALORACION" IS 'Identificador único del registro.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."GRAVEDAD" IS 'Gravedad, se compone de las siguientes opciones: - Alto (3) - Medio (2) - Bajo (1) Hace referencia al grado de afectación de los actores involucrados.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."DURACION" IS 'Duración, se compone de las siguientes opciones: - Alto (3) - Medio (2) - Bajo (1) Tiempo que lleva presente la situación problemática o tensión.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."IMPACTO" IS 'Impacto, se compone de las siguientes opciones: - Alto (3) - Medio (2) - Bajo (1) Se refiere a efectos negativos que el problema tenga en las demás dimensiones o aspectos.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."DEBILIDAD" IS 'Debilidad institucional, la lista se compone de las siguientes opciones: - Alto - Medio  - Bajo Capacidad del Estado para dar respuesta oportuna a las situaciones problemáticas presentes en el territorio.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."BALANCE_INICIAL" IS 'Resultado del calculo de la valoración'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."OBSERVACIONES" IS 'Observaciones realizadas a la valoración.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."ID_LS_SECTOR" IS 'Id del argumento de la lista simple sector.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."ID_LS_COMPETENCIA_1" IS 'Id del argumento de la lista simple competencias asociadas.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."ID_LS_COMPETENCIA_2" IS 'Id del argumento de la lista simple competencias asociadas.'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."ID_LS_DIMENSION" IS 'Id del argumento de la listasimple Dimensión del desarrollo, asociada en concordancia con la problemática'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."ID_PROBLEMATICA" IS 'Identificador de la problematica'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."MOMENTO" IS '1 Antes, 2 Durante, 3 Después'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."AGRAVA" IS 'Identificador del argumento de lista simple de: agrava el grado de afectación'
   COMMENT ON COLUMN "SPDD"."SPDD_PDD_PRB_VALORACION"."CONTRARRESTA" IS 'Contrarresta'
   COMMENT ON TABLE "SPDD"."SPDD_PDD_PRB_VALORACION"  IS 'Tabla donde se almacena la valoración asociada a la problemática en la formulación del plan de desarrollo.'
  GRANT SELECT ON "SPDD"."SPDD_PDD_PRB_VALORACION" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_PDD_PRB_VALORACION" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_PDD_PRB_VALORACION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PDD_PRB_VALORACION" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_PDD_PRB_VALORACION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_PDD_PRB_VALORACION" TO "SPDD_CONSULTA"
