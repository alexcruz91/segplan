--------------------------------------------------------
--  DDL for Package PKG_VISOR_CIUDADANO_INDICADORE
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE PACKAGE "SPDD"."PKG_VISOR_CIUDADANO_INDICADORE" 
AS
	------------------------------------------------------------------------------------------
    -- VERSION   AUTOR    FECHA       MOTIVO
	------------------------------------------------------------------------------------------
	-- 1.0.0.0   RCOSTA   28/09/2021  0. Creacion del paquete.
	------------------------------------------------------------------------------------------
    G_ANIO_VIGENTE NUMBER;
    G_IDPLANDESA NUMBER;

	PROCEDURE CALCULO_INDICADORES;

END;
  GRANT EXECUTE ON "SPDD"."PKG_VISOR_CIUDADANO_INDICADORE" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."PKG_VISOR_CIUDADANO_INDICADORE" TO "SPDD_CONSULTA"
