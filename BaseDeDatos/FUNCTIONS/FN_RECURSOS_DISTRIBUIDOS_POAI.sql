--------------------------------------------------------
--  DDL for Function FN_RECURSOS_DISTRIBUIDOS_POAI
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_RECURSOS_DISTRIBUIDOS_POAI" (P_CODIGO_DISTRITAL VARCHAR, P_ID_PLAN_DESARROLLO INT, P_ID_PROY_INVERSION INT, P_VIGENCIA INT) RETURN NUMBER
AS
V_SUM_RECURSOS INT;
BEGIN
	SELECT DISTINCT repo.total INTO V_SUM_RECURSOS 
	FROM(
	SELECT DISTINCT
        bppi.codigo
        || ' '
        || bppi.nombre,
        poai.id_poai_proyecto,
        SUM(paad.recursos) total
    FROM
        spdd_bp_proyecto_inversion bppi
        INNER JOIN spdd_bp_proy_inv_especif bpie ON ( bpie.id_proy_inversion = bppi.id_proy_inversion )
        INNER JOIN spdd_pa_poai_proyecto poai ON ( poai.id_proy_inversion = bpie.id_proy_inversion )
        INNER JOIN spdd_bp_proy_inv_meta_plan bppimp ON ( bppimp.id_proy_obj_especif = bpie.id_proy_obj_especif )
        INNER JOIN spdd_bp_proy_inv_producto bpip ON ( bpip.id_proy_meta_plan = bppimp.id_proy_meta_plan )
        INNER JOIN spdd_bp_proy_inv_actividad bpia ON ( bpia.id_producto = bpip.id_producto )
        INNER JOIN spdd_pa_actividad_asociada paaa ON ( paaa.id_actividad = bpia.id_actividad )
        INNER JOIN spdd_pa_act_ubicacion paau ON ( paau.id_pa_actividad = paaa.id_pa_actividad )
        INNER JOIN spdd_pa_act_ubi_desagrega_anua paauda ON ( paauda.id_pa_ubicacion = paau.id_pa_ubicacion )
        INNER JOIN spdd_pa_act_ubi_desagregacion paad ON ( paad.id_desagrega = paauda.id_desagrega )
         INNER JOIN spdd_reporte_entidad sre ON (sre.codigo_distrital = bppi.codigo_entidad)
    WHERE   bppi.CODIGO_ENTIDAD = P_CODIGO_DISTRITAL
    			AND  bppi.ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO and paauda.vigencia = P_VIGENCIA  
    			and (poai.vigencia = P_VIGENCIA OR poai.vigencia = P_VIGENCIA )
                AND CASE WHEN P_ID_PROY_INVERSION IS NULL THEN 1 WHEN P_ID_PROY_INVERSION IS NOT NULL AND bppi.id_proy_inversion =P_ID_PROY_INVERSION THEN 1 ELSE 0 END = 1
    GROUP BY
       bppi.codigo,
        bppi.nombre,
        poai.id_poai_proyecto
	) repo;
       RETURN V_SUM_RECURSOS;
END FN_RECURSOS_DISTRIBUIDOS_POAI;
  GRANT EXECUTE ON "SPDD"."FN_RECURSOS_DISTRIBUIDOS_POAI" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."FN_RECURSOS_DISTRIBUIDOS_POAI" TO "SPDD_CONSULTA"
