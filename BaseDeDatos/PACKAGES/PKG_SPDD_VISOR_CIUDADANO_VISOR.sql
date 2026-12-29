--------------------------------------------------------
--  DDL for Package PKG_SPDD_VISOR_CIUDADANO_VISOR
--------------------------------------------------------

  CREATE OR REPLACE EDITIONABLE PACKAGE "SPDD"."PKG_SPDD_VISOR_CIUDADANO_VISOR" 
AS
	------------------------------------------------------------------------------------------
    -- VERSION   AUTOR   	 FECHA       MOTIVO
	------------------------------------------------------------------------------------------
	-- 1.0.0.0   FSABOGAL   05/07/2022  0. Creacion del paquete obtenido desde el paquete original PKG_SPDD_VISOR_CIUDADANO.
	------------------------------------------------------------------------------------------

	PROCEDURE ADD_AVANCE_RECURSO_PROY_VC(P_IDUBICACION NUMBER);

	PROCEDURE DEL_AVANCE_RECURSO_PROY_VC(P_IDUBICACION NUMBER);

END;
  GRANT EXECUTE ON "SPDD"."PKG_SPDD_VISOR_CIUDADANO_VISOR" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."PKG_SPDD_VISOR_CIUDADANO_VISOR" TO "SPDD_CONSULTA"
