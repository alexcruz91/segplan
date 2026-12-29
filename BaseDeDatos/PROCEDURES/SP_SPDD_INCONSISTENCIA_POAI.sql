--------------------------------------------------------
--  DDL for Procedure SP_SPDD_INCONSISTENCIA_POAI
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_INCONSISTENCIA_POAI" (
    p_idproyinversion   IN                  NUMBER,
    p_codigoentidad     IN                  VARCHAR2,
    p_idpdd             IN                  NUMBER,
    p_vigencia          IN                  NUMBER,
    p_primera_ejecucion   IN					NUMBER
) AS

    v_consecutivo_repo1   spdd_pa_poai_inconsistencia.consecutivo%TYPE;
    v_consecutivo_repo2   spdd_pa_poai_inconsistencia.consecutivo%TYPE;
    v_consecutivo_repo3   spdd_pa_poai_inconsistencia.consecutivo%TYPE;
    v_consecutivo_repo4   spdd_pa_poai_inconsistencia.consecutivo%TYPE;

/*
@Author Juan David Trujillo - Freddy Sabogal
@Version 1.0 22/01/2021
@Version 1.1 Se ajusta el procedimiento a las modificaciones de las tablas relacionadas 09/02/2021
@Version 1.2
@Version 1.3 Se realiza ajuste apuntando a las nuevas tablas de POAI en lugar de las históricas 16/09/2021
@Version 1.4 Se realiza ajuste reporte 4 para que obtenga los recursos únicamente de la vigencia POAI 13/10/2021
@Version 1.5 Se configura inconsistencia 4 de acuerdo al issue de redmine 28752 10/10/2022
*/

 /*inconsistencua poai reporte 1*/
    CURSOR c_pa_inc_poai_uno IS
    SELECT
        indiv.poaid,
        indiv.nombre
    FROM
        (
            SELECT DISTINCT
                poai.id_poai_proyecto   AS poaid,
                pi.id_proy_inversion,
                pi.nombre
            FROM
                spdd_bp_proyecto_inversion pi
                INNER JOIN spdd_pa_poai_proyecto poai ON poai.id_proy_inversion = pi.id_proy_inversion
                INNER JOIN spdd_bp_proy_inv_especif esp ON esp.id_proy_inversion = pi.id_proy_inversion
                INNER JOIN spdd_bp_proy_inv_meta_plan meta ON meta.id_proy_obj_especif = esp.id_proy_obj_especif
                INNER JOIN spdd_bp_proy_inv_producto prod ON prod.id_proy_meta_plan = meta.id_proy_meta_plan
                INNER JOIN spdd_bp_proy_inv_actividad act ON act.id_producto = prod.id_producto
                INNER JOIN spdd_pa_actividad_asociada aso ON aso.id_actividad = act.id_actividad
                INNER JOIN (
                    SELECT DISTINCT
                        aso.id_pa_actividad   AS id
                    FROM
                        spdd_bp_proyecto_inversion pi
                        INNER JOIN spdd_bp_proy_inv_especif esp ON esp.id_proy_inversion = pi.id_proy_inversion
                        INNER JOIN spdd_bp_proy_inv_meta_plan meta ON meta.id_proy_obj_especif = esp.id_proy_obj_especif
                        INNER JOIN spdd_bp_proy_inv_producto prod ON prod.id_proy_meta_plan = meta.id_proy_meta_plan
                        INNER JOIN spdd_bp_proy_inv_actividad act ON act.id_producto = prod.id_producto
                        INNER JOIN spdd_pa_actividad_asociada aso ON aso.id_actividad = act.id_actividad
                        INNER JOIN spdd_pa_act_ubicacion ubi ON ubi.id_pa_actividad = aso.id_pa_actividad
                        INNER JOIN spdd_pa_act_ubi_desagrega_anua anua ON anua.id_pa_ubicacion = ubi.id_pa_ubicacion
                        LEFT JOIN spdd_pa_act_ubi_desagregacion des ON des.id_desagrega = anua.id_desagrega
                    MINUS
                    SELECT
                        asoh.id_pa_actividad   AS actividad
                    FROM
                        spdd_pa_actividad_asociada aso
                        INNER JOIN SPDD_PA_POAI_V_ACTIVIDAD asoh ON asoh.id_pa_actividad = aso.id_pa_actividad
                        INNER JOIN SPDD_PA_POAI_V_PROYECTO P ON P.ID_PA_POAI_V_PROY = asoh.ID_PA_POAI_V_PROY 
                        WHERE P.VIGENCIA = p_vigencia
                ) copia ON copia.id = aso.id_pa_actividad
                WHERE pi.ID_PROY_INVERSION = p_idproyinversion
        ) indiv;


 /*inconsistencua poai reporte 2*/

    CURSOR c_pa_inc_poai_dos IS
    SELECT DISTINCT poai.ID_POAI_PROYECTO ,bppi.CODIGO || ' ' ||
	       bppi.nombre AS denominacion,
	       sum(actividad.RECURSOS) AS suma_recursos,
	       FN_RECURSOS_DISTRIBUIDOS_POAI(proyecto.codigo_entidad ,proyecto.id_plan_desarrollo, proyecto.ID_PROY_INVERSION ,proyecto.VIGENCIA) AS RECURSOS_DISTRIBUIDOS
       FROM SPDD_BP_PROYECTO_INVERSION bppi
       INNER JOIN SPDD_PA_POAI_V_PROYECTO proyecto ON bppi.ID_PROY_INVERSION = proyecto.ID_PROY_INVERSION
       INNER JOIN SPDD_PA_POAI_V_ACTIVIDAD actividad ON actividad.ID_PA_POAI_V_PROY = proyecto.ID_PA_POAI_V_PROY
        INNER JOIN spdd_pa_poai_proyecto poai ON ( poai.id_proy_inversion = bppi.id_proy_inversion )
       WHERE proyecto.ID_PROY_INVERSION = p_idproyinversion AND proyecto.VIGENCIA = p_vigencia
       GROUP BY  poai.ID_POAI_PROYECTO, bppi.CODIGO,
	       bppi.nombre ,
	        FN_RECURSOS_DISTRIBUIDOS_POAI(proyecto.codigo_entidad ,proyecto.id_plan_desarrollo, proyecto.ID_PROY_INVERSION ,proyecto.VIGENCIA)
        HAVING
    	SUM(actividad.recursos) <>  FN_RECURSOS_DISTRIBUIDOS_POAI(proyecto.codigo_entidad ,proyecto.id_plan_desarrollo, proyecto.ID_PROY_INVERSION ,proyecto.VIGENCIA);

/*inconsistencua poai reporte 3*/

    CURSOR c_pa_inc_poai_tres IS
   SELECT DISTINCT repo.id ,
repo.denominacion,sum(repo.recursos) AS VALOR_PROYECTO,
FN_CUOTA_POAI(repo.CODIGO_ENTIDAD,repo.ID_PLAN_DESARROLLO,repo.VIGENCIA) AS CUOTA_POAI,
FN_VALOR_DISTRIBUIDO_POAI(repo.VIGENCIA,repo.CODIGO_ENTIDAD,repo.ID_PLAN_DESARROLLO) AS VALOR_DISTRIBUIDO
FROM(
SELECT DISTINCT poai.ID_POAI_PROYECTO id, bppi.ID_PROY_INVERSION , paauda.ID_DESAGREGA,
  bppi.codigo
                || ' '
                || bppi.nombre denominacion, paad.RECURSOS,bppi.CODIGO_ENTIDAD,sppia.ID_PLAN_DESARROLLO,paad.VIGENCIA
FROM SPDD_BP_PROYECTO_INVERSION bppi
INNER JOIN spdd_pa_poai_proyecto poai ON ( poai.id_proy_inversion = bppi.id_proy_inversion )
INNER JOIN SPDD_PA_PROY_INV_ASOCIADO sppia ON sppia.ID_PROY_INVERSION = bppi.ID_PROY_INVERSION
INNER JOIN spdd_bp_proy_inv_especif bpie ON ( bpie.id_proy_inversion = bppi.id_proy_inversion )
INNER JOIN spdd_bp_proy_inv_meta_plan bppimp ON ( bppimp.id_proy_obj_especif = bpie.id_proy_obj_especif )
INNER JOIN spdd_bp_proy_inv_producto bpip ON ( bpip.id_proy_meta_plan = bppimp.id_proy_meta_plan )
INNER JOIN spdd_bp_proy_inv_actividad bpia ON ( bpia.id_producto = bpip.id_producto )
INNER JOIN spdd_pa_actividad_asociada paaa ON ( paaa.id_actividad = bpia.id_actividad )
INNER JOIN spdd_pa_act_ubicacion paau ON ( paau.id_pa_actividad = paaa.id_pa_actividad )
INNER JOIN spdd_pa_act_ubi_desagrega_anua paauda ON ( paauda.id_pa_ubicacion = paau.id_pa_ubicacion )
INNER JOIN spdd_pa_act_ubi_desagregacion paad ON ( paad.id_desagrega = paauda.id_desagrega )
WHERE bppi.ID_PROY_INVERSION = p_idproyinversion AND paad.VIGENCIA = p_vigencia
AND FN_VALOR_DISTRIBUIDO_POAI(paad.VIGENCIA, bppi.CODIGO_ENTIDAD,bppi.ID_PLAN_DESARROLLO) <> FN_CUOTA_POAI(bppi.CODIGO_ENTIDAD,bppi.ID_PLAN_DESARROLLO,paad.VIGENCIA)
)repo
GROUP BY repo.id, repo.denominacion,
FN_CUOTA_POAI(repo.CODIGO_ENTIDAD,repo.ID_PLAN_DESARROLLO,repo.VIGENCIA),FN_VALOR_DISTRIBUIDO_POAI(repo.VIGENCIA,repo.CODIGO_ENTIDAD,repo.ID_PLAN_DESARROLLO);

/*inconsistencua poai reporte 4*/

    CURSOR c_pa_inc_poai_cuatro IS
    SELECT DISTINCT
        bppi.codigo
        || ' '
        || bppi.nombre denominacion,
        poai.id_poai_proyecto,
        SUM(paad.recursos) valor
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
        INNER JOIN SPDD_ENTIDAD entidad ON entidad.CODIGO_ENTIDAD = bppi.CODIGO_ENTIDAD 
        WHERE bppi.ID_PROY_INVERSION = p_idproyinversion  AND paauda.VIGENCIA = p_vigencia
        AND ((entidad.ID_LS_CLASIFICACION = (SELECT R.VALOR FROM SPDD_REGLA_NEGOCIO_LS R WHERE R.LLAVE = 'CLASIFICACION_EIC')
        	AND (SELECT UPPER(TRIM(ARGUMENTO)) FROM SPDD_PARAMETRO_GENERAL WHERE NOMBRE = 'VALIDACION_EIC_POAI') = 'ACTIVO')
        	OR (entidad.ID_LS_CLASIFICACION <> (SELECT R.VALOR FROM SPDD_REGLA_NEGOCIO_LS R WHERE R.LLAVE = 'CLASIFICACION_EIC')
        	AND (SELECT UPPER(TRIM(ARGUMENTO)) FROM SPDD_PARAMETRO_GENERAL WHERE NOMBRE = 'VALIDACION_OTRAS_CLS_POAI') = 'ACTIVO'))
    GROUP BY
        bppi.codigo
        || ' '
        || bppi.nombre,
        poai.id_poai_proyecto
    HAVING
        mod(SUM(paad.recursos), 1000) <> 0;

    PRAGMA autonomous_transaction; -- Permite que el commit solo se aplique a las
                                 -- transacciones en el contexto del procedimiento

-------------------------------------------------------------------------------
BEGIN
    v_consecutivo_repo1 := 1;
   	v_consecutivo_repo2 := 2;
  	v_consecutivo_repo3 := 3;
 	v_consecutivo_repo4 := 4;

    IF p_primera_ejecucion = 1 THEN
	    /*Elimina los datos de la tabla poai inconsistenciaspoai al ejecutarse la primera vez debido a que recibe mas de un proyecto*/
	    DELETE FROM spdd_pa_poai_inconsistencia;
    END IF;

    FOR icc IN c_pa_inc_poai_uno LOOP
        INSERT INTO spdd_pa_poai_inconsistencia (
            consecutivo,
            vigencia,
            descripcion,
            id_poai_proyecto
        ) VALUES (
            v_consecutivo_repo1,
            p_vigencia,
            'No se realizó la copia a POAI',
            icc.poaid
        );

    END LOOP;

    FOR icc IN c_pa_inc_poai_dos LOOP
        INSERT INTO spdd_pa_poai_inconsistencia (
            consecutivo,
            vigencia,
            descripcion,
            id_poai_proyecto
        ) VALUES (
            v_consecutivo_repo2,
            p_vigencia,
            'La información del plan de acción es diferente a la que tiene el POAI',
            icc.id_poai_proyecto
        );

    END LOOP;

    FOR icc IN c_pa_inc_poai_tres LOOP
        INSERT INTO spdd_pa_poai_inconsistencia (
            consecutivo,
            vigencia,
            descripcion,
            id_poai_proyecto
        ) VALUES (
            v_consecutivo_repo3,
            p_vigencia,
            'Total distribuido en proyectos es diferente a cuota',
            icc.id
        );

    END LOOP;

    FOR icc IN c_pa_inc_poai_cuatro LOOP
        INSERT INTO spdd_pa_poai_inconsistencia (
            consecutivo,
            vigencia,
            descripcion,
            id_poai_proyecto
        ) VALUES (
            v_consecutivo_repo4,
            p_vigencia,
            'Existen proyectos cuya asignación presupuestal no es múltiplo de mil',
            icc.id_poai_proyecto
        );

    END LOOP;

    COMMIT;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_INCONSISTENCIA_POAI" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_INCONSISTENCIA_POAI" TO "SPDD_CONSULTA"
