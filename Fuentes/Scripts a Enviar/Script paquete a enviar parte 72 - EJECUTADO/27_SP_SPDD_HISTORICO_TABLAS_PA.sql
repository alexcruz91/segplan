CREATE OR REPLACE PROCEDURE SPDD.SP_SPDD_HISTORICO_TABLAS_PA (
    p_idlsetapa         IN   NUMBER,
    p_idplanificacion   IN   NUMBER,
    p_idproy_inversion 	IN NUMBER,
    p_idPlanDesarrollo 	IN NUMBER,
    p_codigoEntidad 	IN VARCHAR,
    p_vigencia 			IN NUMBER
) AS

/*
@Author Freddy Sabogal
@Version 1.0 15/09/2021
@Version 1.1 05/10/2021 se realiza copia para las tablas de Seguimiento y tablas faltantes de PA
@Version 1.2 26/10/2021 SE AJUSTA COPIA DE CRP
@Version 1.3 17/11/2021 Se eliminan campos de fechas en seguimiento ubicación y se reemplazan con el ID de planificación
@Version 1.4 03/12/2021 Se asocia historico de seg_pob a grupo_etario en lugar de grupo_etario_seg
@Version 1.5 06/12/2021 Se eliminan registros de grupo_etario_seg que no tengan seguimiento para reinsertarlos si están en Actualizacion
@Version 1.6 06/12/2021 Se ajusta delete de la versión 1.5
@Version 1.7 07/12/2021 Se ajusta delete de la versión 1.6 eliminando tambien las asociaciones en ETA_GRUPO y ET_GR_ANUAL
@Version 1.8 13/12/2021 Se ajusta delete de las tablas SPDD_PA_ACT_UBI_ETA_GRUPO_SEG y su anualización siempre que no estén en los demás módulos de PA
@Version 1.9 17/01/2022 Se elimina las tablas correspondiente a la Insercción del Seguimiento.
@Version 1.10 20/01/2022 Se pasa CRP_ACTIVIDAD_SEG_HIS al procedimiento SP_SPDD_HIS_SEGUIMIENTO
@Version 1.11 25/01/2022 Se quita eliminación de UBI_ETARIO_HIS, spdd_pa_act_ubicacion_his y se reemplaza por update en el insert correspondiente
@Version 1.11 13/06/2022 Se realiza seguimiento solamente cuando el plan apertura pertenece a ACTUALIZACION
**/

	v_count_ubi_etario_seg number := 0;
	v_count_ubi_eta_grupo_seg number := 0;
	v_count_ubi_et_gr_anua_seg number := 0;
	v_count_ubi_etar_anual_seg number := 0;
	v_count_ubi_desag_anua_seg number := 0;
	v_count_ubi_desagregac_seg number := 0;
	v_count_cronograma_seg number := 0;
	v_count_cronograma_tarea_seg number := 0;
	v_count_cronograma_program_seg number := 0;
	v_count_crono_tarea_act_seg number := 0;
	v_count_indicador_seg number := 0;
	v_count_indicador_anualiza_seg number := 0;
	v_count_ubi_etario_his number := 0;
	v_count_ubicacion_his number := 0;
	v_count_actividad_his number := 0;
	v_count_crp_his number := 0;
	v_proceso_planificacion NUMBER := 0;
	v_regla_negocio_actualizacion NUMBER := 0;
	v_count_proyinvasociado_his number := 0;


	CURSOR c_pa_proy_inv_asociado IS
	SELECT 
		paproyinvasociado.*
	FROM spdd_pa_proy_inv_asociado paproyinvasociado
	WHERE 
		paproyinvasociado.id_proy_inversion = p_idproy_inversion;

    CURSOR c_pa_actividad_asociada IS
    SELECT
        paactividadasociada.*
    FROM
        spdd_pa_actividad_asociada   paactividadasociada
        JOIN spdd_bp_proy_inv_actividad   bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto    bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan   bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif     bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion   bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;

    CURSOR c_pa_act_ubicacion IS
    SELECT
        paactubicacion.*
    FROM
        spdd_pa_act_ubicacion        paactubicacion
        JOIN spdd_pa_actividad_asociada   paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad   bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto    bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan   bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif     bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion   bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;

    CURSOR c_pa_act_ubi_desagrega_anua IS
    SELECT
        paactubidesagregaanua.*
    FROM
        spdd_pa_act_ubi_desagrega_anua   paactubidesagregaanua
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubidesagregaanua.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;

    CURSOR c_pa_act_ubi_desagregacion IS
    SELECT
        paactubidesagregacion.*
    FROM
        spdd_pa_act_ubi_desagregacion    paactubidesagregacion
        JOIN spdd_pa_act_ubi_desagrega_anua   paactubidesagregaanua ON paactubidesagregacion.id_desagrega = paactubidesagregaanua.id_desagrega
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubidesagregaanua.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;

    CURSOR c_pa_act_ubi_equipamento IS
    SELECT
        paactubiequipamento.*
    FROM
        SPDD_PA_ACT_UBI_EQUIPAMENTO     paactubiequipamento
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubiequipamento.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_act_ubi_etario IS
    SELECT
        paactubietario.*
    FROM
        spdd_pa_act_ubi_etario  paactubietario
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_act_ubi_eta_grupo IS
    SELECT
        paactubietagrupo.*
    FROM
    	SPDD_PA_ACT_UBI_ETARIO_GRUPO paactubietagrupo 
        JOIN spdd_pa_act_ubi_etario  		  paactubietario ON paactubietagrupo.ID_UBI_ETARIO = paactubietario.ID_UBI_ETARIO 
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_act_ubi_et_gr_anua IS
    SELECT
        paactubietgranua.*
    FROM
    	SPDD_PA_ACT_UBI_ET_GR_ANUAL paactubietgranua 
    	JOIN SPDD_PA_ACT_UBI_ETARIO_GRUPO 	  paactubietagrupo ON paactubietgranua.ID_ET_GRUPO = paactubietagrupo.ID_ET_GRUPO 
        JOIN spdd_pa_act_ubi_etario  		  paactubietario ON paactubietagrupo.ID_UBI_ETARIO = paactubietario.ID_UBI_ETARIO 
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_act_ubi_etar_anual IS
    SELECT
        paactubietaranual.*
    FROM
    	SPDD_PA_ACT_UBI_ETARIO_ANUAL paactubietaranual 
    	JOIN spdd_pa_act_ubi_etario  		  paactubietario ON paactubietaranual.ID_UBI_ETARIO = paactubietario.ID_UBI_ETARIO 
        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_act_ubi_politica IS
    SELECT
        paactubipolitica.*
    FROM
    	SPDD_PA_ACT_UBI_POLITICA paactubipolitica
    	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubipolitica.ID_PA_UBICACION = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;

    CURSOR c_pa_act_ubi_pot_obra IS
    SELECT
        paactubipotobra.*
    FROM
    	SPDD_PA_ACT_UBI_POT_OBRA paactubipotobra
    	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubipotobra.ID_PA_UBICACION = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;

    CURSOR c_pa_act_ubi_pot_obra_ins IS
    SELECT
        paactubipotobrains.*
    FROM
    	SPDD_PA_ACT_UBI_POT_OBRA_INSTR  paactubipotobrains 
    	JOIN SPDD_PA_ACT_UBI_POT_OBRA 		  paactubipotobra ON paactubipotobra.ID_UBI_OBRA = paactubipotobrains.ID_UBI_OBRA 
    	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubipotobra.ID_PA_UBICACION = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_act_ubi_transv IS
    SELECT
        paactubitransv.*
    FROM
    	SPDD_PA_ACT_UBI_TRANSV paactubitransv 
    	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubitransv.ID_PA_UBICACION = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_cronograma IS
    SELECT 
    	pacronograma.*
    FROM
    	SPDD_PA_CRONOGRAMA pacronograma
    	JOIN SPDD_BP_PROYECTO_INVERSION bpproyectoinversion ON pacronograma.ID_PROY_INVERSION = bpproyectoinversion.ID_PROY_INVERSION 
     WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_cronograma_tarea IS
    SELECT 
    	pacronogramatarea.*
    FROM
    	SPDD_PA_CRONOGRAMA_TAREA pacronogramatarea 
    	JOIN SPDD_PA_CRONOGRAMA 			  pacronograma ON pacronogramatarea.ID_PA_CRONOGRAMA = pacronograma.ID_PA_CRONOGRAMA 
    	JOIN SPDD_BP_PROYECTO_INVERSION 	  bpproyectoinversion ON pacronograma.ID_PROY_INVERSION = bpproyectoinversion.ID_PROY_INVERSION 
     WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_cronograma_programa IS
    SELECT 
    	pacronogramaprograma.*
    FROM
    	SPDD_PA_CRONOGRAMA_PROGRAMA pacronogramaprograma 
    	JOIN SPDD_PA_CRONOGRAMA_TAREA 		  pacronogramatarea ON pacronogramaprograma.ID_TAREA = pacronogramatarea.ID_TAREA 
    	JOIN SPDD_PA_CRONOGRAMA 			  pacronograma ON pacronogramatarea.ID_PA_CRONOGRAMA = pacronograma.ID_PA_CRONOGRAMA 
    	JOIN SPDD_BP_PROYECTO_INVERSION 	  bpproyectoinversion ON pacronograma.ID_PROY_INVERSION = bpproyectoinversion.ID_PROY_INVERSION 
     WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_cronograma_tarea_act IS
    SELECT 
    	pacronogramatareaact.*
    FROM
    	SPDD_PA_CRONOGRAMA_TAREA_ACT pacronogramatareaact
    	JOIN SPDD_PA_CRONOGRAMA_TAREA 		  pacronogramatarea ON pacronogramatareaact.ID_TAREA = pacronogramatarea.ID_TAREA 
    	JOIN SPDD_PA_CRONOGRAMA 			  pacronograma ON pacronogramatarea.ID_PA_CRONOGRAMA = pacronograma.ID_PA_CRONOGRAMA 
    	JOIN SPDD_BP_PROYECTO_INVERSION 	  bpproyectoinversion ON pacronograma.ID_PROY_INVERSION = bpproyectoinversion.ID_PROY_INVERSION 
     WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


     CURSOR c_pa_indicador IS
     SELECT
     	paindicador.*
     FROM
     	SPDD_PA_INDICADOR paindicador
     	JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD indicadorentidad ON indicadorentidad.ID_MP_IND_ENTIDAD  = paindicador.ID_MP_IND_ENTIDAD
     	JOIN SPDD_PDD_MP_INDICADOR pddmpindicador ON pddmpindicador.ID_META_PROD_IND = indicadorentidad.ID_META_PROD_IND 
     	JOIN SPDD_PDD_META_PRODUCTO metaproducto ON metaproducto.ID_META_PRODUCTO = pddmpindicador.ID_META_PRODUCTO 
     	JOIN SPDD_PDD_META_RESULTADO metaresultado ON metaresultado.ID_META_RESULTADO = metaproducto.ID_META_RESULTADO 
     	JOIN SPDD_PDD_NIVEL_ATRIBUTO nivelatributo ON nivelatributo.ID_ATRIBUTO = metaresultado.ID_PROY_ESTRATEGICO 
     	JOIN SPDD_PDD_NIVEL nivel ON nivel.ID_PDD_NIVEL = nivelatributo.ID_PDD_NIVEL 
     WHERE
     	paindicador.VIGENCIA = p_vigencia AND indicadorentidad.CODIGO_ENTIDAD = p_codigoEntidad
     	AND nivel.ID_PLAN_DESARROLLO  = p_idPlanDesarrollo;


     CURSOR c_pa_indicador_anualiza IS
     SELECT
     	paindicadoranualiza.*
     FROM
     	SPDD_PA_INDICADOR_ANUALIZA paindicadoranualiza 
     	JOIN SPDD_PA_INDICADOR paindicador ON paindicadoranualiza.ID_PA_INDICADOR = paindicador.ID_PA_INDICADOR 
     	JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD indicadorentidad ON indicadorentidad.ID_MP_IND_ENTIDAD  = paindicador.ID_MP_IND_ENTIDAD
     	JOIN SPDD_PDD_MP_INDICADOR pddmpindicador ON pddmpindicador.ID_META_PROD_IND = indicadorentidad.ID_META_PROD_IND 
     	JOIN SPDD_PDD_META_PRODUCTO metaproducto ON metaproducto.ID_META_PRODUCTO = pddmpindicador.ID_META_PRODUCTO 
     	JOIN SPDD_PDD_META_RESULTADO metaresultado ON metaresultado.ID_META_RESULTADO = metaproducto.ID_META_RESULTADO 
     	JOIN SPDD_PDD_NIVEL_ATRIBUTO nivelatributo ON nivelatributo.ID_ATRIBUTO = metaresultado.ID_PROY_ESTRATEGICO 
     	JOIN SPDD_PDD_NIVEL nivel ON nivel.ID_PDD_NIVEL = nivelatributo.ID_PDD_NIVEL 
     WHERE
     	paindicador.VIGENCIA = p_vigencia AND indicadorentidad.CODIGO_ENTIDAD = p_codigoEntidad
     	AND nivel.ID_PLAN_DESARROLLO  = p_idPlanDesarrollo;

    CURSOR c_pa_crp IS
    SELECT
        paactcrp.*
    FROM
    	SPDD_PA_CRP paactcrp 
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON paactcrp.ID_PROY_INVERSION = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion;


    CURSOR c_pa_inconsistencia IS
    SELECT
        painconsistencia.*
    FROM
    	SPDD_PA_INCONSISTENCIA painconsistencia 
        LEFT JOIN spdd_bp_proyecto_inversion bpproyectoinversion ON painconsistencia.ID_PROY_INVERSION = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
       	OR painconsistencia.CODIGO_ENTIDAD = (SELECT W.CODIGO_ENTIDAD FROM SPDD_BP_PROYECTO_INVERSION W WHERE W.ID_PROY_INVERSION = p_idproy_inversion);

    PRAGMA autonomous_transaction; -- Permite que el commit solo se aplique a las
                                 -- transacciones en el contexto del procedimiento

-------------------------------------------------------------------------------
BEGIN

    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_DESAGREGAC_HIS*/
    DELETE FROM spdd_pa_act_ubi_desagregac_his paactubidesagregachis
    WHERE
        paactubidesagregachis.version = p_idplanificacion
        AND paactubidesagregachis.id_desagrega_anua IN (
            SELECT
                paactubidesagregachis.id_desagrega_anua
            FROM
                spdd_pa_act_ubi_desagregac_his   paactubidesagregachis
                JOIN spdd_pa_act_ubi_desag_anua_his   paactubidesaganuahis ON paactubidesagregachis.id_desagrega = paactubidesaganuahis
                .id_desagrega AND paactubidesagregachis.version_desag_anua = paactubidesaganuahis.VERSION
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubidesaganuahis.id_pa_ubicacion = paactubicacionhis.id_pa_ubicacion AND paactubidesaganuahis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );

    /*Eliminar los datos de la tabla SPDD_PA_ACT_UBI_DESAG_ANUA_HIS*/

    DELETE FROM spdd_pa_act_ubi_desag_anua_his paactubidesaganuahis
    WHERE
        paactubidesaganuahis.version = p_idplanificacion
        AND paactubidesaganuahis.id_desagrega IN (
            SELECT
                paactubidesaganuahis.id_desagrega
            FROM
                spdd_pa_act_ubi_desag_anua_his   paactubidesaganuahis
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubidesaganuahis.id_pa_ubicacion = paactubicacionhis.id_pa_ubicacion AND paactubidesaganuahis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );



    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_EQUIPAMENT_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_EQUIPAMENT_HIS paactubiequipamenthis
    WHERE
        paactubiequipamenthis.version = p_idplanificacion
        AND paactubiequipamenthis.ID_UBI_EQUIP IN (
            SELECT
                paactubiequipamenthis.ID_UBI_EQUIP
            FROM
                 SPDD_PA_ACT_UBI_EQUIPAMENT_HIS   paactubiequipamenthis
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubiequipamenthis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND paactubiequipamenthis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );


    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_TRANSV_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_TRANSV_HIS paactubitransvhis
    WHERE
        paactubitransvhis.version = p_idplanificacion
        AND paactubitransvhis.ID_UBI_TRANSV IN (
            SELECT
                paactubitransvhis.ID_UBI_TRANSV 
            FROM
            	SPDD_PA_ACT_UBI_TRANSV_HIS paactubitransvhis
            	JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubitransvhis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND paactubitransvhis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );

    /*Elimina los datos de la tabla SPDD_PA_CRP_HIS*/
    DELETE FROM SPDD_PA_CRP_HIS pacrphis
    WHERE
        pacrphis.version = p_idplanificacion
        AND pacrphis.ID_PROY_INVERSION = p_idproy_inversion
       	AND pacrphis.ID_CRP NOT IN (SELECT m.ID_CRP  FROM SPDD_PA_CRP_ACTIVIDAD_SEG_HIS m);

    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_ET_GR_ANUA_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_ET_GR_ANUA_HIS paactubietgranuahis
    WHERE
        paactubietgranuahis.version = p_idplanificacion
        AND paactubietgranuahis.ID_UBI_GR_ANUAL IN (
            SELECT
                paactubietgranuahis.ID_UBI_GR_ANUAL 
            FROM
            	SPDD_PA_ACT_UBI_ET_GR_ANUA_HIS paactubietgranuahis
                JOIN SPDD_PA_ACT_UBI_ETARI_GRPO_HIS   paactubietarigrpohis ON paactubietarigrpohis.ID_ET_GRUPO = paactubietgranuahis.ID_ET_GRUPO AND paactubietgranuahis.VERSION_UBI_ET_GR_ANUA = paactubietarigrpohis.VERSION
                JOIN SPDD_PA_ACT_UBI_ETARIO_HIS ubietariohis ON ubietariohis.ID_UBI_ETARIO = paactubietarigrpohis.ID_UBI_ETARIO AND paactubietarigrpohis.VERSION_UBI_ETARIO = ubietariohis.VERSION
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON ubietariohis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND ubietariohis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );

    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_ETARIO_ANU_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_ETARIO_ANU_HIS paactubietarioanuhis
    WHERE
        paactubietarioanuhis.version = p_idplanificacion
        AND paactubietarioanuhis.ID_ET_ANUAL IN (
            SELECT
                paactubietarioanuhis.ID_ET_ANUAL
            FROM
                SPDD_PA_ACT_UBI_ETARIO_ANU_HIS   paactubietarioanuhis
                JOIN SPDD_PA_ACT_UBI_ETARIO_HIS ubietariohis ON ubietariohis.ID_UBI_ETARIO = paactubietarioanuhis.ID_UBI_ETARIO AND paactubietarioanuhis.VERSION_UBI_ETARIO = ubietariohis.VERSION
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON ubietariohis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND ubietariohis.VERSION_UBI = paactubicacionhis.VERSION 
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.version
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );


    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_ETARI_GRPO_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_ETARI_GRPO_HIS paactubietarigrpohis
    WHERE
        paactubietarigrpohis.version = p_idplanificacion
        AND paactubietarigrpohis.ID_ET_GRUPO IN (
            SELECT
                paactubietarigrpohis.ID_ET_GRUPO
            FROM
                SPDD_PA_ACT_UBI_ETARI_GRPO_HIS   paactubietarigrpohis
                JOIN SPDD_PA_ACT_UBI_ETARIO_HIS ubietariohis ON ubietariohis.ID_UBI_ETARIO = paactubietarigrpohis.ID_UBI_ETARIO AND paactubietarigrpohis.VERSION_UBI_ETARIO = ubietariohis.VERSION
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON ubietariohis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND ubietariohis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );


    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_POLITICA_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_POLITICA_HIS paactubipoliticahis
    WHERE
        paactubipoliticahis.version = p_idplanificacion
        AND paactubipoliticahis.ID_UBI_POL IN (
            SELECT
                paactubipoliticahis.ID_UBI_POL 
            FROM
            	SPDD_PA_ACT_UBI_POLITICA_HIS paactubipoliticahis
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubipoliticahis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND paactubipoliticahis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis
                .id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );




    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_PO_OBR_INS_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_PO_OBR_INS_HIS paactubiobrapotinshis
    WHERE
        paactubiobrapotinshis.version = p_idplanificacion
        AND paactubiobrapotinshis.ID_POT_INSTR IN (
            SELECT
                paactubiobrapotinshis.ID_POT_INSTR 
            FROM
            	SPDD_PA_ACT_UBI_PO_OBR_INS_HIS paactubiobrapotinshis
            	JOIN SPDD_PA_ACT_UBI_POT_OBRA_HIS 	  paactubiobrapothis ON paactubiobrapothis.ID_UBI_OBRA = paactubiobrapotinshis.ID_UBI_OBRA AND paactubiobrapotinshis.VERSION_POT = paactubiobrapothis.VERSION
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubiobrapothis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND paactubiobrapothis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis.id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );


    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_POT_OBRA_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_POT_OBRA_HIS paactubiobrapothis
    WHERE
        paactubiobrapothis.version = p_idplanificacion
        AND paactubiobrapothis.ID_UBI_OBRA IN (
            SELECT
                paactubiobrapothis.ID_UBI_OBRA 
            FROM
            	SPDD_PA_ACT_UBI_POT_OBRA_HIS paactubiobrapothis
                JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubiobrapothis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND paactubiobrapothis.VERSION_UBI = paactubicacionhis.VERSION
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis.id_pa_actividad AND paactubicacionhis.VERSION_ACT = paactividadasociadahis.VERSION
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );

    /*Elimina los datos de la tabla SPDD_PA_ACT_UBI_TRANSV_HIS*/
    DELETE FROM SPDD_PA_ACT_UBI_TRANSV_HIS paactubitransvhis
    WHERE
        paactubitransvhis.version = p_idplanificacion
        AND paactubitransvhis.ID_UBI_TRANSV IN (
            SELECT
                paactubitransvhis.ID_UBI_TRANSV 
            FROM
            	SPDD_PA_ACT_UBI_TRANSV_HIS paactubitransvhis
            	JOIN spdd_pa_act_ubicacion_his        paactubicacionhis ON paactubitransvhis.ID_PA_UBICACION = paactubicacionhis.id_pa_ubicacion AND paactubicacionhis.VERSION = paactubitransvhis.VERSION_UBI
                JOIN spdd_pa_actividad_asociada_his   paactividadasociadahis ON paactubicacionhis.id_pa_actividad = paactividadasociadahis.id_pa_actividad AND paactividadasociadahis.VERSION = paactubicacionhis.VERSION_ACT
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
                        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
                )
        );

	/*Elimina los datos de la tabla SPDD_PA_CRONOGRAMA_PROGAMA_HIS*/ 
    DELETE FROM SPDD_PA_CRONOGRAMA_PROGAMA_HIS pacronogramaprogramahis
    WHERE
        pacronogramaprogramahis.version = p_idplanificacion
        AND pacronogramaprogramahis.ID_PROGRAMACION IN (
        	SELECT pacronogramaprogramahis.ID_PROGRAMACION 
        	FROM SPDD_PA_CRONOGRAMA_PROGAMA_HIS pacronogramaprogramahis
        	JOIN SPDD_PA_CRONOGRAMA_TAREA_HIS pacronogramatareahis ON pacronogramatareahis.ID_TAREA = pacronogramaprogramahis.ID_TAREA AND pacronogramaprogramahis.VERSION_TAREA = pacronogramatareahis.VERSION
        	JOIN SPDD_PA_CRONOGRAMA_HIS pacronogramahis ON pacronogramatareahis.ID_PA_CRONOGRAMA = pacronogramahis.ID_PA_CRONOGRAMA AND pacronogramatareahis.VERSION_CRONO = pacronogramahis.VERSION
		    WHERE
		        pacronogramahis.version = p_idplanificacion
		        AND pacronogramahis.ID_PROY_INVERSION = p_idproy_inversion
        );

    /*Elimina los datos de la tabla SPDD_PA_CRONOGRA_TAREA_ACT_HIS*/ 
    DELETE FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS pacronogramatareaacthis
    WHERE
        pacronogramatareaacthis.version = p_idplanificacion
        AND pacronogramatareaacthis.ID_PA_TAREA_ACT IN (
        	SELECT pacronogramatareaacthis.ID_PA_TAREA_ACT 
        	FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS pacronogramatareaacthis
        	JOIN SPDD_PA_CRONOGRAMA_TAREA_HIS pacronogramatareahis ON pacronogramatareahis.ID_TAREA = pacronogramatareaacthis.ID_TAREA 
        	JOIN SPDD_PA_CRONOGRAMA_HIS pacronogramahis ON pacronogramatareahis.ID_PA_CRONOGRAMA = pacronogramahis.ID_PA_CRONOGRAMA AND pacronogramatareahis.VERSION_CRONO = pacronogramahis.VERSION
		    WHERE
		        pacronogramahis.version = p_idplanificacion
		        AND pacronogramahis.ID_PROY_INVERSION = p_idproy_inversion
        );

    /*Elimina los datos de la tabla SPDD_PA_CRONOGRAMA_TAREA_HIS*/
    DELETE FROM SPDD_PA_CRONOGRAMA_TAREA_HIS pacronogramatareahis
    WHERE
        pacronogramatareahis.version_crono = p_idplanificacion
        AND pacronogramatareahis.ID_TAREA IN (
        	SELECT pacronogramatareahisnuevo.ID_TAREA 
        	FROM SPDD_PA_CRONOGRAMA_TAREA_HIS  pacronogramatareahisnuevo
        	JOIN SPDD_PA_CRONOGRAMA_HIS pacronogramahis ON pacronogramatareahisnuevo.ID_PA_CRONOGRAMA = pacronogramahis.ID_PA_CRONOGRAMA AND pacronogramatareahisnuevo.VERSION_CRONO = pacronogramahis.VERSION
		    WHERE
		        pacronogramahis.version = p_idplanificacion
		        AND pacronogramahis.ID_PROY_INVERSION = p_idproy_inversion
        );

    /*Elimina los datos de la tabla SPDD_PA_CRONOGRAMA_HIS*/ 
    DELETE FROM SPDD_PA_CRONOGRAMA_HIS pacronogramahis
    WHERE
        pacronogramahis.version = p_idplanificacion
        AND pacronogramahis.ID_PROY_INVERSION = p_idproy_inversion;



    /*Elimina los datos de la tabla SPDD_PA_INDICADOR_ANUALIZA_HIS*/ 
    DELETE FROM SPDD_PA_INDICADOR_ANUALIZA_HIS paindicadoranualizahis
    WHERE
        paindicadoranualizahis.version = p_idplanificacion
        AND paindicadoranualizahis.ID_ANUALIZA_IND IN (
        	SELECT paindicadoranualizahis.ID_ANUALIZA_IND 
        	FROM SPDD_PA_INDICADOR_ANUALIZA_HIS paindicadoranualizahis
        	JOIN SPDD_PA_INDICADOR_HIS paindicadorhis ON paindicadoranualizahis.ID_PA_INDICADOR = paindicadorhis.ID_PA_INDICADOR AND paindicadoranualizahis.VERSION_INDICADOR =paindicadorhis.version 
        	JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD indicadorentidad ON indicadorentidad.ID_MP_IND_ENTIDAD  = paindicadorhis.ID_MP_IND_ENTIDAD
	     	JOIN SPDD_PDD_MP_INDICADOR pddmpindicador ON pddmpindicador.ID_META_PROD_IND = indicadorentidad.ID_META_PROD_IND 
	     	JOIN SPDD_PDD_META_PRODUCTO metaproducto ON metaproducto.ID_META_PRODUCTO = pddmpindicador.ID_META_PRODUCTO 
	     	JOIN SPDD_PDD_META_RESULTADO metaresultado ON metaresultado.ID_META_RESULTADO = metaproducto.ID_META_RESULTADO 
	     	JOIN SPDD_PDD_NIVEL_ATRIBUTO nivelatributo ON nivelatributo.ID_ATRIBUTO = metaresultado.ID_PROY_ESTRATEGICO 
	     	JOIN SPDD_PDD_NIVEL nivel ON nivel.ID_PDD_NIVEL = nivelatributo.ID_PDD_NIVEL 
		     WHERE
		     	paindicadorhis.VIGENCIA = p_vigencia AND indicadorentidad.CODIGO_ENTIDAD = p_codigoEntidad
		     	AND nivel.ID_PLAN_DESARROLLO  = p_idPlanDesarrollo
        );

    /*Elimina los datos de la tabla SPDD_PA_INDICADOR_HIS*/
    DELETE FROM SPDD_PA_INDICADOR_HIS paindicadorhis
    WHERE
        paindicadorhis.version = p_idplanificacion
        AND paindicadorhis.ID_PA_INDICADOR IN (
        	SELECT paindicadorhis.ID_PA_INDICADOR 
        	FROM SPDD_PA_INDICADOR_HIS paindicadorhis  
        	JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD indicadorentidad ON indicadorentidad.ID_MP_IND_ENTIDAD  = paindicadorhis.ID_MP_IND_ENTIDAD
	     	JOIN SPDD_PDD_MP_INDICADOR pddmpindicador ON pddmpindicador.ID_META_PROD_IND = indicadorentidad.ID_META_PROD_IND 
	     	JOIN SPDD_PDD_META_PRODUCTO metaproducto ON metaproducto.ID_META_PRODUCTO = pddmpindicador.ID_META_PRODUCTO 
	     	JOIN SPDD_PDD_META_RESULTADO metaresultado ON metaresultado.ID_META_RESULTADO = metaproducto.ID_META_RESULTADO 
	     	JOIN SPDD_PDD_NIVEL_ATRIBUTO nivelatributo ON nivelatributo.ID_ATRIBUTO = metaresultado.ID_PROY_ESTRATEGICO 
	     	JOIN SPDD_PDD_NIVEL nivel ON nivel.ID_PDD_NIVEL = nivelatributo.ID_PDD_NIVEL 
		     WHERE
		     	paindicadorhis.VIGENCIA = p_vigencia AND indicadorentidad.CODIGO_ENTIDAD = p_codigoEntidad
		     	AND nivel.ID_PLAN_DESARROLLO  = p_idPlanDesarrollo
        );


    /*Elimina todos los registros de la tabla SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG 
     * en los cuales el SPDD_PA_ACT_UBI_ETA_GRUPO_SEG no esté en los demás módulos de PA*/

     DELETE FROM SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG granua 
     WHERE granua.ID_ET_GRUPO IN (
     	SELECT etagrupo.ID_ET_GRUPO FROM SPDD_PA_ACT_UBI_ETA_GRUPO_SEG etagrupo 
     	WHERE etagrupo.ID_ET_GRUPO NOT IN (SELECT etagrupoact.ID_ET_GRUPO FROM SPDD_PA_ACT_UBI_ETARIO_GRUPO etagrupoact)
    );

   /*Elimina todos los registros de la tabla SPDD_PA_ACT_UBI_ETA_GRUPO_SEG que no estén en los demás módulos de PA*/

--     DELETE FROM SPDD_PA_ACT_UBI_ETA_GRUPO_SEG etagrupo 
  --   	WHERE etagrupo.ID_ET_GRUPO NOT IN (SELECT etagrupoact.ID_ET_GRUPO FROM SPDD_PA_ACT_UBI_ETARIO_GRUPO etagrupoact);

    /*Elimina todos los datos de SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG asociados al grupo etario grupo seg que no tengan seguimiento*/
     DELETE FROM SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG granua 
     WHERE granua.ID_ET_GRUPO IN (
     	SELECT etagrupo.ID_ET_GRUPO FROM SPDD_PA_ACT_UBI_ETA_GRUPO_SEG etagrupo 
     WHERE etagrupo.ID_UBI_ETARIO IN (
     	SELECT spaues.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO_SEG spaues 
     WHERE spaues.ID_UBI_ETARIO IN (
     	SELECT paactubietario.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO_SEG paactubietario
     	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
       AND paactubietario.ID_UBI_ETARIO NOT IN (SELECT pob.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_SEG_POB pob)
       AND paactubietario.ID_UBI_ETARIO NOT IN (SELECT m.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO m)
     )));

    /*Elimina todos los datos de SPDD_PA_ACT_UBI_ETA_GRUPO_SEG asociados al grupo etario seg que no tengan seguimiento*/
     DELETE FROM SPDD_PA_ACT_UBI_ETA_GRUPO_SEG etagrupo 
     WHERE etagrupo.ID_UBI_ETARIO IN (
     	SELECT spaues.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO_SEG spaues 
     WHERE spaues.ID_UBI_ETARIO IN (
     	SELECT paactubietario.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO_SEG paactubietario
     	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
       AND paactubietario.ID_UBI_ETARIO NOT IN (SELECT pob.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_SEG_POB pob)
       AND paactubietario.ID_UBI_ETARIO NOT IN (SELECT m.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO m)
     ));

    /*Elimina todos los datos de SPDD_PA_ACT_UBI_ETAR_ANUAL_SEG asociados al grupo etario seg que no tengan seguimiento*/
     DELETE FROM SPDD_PA_ACT_UBI_ETAR_ANUAL_SEG anual 
     WHERE anual.ID_UBI_ETARIO IN (
     	SELECT spaues.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO_SEG spaues 
     WHERE spaues.ID_UBI_ETARIO IN (
     	SELECT paactubietario.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO_SEG paactubietario
     	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
       AND paactubietario.ID_UBI_ETARIO NOT IN (SELECT pob.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_SEG_POB pob)
       AND paactubietario.ID_UBI_ETARIO NOT IN (SELECT m.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO m)
     ));

       /*Elimina todos los datos de SPDD_PA_ACT_UBI_ETARIO_SEG asociados al proyecto de inversión que no tengan seguimiento*/
     DELETE FROM SPDD_PA_ACT_UBI_ETARIO_SEG spaues 
     WHERE spaues.ID_UBI_ETARIO IN (
     	SELECT paactubietario.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO_SEG paactubietario
     	JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubietario.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
        JOIN spdd_bp_proy_inv_actividad       bpproyinvactividad ON paactividadasociada.id_actividad = bpproyinvactividad.id_actividad
        JOIN spdd_bp_proy_inv_producto        bpproyinvproducto ON bpproyinvactividad.id_producto = bpproyinvproducto.id_producto
        JOIN spdd_bp_proy_inv_meta_plan       bpproyinvmetaplan ON bpproyinvproducto.id_proy_meta_plan = bpproyinvmetaplan.id_proy_meta_plan
        JOIN spdd_bp_proy_inv_especif         bpproyinvespecif ON bpproyinvmetaplan.id_proy_obj_especif = bpproyinvespecif.id_proy_obj_especif
        JOIN spdd_bp_proyecto_inversion       bpproyectoinversion ON bpproyinvespecif.id_proy_inversion = bpproyectoinversion.id_proy_inversion
    WHERE
        bpproyectoinversion.id_proy_inversion = p_idproy_inversion
       AND paactubietario.ID_UBI_ETARIO NOT IN (SELECT pob.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_SEG_POB pob)
       AND paactubietario.ID_UBI_ETARIO NOT IN (SELECT m.ID_UBI_ETARIO FROM SPDD_PA_ACT_UBI_ETARIO m)
     );

    /*Elimina los datos de la tabla SPDD_PA_INCONSISTENCIA_HIS*/ 
    DELETE FROM SPDD_PA_INCONSISTENCIA_HIS painconsistenciahis
    WHERE
        painconsistenciahis.version = p_idplanificacion
        AND (painconsistenciahis.ID_PROY_INVERSION = p_idproy_inversion 
       			OR (painconsistenciahis.CODIGO_ENTIDAD = (SELECT W.CODIGO_ENTIDAD FROM SPDD_BP_PROYECTO_INVERSION W 
       													WHERE W.ID_PROY_INVERSION = p_idproy_inversion)
       				AND EXISTS (SELECT 1 FROM SPDD_PA_INCONSISTENCIA WHERE ID_PROY_INVERSION = p_idproy_inversion))
       		);

    /*Elimina los datos de la tabla SPDD_PA_PROY_INV_ASOCIADO_HIS*/ 
    DELETE FROM SPDD_PA_PROY_INV_ASOCIADO_HIS paproyinvasociadohis
    WHERE
        paproyinvasociadohis.APERTURA = p_idplanificacion
        AND paproyinvasociadohis.ID_PROY_INVERSION = p_idproy_inversion;

    FOR icc IN c_pa_actividad_asociada LOOP 
	    SELECT COUNT(*) INTO v_count_actividad_his FROM spdd_pa_actividad_asociada_his
	    WHERE id_pa_actividad = icc.id_pa_actividad AND VERSION = p_idplanificacion;

	    IF v_count_actividad_his = 0 THEN
	    	INSERT INTO spdd_pa_actividad_asociada_his (
		        id_pa_actividad,
		        id_ls_tipo_progr,
		        id_ls_tipo_anua,
		        id_ls_poblacion,
		        ponderacion,
		        id_proy_linea,
		        id_proy_pmr,
		        id_actividad,
		        observaciones,
		        id_ls_estado,
		        id_proy_inv_ind,
		        version,
		        id_ls_etapa,
		        justificacion
		    ) VALUES (
		        icc.id_pa_actividad,
		        icc.id_ls_tipo_progr,
		        icc.id_ls_tipo_anua,
		        icc.id_ls_poblacion,
		        icc.ponderacion,
		        icc.id_proy_linea,
		        icc.id_proy_pmr,
		        icc.id_actividad,
		        icc.observaciones,
		        icc.id_ls_estado,
		        icc.id_proy_inv_ind,
		        p_idplanificacion,
		        p_idlsetapa,
		        icc.justificacion
		    );
	    ELSE 
	    	UPDATE SPDD_PA_ACTIVIDAD_ASOCIADA_HIS
			SET ID_LS_TIPO_PROGR=icc.id_ls_tipo_progr, ID_LS_TIPO_ANUA=icc.id_ls_tipo_anua, ID_LS_POBLACION=icc.id_ls_poblacion, 
			PONDERACION=icc.ponderacion, ID_PROY_LINEA=icc.id_proy_linea, ID_PROY_PMR=icc.id_proy_pmr, ID_ACTIVIDAD=icc.id_actividad, 
			OBSERVACIONES=icc.observaciones, ID_LS_ESTADO=icc.id_ls_estado, ID_PROY_INV_IND=icc.id_proy_inv_ind, 
			ID_LS_ETAPA=p_idlsetapa, JUSTIFICACION=icc.justificacion
			WHERE ID_PA_ACTIVIDAD=icc.id_pa_actividad AND VERSION=p_idplanificacion;

	    END IF;

    END LOOP;

   	FOR icc IN c_pa_proy_inv_asociado LOOP
	   	SELECT COUNT(*) INTO v_count_proyinvasociado_his FROM SPDD_PA_PROY_INV_ASOCIADO_HIS
	    WHERE ID_PA_PROY_INV = icc.ID_PA_PROY_INV AND APERTURA = p_idplanificacion;
   		IF v_count_proyinvasociado_his = 0 THEN
   			INSERT INTO SPDD_PA_PROY_INV_ASOCIADO_HIS(
   				ID_PA_PROY_INV,
   				VERSION,
   				PONDERACION,
   				CODIGO,
   				ID_PROY_INVERSION,
   				SUM_POND,
   				CODIGO_ENTIDAD,
   				ID_PLAN_DESARROLLO,
   				ID_PLAN_LOCAL,
   				APERTURA,
   				VERSION_SEGUIMIENTO
   			) VALUES(
   				icc.ID_PA_PROY_INV,
   				icc.VERSION,
   				icc.PONDERACION,
   				icc.CODIGO,
   				icc.ID_PROY_INVERSION,
   				icc.SUM_POND,
   				icc.CODIGO_ENTIDAD,
   				icc.ID_PLAN_DESARROLLO,
   				icc.ID_PLAN_LOCAL,
   				p_idplanificacion,
   				icc.VERSION_SEGUIMIENTO
   			);
   		ELSE
   			UPDATE SPDD_PA_PROY_INV_ASOCIADO_HIS SET 
   			VERSION = icc.VERSION, VERSION_SEGUIMIENTO = icc.VERSION_SEGUIMIENTO, PONDERACION = icc.PONDERACION, CODIGO = icc.CODIGO, ID_PROY_INVERSION = icc.ID_PROY_INVERSION,
   			SUM_POND = icc.SUM_POND, CODIGO_ENTIDAD = icc.CODIGO_ENTIDAD,  ID_PLAN_DESARROLLO = icc.ID_PLAN_DESARROLLO,
   			ID_PLAN_LOCAL = icc.ID_PLAN_LOCAL
   			WHERE ID_PA_PROY_INV = icc.ID_PA_PROY_INV AND APERTURA = p_idplanificacion;
   		END IF;
   	END LOOP;


    FOR icc IN c_pa_act_ubicacion LOOP 
    SELECT COUNT(*) INTO v_count_ubicacion_his FROM spdd_pa_act_ubicacion_his 
    WHERE id_pa_ubicacion = icc.id_pa_ubicacion AND VERSION = p_idplanificacion;
    IF v_count_ubicacion_his = 0 THEN
    INSERT INTO spdd_pa_act_ubicacion_his (
        id_pa_ubicacion,
        cod_tematica,
        cod_limit,
        denominacion,
        id_pa_actividad,
        id_meta_plan,
        nombre,
        direccion,
        id_ubic_copia,
        version,
        id_ls_etapa,
        aplica_tema,
        meta_plan,
        VERSION_ACT,
        ESTADO,
        usuario
    ) VALUES (
        icc.id_pa_ubicacion,
        icc.cod_tematica,
        icc.cod_limit,
        icc.denominacion,
        icc.id_pa_actividad,
        icc.id_meta_plan,
        icc.nombre,
        icc.direccion,
        icc.id_ubic_copia,
        p_idplanificacion,
        p_idlsetapa,
        icc.aplica_tema,
        icc.meta_plan,
        p_idplanificacion,
        icc.ESTADO,
        icc.usuario
    );
    ELSE 
    	UPDATE SPDD_PA_ACT_UBICACION_HIS
		SET COD_TEMATICA=icc.cod_tematica, COD_LIMIT=icc.cod_limit, DENOMINACION=icc.denominacion, 
		ID_PA_ACTIVIDAD=icc.id_pa_actividad, ID_META_PLAN=icc.id_meta_plan, NOMBRE=icc.nombre, 
		DIRECCION=icc.direccion, ID_UBIC_COPIA=icc.id_ubic_copia, ID_LS_ETAPA=p_idlsetapa, 
		APLICA_TEMA=icc.aplica_tema, META_PLAN=icc.meta_plan, ESTADO=icc.ESTADO, USUARIO=icc.usuario, 
		VERSION_ACT = p_idplanificacion
		WHERE ID_PA_UBICACION=icc.id_pa_ubicacion AND VERSION=p_idplanificacion;

    END IF;

    END LOOP;

    FOR icc IN c_pa_act_ubi_desagrega_anua LOOP INSERT INTO spdd_pa_act_ubi_desag_anua_his (
        id_desagrega,
        vigencia,
        id_pa_ubicacion,
        vig_origen,
        version,
        id_ls_etapa,
        VERSION_UBI
    ) VALUES (
        icc.id_desagrega,
        icc.vigencia,
        icc.id_pa_ubicacion,
        icc.vig_origen,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_desagregacion LOOP INSERT INTO spdd_pa_act_ubi_desagregac_his (
        id_desagrega_anua,
        vigencia,
        magnitud,
        recursos,
        id_desagrega,
        version,
        id_ls_etapa,
        VERSION_DESAG_ANUA
    ) VALUES (
        icc.id_desagrega_anua,
        icc.vigencia,
        icc.magnitud,
        icc.recursos,
        icc.id_desagrega,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_equipamento LOOP INSERT INTO SPDD_PA_ACT_UBI_EQUIPAMENT_HIS (
        ID_UBI_EQUIP,
        ID_EQUIPAMENTO,
        DESCRIPCION,
        ID_PA_UBICACION,
        version,
        id_ls_etapa,
        VERSION_UBI
    ) VALUES (
        icc.ID_UBI_EQUIP,
        icc.ID_EQUIPAMENTO,
        icc.DESCRIPCION,
        icc.ID_PA_UBICACION,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_etario LOOP 
	    SELECT COUNT (*) INTO v_count_ubi_etario_his FROM SPDD_PA_ACT_UBI_ETARIO_HIS
	    WHERE ID_UBI_ETARIO = icc.ID_UBI_ETARIO AND VERSION =p_idplanificacion; 

	    IF v_count_ubi_etario_his = 0 THEN
		    INSERT INTO SPDD_PA_ACT_UBI_ETARIO_HIS (
		        ID_UBI_ETARIO,
		        MAGNITUD,
		        ID_PA_UBICACION,
		        ID_POBLACION,
		        version,
		        id_ls_etapa,
		        VERSION_UBI
		    ) VALUES (
		        icc.ID_UBI_ETARIO,
		        icc.MAGNITUD,
		        icc.ID_PA_UBICACION,
		        icc.ID_POBLACION,
		        p_idplanificacion,
		        p_idlsetapa,
		        p_idplanificacion
		    );
	    ELSE
	    	UPDATE SPDD_PA_ACT_UBI_ETARIO_HIS SET MAGNITUD = icc.MAGNITUD,
	    	ID_PA_UBICACION = icc.ID_PA_UBICACION, ID_POBLACION = icc.ID_POBLACION,
	    	id_ls_etapa = p_idlsetapa, VERSION_UBI = p_idplanificacion
	    	WHERE ID_UBI_ETARIO = icc.ID_UBI_ETARIO AND VERSION = p_idplanificacion;
	    END IF;

    END LOOP;

    FOR icc IN c_pa_act_ubi_eta_grupo LOOP INSERT INTO SPDD_PA_ACT_UBI_ETARI_GRPO_HIS (
        ID_ET_GRUPO,
        ID_UBI_ETARIO,
        ID_ETNICO,
        version,
        id_ls_etapa,
        VERSION_UBI_ETARIO
    ) VALUES (
        icc.ID_ET_GRUPO,
        icc.ID_UBI_ETARIO,
        icc.ID_ETNICO,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_etar_anual LOOP INSERT INTO SPDD_PA_ACT_UBI_ETARIO_ANU_HIS (
        ID_ET_ANUAL,
        MAGNITUD,
        VIGENCIA,
        ID_UBI_ETARIO,
        ID_LS_TIPOLOGIA,
        version,
        id_ls_etapa,
        VERSION_UBI_ETARIO
    ) VALUES (
        icc.ID_ET_ANUAL,
        icc.MAGNITUD,
        icc.VIGENCIA,
        icc.ID_UBI_ETARIO,
        icc.ID_LS_TIPOLOGIA,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_et_gr_anua LOOP INSERT INTO SPDD_PA_ACT_UBI_ET_GR_ANUA_HIS (
        ID_UBI_GR_ANUAL,
        VIGENCIA,
        MAGNITUD,
        ID_ET_GRUPO,
        version,
        id_ls_etapa,
        VERSION_UBI_ET_GR_ANUA
    ) VALUES (
        icc.ID_UBI_GR_ANUAL,
        icc.VIGENCIA,
        icc.MAGNITUD,
        icc.ID_ET_GRUPO,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_politica LOOP INSERT INTO SPDD_PA_ACT_UBI_POLITICA_HIS (
        ID_UBI_POL,
        ID_PROY_POLITICA,
        ID_PA_UBICACION,
        version,
        id_ls_etapa,
        VERSION_UBI
    ) VALUES (
        icc.ID_UBI_POL,
        icc.ID_PROY_POLITICA,
        icc.ID_PA_UBICACION,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_pot_obra LOOP INSERT INTO SPDD_PA_ACT_UBI_POT_OBRA_HIS (
        ID_UBI_OBRA,
        ID_PA_UBICACION,
        ID_PI_OBRA_POT,
        version,
        id_ls_etapa,
        VERSION_UBI
    ) VALUES (
        icc.ID_UBI_OBRA,
        icc.ID_PA_UBICACION,
        icc.ID_PI_OBRA_POT,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_pot_obra_ins LOOP INSERT INTO SPDD_PA_ACT_UBI_PO_OBR_INS_HIS (
        ID_POT_INSTR,
        ID_UBI_OBRA,
        ID_PROYECTO_INSTRUMENTO,
        version,
        id_ls_etapa,
        VERSION_POT
    ) VALUES (
        icc.ID_POT_INSTR,
        icc.ID_UBI_OBRA,
        icc.ID_PROYECTO_INSTRUMENTO,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_act_ubi_transv LOOP INSERT INTO SPDD_PA_ACT_UBI_TRANSV_HIS (
        ID_UBI_TRANSV,
        ID_PA_UBICACION,
        ID_SUBTEMA,
        version,
        id_ls_etapa,
        VERSION_UBI
    ) VALUES (
        icc.ID_UBI_TRANSV,
        icc.ID_PA_UBICACION,
        icc.ID_SUBTEMA,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_cronograma LOOP INSERT INTO SPDD_PA_CRONOGRAMA_HIS (
        ID_PA_CRONOGRAMA,
        VIGENCIA,
        SUM_POND,
        ID_PROY_INVERSION,
        version,
        id_ls_etapa
    ) VALUES (
        icc.ID_PA_CRONOGRAMA,
        icc.VIGENCIA,
        icc.SUM_POND,
        icc.ID_PROY_INVERSION,
        p_idplanificacion,
        p_idlsetapa
    );

    END LOOP;

    FOR icc IN c_pa_cronograma_tarea LOOP INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_HIS (
        ID_TAREA,
        CODIGO,
        ID_PA_CRONOGRAMA,
        ID_TAREA_PADRE,
        PONDERACION,
        ID_LS_TIPO_TAREA,
        HITO,
        DESCRIPCION,
        ID_LS_ESTADO_TAREA,
        LOGRO,
        version,
        id_ls_etapa,
        VERSION_CRONO,
        VERSION_TAREA
    ) VALUES (
        icc.ID_TAREA,
        icc.CODIGO,
        icc.ID_PA_CRONOGRAMA,
        icc.ID_TAREA_PADRE,
        icc.PONDERACION,
        icc.ID_LS_TIPO_TAREA,
        icc.HITO,
        icc.DESCRIPCION,
        icc.ID_LS_ESTADO_TAREA,
        icc.LOGRO,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_cronograma_programa LOOP INSERT INTO SPDD_PA_CRONOGRAMA_PROGAMA_HIS (
        ID_PROGRAMACION,
        MES,
        VIGENCIA,
        VALOR,
        ID_TAREA,
        version,
        id_ls_etapa,
        VERSION_TAREA
    ) VALUES (
        icc.ID_PROGRAMACION,
        icc.MES,
        icc.VIGENCIA,
        icc.VALOR,
        icc.ID_TAREA,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_cronograma_tarea_act LOOP INSERT INTO SPDD_PA_CRONOGRA_TAREA_ACT_HIS (
        ID_PA_TAREA_ACT,
        ID_TAREA,
        ID_ACTIVIDAD,
        version,
        id_ls_etapa,
        VERSION_TAREA
    ) VALUES (
        icc.ID_PA_TAREA_ACT,
        icc.ID_TAREA,
        icc.ID_ACTIVIDAD,
        p_idplanificacion,
        p_idlsetapa,
        p_idplanificacion
    );

    END LOOP;

    FOR icc IN c_pa_indicador LOOP INSERT INTO SPDD_PA_INDICADOR_HIS (
   		ID_PA_INDICADOR,
  		ID_MP_IND_ENTIDAD,
  		VIGENCIA,
  		MAGNITUD,
  		ID_LS_ESTADO_PA,
  		ID_LS_TIPO_ANUALIZA,
  		FECHA_LB,
  		version,
        id_ls_etapa,
        YEAR_LB,
        FECHA_MODIFICADA,
        OBSERVACIONES
  	) VALUES(
  		icc.ID_PA_INDICADOR,
  		icc.ID_MP_IND_ENTIDAD,
  		icc.VIGENCIA,
  		icc.MAGNITUD,
  		icc.ID_LS_ESTADO_PA,
  		icc.ID_LS_TIPO_ANUALIZA,
  		icc.FECHA_LB,
        p_idplanificacion,
        p_idlsetapa,
        icc.YEAR_LB,
        icc.FECHA_MODIFICADA,
        icc.OBSERVACIONES
  	);

    END LOOP;

    FOR icc IN c_pa_indicador_anualiza LOOP INSERT INTO SPDD_PA_INDICADOR_ANUALIZA_HIS (
   		ID_ANUALIZA_IND,
  		MAGNITUD,
  		VIGENCIA,
  		ID_PA_INDICADOR,
  		version,
        id_ls_etapa,
        VERSION_INDICADOR
  	) VALUES(
  		icc.ID_ANUALIZA_IND,
  		icc.MAGNITUD,
  		icc.VIGENCIA,
  		icc.ID_PA_INDICADOR,
        p_idplanificacion,
        p_idlsetapa,
  	    p_idplanificacion
  	);

    END LOOP;

    FOR icc IN c_pa_inconsistencia LOOP INSERT INTO SPDD_PA_INCONSISTENCIA_HIS (
   		ID_INCONSISTENCIA,
  		MODULO,
  		SUBMODULO,
  		TIPO,
  		BLOQUEANTE,
  		CONSECUTIVO,
  		DESCRIPCION,
  		ID_LS_ESTADO_INC,
  		JUSTIFICACION,
  		VIGENCIA,
  		ID_PROY_INVERSION,
  		MOMENTO,
  		version,
        id_ls_etapa,
        ID_PDD,
        CODIGO_ENTIDAD
  	) VALUES(
  		icc.ID_INCONSISTENCIA,
  		icc.MODULO,
  		icc.SUBMODULO,
  		icc.TIPO,
  		icc.BLOQUEANTE,
  		icc.CONSECUTIVO,
  		icc.DESCRIPCION,
  		icc.ID_LS_ESTADO_INC,
  		icc.JUSTIFICACION,
  		icc.VIGENCIA,
  		icc.ID_PROY_INVERSION,
  		icc.MOMENTO,
        p_idplanificacion,
        p_idlsetapa,
        icc.ID_PDD,
        icc.CODIGO_ENTIDAD
  	);

    END LOOP;

   	DELETE SPDD_PA_INCONSISTENCIA
        WHERE ID_PROY_INVERSION = p_idproy_inversion
       OR CODIGO_ENTIDAD = (SELECT W.CODIGO_ENTIDAD FROM SPDD_BP_PROYECTO_INVERSION W 
      											WHERE W.ID_PROY_INVERSION = p_idproy_inversion);

    FOR iccrp IN c_pa_crp LOOP 
    	SELECT COUNT(*) INTO v_count_crp_his FROM SPDD_PA_CRP_HIS WHERE ID_CRP = iccrp.ID_CRP AND VERSION = p_idplanificacion;
    	IF v_count_crp_his = 0 THEN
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
		        p_idplanificacion,
		        p_idlsetapa
		  	);
		  ELSE
		  	UPDATE SPDD_PA_CRP_HIS SET
		  	NO_CRP = iccrp.NO_CRP, FECHA_REGISTRO = iccrp.FECHA_REGISTRO, BENEFICIARIO = iccrp.BENEFICIARIO,
		  	COMPROMISO = iccrp.COMPROMISO, OBJETO = iccrp.OBJETO, ANULACIONES = iccrp.ANULACIONES,
		  	AJUSTES = iccrp.AJUSTES, VALOR_NETO = iccrp.VALOR_NETO, VALOR_GIROS = iccrp.VALOR_GIROS,
		  	ID_PROY_INVERSION = iccrp.ID_PROY_INVERSION, VIGENCIA = iccrp.VIGENCIA, UNIDAD = iccrp.UNIDAD,
		  	FECHA_DESDE = iccrp.FECHA_DESDE, FECHA_HASTA = iccrp.FECHA_HASTA, FECHA_CORTE = iccrp.FECHA_CORTE,
		  	CODPROYECTO = iccrp.CODPROYECTO, DESCRIPCION = iccrp.DESCRIPCION, NO_CDP = iccrp.NO_CDP,
		  	TIPO_COMPROMISO = iccrp.TIPO_COMPROMISO, DESC_COMPROMISO = iccrp.DESC_COMPROMISO, FECHA_INICIAL = iccrp.FECHA_INICIAL,
		  	VALOR = iccrp.VALOR, COMPSIN_GIRO = iccrp.COMPSIN_GIRO, MODALIDAD_SELECCION = iccrp.MODALIDAD_SELECCION,
		  	ESTADO = iccrp.ESTADO, FECHA_SUBSCRIPCION = iccrp.FECHA_SUBSCRIPCION, FECHA_ACTA_INICIO = iccrp.FECHA_ACTA_INICIO,
		  	PLAZO = iccrp.PLAZO, OBSERVACIONES = iccrp.OBSERVACIONES, PORC_PAGOS = iccrp.PORC_PAGOS,
		  	CODIGO_ENTIDAD = iccrp.CODIGO_ENTIDAD, ID_ARCHIVO = iccrp.ID_ARCHIVO
		  	WHERE ID_CRP = iccrp.ID_CRP AND VERSION = p_idplanificacion;
		  END IF;

    END LOOP;


   --INSERT PARA LAS NUEVAS TABLAS DE SEGUIMIENTO
   SELECT plan.id_ls_proceso INTO v_proceso_planificacion FROM SPDD_PA_AFS_PLANIFICACION plan
   INNER JOIN SPDD_PA_AFS_PLAN_APERTURA ape ON ape.ID_PLANIFICACION = plan.ID_PLANIFICACION 
   WHERE ape.ID_APERTURA = p_idplanificacion;

  SELECT VALOR INTO v_regla_negocio_actualizacion FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PA_AFS_PLANIFICACION_ACTUALIZACION';

 	--Se realiza seguimiento para las planificaciones de actualización
   IF v_proceso_planificacion = v_regla_negocio_actualizacion THEN
   		UPDATE SPDD_PA_PROY_INV_ASOCIADO SET VERSION_SEGUIMIENTO = VERSION WHERE ID_PROY_INVERSION = p_idproy_inversion;
   		FOR icc IN c_pa_act_ubi_etario LOOP 

		   SELECT COUNT(*) INTO v_count_ubi_etario_seg FROM SPDD_PA_ACT_UBI_ETARIO_SEG WHERE ID_UBI_ETARIO = icc.ID_UBI_ETARIO
		  	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_ubi_etario_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_ACT_UBI_ETARIO_SEG (
			   		ID_UBI_ETARIO,
			  		MAGNITUD,
			  		ID_PA_UBICACION,
			  		ID_POBLACION,
		            VERSION
			  	) VALUES(
			  		icc.ID_UBI_ETARIO,
			  		icc.MAGNITUD,
			  		icc.ID_PA_UBICACION,
			  		icc.ID_POBLACION,
			  	    p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_ACT_UBI_ETARIO_SEG SET
		   		    MAGNITUD = icc.MAGNITUD, ID_PA_UBICACION = icc.ID_PA_UBICACION, ID_POBLACION = icc.ID_POBLACION
		   		WHERE ID_UBI_ETARIO = icc.ID_UBI_ETARIO AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;

	   FOR icc IN c_pa_act_ubi_eta_grupo LOOP 

		   SELECT COUNT(*) INTO v_count_ubi_eta_grupo_seg FROM SPDD_PA_ACT_UBI_ETA_GRUPO_SEG WHERE ID_ET_GRUPO = icc.ID_ET_GRUPO
		  	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_ubi_eta_grupo_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_ACT_UBI_ETA_GRUPO_SEG (
			   		ID_ET_GRUPO,
			  		ID_UBI_ETARIO,
			  		ID_ETNICO,
			   	    VERSION,
			   	    VERSION_ETARIO_SEG
			  	) VALUES(
			  		icc.ID_ET_GRUPO,
			  		icc.ID_UBI_ETARIO,
			  		icc.ID_ETNICO,
			  	    p_idplanificacion,
			  	    p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_ACT_UBI_ETA_GRUPO_SEG SET
		   		ID_UBI_ETARIO = icc.ID_UBI_ETARIO, ID_ETNICO = icc.ID_ETNICO
		   		WHERE ID_ET_GRUPO = icc.ID_ET_GRUPO AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;

	  FOR icc IN c_pa_act_ubi_et_gr_anua LOOP 

		   SELECT COUNT(*) INTO v_count_ubi_et_gr_anua_seg FROM SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG WHERE ID_UBI_GR_ANUAL = icc.ID_UBI_GR_ANUAL
		  	AND VERSION = p_idplanificacion AND VIGENCIA = icc.VIGENCIA;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_ubi_et_gr_anua_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG (
			   		ID_UBI_GR_ANUAL,
			  		VIGENCIA,
			  		MAGNITUD,
			  		ID_ET_GRUPO,
			   	    VERSION,
			   	    VERSION_ETAGRUPO_SEG
			  	) VALUES(
			  		icc.ID_UBI_GR_ANUAL,
			  		icc.VIGENCIA,
			  		icc.MAGNITUD,
			  		icc.ID_ET_GRUPO,
			  	    p_idplanificacion,
			  	    p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_ACT_UBI_ET_GR_ANUA_SEG SET
		   		MAGNITUD = icc.MAGNITUD, ID_ET_GRUPO = icc.ID_ET_GRUPO
		   		WHERE ID_UBI_GR_ANUAL = icc.ID_UBI_GR_ANUAL AND VERSION = p_idplanificacion AND VIGENCIA = icc.VIGENCIA;
		   END IF;
	   END LOOP;


	   FOR icc IN c_pa_act_ubi_etar_anual LOOP 

		   SELECT COUNT(*) INTO v_count_ubi_etar_anual_seg FROM SPDD_PA_ACT_UBI_ETAR_ANUAL_SEG WHERE ID_ET_ANUAL = icc.ID_ET_ANUAL
		  	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_ubi_etar_anual_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_ACT_UBI_ETAR_ANUAL_SEG (
			   		ID_ET_ANUAL,
			  		ID_LS_TIPOLOGIA,
			  		ID_UBI_ETARIO,
			  		MAGNITUD,
			  		VIGENCIA,
			   	    VERSION,
			   	    VERSION_ETARIO_SEG
			  	) VALUES(
			  		icc.ID_ET_ANUAL,
			  		icc.ID_LS_TIPOLOGIA,
			  		icc.ID_UBI_ETARIO,
			  		icc.MAGNITUD,
			  		icc.VIGENCIA,
			  	    p_idplanificacion,
			  	    p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_ACT_UBI_ETAR_ANUAL_SEG SET
		   		ID_LS_TIPOLOGIA = icc.ID_LS_TIPOLOGIA, ID_UBI_ETARIO = icc.ID_UBI_ETARIO, 
		   		MAGNITUD = icc.MAGNITUD, VIGENCIA = icc.VIGENCIA
		   		WHERE ID_ET_ANUAL = icc.ID_ET_ANUAL AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;


	  FOR icc IN c_pa_act_ubi_desagrega_anua LOOP 
	  	  SELECT COUNT(*) INTO v_count_ubi_desag_anua_seg FROM spdd_pa_act_ubi_desag_anua_seg WHERE id_desagrega = icc.id_desagrega
	  	 	AND VERSION = p_idplanificacion;
		  IF v_count_ubi_desag_anua_seg = 0 THEN
			  	INSERT INTO spdd_pa_act_ubi_desag_anua_seg (
			        id_desagrega,
			        vigencia,
			        id_pa_ubicacion,
			        vig_origen,
			  	    VERSION
			    ) VALUES (
			        icc.id_desagrega,
			        icc.vigencia,
			        icc.id_pa_ubicacion,
			        icc.vig_origen,
			        p_idplanificacion
			    );
		  ELSE
		   		UPDATE spdd_pa_act_ubi_desag_anua_seg SET
		   		vigencia = icc.vigencia, id_pa_ubicacion = icc.id_pa_ubicacion, 
		   		vig_origen = icc.vig_origen
		   		WHERE id_desagrega = icc.id_desagrega AND VERSION = p_idplanificacion;
		  END IF;

	   END LOOP;

	    FOR icc IN c_pa_act_ubi_desagregacion LOOP 
	    	SELECT COUNT(*) INTO v_count_ubi_desagregac_seg FROM spdd_pa_act_ubi_desagregac_seg WHERE ID_DESAGREGA_ANUA = icc.ID_DESAGREGA_ANUA
	    		AND VERSION = p_idplanificacion;
	    	IF v_count_ubi_desagregac_seg = 0 THEN
	    		INSERT INTO spdd_pa_act_ubi_desagregac_seg (
			        id_desagrega_anua,
			        vigencia,
			        magnitud,
			        recursos,
			        id_desagrega,
	    		    VERSION,
	    		    VERSION_DESGANUA_SEG
			    ) VALUES (
			        icc.id_desagrega_anua,
			        icc.vigencia,
			        icc.magnitud,
			        icc.recursos,
			        icc.id_desagrega,
			        p_idplanificacion,
			        p_idplanificacion
			    );
	    	ELSE
	    		UPDATE spdd_pa_act_ubi_desagregac_seg SET
		   		vigencia = icc.vigencia, magnitud = icc.magnitud, recursos = icc.recursos,
		   		id_desagrega = icc.id_desagrega
		   		WHERE id_desagrega_anua = icc.id_desagrega_anua AND VERSION = p_idplanificacion;
	    	END IF;

	    END LOOP;


	   FOR icc IN c_pa_cronograma LOOP 

		   SELECT COUNT(*) INTO v_count_cronograma_seg FROM SPDD_PA_CRONOGRAMA_SEG WHERE ID_PA_CRONOGRAMA = icc.ID_PA_CRONOGRAMA
		  	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_cronograma_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_CRONOGRAMA_SEG (
			   		ID_PA_CRONOGRAMA,
			  		VIGENCIA,
			  		SUM_POND,
			  		ID_PROY_INVERSION,
			   	    VERSION
			  	) VALUES(
			  		icc.ID_PA_CRONOGRAMA,
			  		icc.VIGENCIA,
			  		icc.SUM_POND,
			  		icc.ID_PROY_INVERSION,
	                p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_CRONOGRAMA_SEG SET
		   		VIGENCIA = icc.VIGENCIA, SUM_POND = icc.SUM_POND, 
		   		ID_PROY_INVERSION = icc.ID_PROY_INVERSION
		   		WHERE ID_PA_CRONOGRAMA = icc.ID_PA_CRONOGRAMA AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;

	  FOR icc IN c_pa_cronograma_tarea LOOP 

		   SELECT COUNT(*) INTO v_count_cronograma_tarea_seg FROM SPDD_PA_CRONOGRAMA_TAREA_SEG WHERE ID_TAREA = icc.ID_TAREA
		  	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_cronograma_tarea_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_SEG (
			   		ID_TAREA,
			  		CODIGO,
			  		ID_PA_CRONOGRAMA,
			  		ID_TAREA_PADRE,
			  		PONDERACION,
			  		ID_LS_TIPO_TAREA,
			  		HITO,
			  		DESCRIPCION,
			  		ID_LS_ESTADO_TAREA,
			  		LOGRO,
			  		ACTIVIDAD,
			   	    VERSION,
			   	    VERSION_CRONO_SEG,
			   	    VERSION_TAREAPADRE_SEG
			  	) VALUES(
			  		icc.ID_TAREA,
			  		icc.CODIGO,
			  		icc.ID_PA_CRONOGRAMA,
			  		icc.ID_TAREA_PADRE,
			  		icc.PONDERACION,
			  		icc.ID_LS_TIPO_TAREA,
			  		icc.HITO,
			  		icc.DESCRIPCION,
			  		icc.ID_LS_ESTADO_TAREA,
			  		icc.LOGRO,
			  		icc.ACTIVIDAD,
			  	    p_idplanificacion,
			  	    p_idplanificacion,
			  	    p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_CRONOGRAMA_TAREA_SEG SET
	                CODIGO = icc.CODIGO, ID_PA_CRONOGRAMA = icc.ID_PA_CRONOGRAMA,
	                ID_TAREA_PADRE = icc.ID_TAREA_PADRE, ID_LS_TIPO_TAREA = icc.ID_LS_TIPO_TAREA,
	                HITO = icc.HITO, DESCRIPCION = icc.DESCRIPCION, PONDERACION = icc.PONDERACION,
	                ID_LS_ESTADO_TAREA = icc.ID_LS_ESTADO_TAREA, LOGRO = icc.LOGRO, ACTIVIDAD = icc.ACTIVIDAD
		   		WHERE ID_TAREA = icc.ID_TAREA AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;


	   FOR icc IN c_pa_cronograma_programa LOOP 

		   SELECT COUNT(*) INTO v_count_cronograma_program_seg FROM SPDD_PA_CRONOGRAMA_PROGRAM_SEG WHERE ID_PROGRAMACION = icc.ID_PROGRAMACION
		  	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_cronograma_program_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_CRONOGRAMA_PROGRAM_SEG (
			   		ID_PROGRAMACION,
			  		MES,
			  		VIGENCIA,
			  		VALOR,
			  		ID_TAREA,
			   	    VERSION,
			   	    VERSION_CRONOTAREA_SEG
			  	) VALUES(
			  		icc.ID_PROGRAMACION,
			  		icc.MES,
			  		icc.VIGENCIA,
			  		icc.VALOR,
			  		icc.ID_TAREA,
			  	    p_idplanificacion,
			  	    p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_CRONOGRAMA_PROGRAM_SEG SET
	                MES = icc.MES, VIGENCIA = icc.VIGENCIA,
	                VALOR = icc.VALOR, ID_TAREA = icc.ID_TAREA
		   		WHERE ID_PROGRAMACION = icc.ID_PROGRAMACION AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;

	   FOR icc IN c_pa_cronograma_tarea_act LOOP

	       SELECT COUNT(*) INTO v_count_crono_tarea_act_seg FROM SPDD_PA_CRONO_TAREA_ACT_SEG WHERE ID_PA_TAREA_ACT = icc.ID_PA_TAREA_ACT
	      	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_crono_tarea_act_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_CRONO_TAREA_ACT_SEG (
			   		ID_PA_TAREA_ACT,
			  		ID_TAREA,
			  		ID_ACTIVIDAD,
			   	    VERSION,
			   	    VERSION_CRONOTAREA_SEG
			  	) VALUES(
			  		icc.ID_PA_TAREA_ACT,
			  		icc.ID_TAREA,
			  		icc.ID_ACTIVIDAD,
			  	    p_idplanificacion,
			  	    p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_CRONO_TAREA_ACT_SEG SET
		   		ID_TAREA = icc.ID_TAREA, 
		   		ID_ACTIVIDAD = icc.ID_ACTIVIDAD
		   		WHERE ID_PA_TAREA_ACT = icc.ID_PA_TAREA_ACT AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;

	   FOR icc IN c_pa_indicador LOOP 

		   SELECT COUNT(*) INTO v_count_indicador_seg FROM SPDD_PA_INDICADOR_SEG WHERE ID_PA_INDICADOR = icc.ID_PA_INDICADOR
		  	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_indicador_seg = 0 THEN 
			   	INSERT INTO SPDD_PA_INDICADOR_SEG (
			   		ID_PA_INDICADOR,
			  		ID_MP_IND_ENTIDAD,
			  		VIGENCIA,
			  		MAGNITUD,
			  		ID_LS_ESTADO_PA,
			  		ID_LS_TIPO_ANUALIZA,
			  		FECHA_LB,
			  		YEAR_LB,
			  		FECHA_MODIFICADA,
			  		OBSERVACIONES,
			   	    VERSION
			  	) VALUES(
			  		icc.ID_PA_INDICADOR,
			  		icc.ID_MP_IND_ENTIDAD,
			  		icc.VIGENCIA,
			  		icc.MAGNITUD,
			  		icc.ID_LS_ESTADO_PA,
			  		icc.ID_LS_TIPO_ANUALIZA,
			  		icc.FECHA_LB,
			  		icc.YEAR_LB,
			  		icc.FECHA_MODIFICADA,
			  		icc.OBSERVACIONES,
			  	    p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_INDICADOR_SEG SET
	                ID_MP_IND_ENTIDAD = icc.ID_MP_IND_ENTIDAD, VIGENCIA = icc.VIGENCIA,
	                MAGNITUD = icc.MAGNITUD, ID_LS_ESTADO_PA = icc.ID_LS_ESTADO_PA,
	                ID_LS_TIPO_ANUALIZA = icc.ID_LS_TIPO_ANUALIZA, FECHA_LB = icc.FECHA_LB,
	                FECHA_MODIFICADA = icc.FECHA_MODIFICADA, OBSERVACIONES = icc.OBSERVACIONES
		   		WHERE ID_PA_INDICADOR = icc.ID_PA_INDICADOR AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;

	  DELETE FROM SPDD_PA_INDICADOR_ANUALIZA_SEG
		WHERE ID_PA_INDICADOR IN (SELECT
		     	paindicador.ID_PA_INDICADOR 
		     FROM
		     	SPDD_PA_INDICADOR_ANUALIZA paindicadoranualiza 
		     	JOIN SPDD_PA_INDICADOR paindicador ON paindicadoranualiza.ID_PA_INDICADOR = paindicador.ID_PA_INDICADOR 
		     	JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD indicadorentidad ON indicadorentidad.ID_MP_IND_ENTIDAD  = paindicador.ID_MP_IND_ENTIDAD
		     	JOIN SPDD_PDD_MP_INDICADOR pddmpindicador ON pddmpindicador.ID_META_PROD_IND = indicadorentidad.ID_META_PROD_IND 
		     	JOIN SPDD_PDD_META_PRODUCTO metaproducto ON metaproducto.ID_META_PRODUCTO = pddmpindicador.ID_META_PRODUCTO 
		     	JOIN SPDD_PDD_META_RESULTADO metaresultado ON metaresultado.ID_META_RESULTADO = metaproducto.ID_META_RESULTADO 
		     	JOIN SPDD_PDD_NIVEL_ATRIBUTO nivelatributo ON nivelatributo.ID_ATRIBUTO = metaresultado.ID_PROY_ESTRATEGICO 
		     	JOIN SPDD_PDD_NIVEL nivel ON nivel.ID_PDD_NIVEL = nivelatributo.ID_PDD_NIVEL 
		     WHERE
		     	paindicador.VIGENCIA = p_vigencia AND indicadorentidad.CODIGO_ENTIDAD = p_codigoEntidad
     	AND nivel.ID_PLAN_DESARROLLO  = p_idPlanDesarrollo)
     AND VERSION = p_idplanificacion;

	  	FOR icc IN c_pa_indicador_anualiza LOOP 

		   SELECT COUNT(*) INTO v_count_indicador_anualiza_seg FROM SPDD_PA_INDICADOR_ANUALIZA_SEG WHERE ID_ANUALIZA_IND = icc.ID_ANUALIZA_IND
		  	AND VERSION = p_idplanificacion;

		  --Se verifica que NO existan registros de Seguimiento, en caso contrario, se actualizan con los nuevos valores
		   IF v_count_indicador_anualiza_seg = 0 THEN
		   		DBMS_OUTPUT.PUT_LINE('ID_ANUALIZA_IND: '||icc.ID_ANUALIZA_IND);
		   		DBMS_OUTPUT.PUT_LINE('VERSION: '||p_idplanificacion);
			   	INSERT INTO SPDD_PA_INDICADOR_ANUALIZA_SEG (
			   		ID_ANUALIZA_IND,
			  		MAGNITUD,
			  		VIGENCIA,
			  		ID_PA_INDICADOR,
			   	    VERSION,
			   	    VERSION_INDICADOR_SEG
			  	) VALUES(
			  		icc.ID_ANUALIZA_IND,
			  		icc.MAGNITUD,
			  		icc.VIGENCIA,
			  		icc.ID_PA_INDICADOR,
	                p_idplanificacion,
	                p_idplanificacion
			  	);
		   ELSE
		   		UPDATE SPDD_PA_INDICADOR_ANUALIZA_SEG SET
	                VIGENCIA = icc.VIGENCIA,
	                MAGNITUD = icc.MAGNITUD, ID_PA_INDICADOR = icc.ID_PA_INDICADOR
		   		WHERE ID_ANUALIZA_IND = icc.ID_ANUALIZA_IND AND VERSION = p_idplanificacion;
		   END IF;
	   END LOOP;
   END IF;
  
    -- Se actualiza o agrega la version del proyecto
	SP_VERSION_PROYECTO_APERTURA(p_idplanificacion, P_IDPROY_INVERSION);
    COMMIT;
END;
/