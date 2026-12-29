--------------------------------------------------------
--  DDL for Function FN_PROGRAMADO_PA_INDICADOR_HIS
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_PROGRAMADO_PA_INDICADOR_HIS" (P_ID_PA_INDICADOR NUMBER, P_VIGENCIA NUMBER, P_VERSION NUMBER) RETURN NUMBER
AS 
/*
 *@author Freddy Sabogal
 *@version 1.0 Función que obtiene lo programado de PA_INDICADOR en una vigencia determinada historica 
 */
	v_programado NUMBER;
BEGIN
	SELECT NVL(SUM(MAGNITUD),0) INTO v_programado FROM SPDD_PA_INDICADOR_ANUALIZA_HIS spias 
	WHERE ID_PA_INDICADOR = P_ID_PA_INDICADOR AND VIGENCIA = P_VIGENCIA AND VERSION = P_VERSION;
	RETURN v_programado;
END FN_PROGRAMADO_PA_INDICADOR_HIS;
  GRANT EXECUTE ON "SPDD"."FN_PROGRAMADO_PA_INDICADOR_HIS" TO "SPDD_ADMIN"
