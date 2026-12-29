--------------------------------------------------------
--  DDL for Table SPDD_HIS_V_PDD_PRB_VALORACION
--------------------------------------------------------

  CREATE TABLE "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION" ("ID_VALORACION" NUMBER(10,0), "GRAVEDAD" NUMBER(2,0), "DURACION" NUMBER(2,0), "IMPACTO" NUMBER(2,0), "DEBILIDAD" NUMBER(2,0), "BALANCE_INICIAL" VARCHAR2(50 BYTE), "OBSERVACIONES" VARCHAR2(1500 BYTE), "ID_LS_SECTOR" NUMBER(5,0), "ID_LS_COMPETENCIA_1" NUMBER(5,0), "ID_LS_COMPETENCIA_2" NUMBER(5,0), "ID_PROBLEMATICA" NUMBER(10,0), "MOMENTO" NUMBER(1,0), "ID_LS_AGRAVA" NUMBER(5,0), "ID_LS_CONTRARRESTA" NUMBER(5,0), "VERSION" VARCHAR2(5 BYTE), "ID_LS_DIMENSION" NUMBER(5,0)) SEGMENT CREATION DEFERRED PCTFREE 10 PCTUSED 40 INITRANS 1 MAXTRANS 255 NOCOMPRESS LOGGING TABLESPACE "USERS" 

   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."ID_VALORACION" IS 'Identificador único del registro.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."GRAVEDAD" IS 'Gravedad, se compone de las siguientes opciones: - Alto (3) - Medio (2) - Bajo (1) Hace referencia al grado de afectación de los actores involucrados.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."DURACION" IS 'Duración, se compone de las siguientes opciones: - Alto (3) - Medio (2) - Bajo (1) Tiempo que lleva presente la situación problemática o tensión.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."IMPACTO" IS 'Impacto, se compone de las siguientes opciones: - Alto (3) - Medio (2) - Bajo (1) Se refiere a efectos negativos que el problema tenga en las demás dimensiones o aspectos.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."DEBILIDAD" IS 'Debilidad institucional, la lista se compone de las siguientes opciones: - Alto - Medio  - Bajo Capacidad del Estado para dar respuesta oportuna a las situaciones problemáticas presentes en el territorio.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."BALANCE_INICIAL" IS 'Resultado del calculo de la valoración'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."OBSERVACIONES" IS 'Observaciones realizadas a la valoración.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."ID_LS_SECTOR" IS 'Id del argumento de la lista simple sector.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."ID_LS_COMPETENCIA_1" IS 'Id del argumento de la lista simple competencias asociadas.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."ID_LS_COMPETENCIA_2" IS 'Id del argumento de la lista simple competencias asociadas.'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."ID_PROBLEMATICA" IS 'ID de la problematica asociada'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."MOMENTO" IS 'Momento'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."ID_LS_AGRAVA" IS 'Identificador del argumento de lista simple de: agrava el grado de afectación'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."ID_LS_CONTRARRESTA" IS 'Identificador del argumento de lista simple de: contrarresta el grado de afectación'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."VERSION" IS 'Version'
   COMMENT ON COLUMN "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"."ID_LS_DIMENSION" IS 'ID de la lista simple de dimension'
   COMMENT ON TABLE "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION"  IS 'Tabla donde se almacena el histórico de las versiones de la valoración de las problemáticas en la formulación del plan de desarrollo.'
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION" TO "CON_BDG"
  GRANT DELETE ON "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION" TO "SPDD_ADMIN"
  GRANT INSERT ON "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION" TO "SPDD_ADMIN"
  GRANT UPDATE ON "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION" TO "SPDD_ADMIN"
  GRANT SELECT ON "SPDD"."SPDD_HIS_V_PDD_PRB_VALORACION" TO "SPDD_CONSULTA"
