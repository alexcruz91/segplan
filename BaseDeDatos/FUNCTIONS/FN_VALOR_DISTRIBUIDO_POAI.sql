--------------------------------------------------------
--  DDL for Function FN_VALOR_DISTRIBUIDO_POAI
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_VALOR_DISTRIBUIDO_POAI" (P_VIGENCIA NUMBER , P_CODIGO_DISTRITAL VARCHAR, p_plandesarrollo number) RETURN NUMBER
AS
/*
 * @version 1.1 se ajusta función para que filtre por plan de desarrollo
 * @author Freddy Sabogal
 * */
V_VALOR_DISTRIBUIDO NUMBER;
BEGIN
	SELECT REPO.TOTAL INTO V_VALOR_DISTRIBUIDO
	FROM(
	SELECT SUM(paad.RECURSOS) AS TOTAL
	FROM
	SPDD_PA_PROY_INV_ASOCIADO sppia
	INNER JOIN SPDD_PDD sp ON(sp.ID_PLAN_DESARROLLO=sppia.ID_PLAN_DESARROLLO)
	INNER JOIN SPDD_ENTIDAD se ON (se.CODIGO_ENTIDAD = sppia.CODIGO_ENTIDAD)
	INNER JOIN SPDD_BP_PROYECTO_INVERSION bppi ON bppi.ID_PROY_INVERSION = sppia.ID_PROY_INVERSION
	INNER JOIN spdd_bp_proy_inv_especif bpie ON ( bpie.id_proy_inversion = bppi.id_proy_inversion )
	INNER JOIN spdd_bp_proy_inv_meta_plan bppimp ON ( bppimp.id_proy_obj_especif = bpie.id_proy_obj_especif )
	INNER JOIN spdd_bp_proy_inv_producto bpip ON ( bpip.id_proy_meta_plan = bppimp.id_proy_meta_plan )
	INNER JOIN spdd_bp_proy_inv_actividad bpia ON ( bpia.id_producto = bpip.id_producto )
	INNER JOIN spdd_pa_actividad_asociada paaa ON ( paaa.id_actividad = bpia.id_actividad )
	INNER JOIN spdd_pa_act_ubicacion paau ON ( paau.id_pa_actividad = paaa.id_pa_actividad )
	INNER JOIN spdd_pa_act_ubi_desagrega_anua paauda ON ( paauda.id_pa_ubicacion = paau.id_pa_ubicacion )
	INNER JOIN spdd_pa_act_ubi_desagregacion paad ON ( paad.id_desagrega = paauda.id_desagrega )
	WHERE paad.VIGENCIA = P_VIGENCIA  AND bppi.CODIGO_ENTIDAD = P_CODIGO_DISTRITAL AND bppi.ID_PLAN_DESARROLLO = p_plandesarrollo
	) REPO;
	RETURN V_VALOR_DISTRIBUIDO;
END FN_VALOR_DISTRIBUIDO_POAI;
  GRANT EXECUTE ON "SPDD"."FN_VALOR_DISTRIBUIDO_POAI" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_VALOR_DISTRIBUIDO_POAI" TO "SPDD_CONSULTA"
