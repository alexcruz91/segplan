--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPIA_POAI
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPIA_POAI" (
    p_idproyinversion   IN   NUMBER,
    p_idlsetapa         IN   NUMBER,
    p_idplanapertura    IN   NUMBER,
    p_vigencia 			IN 	 NUMBER
) AS

/*
@Author Juan David Trujillo - Freddy Sabogal
@Version 1.0 22/01/2021
@Version 1.1 Se ajusta el procedimiento a las modificaciones de las tablas relacionadas 09/02/2021
@Version 1.2 Se ajusta el procedimiento para que apunte a las tablas de POAI y no a las historicas 16/09/2021
@Version 1.3 Se ajusta el procedimiento para actualizar si ya existe registros existentes en SPDD_PA_POAI_V_PROYECTO 20/10/2021
@Version 1.4 Se ajusta excepcion si se realiza copia por primera vez para un proyecto en SPDD_PA_POAI_V_PROYECTO 05/11/2021
*/

	v_id_v_proyecto SPDD_PA_POAI_V_PROYECTO.ID_PA_POAI_V_PROY%TYPE;
	v_id_v_actividad SPDD_PA_POAI_V_ACTIVIDAD.ID_PA_POAI_V_ACT%TYPE;
	v_id_v_ubicacion SPDD_PA_POAI_V_UBICACION.ID_PA_POAI_V_UBI%TYPE;
	v_id_actividad_asociada SPDD_PA_ACTIVIDAD_ASOCIADA.ID_PA_ACTIVIDAD%TYPE;
	total_magnitud_actividad NUMBER;
	total_recursos_actividad NUMBER;
	v_version_actualizacion SPDD_PA_AFS_PLANIFICACION.ID_PLANIFICACION%TYPE;
	nombre_actividad varchar2(900);
	consecutivo_actividad SPDD_BP_PROY_INV_ACTIVIDAD.CONSECUTIVO%TYPE;
	unidad_de_medida SPDD_ARGUMENTO_LISTA_SIMPLE.RESULTADO%TYPE;

	CURSOR c_bp_proy_inversion IS
	SELECT 
		proyecto.*
	FROM
		SPDD_BP_PROYECTO_INVERSION proyecto WHERE proyecto.ID_PROY_INVERSION  = p_idproyinversion;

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
        bpproyectoinversion.id_proy_inversion = p_idproyinversion;

    PRAGMA autonomous_transaction; -- Permite que el commit solo se aplique a las
                                 -- transacciones en el contexto del procedimiento

-------------------------------------------------------------------------------
BEGIN

    /*Elimina los datos de la tabla SPDD_PA_POAI_V_UBICACION*/
    DELETE FROM SPDD_PA_POAI_V_UBICACION v_ubicacion
    WHERE
        v_ubicacion.ID_PA_POAI_V_UBI IN (
            SELECT
                ubicacion.ID_PA_POAI_V_UBI
            FROM
                SPDD_PA_POAI_V_UBICACION   ubicacion
                JOIN SPDD_PA_POAI_V_ACTIVIDAD   actividad ON actividad.ID_PA_POAI_V_ACT =  ubicacion.ID_PA_POAI_V_ACT 
                JOIN SPDD_PA_POAI_V_PROYECTO    proyecto ON proyecto.ID_PA_POAI_V_PROY = actividad.ID_PA_POAI_V_PROY
            WHERE 
            	proyecto.ID_PROY_INVERSION = p_idproyinversion AND proyecto.VERSION = p_idplanapertura
        );

    /*Elimina los datos de la tabla SPDD_PA_POAI_V_ACTIVIDAD*/
    DELETE FROM SPDD_PA_POAI_V_ACTIVIDAD v_actividad
    WHERE
        v_actividad.ID_PA_POAI_V_ACT IN (
            SELECT
                actividad.ID_PA_POAI_V_ACT
            FROM
                SPDD_PA_POAI_V_ACTIVIDAD actividad
                JOIN SPDD_PA_POAI_V_PROYECTO    proyecto ON proyecto.ID_PA_POAI_V_PROY = actividad.ID_PA_POAI_V_PROY
            WHERE 
            	proyecto.ID_PROY_INVERSION = p_idproyinversion AND proyecto.VERSION = p_idplanapertura
        );

    /*Elimina los datos de la tabla SPDD_PA_POAI_V_PROYECTO*/
    DELETE FROM SPDD_PA_POAI_V_PROYECTO v_proyecto
    WHERE
        v_proyecto.ID_PA_POAI_V_PROY IN (
            SELECT
                proyecto.ID_PA_POAI_V_PROY
            FROM
                SPDD_PA_POAI_V_PROYECTO    proyecto 
            WHERE 
            	proyecto.ID_PROY_INVERSION = p_idproyinversion AND proyecto.VERSION = p_idplanapertura
        );

    FOR ipy IN c_bp_proy_inversion LOOP /*inicio loop proyectos*/

    	BEGIN
		    SELECT ID_PA_POAI_V_PROY INTO v_id_v_proyecto FROM SPDD_PA_POAI_V_PROYECTO WHERE CODIGO_PROYECTO = ipy.CODIGO
		    AND VIGENCIA = p_vigencia AND VERSION = p_idplanapertura AND CODIGO_ENTIDAD= ipy.CODIGO_ENTIDAD;

		   EXCEPTION WHEN NO_DATA_FOUND THEN v_id_v_proyecto := NULL;
	  	END;

	    IF v_id_v_proyecto IS NULL THEN
	    	BEGIN
		    	SELECT max (P.ID_PLANIFICACION) INTO v_version_actualizacion FROM SPDD_PA_AFS_PLANIFICACION P
				INNER JOIN SPDD_PA_AFS_PLAN_APERTURA A ON A.ID_PLANIFICACION = P.ID_PLANIFICACION
				INNER JOIN SPDD.SPDD_BP_PROYECTO_INVERSION PROY ON PROY.CODIGO_ENTIDAD = A.CODIGO_ENTIDAD AND PROY.ID_PLAN_DESARROLLO = P.ID_PLAN_DESARROLLO 
				WHERE P.ID_LS_PROCESO = (SELECT W.VALOR FROM SPDD_REGLA_NEGOCIO_LS W WHERE W.LLAVE = 'PA_AFS_PLANIFICACION_ACTUALIZACION') 
				AND PROY.ID_PROY_INVERSION = ID_PROY_INVERSION AND P.VIGENCIA = (VIGENCIA-1);
				EXCEPTION WHEN NO_DATA_FOUND THEN v_version_actualizacion := NULL;
		    END;
		    INSERT INTO SPDD_PA_POAI_V_PROYECTO(
		    	CODIGO_PROYECTO,
		    	VIGENCIA,
		    	ID_PLAN_DESARROLLO,
		    	CODIGO_ENTIDAD,
		    	VERSION,
		    	ID_PROY_INVERSION,
		    	PLANIFICACION_ACTUALIZACION
		    ) VALUES (
		    	ipy.CODIGO,
		    	p_vigencia,
		    	ipy.ID_PLAN_DESARROLLO,
		    	ipy.CODIGO_ENTIDAD,
		    	p_idplanapertura,
		    	ipy.ID_PROY_INVERSION,
		    	v_version_actualizacion
		    ) RETURNING ID_PA_POAI_V_PROY INTO v_id_v_proyecto;
	    ELSE 
	    	UPDATE SPDD_PA_POAI_V_PROYECTO SET CODIGO_PROYECTO = ipy.CODIGO, VIGENCIA = p_vigencia,
	    	ID_PLAN_DESARROLLO = ipy.ID_PLAN_DESARROLLO, CODIGO_ENTIDAD = ipy.CODIGO_ENTIDAD,
	    	VERSION = p_idplanapertura, ID_PROY_INVERSION = ipy.ID_PROY_INVERSION, PLANIFICACION_ACTUALIZACION = v_version_actualizacion
	    	WHERE ID_PA_POAI_V_PROY = v_id_v_proyecto;
	    END IF;

	   FOR iaa IN c_pa_actividad_asociada LOOP /*Inicio loop actividades*/

	   	   total_magnitud_actividad := 0;
		   total_recursos_actividad := 0;
		   nombre_actividad := '';
		   consecutivo_actividad := 0;
		   unidad_de_medida := '';

		   FOR iud IN (SELECT
					        paactubidesagregacion.*
					    FROM
					        spdd_pa_act_ubi_desagregacion    paactubidesagregacion
					        JOIN spdd_pa_act_ubi_desagrega_anua   paactubidesagregaanua ON paactubidesagregacion.id_desagrega = paactubidesagregaanua.id_desagrega
					        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubidesagregaanua.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
					        JOIN spdd_pa_actividad_asociada       paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
					    WHERE
					        paactividadasociada.ID_PA_ACTIVIDAD = iaa.ID_PA_ACTIVIDAD
					        AND paactubidesagregaanua.VIGENCIA = p_vigencia) LOOP 
		   		IF iud.MAGNITUD IS NOT NULL THEN
		   			total_magnitud_actividad := (total_magnitud_actividad + iud.MAGNITUD);
		   		END IF;
		   		IF iud.RECURSOS IS NOT NULL THEN
		   			total_recursos_actividad := (total_recursos_actividad + iud.RECURSOS);
		   		END IF;
		   END LOOP;
		  FOR iud IN (SELECT DISTINCT sbpia.*
					  	FROM SPDD_PA_ACTIVIDAD_ASOCIADA spaa 
					  	INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD sbpia ON spaa.ID_ACTIVIDAD = sbpia.ID_ACTIVIDAD 
					  	WHERE spaa.ID_PA_ACTIVIDAD = iaa.ID_PA_ACTIVIDAD
				) LOOP 
		   		IF iud.CONSECUTIVO IS NOT NULL THEN
		   			consecutivo_actividad := iud.CONSECUTIVO;
		   		END IF;
		   		SELECT sals.RESULTADO INTO unidad_de_medida FROM SPDD_ARGUMENTO_LISTA_SIMPLE sals 
		   			WHERE sals.ID_ARGUMENTO = iud.ID_LS_UNIDAD_MEDIDA;
		   		nombre_actividad := iud.PROCESO || ' ' || iud.MAGNITUD || ' ' || unidad_de_medida || ' ' || iud.DESCRIPCION;
		   END LOOP;

		  	BEGIN
			    SELECT ID_PA_POAI_V_ACT INTO v_id_v_actividad FROM SPDD_PA_POAI_V_ACTIVIDAD WHERE ID_PA_POAI_V_PROY = v_id_v_proyecto
			   	AND ID_PA_ACTIVIDAD = iaa.ID_PA_ACTIVIDAD;

			   EXCEPTION WHEN NO_DATA_FOUND THEN v_id_v_actividad := NULL;
		  	END;

		  	IF v_id_v_actividad IS NULL THEN
		  		INSERT INTO SPDD_PA_POAI_V_ACTIVIDAD(
		   			ID_PA_POAI_V_PROY,
		   			ID_PA_ACTIVIDAD,
		   			MAGNITUD,
		   			RECURSOS,
		   			NOMBRE_ACTIVIDAD,
		   			CONSECUTIVO_ACTIVIDAD 
		   		) VALUES (
		   			v_id_v_proyecto,
		   			iaa.ID_PA_ACTIVIDAD,
		   			total_magnitud_actividad,
		   			total_recursos_actividad,
		   			nombre_actividad,
		   			consecutivo_actividad
		   		) RETURNING ID_PA_POAI_V_ACT INTO v_id_v_actividad;
		  	ELSE
		  		UPDATE SPDD_PA_POAI_V_ACTIVIDAD SET MAGNITUD = total_magnitud_actividad, RECURSOS = total_recursos_actividad,
		  		NOMBRE_ACTIVIDAD = nombre_actividad, CONSECUTIVO_ACTIVIDAD = consecutivo_actividad 
		  		WHERE ID_PA_POAI_V_ACT = v_id_v_actividad;
		  	END IF;

		    FOR iau IN (SELECT
					        paactubicacion.*
					    FROM
					        spdd_pa_act_ubicacion        paactubicacion
					        JOIN spdd_pa_actividad_asociada   paactividadasociada ON paactubicacion.id_pa_actividad = paactividadasociada.id_pa_actividad
					    WHERE
					        paactividadasociada.ID_PA_ACTIVIDAD = iaa.ID_PA_ACTIVIDAD) LOOP /*Inicio loop ubicaciones*/

			    total_magnitud_actividad := 0;
		   		total_recursos_actividad := 0;

			    FOR iud IN (SELECT
						        paactubidesagregacion.*
						    FROM
						        spdd_pa_act_ubi_desagregacion    paactubidesagregacion
						        JOIN spdd_pa_act_ubi_desagrega_anua   paactubidesagregaanua ON paactubidesagregacion.id_desagrega = paactubidesagregaanua.id_desagrega
						        JOIN spdd_pa_act_ubicacion            paactubicacion ON paactubidesagregaanua.id_pa_ubicacion = paactubicacion.id_pa_ubicacion
						    WHERE
						        paactubicacion.id_pa_ubicacion = iau.id_pa_ubicacion
						        AND paactubidesagregaanua.VIGENCIA = p_vigencia) LOOP /*Inicio loop desagregacion por ubicacion*/
			   		IF iud.MAGNITUD IS NOT NULL THEN
			   			total_magnitud_actividad := total_magnitud_actividad + iud.MAGNITUD;
			   		END IF;
			   		IF iud.RECURSOS IS NOT NULL THEN
			   			total_recursos_actividad := total_recursos_actividad + iud.RECURSOS;
			   		END IF;
			   END LOOP; /*Fin loop desagregacion por ubicacion*/

			    BEGIN
				    SELECT ID_PA_POAI_V_UBI INTO v_id_v_ubicacion FROM SPDD_PA_POAI_V_UBICACION WHERE ID_PA_POAI_V_ACT = v_id_v_actividad
			  		 AND ID_PA_UBICACION = iau.ID_PA_UBICACION;
				   EXCEPTION WHEN NO_DATA_FOUND THEN v_id_v_ubicacion := NULL;
			  	END;

			   IF v_id_v_ubicacion IS NULL THEN
			   	   INSERT INTO SPDD_PA_POAI_V_UBICACION(
				  		ID_PA_POAI_V_ACT,
				  		ID_PA_UBICACION,
				  		MAGNITUD,
				  		RECURSOS
				   ) VALUES(
				  		v_id_v_actividad,
				  		iau.ID_PA_UBICACION,
				  		total_magnitud_actividad,
				  		total_recursos_actividad
				   );
			   ELSE
			   		UPDATE SPDD_PA_POAI_V_UBICACION SET MAGNITUD = total_magnitud_actividad, RECURSOS = total_recursos_actividad
			   		WHERE ID_PA_POAI_V_UBI = v_id_v_ubicacion;
			   END IF;

		    END LOOP; /*Fin loop ubicaciones*/

	   END LOOP; /*Fin loop actividades*/


    END LOOP;/*Fin loop proyectos*/

    COMMIT;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPIA_POAI" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPIA_POAI" TO "SPDD_CONSULTA"
