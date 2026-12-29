--------------------------------------------------------
--  DDL for Package PKG_VISOR_CIUDADANO_INDICADORE_VISOR
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE PACKAGE "SPDD"."PKG_VISOR_CIUDADANO_INDICADORE_VISOR" 
AS
	------------------------------------------------------------------------------------------
    -- VERSION   AUTOR    	FECHA       MOTIVO
	------------------------------------------------------------------------------------------
	-- 1.0.0.0   FSABOGAL   05/07/2022  0. Creacion del paquete tomado de PKG_VISOR_CIUDADANO_INDICADORE.
	------------------------------------------------------------------------------------------
    G_ANIO_VIGENTE NUMBER;
    G_IDPLANDESA NUMBER;

	PROCEDURE CALCULO_INDICADORES;

END;
  GRANT EXECUTE ON "SPDD"."PKG_VISOR_CIUDADANO_INDICADORE_VISOR" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."PKG_VISOR_CIUDADANO_INDICADORE_VISOR" TO "SPDD_CONSULTA"
