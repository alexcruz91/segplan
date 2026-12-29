--------------------------------------------------------
--  DDL for Procedure SP_SPDD_HIS_SEGUIMIENTO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_SPDD_HIS_SEGUIMIENTO" (
	P_IDVALIDACION      IN NUMBER,
    P_IDPROY_INVERSION 	IN NUMBER,
    P_IDPLANDESARROLLO 	IN NUMBER,
    P_CODIGOENTIDAD 	IN VARCHAR,
    P_VIGENCIA 			IN NUMBER)
AS

	---------------------------------------------------------------------------------------
    -- VERSION   AUTOR     FECHA     MOTIVO
    ---------------------------------------------------------------------------------------
    -- 1.0.0.0   RCOSTA   17-01-2022  Proceso para insertar Informacion historica de seguimiento.
	-- 1.0.0.1   FSABOGAL 20-01-2022  Se pasa CRP_ACTIVIDAD_SEG_HIS
	-- 1.0.0.2   RCOSTA   22-01-2022  Ajuste del SP solicitado en el correo 20/01/2022
	-- 1.0.0.3   RCOSTA   24-01-2022  No estaba actualizando las tablas SPDD_PA_ACT_UBICACION
	-- 1.0.0.4   JGOMEZP  21-07-2026  Se realiza mejora del patron se IF EXISTS + INSERT/UPDATE por MERGE. 	


	CURSOR C_PA_ACT_UBI_SEG_MAG_VI IS
    SELECT
        DISTINCT paactubisegmagvi.*
    FROM
    	SPDD_PA_ACT_UBI_SEG_MAG_VIG paactubisegmagvi
    	JOIN SPDD_PA_ACT_UBI_SEG_MAG 		  paactubisegmag ON paactubisegmagvi.ID_UBI_SEG = paactubisegmag.ID_UBI_SEG
    	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubisegmag.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;

	CURSOR C_PA_IND_SEGUIMIENTO IS
     SELECT DISTINCT * from
		     (SELECT
     	paindicadorseguimiento.id_seg_ind, paindicadorseguimiento.magnitud, paindicadorseguimiento.id_pa_indicador, 
     	paindicadorseguimiento.vigencia, paindicadorseguimiento.id_ls_estado_seg,
     	paindicadorseguimiento.fecha_reporte, paindicadorseguimiento.avance_ejec, paindicadorseguimiento.version_indicador_seg
     FROM
     	SPDD_PA_IND_SEGUIMIENTO paindicadorseguimiento
     	JOIN SPDD_PA_INDICADOR_SEG 				paindicador ON paindicadorseguimiento.ID_PA_INDICADOR = paindicador.ID_PA_INDICADOR
     	JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD indicadorentidad ON indicadorentidad.ID_MP_IND_ENTIDAD  = paindicador.ID_MP_IND_ENTIDAD
     	JOIN SPDD_PDD_MP_INDICADOR pddmpindicador ON pddmpindicador.ID_META_PROD_IND = indicadorentidad.ID_META_PROD_IND
     	JOIN SPDD_PDD_META_PRODUCTO metaproducto ON metaproducto.ID_META_PRODUCTO = pddmpindicador.ID_META_PRODUCTO
     	JOIN SPDD_PDD_META_RESULTADO metaresultado ON metaresultado.ID_META_RESULTADO = metaproducto.ID_META_RESULTADO
     	JOIN SPDD_PDD_NIVEL_ATRIBUTO nivelatributo ON nivelatributo.ID_ATRIBUTO = metaresultado.ID_PROY_ESTRATEGICO
     	JOIN SPDD_PDD_NIVEL nivel ON nivel.ID_PDD_NIVEL = nivelatributo.ID_PDD_NIVEL
     WHERE
     	paindicador.VIGENCIA = P_VIGENCIA AND indicadorentidad.CODIGO_ENTIDAD = P_CODIGOENTIDAD
     	AND nivel.ID_PLAN_DESARROLLO  = P_IDPLANDESARROLLO) tabla;

	CURSOR C_PA_ACT_UBI_SEG_MAG IS
    SELECT
        DISTINCT paactubisegmag.*
    FROM
    	SPDD_PA_ACT_UBI_SEG_MAG paactubisegmag
    	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubisegmag.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = P_IDPROY_INVERSION;

	CURSOR C_PA_ACT_UBI_SEG_COND IS
    SELECT
        DISTINCT paactubisegcond.*
    FROM
    	SPDD_PA_ACT_UBI_SEG_COND paactubisegcond
    	JOIN SPDD_PA_ACT_UBI_SEG_POB 		  paactubisegpob ON paactubisegcond.ID_SEG_POB = paactubisegpob.ID_SEG_POB
        JOIN spdd_pa_act_ubi_etario  	  paactubietario ON paactubisegpob.ID_UBI_ETARIO = paactubietario.ID_UBI_ETARIO
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = P_IDPROY_INVERSION;

	CURSOR C_PA_ACT_UBI_SEG_POB IS
    SELECT
       distinct paactubisegpob.*
    FROM
    	SPDD_PA_ACT_UBI_SEG_POB paactubisegpob
        JOIN spdd_pa_act_ubi_etario 	  paactubietario ON paactubisegpob.ID_UBI_ETARIO = paactubietario.ID_UBI_ETARIO
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion AND paactubisegpob.ID_PA_UBICACION  = paactubicacion.ID_PA_UBICACION
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = P_IDPROY_INVERSION;


    CURSOR C_PA_TAREA_SEG IS
    SELECT
    	DISTINCT patareaseg.*
    FROM
    	SPDD_PA_TAREA_SEG patareaseg
    	JOIN SPDD_PA_CRONOGRAMA_TAREA_SEG pacronogramatarea ON patareaseg.ID_TAREA  = pacronogramatarea.ID_TAREA
    	JOIN SPDD_PA_CRONOGRAMA_SEG 			  pacronograma ON pacronogramatarea.ID_PA_CRONOGRAMA = pacronograma.ID_PA_CRONOGRAMA
    	JOIN SPDD_BP_PROYECTO_INVERSION 	  bpproyectoinversion ON pacronograma.ID_PROY_INVERSION = bpproyectoinversion.ID_PROY_INVERSION
     WHERE
        bpproyectoinversion.id_proy_inversion = P_IDPROY_INVERSION;

    CURSOR c_pa_crp_actividad IS
    SELECT DISTINCT CRP.* FROM SPDD_BP_PROYECTO_INVERSION PRO 
        INNER JOIN SPDD_BP_PROY_INV_ESPECIF O ON O.ID_PROY_INVERSION = PRO.ID_PROY_INVERSION 
        INNER JOIN SPDD_BP_PROY_INV_META_PLAN M ON M.ID_PROY_OBJ_ESPECIF = O.ID_PROY_OBJ_ESPECIF 
        INNER JOIN SPDD_BP_PROY_INV_PRODUCTO P ON P.ID_PROY_META_PLAN = M.ID_PROY_META_PLAN 
        INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD A ON A.ID_PRODUCTO = P.ID_PRODUCTO 
        INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA PA ON PA.ID_ACTIVIDAD = A.ID_ACTIVIDAD 
        INNER JOIN SPDD_PA_CRP_ACTIVIDAD_SEG CRP ON CRP.ID_PA_ACTIVIDAD = PA.ID_PA_ACTIVIDAD
        INNER JOIN SPDD_PA_CRP SCRP ON SCRP.ID_CRP = CRP.ID_CRP
    WHERE PRO.ID_PROY_INVERSION =  p_idproy_inversion;

    CURSOR c_pa_inconsistencia IS
    SELECT
        DISTINCT painconsistencia.*
    FROM
    	SPDD_PA_SEG_INCONSISTENCIA painconsistencia 
    WHERE
        painconsistencia.id_proy_inversion = p_idproy_inversion OR painconsistencia.CODIGO_ENTIDAD = P_CODIGOENTIDAD;

	vID_PLANAPERTURA NUMBER;
	v_idcrp NUMBER;
	v_versioncrp NUMBER;
	--Variable para comprobar registros existentes en un select
	v_contador_existentes NUMBER;
	V_EXISTENTE NUMBER := 0;

BEGIN
	v_idcrp := 0;
	v_versioncrp := 0;
	v_contador_existentes := 0;


	/*Elimina los datos de la tabla SPDD_PA_IND_SEGUIMIENTO_HIS*/
    DELETE FROM SPDD_PA_IND_SEGUIMIENTO_HIS paindseguimientohis
    WHERE
        paindseguimientohis.version = P_IDVALIDACION
        AND paindseguimientohis.ID_SEG_IND IN (
        	SELECT paindseguimientohis.ID_SEG_IND
        	FROM SPDD_PA_IND_SEGUIMIENTO_HIS paindseguimientohis
        	JOIN SPDD_PA_INDICADOR_HIS paindicadorhis ON paindseguimientohis.ID_PA_INDICADOR = paindicadorhis.ID_PA_INDICADOR
        	JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD indicadorentidad ON indicadorentidad.ID_MP_IND_ENTIDAD  = paindicadorhis.ID_MP_IND_ENTIDAD
	     	JOIN SPDD_PDD_MP_INDICADOR pddmpindicador ON pddmpindicador.ID_META_PROD_IND = indicadorentidad.ID_META_PROD_IND
	     	JOIN SPDD_PDD_META_PRODUCTO metaproducto ON metaproducto.ID_META_PRODUCTO = pddmpindicador.ID_META_PRODUCTO
	     	JOIN SPDD_PDD_META_RESULTADO metaresultado ON metaresultado.ID_META_RESULTADO = metaproducto.ID_META_RESULTADO
	     	JOIN SPDD_PDD_NIVEL_ATRIBUTO nivelatributo ON nivelatributo.ID_ATRIBUTO = metaresultado.ID_PROY_ESTRATEGICO
	     	JOIN SPDD_PDD_NIVEL nivel ON nivel.ID_PDD_NIVEL = nivelatributo.ID_PDD_NIVEL
		     WHERE
		     	paindicadorhis.VIGENCIA = P_VIGENCIA AND indicadorentidad.CODIGO_ENTIDAD = P_CODIGOENTIDAD
		     	AND nivel.ID_PLAN_DESARROLLO  = P_IDPLANDESARROLLO
        );

	/*Elimina los datos de la tabla SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS paactubisegmagvihis
    WHERE
        paactubisegmagvihis.version = P_IDVALIDACION
        AND paactubisegmagvihis.ID_SEG_MAG_VIG IN (
            SELECT
                paactubisegmagvihis.ID_SEG_MAG_VIG
            FROM
            	SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS paactubisegmagvihis
                JOIN SPDD_PA_ACT_UBI_SEG_MAG_HIS   paactubisegmaghis ON paactubisegmaghis.ID_UBI_SEG = paactubisegmagvihis.ID_UBI_SEG
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubisegmaghis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad
            WHERE
                paactividadasociadahis.id_pa_actividad IN (
                    SELECT
                        paactividadasociada.id_pa_actividad
                    FROM
                        spdd_pa_actividad_asociada   paactividadasociada
                        JOIN spdd_bp_proy_inv_actividad   bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad
                        .id_actividad
                        JOIN spdd_bp_proy_inv_producto    bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
                        JOIN spdd_bp_proy_inv_meta_plan   bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan
                        .id_proy_meta_plan
                        JOIN spdd_bp_proy_inv_especif     bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif
                        .id_proy_obj_especif
                        JOIN spdd_bp_proyecto_inversion   bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion
                        .id_proy_inversion
                    WHERE
                        bpproyectoinversion.id_proy_inversion = P_IDPROY_INVERSION
                )
        );

	/*Elimina los datos de la tabla SPDD_PA_ACT_UBI_SEG_MAG_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_SEG_MAG_HIS paactubisegmaghis
    WHERE
        paactubisegmaghis.version = P_IDVALIDACION
        AND paactubisegmaghis.ID_UBI_SEG IN (
            SELECT
                paactubisegmaghis.ID_UBI_SEG
            FROM
            	SPDD_PA_ACT_UBI_SEG_MAG_HIS   paactubisegmaghis
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubisegmaghis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad
            WHERE
                paactividadasociadahis.id_pa_actividad IN (
                    SELECT
                        paactividadasociada.id_pa_actividad
                    FROM
                        spdd_pa_actividad_asociada   paactividadasociada
                        JOIN spdd_bp_proy_inv_actividad   bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad
                        .id_actividad
                        JOIN spdd_bp_proy_inv_producto    bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
                        JOIN spdd_bp_proy_inv_meta_plan   bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan
                        .id_proy_meta_plan
                        JOIN spdd_bp_proy_inv_especif     bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif
                        .id_proy_obj_especif
                        JOIN spdd_bp_proyecto_inversion   bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion
                        .id_proy_inversion
                    WHERE
                        bpproyectoinversion.id_proy_inversion = P_IDPROY_INVERSION
                )
        );

	/*Elimina los datos de la tabla SPDD_PA_TAREA_SEG_HIS*/
    DELETE FROM SPDD_PA_TAREA_SEG_HIS pacronogramatareaseghis
    WHERE
        pacronogramatareaseghis.version = P_IDVALIDACION
        AND pacronogramatareaseghis.ID_SEG_TAREA IN (
        	SELECT pacronogramatareaseghis.ID_SEG_TAREA
        	FROM SPDD_PA_TAREA_SEG_HIS pacronogramatareaseghis
        	JOIN SPDD_PA_CRONOGRAMA_TAREA_HIS pacronogramatareahis ON pacronogramatareaseghis.ID_TAREA = pacronogramatareahis.ID_TAREA
        	JOIN SPDD_PA_CRONOGRAMA_HIS pacronogramahis ON pacronogramatareahis.ID_PA_CRONOGRAMA = pacronogramahis.ID_PA_CRONOGRAMA
		    WHERE
		        pacronogramahis.ID_PROY_INVERSION = P_IDPROY_INVERSION
        );


	/*Elimina los datos de la tabla SPDD_PA_ACT_UBI_SEG_COND_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_SEG_COND_HIS paactubisegcondhis
    WHERE
        paactubisegcondhis.version = P_IDVALIDACION
        AND paactubisegcondhis.ID_SEG_COND IN (
            SELECT
                paactubisegcondhis.ID_SEG_COND
            FROM
            	SPDD_PA_ACT_UBI_SEG_COND_HIS paactubisegcondhis
                JOIN SPDD_PA_ACT_UBI_SEG_POB_HIS   paactubisegpobhis ON paactubisegcondhis.ID_SEG_POB = paactubisegpobhis.ID_SEG_POB
                JOIN SPDD_PA_ACT_UBI_ETARIO_HIS ubietariohis ON ubietariohis.ID_UBI_ETARIO = paactubisegpobhis.ID_UBI_ETARIO
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON ubietariohis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad
            WHERE
                paactividadasociadahis.id_pa_actividad IN (
                    SELECT
                        paactividadasociada.id_pa_actividad
                    FROM
                        spdd_pa_actividad_asociada   paactividadasociada
                        JOIN spdd_bp_proy_inv_actividad   bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad
                        .id_actividad
                        JOIN spdd_bp_proy_inv_producto    bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
                        JOIN spdd_bp_proy_inv_meta_plan   bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan
                        .id_proy_meta_plan
                        JOIN spdd_bp_proy_inv_especif     bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif
                        .id_proy_obj_especif
                        JOIN spdd_bp_proyecto_inversion   bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion
                        .id_proy_inversion
                    WHERE
                        bpproyectoinversion.id_proy_inversion = P_IDPROY_INVERSION
                )
        );

	/*Elimina los datos de la tabla SPDD_PA_ACT_UBI_SEG_POB_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_SEG_POB_HIS paactubisegpobhis
    WHERE
        paactubisegpobhis.version = P_IDVALIDACION
        AND paactubisegpobhis.ID_SEG_POB IN (
            SELECT
                paactubisegpobhis.ID_SEG_POB
            FROM
                SPDD_PA_ACT_UBI_SEG_POB_HIS   paactubisegpobhis
                JOIN SPDD_PA_ACT_UBI_ETARIO_HIS ubietariohis ON ubietariohis.ID_UBI_ETARIO = paactubisegpobhis.ID_UBI_ETARIO
                JOIN SPDD_PA_ACT_UBICACION_HIS        paactubicacionhis ON ubietariohis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion
                JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis.id_pa_actividad
            WHERE
                paactividadasociadahis.id_pa_actividad IN (
                    SELECT
                        paactividadasociada.id_pa_actividad
                    FROM
                        SPDD_PA_ACTIVIDAD_ASOCIADA paactividadasociada
                        JOIN SPDD_BP_PROY_INV_ACTIVIDAD bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad
                        .id_actividad
                        JOIN spdd_bp_proy_inv_producto    bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
                        JOIN spdd_bp_proy_inv_meta_plan   bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan
                        .id_proy_meta_plan
                        JOIN spdd_bp_proy_inv_especif     bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif
                        .id_proy_obj_especif
                        JOIN spdd_bp_proyecto_inversion   bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion
                        .id_proy_inversion
                    WHERE
                        bpproyectoinversion.id_proy_inversion = P_IDPROY_INVERSION
                )
        );


    /*Elimina los datos de la tabla SPDD_PA_CRP_ACTIVIDAD_SEG_HIS*/
    DELETE FROM SPDD_PA_CRP_ACTIVIDAD_SEG_HIS pacrpactividadseghis
    WHERE
        pacrpactividadseghis.version = P_IDVALIDACION
        AND pacrpactividadseghis.ID_CRP_SEG IN (
            SELECT
                pacrpactividadseghis.ID_CRP_SEG
            FROM
            	SPDD_PA_CRP_ACTIVIDAD_SEG_HIS   pacrpactividadseghis
                JOIN SPDD_PA_CRP_HIS pacrphis    ON pacrphis.ID_CRP = pacrpactividadseghis.ID_CRP
            WHERE
               pacrphis.ID_PROY_INVERSION = p_idproy_inversion
        );


    /*Elimina los datos de la tabla SPDD_PA_INCONSISTENCIA_HIS*/ 
    DELETE FROM SPDD_PA_SEG_INCONSISTENCIA_HIS painconsistenciahis
    WHERE
        painconsistenciahis.version = P_IDVALIDACION
        AND (painconsistenciahis.ID_PROY_INVERSION = p_idproy_inversion
       OR painconsistenciahis.CODIGO_ENTIDAD = P_CODIGOENTIDAD);

	FOR icc IN C_PA_ACT_UBI_SEG_POB LOOP

		SELECT MAX(VERSION)
		  INTO vID_PLANAPERTURA
		  FROM SPDD_PA_ACT_UBICACION_HIS
		 WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION;

		MERGE INTO SPDD_PA_ACT_UBI_SEG_POB_HIS dst
		USING (
			SELECT
				icc.ID_SEG_POB          AS ID_SEG_POB,
				icc.ID_PA_UBICACION     AS ID_PA_UBICACION,
				icc.ID_PLANIFICACION    AS ID_PLANIFICACION,
				icc.ID_UBI_ETARIO       AS ID_UBI_ETARIO,
				icc.CANTIDAD            AS CANTIDAD,
				P_IDVALIDACION          AS VERSION,
				vID_PLANAPERTURA        AS VERSION_UBI,
				vID_PLANAPERTURA        AS VERSION_UBI_ETARIO
			FROM DUAL
		) src
		ON (
			dst.ID_SEG_POB = src.ID_SEG_POB
			AND dst.VERSION = src.VERSION
		)

		WHEN MATCHED THEN
			UPDATE SET
				dst.ID_PA_UBICACION    = src.ID_PA_UBICACION,
				dst.ID_PLANIFICACION   = src.ID_PLANIFICACION,
				dst.ID_UBI_ETARIO      = src.ID_UBI_ETARIO,
				dst.CANTIDAD           = src.CANTIDAD,
				dst.VERSION_UBI        = src.VERSION_UBI,
				dst.VERSION_UBI_ETARIO = src.VERSION_UBI_ETARIO

		WHEN NOT MATCHED THEN
			INSERT (
				ID_SEG_POB,
				ID_PA_UBICACION,
				ID_PLANIFICACION,
				ID_UBI_ETARIO,
				CANTIDAD,
				VERSION,
				VERSION_UBI,
				VERSION_UBI_ETARIO
			)
			VALUES (
				src.ID_SEG_POB,
				src.ID_PA_UBICACION,
				src.ID_PLANIFICACION,
				src.ID_UBI_ETARIO,
				src.CANTIDAD,
				src.VERSION,
				src.VERSION_UBI,
				src.VERSION_UBI_ETARIO
			);

		UPDATE SPDD_PA_ACT_UBICACION_HIS
		   SET ID_VALIDACION = P_IDVALIDACION
		 WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION
		   AND VERSION = vID_PLANAPERTURA;

		UPDATE SPDD_PA_ACTIVIDAD_ASOCIADA_HIS
		   SET ID_VALIDACION = P_IDVALIDACION
		 WHERE ID_PA_ACTIVIDAD = (
				SELECT ID_PA_ACTIVIDAD
				  FROM SPDD_PA_ACT_UBICACION_HIS
				 WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION
				   AND VERSION = vID_PLANAPERTURA
		   )
		   AND VERSION = vID_PLANAPERTURA;

	END LOOP;

	/*
	FOR icc IN C_PA_ACT_UBI_SEG_POB LOOP

		SELECT COUNT(*) INTO v_contador_existentes FROM SPDD_PA_ACT_UBI_SEG_POB_HIS WHERE
		ID_SEG_POB = icc.ID_SEG_POB AND version = P_IDVALIDACION;

	    IF v_contador_existentes = 0 THEN
	    	SELECT MAX(VERSION)
		    INTO vID_PLANAPERTURA
		    FROM SPDD_PA_ACT_UBICACION_HIS
		    WHERE ID_PA_UBICACION = ICC.ID_PA_UBICACION;

	        INSERT INTO SPDD_PA_ACT_UBI_SEG_POB_HIS (
	            ID_SEG_POB,
	            ID_PA_UBICACION,
	            ID_PLANIFICACION,
	            ID_UBI_ETARIO,
	            CANTIDAD,
	            version,
	            VERSION_UBI,
	            VERSION_UBI_ETARIO
	        ) VALUES(
	            icc.ID_SEG_POB,
	            icc.ID_PA_UBICACION,
	            icc.ID_PLANIFICACION,
	            icc.ID_UBI_ETARIO,
	            icc.CANTIDAD,
	            P_IDVALIDACION,
	            vID_PLANAPERTURA,
	            vID_PLANAPERTURA
	        );
	    ELSE
	    	UPDATE SPDD_PA_ACT_UBI_SEG_POB_HIS SET
	    	ID_PA_UBICACION = icc.ID_PA_UBICACION, ID_PLANIFICACION = icc.ID_PLANIFICACION,
	    	ID_UBI_ETARIO = icc.ID_UBI_ETARIO, CANTIDAD = icc.CANTIDAD, VERSION_UBI = vID_PLANAPERTURA,
	    	VERSION_UBI_ETARIO = vID_PLANAPERTURA 
	    	WHERE ID_SEG_POB = icc.ID_SEG_POB AND VERSION = P_IDVALIDACION;
	    END IF;

	    UPDATE SPDD_PA_ACT_UBICACION_HIS
        SET ID_VALIDACION = P_IDVALIDACION
        WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION
	        AND VERSION = vID_PLANAPERTURA;

	    UPDATE SPDD_PA_ACTIVIDAD_ASOCIADA_HIS
	    SET ID_VALIDACION = P_IDVALIDACION
	    WHERE ID_PA_ACTIVIDAD = (SELECT ID_PA_ACTIVIDAD
	            FROM SPDD_PA_ACT_UBICACION_HIS
	            WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION
	                AND VERSION = vID_PLANAPERTURA)
	        AND VERSION = vID_PLANAPERTURA;

    END LOOP;
	*/ 

	FOR icc IN C_PA_ACT_UBI_SEG_COND LOOP 

		INSERT INTO SPDD_PA_ACT_UBI_SEG_COND_HIS (
			ID_SEG_COND,
			CANTIDAD,
			ID_SEG_POB,
			ID_ET_GRUPO,
			version,
			VERSION_SEG_POB,
			VERSION_ETGRUPO
		) VALUES(
			icc.ID_SEG_COND,
			icc.CANTIDAD,
			icc.ID_SEG_POB,
			icc.ID_ET_GRUPO,
			P_IDVALIDACION,
			P_IDVALIDACION,
			icc.VERSION_ETAGRUPO_SEG
		);

    END LOOP;


	FOR icc IN C_PA_TAREA_SEG LOOP

		SELECT MAX(VERSION)
		INTO vID_PLANAPERTURA
		FROM SPDD_PA_CRONOGRAMA_TAREA_HIS
		WHERE ID_TAREA = icc.ID_TAREA;

		MERGE INTO SPDD_PA_TAREA_SEG_HIS dst
		USING (
			SELECT
				icc.ID_SEG_TAREA    AS ID_SEG_TAREA,
				icc.ID_TAREA        AS ID_TAREA,
				icc.MES             AS MES,
				icc.EJECUTADO       AS EJECUTADO,
				icc.FECHA_CORTE     AS FECHA_CORTE,
				icc.VIGENCIA        AS VIGENCIA,
				P_IDVALIDACION      AS VERSION,
				vID_PLANAPERTURA    AS VERSION_TAREA
			FROM DUAL
		) src
		ON (
			dst.ID_SEG_TAREA = src.ID_SEG_TAREA
			AND dst.VERSION = src.VERSION
		)

		WHEN MATCHED THEN
			UPDATE SET
				dst.ID_TAREA       = src.ID_TAREA,
				dst.MES            = src.MES,
				dst.EJECUTADO      = src.EJECUTADO,
				dst.FECHA_CORTE    = src.FECHA_CORTE,
				dst.VIGENCIA       = src.VIGENCIA,
				dst.VERSION_TAREA  = src.VERSION_TAREA

		WHEN NOT MATCHED THEN
			INSERT (
				ID_SEG_TAREA,
				ID_TAREA,
				MES,
				EJECUTADO,
				FECHA_CORTE,
				VIGENCIA,
				VERSION,
				VERSION_TAREA
			)
			VALUES (
				src.ID_SEG_TAREA,
				src.ID_TAREA,
				src.MES,
				src.EJECUTADO,
				src.FECHA_CORTE,
				src.VIGENCIA,
				src.VERSION,
				src.VERSION_TAREA
			);

		UPDATE SPDD_PA_CRONOGRAMA_HIS
		   SET ID_VALIDACION = P_IDVALIDACION
		 WHERE ID_PA_CRONOGRAMA = (SELECT ID_PA_CRONOGRAMA
									FROM SPDD_PA_CRONOGRAMA_TAREA_HIS
									WHERE ID_TAREA = icc.ID_TAREA
									AND VERSION = vID_PLANAPERTURA)
		   AND VERSION = vID_PLANAPERTURA;

	END LOOP;



	/*
	FOR icc IN C_PA_TAREA_SEG LOOP

        SELECT MAX(VERSION)
	    INTO vID_PLANAPERTURA
	    FROM SPDD_PA_CRONOGRAMA_TAREA_HIS
	    WHERE ID_TAREA = ICC.ID_TAREA;

	   	DBMS_OUTPUT.PUT_LINE('C_PA_TAREA_SEG max VERSION: '||vID_PLANAPERTURA);
		DBMS_OUTPUT.PUT_LINE('ID INSERT TAREA_SEG_HIS: '||icc.ID_SEG_TAREA);

	    INSERT INTO SPDD_PA_TAREA_SEG_HIS (
            ID_SEG_TAREA,
            ID_TAREA,
            MES,
            EJECUTADO,
            FECHA_CORTE,
            VIGENCIA,
            version,
	        VERSION_TAREA
        ) VALUES(
            icc.ID_SEG_TAREA,
            icc.ID_TAREA,
            icc.MES,
            icc.EJECUTADO,
            icc.FECHA_CORTE,
            icc.VIGENCIA,
            P_IDVALIDACION,
            vID_PLANAPERTURA
        );

	    UPDATE SPDD_PA_CRONOGRAMA_HIS
	    SET ID_VALIDACION = P_IDVALIDACION
	    WHERE ID_PA_CRONOGRAMA = (SELECT ID_PA_CRONOGRAMA
	                FROM SPDD_PA_CRONOGRAMA_TAREA_HIS
	                WHERE ID_TAREA = ICC.ID_TAREA
	                    AND VERSION = vID_PLANAPERTURA)
	        AND VERSION = vID_PLANAPERTURA;

    END LOOP;
	*/ 

	FOR icc IN C_PA_ACT_UBI_SEG_MAG LOOP

		SELECT MAX(VERSION) INTO vID_PLANAPERTURA FROM SPDD_PA_ACT_UBICACION_HIS WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION;

        --DBMS_OUTPUT.PUT_LINE('UBICACION=' || icc.ID_PA_UBICACION ||' VERSION_UBI=' || NVL(TO_CHAR(vID_PLANAPERTURA),'NULL'));

		MERGE INTO SPDD_PA_ACT_UBI_SEG_MAG_HIS dst
		USING (
			SELECT
				icc.ID_UBI_SEG            AS ID_UBI_SEG,
				icc.ID_PA_UBICACION       AS ID_PA_UBICACION,
				icc.OBSERVACION           AS OBSERVACION,
				icc.ID_PLANIFICACION      AS ID_PLANIFICACION,
				icc.MAGNITUD_CONT         AS MAGNITUD_CONT,
				icc.COMPROMISO            AS COMPROMISO,
				icc.GIRO                  AS GIRO,
				P_IDVALIDACION            AS VERSION,
				vID_PLANAPERTURA          AS VERSION_UBI,
				icc.YEAR_FINANCIACION     AS YEAR_FINANCIACION,
				icc.ID_ARCHIVO            AS ID_ARCHIVO
			FROM DUAL
		) src
		ON (
			dst.ID_UBI_SEG = src.ID_UBI_SEG
			AND dst.VERSION = src.VERSION
		)

		WHEN MATCHED THEN
			UPDATE SET
				dst.ID_PA_UBICACION   = src.ID_PA_UBICACION,
				dst.OBSERVACION       = src.OBSERVACION,
				dst.ID_PLANIFICACION  = src.ID_PLANIFICACION,
				dst.MAGNITUD_CONT     = src.MAGNITUD_CONT,
				dst.COMPROMISO        = src.COMPROMISO,
				dst.GIRO              = src.GIRO,
				dst.VERSION_UBI       = src.VERSION_UBI,
				dst.YEAR_FINANCIACION = src.YEAR_FINANCIACION,
				dst.ID_ARCHIVO        = src.ID_ARCHIVO

		WHEN NOT MATCHED THEN
			INSERT (
				ID_UBI_SEG,
				ID_PA_UBICACION,
				OBSERVACION,
				ID_PLANIFICACION,
				MAGNITUD_CONT,
				COMPROMISO,
				GIRO,
				VERSION,
				VERSION_UBI,
				YEAR_FINANCIACION,
				ID_ARCHIVO
			)
			VALUES (
				src.ID_UBI_SEG,
				src.ID_PA_UBICACION,
				src.OBSERVACION,
				src.ID_PLANIFICACION,
				src.MAGNITUD_CONT,
				src.COMPROMISO,
				src.GIRO,
				src.VERSION,
				src.VERSION_UBI,
				src.YEAR_FINANCIACION,
				src.ID_ARCHIVO
			);

		UPDATE SPDD_PA_ACT_UBICACION_HIS
		   SET ID_VALIDACION = P_IDVALIDACION
		 WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION
		   AND VERSION = vID_PLANAPERTURA;

		UPDATE SPDD_PA_ACTIVIDAD_ASOCIADA_HIS
		   SET ID_VALIDACION = P_IDVALIDACION
		 WHERE ID_PA_ACTIVIDAD = (
				SELECT ID_PA_ACTIVIDAD
				  FROM SPDD_PA_ACT_UBICACION_HIS
				 WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION
				   AND VERSION = vID_PLANAPERTURA
		   )
		   AND VERSION = vID_PLANAPERTURA;

	END LOOP;

	/*
	FOR icc IN C_PA_ACT_UBI_SEG_MAG LOOP
	    SELECT MAX(VERSION)
	    INTO vID_PLANAPERTURA
	    FROM SPDD_PA_ACT_UBICACION_HIS
	    WHERE ID_PA_UBICACION = ICC.ID_PA_UBICACION;

	    INSERT INTO SPDD_PA_ACT_UBI_SEG_MAG_HIS (
            ID_UBI_SEG,
            ID_PA_UBICACION,
            OBSERVACION,
            ID_PLANIFICACION,
            MAGNITUD_CONT,
            COMPROMISO,
            GIRO,
            version,
	        VERSION_UBI,
	        YEAR_FINANCIACION,
	        ID_ARCHIVO
        ) VALUES(
            icc.ID_UBI_SEG,
            icc.ID_PA_UBICACION,
            icc.OBSERVACION,
            icc.ID_PLANIFICACION,
            icc.MAGNITUD_CONT,
            icc.COMPROMISO,
            icc.GIRO,
            P_IDVALIDACION,
            vID_PLANAPERTURA,
            icc.YEAR_FINANCIACION,
	        icc.ID_ARCHIVO
        );

	    UPDATE SPDD_PA_ACT_UBICACION_HIS
        SET ID_VALIDACION = P_IDVALIDACION
        WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION
	        AND VERSION = vID_PLANAPERTURA;

	    UPDATE SPDD_PA_ACTIVIDAD_ASOCIADA_HIS
	    SET ID_VALIDACION = P_IDVALIDACION
	    WHERE ID_PA_ACTIVIDAD = (SELECT ID_PA_ACTIVIDAD
	            FROM SPDD_PA_ACT_UBICACION_HIS
	            WHERE ID_PA_UBICACION = icc.ID_PA_UBICACION
	                AND VERSION = vID_PLANAPERTURA)
	        AND VERSION = vID_PLANAPERTURA;

    END LOOP;
	*/ 

	FOR icc IN C_PA_ACT_UBI_SEG_MAG_VI LOOP 

		INSERT INTO SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS (
			ID_SEG_MAG_VIG,
			VIGENCIA,
			MAGNITUD_CONT,
			MAGNITUD_ENT,
			RECURSOS,
			GIROS,
			ID_LS_CONDICION,
			ID_UBI_SEG,
			version,
			VERSION_SEG_MAG
		) VALUES(
			icc.ID_SEG_MAG_VIG,
			icc.VIGENCIA,
			icc.MAGNITUD_CONT,
			icc.MAGNITUD_ENT,
			icc.RECURSOS,
			icc.GIROS,
			icc.ID_LS_CONDICION,
			icc.ID_UBI_SEG,
			P_IDVALIDACION,
			P_IDVALIDACION
		);

    END LOOP;

	FOR icc IN C_PA_IND_SEGUIMIENTO LOOP

		MERGE INTO SPDD_PA_IND_SEGUIMIENTO_HIS dst
		USING (
			SELECT
				s.ID_SEG_IND,
				s.MAGNITUD,
				s.AVANCE,
				s.RETRASO,
				s.ID_PA_INDICADOR,
				s.VIGENCIA,
				s.ID_LS_ESTADO_SEG,
				s.BENEFICIOS,
				s.FECHA_REPORTE,
				s.AVANCE_EJEC,
				P_IDVALIDACION AS VERSION,
				(
					SELECT MAX(h.VERSION)
					FROM SPDD_PA_INDICADOR_HIS h
					WHERE h.ID_PA_INDICADOR = s.ID_PA_INDICADOR
				) AS VERSION_INDICADOR
			FROM SPDD_PA_IND_SEGUIMIENTO s
			WHERE s.ID_SEG_IND = icc.ID_SEG_IND
		) src
		ON (
			dst.ID_SEG_IND = src.ID_SEG_IND
			AND dst.VERSION = src.VERSION
		)

		WHEN MATCHED THEN
			UPDATE SET
				dst.MAGNITUD            = src.MAGNITUD,
				dst.AVANCE              = src.AVANCE,
				dst.RETRASO             = src.RETRASO,
				dst.ID_PA_INDICADOR     = src.ID_PA_INDICADOR,
				dst.VIGENCIA            = src.VIGENCIA,
				dst.ID_LS_ESTADO_SEG    = src.ID_LS_ESTADO_SEG,
				dst.BENEFICIOS          = src.BENEFICIOS,
				dst.FECHA_REPORTE       = src.FECHA_REPORTE,
				dst.AVANCE_EJEC         = src.AVANCE_EJEC,
				dst.VERSION_INDICADOR   = src.VERSION_INDICADOR

		WHEN NOT MATCHED THEN
			INSERT (
				ID_SEG_IND,
				MAGNITUD,
				AVANCE,
				RETRASO,
				ID_PA_INDICADOR,
				VIGENCIA,
				ID_LS_ESTADO_SEG,
				BENEFICIOS,
				FECHA_REPORTE,
				AVANCE_EJEC,
				VERSION,
				VERSION_INDICADOR
			)
			VALUES (
				src.ID_SEG_IND,
				src.MAGNITUD,
				src.AVANCE,
				src.RETRASO,
				src.ID_PA_INDICADOR,
				src.VIGENCIA,
				src.ID_LS_ESTADO_SEG,
				src.BENEFICIOS,
				src.FECHA_REPORTE,
				src.AVANCE_EJEC,
				src.VERSION,
				src.VERSION_INDICADOR
			);

	END LOOP;


    /*
	FOR icc IN C_PA_IND_SEGUIMIENTO LOOP

	    BEGIN
			SELECT COUNT (*) INTO V_EXISTENTE FROM SPDD_PA_IND_SEGUIMIENTO_HIS WHERE ID_SEG_IND = icc.ID_SEG_IND AND VERSION = P_IDVALIDACION;
			EXCEPTION WHEN NO_DATA_FOUND THEN V_EXISTENTE := 0;
		END;

        IF V_EXISTENTE = 0 THEN	
        	INSERT INTO SPDD_PA_IND_SEGUIMIENTO_HIS (
	            ID_SEG_IND,
	            MAGNITUD,
	            AVANCE,
	            RETRASO,
	            ID_PA_INDICADOR,
	            VIGENCIA,
	            ID_LS_ESTADO_SEG,
	            BENEFICIOS,
	            FECHA_REPORTE,
	            AVANCE_EJEC,
	            version,
	            VERSION_INDICADOR
	        ) VALUES(
	            icc.ID_SEG_IND,
	            icc.MAGNITUD,
	            (SELECT AVANCE FROM SPDD_PA_IND_SEGUIMIENTO WHERE ID_SEG_IND = icc.ID_SEG_IND),
	            (SELECT RETRASO  FROM SPDD_PA_IND_SEGUIMIENTO WHERE ID_SEG_IND = icc.ID_SEG_IND),
	            icc.ID_PA_INDICADOR,
	            icc.VIGENCIA,
	            icc.ID_LS_ESTADO_SEG,
	            (SELECT BENEFICIOS FROM SPDD_PA_IND_SEGUIMIENTO WHERE ID_SEG_IND = icc.ID_SEG_IND),
	            icc.FECHA_REPORTE,
	            icc.AVANCE_EJEC,
	            P_IDVALIDACION,
	            (SELECT MAX(VERSION) FROM SPDD_PA_INDICADOR_HIS WHERE ID_PA_INDICADOR = ICC.ID_PA_INDICADOR)
	           );
        ELSE
        	UPDATE SPDD_PA_IND_SEGUIMIENTO_HIS SET MAGNITUD = icc.MAGNITUD, AVANCE = (SELECT AVANCE FROM SPDD_PA_IND_SEGUIMIENTO WHERE ID_SEG_IND = icc.ID_SEG_IND), 
        	RETRASO = (SELECT RETRASO  FROM SPDD_PA_IND_SEGUIMIENTO WHERE ID_SEG_IND = icc.ID_SEG_IND),
        	ID_LS_ESTADO_SEG = icc.ID_LS_ESTADO_SEG, BENEFICIOS = (SELECT BENEFICIOS FROM SPDD_PA_IND_SEGUIMIENTO WHERE ID_SEG_IND = icc.ID_SEG_IND), FECHA_REPORTE = icc.FECHA_REPORTE,
        	VERSION_INDICADOR = (SELECT MAX(VERSION) FROM SPDD_PA_INDICADOR_HIS WHERE ID_PA_INDICADOR = ICC.ID_PA_INDICADOR),
        	AVANCE_EJEC = icc.AVANCE_EJEC WHERE ID_SEG_IND = icc.ID_SEG_IND AND VERSION = P_IDVALIDACION;
        END IF;

    END LOOP;
	*/

   	FOR iccrp IN (SELECT
        paactcrp.*
    FROM
    	SPDD_PA_CRP paactcrp
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON paactcrp.ID_PROY_INVERSION = bpproyectoinversion.id_proy_inversion
    WHERE
        (bpproyectoinversion.codigo, bpproyectoinversion.CODIGO_ENTIDAD ) IN (SELECT pro.codigo, pro.codigo_entidad FROM SPDD_BP_PROYECTO_INVERSION pro WHERE pro.ID_PROY_INVERSION = P_IDPROY_INVERSION)) LOOP 

       -- DBMS_OUTPUT.PUT_LINE('CRP=' || iccrp.ID_CRP ||
       --                     '  VERSION_PADRE=' || vID_PLANAPERTURA);

        SELECT COUNT(*)
        INTO v_idcrp
        FROM SPDD_PA_CRP_HIS
        WHERE ID_CRP = iccrp.ID_CRP
        AND VERSION = vID_PLANAPERTURA;

        --DBMS_OUTPUT.PUT_LINE('Existe padre=' || v_idcrp);

   		/*
        BEGIN
	       SELECT
			NVL(ID_CRP, 0)
		INTO
			v_idcrp
		FROM
			SPDD_PA_CRP_HIS
		WHERE
			ID_CRP = iccrp.ID_CRP AND VERSION = (SELECT MAX (W.VERSION) FROM SPDD_PA_CRP_HIS W WHERE W.ID_CRP = iccrp.ID_CRP);

		EXCEPTION
		WHEN NO_DATA_FOUND THEN v_idcrp := 0;
		END;
        */

   	IF v_idcrp = 0 THEN
	   	BEGIN
		   	SELECT PLAN.ID_LS_PROCESO INTO v_versioncrp FROM 
		   	SPDD_PA_AFS_PLANIFICACION PLAN 
		   	INNER JOIN SPDD_PA_AFS_PLAN_APERTURA APE ON APE.ID_PLANIFICACION = PLAN.ID_PLANIFICACION 
		   	WHERE APE.ID_APERTURA = vID_PLANAPERTURA AND ROWNUM = 1;
		   	EXCEPTION WHEN NO_DATA_FOUND THEN v_versioncrp := NULL;
		END;

	   	INSERT INTO SPDD_PA_CRP_HIS (
	   		ID_CRP,
			NO_CRP,
			FECHA_REGISTRO,
			BENEFICIARIO,
			COMPROMISO,
			OBJETO,
			ANULACIONES,
			AJUSTES,
			VALOR_NETO,
			VALOR_GIROS,
			ID_PROY_INVERSION,
			VIGENCIA,
			UNIDAD,
			FECHA_DESDE,
			FECHA_HASTA,
			FECHA_CORTE,
			CODPROYECTO,
			DESCRIPCION,
			NO_CDP,
			TIPO_COMPROMISO,
			DESC_COMPROMISO,
			FECHA_INICIAL,
			VALOR,
			COMPSIN_GIRO,
			MODALIDAD_SELECCION,
			ESTADO,
			FECHA_SUBSCRIPCION,
			FECHA_ACTA_INICIO,
			PLAZO,
			OBSERVACIONES,
			PORC_PAGOS,
			CODIGO_ENTIDAD,
			ID_ARCHIVO,
	  		version,
	        id_ls_etapa
	  	) VALUES(
	  		iccrp.ID_CRP,
			iccrp.NO_CRP,
			iccrp.FECHA_REGISTRO,
			iccrp.BENEFICIARIO,
			iccrp.COMPROMISO,
			iccrp.OBJETO,
			iccrp.ANULACIONES,
			iccrp.AJUSTES,
			iccrp.VALOR_NETO,
			iccrp.VALOR_GIROS,
			iccrp.ID_PROY_INVERSION,
			iccrp.VIGENCIA,
			iccrp.UNIDAD,
			iccrp.FECHA_DESDE,
			iccrp.FECHA_HASTA,
			iccrp.FECHA_CORTE,
			iccrp.CODPROYECTO,
			iccrp.DESCRIPCION,
			iccrp.NO_CDP,
			iccrp.TIPO_COMPROMISO,
			iccrp.DESC_COMPROMISO,
			iccrp.FECHA_INICIAL,
			iccrp.VALOR,
			iccrp.COMPSIN_GIRO,
			iccrp.MODALIDAD_SELECCION,
			iccrp.ESTADO,
			iccrp.FECHA_SUBSCRIPCION,
			iccrp.FECHA_ACTA_INICIO,
			iccrp.PLAZO,
			iccrp.OBSERVACIONES,
			iccrp.PORC_PAGOS,
			iccrp.CODIGO_ENTIDAD,
			iccrp.ID_ARCHIVO,
	        vID_PLANAPERTURA,
	        v_versioncrp
	  	);
	  END IF;
	 /*  DBMS_OUTPUT.PUT_LINE('INSERTADO -> '
                            || iccrp.ID_CRP
                            || ' VERSION='
                            || vID_PLANAPERTURA); */ 
	END LOOP;



	FOR icc IN c_pa_crp_actividad LOOP

       SELECT COUNT(*)
       INTO v_contador_existentes
       FROM SPDD_PA_CRP_HIS
       WHERE ID_CRP = icc.ID_CRP
       AND VERSION = vID_PLANAPERTURA;

       /* DBMS_OUTPUT.PUT_LINE(
              'ACTIVIDAD -> CRP='
              || icc.ID_CRP
              || ' VERSION_ACT='
              || vID_PLANAPERTURA
              || ' PADRE='
              || v_contador_existentes
        ); */

		MERGE INTO SPDD_PA_CRP_ACTIVIDAD_SEG_HIS dst
		USING (
			SELECT
				icc.ID_CRP_SEG      AS ID_CRP_SEG,
				icc.COMPROMISOS     AS COMPROMISOS,
				icc.GIROS           AS GIROS,
				icc.ID_CRP          AS ID_CRP,
				icc.ID_PA_ACTIVIDAD AS ID_PA_ACTIVIDAD,
				P_IDVALIDACION      AS VERSION,
				vID_PLANAPERTURA    AS VERSION_ACT
			FROM DUAL
		) src
		ON (
			dst.ID_CRP_SEG = src.ID_CRP_SEG
			AND dst.VERSION = src.VERSION
		)

		WHEN MATCHED THEN
			UPDATE SET
				dst.COMPROMISOS     = src.COMPROMISOS,
				dst.GIROS           = src.GIROS,
				dst.ID_CRP          = src.ID_CRP,
				dst.ID_PA_ACTIVIDAD = src.ID_PA_ACTIVIDAD,
				dst.VERSION_ACT     = src.VERSION_ACT

		WHEN NOT MATCHED THEN
			INSERT (
				ID_CRP_SEG,
				COMPROMISOS,
				GIROS,
				ID_CRP,
				ID_PA_ACTIVIDAD,
				VERSION,
				VERSION_ACT
			)
			VALUES (
				src.ID_CRP_SEG,
				src.COMPROMISOS,
				src.GIROS,
				src.ID_CRP,
				src.ID_PA_ACTIVIDAD,
				src.VERSION,
				src.VERSION_ACT
			);

	END LOOP;

    --DBMS_OUTPUT.PUT_LINE('CRP_HIS encontrados='||v_contador_existentes);                     


    /*
	FOR icc IN c_pa_crp_actividad LOOP

       BEGIN
	       SELECT
			NVL(ID_CRP_SEG, 0)
		INTO
			v_idcrp
		FROM
			SPDD_PA_CRP_ACTIVIDAD_SEG_HIS
		WHERE
			ID_CRP_SEG = icc.ID_CRP_SEG
			AND VERSION = P_IDVALIDACION;

		EXCEPTION
		WHEN NO_DATA_FOUND THEN v_idcrp := 0;
		END;

        IF v_idcrp = 0 THEN
	        DBMS_OUTPUT.PUT_LINE('ID_CRP_ACTIVIDAD:'||icc.ID_CRP); 
	      	DBMS_OUTPUT.PUT_LINE('vID_PLANAPERTURA_ACTIVIDAD:'||vID_PLANAPERTURA); 
        	INSERT INTO SPDD_PA_CRP_ACTIVIDAD_SEG_HIS (
	            ID_CRP_SEG,
	            COMPROMISOS,
	            GIROS,
	            ID_CRP,
	            ID_PA_ACTIVIDAD,
	            version,
	            VERSION_ACT
	        ) VALUES(
	            icc.ID_CRP_SEG,
	            icc.COMPROMISOS,
	            icc.GIROS,
	            icc.ID_CRP,
	            icc.ID_PA_ACTIVIDAD,
	            P_IDVALIDACION,
	            vID_PLANAPERTURA
	        );
        ELSE
        	UPDATE SPDD_PA_CRP_ACTIVIDAD_SEG_HIS SET
        	COMPROMISOS = icc.COMPROMISOS, GIROS = icc.GIROS, ID_CRP = icc.ID_CRP, ID_PA_ACTIVIDAD = icc.ID_PA_ACTIVIDAD,
        	VERSION_ACT = vID_PLANAPERTURA WHERE ID_CRP_SEG = icc.ID_CRP_SEG AND VERSION = P_IDVALIDACION;
        END IF;

    END LOOP;
	*/ 

   	FOR icc IN c_pa_inconsistencia LOOP 

		INSERT INTO SPDD_PA_SEG_INCONSISTENCIA_HIS (
			ID_INCONSISTENCIA,
			MODULO,
			SUBMODULO,
			TIPO,
			BLOQUEANTE,
			CONSECUTIVO,
			DESCRIPCION,
			ID_LS_ESTADO,
			JUSTIFICACION,
			VIGENCIA,
			ID_PROY_INVERSION,
			ID_PDD,
			CODIGO_ENTIDAD,
			VERSION
		) VALUES(
			icc.ID_INCONSISTENCIA,
			icc.MODULO,
			icc.SUBMODULO,
			icc.TIPO,
			icc.BLOQUEANTE,
			icc.CONSECUTIVO,
			icc.DESCRIPCION,
			icc.ID_LS_ESTADO,
			icc.JUSTIFICACION,
			icc.VIGENCIA,
			icc.ID_PROY_INVERSION,
			icc.ID_PDD,
			icc.CODIGO_ENTIDAD,
			P_IDVALIDACION
		);

    END LOOP;


	-- Se realiza Actualizacion de las tablas Historicas.
	UPDATE SPDD_PA_ACT_UBICACION_HIS
	SET ID_VALIDACION = P_IDVALIDACION
	WHERE ID_PA_UBICACION IN (SELECT SEG.ID_PA_UBICACION
	     FROM SPDD_PA_ACT_UBI_ETARIO_HIS SPAUEH, SPDD_PA_ACT_UBI_ETARIO_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE SPAUEH.VERSION = SEG.VERSION AND SPAUEH.ID_UBI_ETARIO = SEG.ID_UBI_ETARIO
	    AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA)
	    AND VERSION IN (SELECT APE.ID_APERTURA FROM SPDD_PA_AFS_PLAN_APERTURA APE
	    INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION
	    WHERE PLAN.VIGENCIA = P_VIGENCIA AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD)
		 AND ID_VALIDACION IS NULL;

	UPDATE SPDD_PA_ACTIVIDAD_ASOCIADA_HIS
	SET ID_VALIDACION = P_IDVALIDACION
	WHERE ID_PA_ACTIVIDAD IN (SELECT ID_PA_ACTIVIDAD
	     FROM SPDD_PA_ACT_UBICACION_HIS
	     WHERE ID_PA_UBICACION IN (SELECT SEG.ID_PA_UBICACION
             FROM SPDD_PA_ACT_UBI_ETARIO_HIS SPAUEH, SPDD_PA_ACT_UBI_ETARIO_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
             WHERE SPAUEH.VERSION = SEG.VERSION AND SPAUEH.ID_UBI_ETARIO = SEG.ID_UBI_ETARIO
            	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA))
	    AND VERSION IN (SELECT APE.ID_APERTURA FROM SPDD_PA_AFS_PLAN_APERTURA APE
	    INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION
	    WHERE PLAN.VIGENCIA = P_VIGENCIA AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD)
		 AND ID_VALIDACION IS NULL;

	UPDATE
	    (SELECT SPAUEH.ID_VALIDACION
	     FROM SPDD_PA_ACT_UBI_ETARIO_HIS SPAUEH, SPDD_PA_ACT_UBI_ETARIO_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE SPAUEH.VERSION = SEG.VERSION AND SPAUEH.ID_UBI_ETARIO = SEG.ID_UBI_ETARIO
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND SPAUEH.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_ACT_UBI_ETARI_GRPO_HIS HIS, SPDD_PA_ACT_UBI_ETA_GRUPO_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_ET_GRUPO = SEG.ID_ET_GRUPO
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_ACT_UBI_ETARIO_ANU_HIS HIS, SPDD_PA_ACT_UBI_ETAR_ANUAL_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_ET_ANUAL = SEG.ID_ET_ANUAL
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_ACT_UBI_ET_GR_ANUA_HIS HIS, SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_UBI_GR_ANUAL = SEG.ID_UBI_GR_ANUAL
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_ACT_UBI_DESAG_ANUA_HIS HIS, SPDD_PA_ACT_UBI_DESAG_ANUA_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_DESAGREGA = SEG.ID_DESAGREGA
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_ACT_UBI_DESAGREGAC_HIS HIS, SPDD_PA_ACT_UBI_DESAGREGAC_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_DESAGREGA_ANUA = SEG.ID_DESAGREGA_ANUA
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_CRONOGRAMA_HIS HIS, SPDD_PA_CRONOGRAMA_SEG SEG , SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_PA_CRONOGRAMA = SEG.ID_PA_CRONOGRAMA
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

   	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_CRONOGRAMA_TAREA_HIS HIS, SPDD_PA_CRONOGRAMA_TAREA_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_TAREA = SEG.ID_TAREA
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_CRONOGRAMA_PROGAMA_HIS HIS, SPDD_PA_CRONOGRAMA_PROGRAM_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_PROGRAMACION = SEG.ID_PROGRAMACION
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS HIS, SPDD_PA_CRONO_TAREA_ACT_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_PA_TAREA_ACT = SEG.ID_PA_TAREA_ACT
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_INDICADOR_ANUALIZA_HIS HIS, SPDD_PA_INDICADOR_ANUALIZA_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_ANUALIZA_IND = SEG.ID_ANUALIZA_IND
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;

	UPDATE
	    (SELECT HIS.ID_VALIDACION
	     FROM SPDD_PA_INDICADOR_HIS HIS, SPDD_PA_INDICADOR_SEG SEG, SPDD_PA_AFS_PLAN_APERTURA APE
		INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION 
	     WHERE HIS.VERSION = SEG.VERSION AND HIS.ID_PA_INDICADOR = SEG.ID_PA_INDICADOR
	     	AND APE.ID_APERTURA = SEG.VERSION AND APE.CODIGO_ENTIDAD = P_CODIGOENTIDAD
	   	AND PLAN.VIGENCIA = P_VIGENCIA AND HIS.ID_VALIDACION IS NULL) UPD
	SET UPD.ID_VALIDACION = P_IDVALIDACION;


	 -- Se actualiza o agrega la version del proyecto
	SP_VERSION_PROYECTO_VALIDACION(P_IDVALIDACION, P_IDPROY_INVERSION, P_IDPLANDESARROLLO);

	COMMIT;

END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_HIS_SEGUIMIENTO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_HIS_SEGUIMIENTO" TO "SPDD_CONSULTA"
