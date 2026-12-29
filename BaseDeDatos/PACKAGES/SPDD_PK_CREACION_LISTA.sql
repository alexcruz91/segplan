--------------------------------------------------------
--  DDL for Package SPDD_PK_CREACION_LISTA
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE PACKAGE "SPDD"."SPDD_PK_CREACION_LISTA" 
AS
    PROCEDURE VALIDACION_CREACION_LISTA;
END;
  GRANT EXECUTE ON "SPDD"."SPDD_PK_CREACION_LISTA" TO "SPDD_ADMIN"
