--------------------------------------------------------
--  DDL for Procedure SP_VERSION_PROYECTO_VALIDACION
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_VERSION_PROYECTO_VALIDACION" (
    --id apertura
    p_idvalidacion   IN   NUMBER,
    p_idproy_inversion 	IN NUMBER,
    p_idPlanDesarrollo IN NUMBER
) AS

v_count_vers_proyect NUMBER :=0;
v_count_validacion NUMBER :=0;
v_count_val_pro NUMBER :=0;
v_id_proy_inversion NUMBER :=0;
v_proy_inver_codigo NUMBER :=0;
v_proy_inver_codigo_ent NUMBER :=0;
v_proy_inver_id_plan_desarrollo NUMBER :=0;
v_proy_inver_codigo_1 NUMBER :=0;
v_proy_inver_codigo_ent_1 NUMBER :=0;
v_proy_inver_id_plan_desarrollo_1 NUMBER :=0;
v_flag_update NUMBER :=0;

CURSOR c_pa_version_proyecto IS
	SELECT spvp.* 
	FROM SPDD_PA_VERSION_PROYECTO spvp 
	WHERE spvp.id_validacion = p_idvalidacion;


BEGIN
	-- Se valida que el id no esté dentro de la tabla mediante el count

	SELECT COUNT(*) INTO v_count_validacion FROM SPDD_PA_VERSION_PROYECTO spvp  
	WHERE spvp.id_validacion = p_idvalidacion;

	SELECT COUNT(*) INTO v_count_val_pro FROM SPDD_PA_VERSION_PROYECTO VP 
	WHERE VP.id_proy_inversion = p_idproy_inversion and VP.id_validacion = p_idvalidacion;

	--Si no encuentra el registro del proyecto_inversion, pero existen registros con el p_idplanificacion
		IF v_count_val_pro = 0  THEN

			IF  v_count_validacion != 0 THEN

				 -- Por cada registro de la tabla de versión proyecto se busca el que tenga el idApertura o idValidacion asociado 
				FOR vers IN  c_pa_version_proyecto LOOP

		            -- Se obtiene el registro del proyecto_inversion asociado al idApertura/idValidacion
					SELECT CODIGO, CODIGO_ENTIDAD , ID_PLAN_DESARROLLO  INTO v_proy_inver_codigo, v_proy_inver_codigo_ent,v_proy_inver_id_plan_desarrollo
					FROM SPDD_BP_PROYECTO_INVERSION 
					WHERE id_proy_inversion = vers.id_proy_inversion;

		            -- Se obtiene el registro del proyecto_inversion que tiene almacenado el PA
					SELECT CODIGO, CODIGO_ENTIDAD , ID_PLAN_DESARROLLO INTO v_proy_inver_codigo_1, v_proy_inver_codigo_ent_1,v_proy_inver_id_plan_desarrollo_1
					FROM SPDD_BP_PROYECTO_INVERSION 
					WHERE id_proy_inversion = p_idproy_inversion;

		            -- Se compara el codigo y el codigo entidad para hacer match y actualizar la version
					IF v_proy_inver_codigo = v_proy_inver_codigo_1 
					AND v_proy_inver_codigo_ent = v_proy_inver_codigo_ent_1
					AND v_proy_inver_id_plan_desarrollo = v_proy_inver_id_plan_desarrollo_1

					THEN

						UPDATE SPDD_PA_VERSION_PROYECTO vp
						SET id_proy_inversion = p_idproy_inversion WHERE vp.id_version_proyecto = vers.id_version_proyecto;

					--Se actualiza el flag
						v_flag_update := 1;

	                END IF;

				END LOOP;

				-- Si no se encontró ningún match se inserta el registro
				IF v_flag_update = 0 THEN

					INSERT INTO SPDD_PA_VERSION_PROYECTO VALUES(null,null,p_idvalidacion, p_idproy_inversion);

				END IF;

			ELSE

				INSERT INTO SPDD_PA_VERSION_PROYECTO VALUES(null,null,p_idvalidacion, p_idproy_inversion);

			END IF;

		END IF;

	COMMIT;
END;
  GRANT EXECUTE ON "SPDD"."SP_VERSION_PROYECTO_VALIDACION" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_VERSION_PROYECTO_VALIDACION" TO "SPDD_CONSULTA"
