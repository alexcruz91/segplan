CREATE OR REPLACE PROCEDURE SPDD.SP_SPDD_COPY_POAI(p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER)
AS
/*
 * @author Freddy Sabogal
 * @version 1.0 copia de las tablas de POAI 
 * @version 1.1 Modificación tablas historicas
*/
	v_id_pa_poai_v_proy SPDD_PA_POAI_V_PROYECTO.ID_PA_POAI_V_PROY%TYPE;
	V_ID_PA_POAI_V_ACT SPDD_PA_POAI_V_ACTIVIDAD.ID_PA_POAI_V_ACT%TYPE;
BEGIN
	FOR icc_poai_v_proyecto IN (SELECT * FROM SPDD.SPDD_PA_POAI_V_PROYECTO WHERE ID_PROY_INVERSION = p_idProyInversion) LOOP 
		INSERT INTO SPDD_PA_POAI_V_PROYECTO(
			CODIGO_PROYECTO,
			VIGENCIA,
			ID_PLAN_DESARROLLO,
			ID_PLAN_LOCAL,
			CODIGO_ENTIDAD,
			VERSION,
			MAGNITUD,
			RECURSOS,
			VERSION_POAI,
			ID_PA_POAI_COPIA,
			ID_PROY_INVERSION
		)VALUES(
			icc_poai_v_proyecto.CODIGO_PROYECTO,
			icc_poai_v_proyecto.VIGENCIA,
			icc_poai_v_proyecto.ID_PLAN_DESARROLLO,
			icc_poai_v_proyecto.ID_PLAN_LOCAL,
			icc_poai_v_proyecto.CODIGO_ENTIDAD,
			icc_poai_v_proyecto.VERSION,
			icc_poai_v_proyecto.MAGNITUD,
			icc_poai_v_proyecto.RECURSOS,
			icc_poai_v_proyecto.VERSION_POAI,
			icc_poai_v_proyecto.ID_PA_POAI_COPIA,
			p_idProyInversionNuevo
		) RETURNING ID_PA_POAI_V_PROY INTO v_id_pa_poai_v_proy;
		FOR icc_poai_v_actividad IN (SELECT * FROM SPDD_PA_POAI_V_ACTIVIDAD sppva WHERE ID_PA_POAI_V_PROY = icc_poai_v_proyecto.ID_PA_POAI_V_PROY) LOOP
			INSERT INTO SPDD_PA_POAI_V_ACTIVIDAD(
				ID_PA_POAI_V_ACT,
				ID_PA_POAI_V_PROY,
				ID_PA_ACTIVIDAD,
				MAGNITUD,
				RECURSOS
			) VALUES(
				icc_poai_v_actividad.ID_PA_POAI_V_ACT,
				v_id_pa_poai_v_proy,
				icc_poai_v_actividad.ID_PA_ACTIVIDAD,
				icc_poai_v_actividad.MAGNITUD,
				icc_poai_v_actividad.RECURSOS
			)RETURNING ID_PA_POAI_V_ACT INTO V_ID_PA_POAI_V_ACT;
			FOR icc_poai_v_ubicacion IN (SELECT * FROM SPDD_PA_POAI_V_UBICACION WHERE ID_PA_POAI_V_ACT = icc_poai_v_actividad.ID_PA_POAI_V_ACT) LOOP
				INSERT INTO SPDD_PA_POAI_V_UBICACION(
					ID_PA_POAI_V_ACT,
					ID_PA_UBICACION,
					MAGNITUD,
					RECURSOS
				) VALUES(
					V_ID_PA_POAI_V_ACT,
					icc_poai_v_ubicacion.ID_PA_UBICACION,
					icc_poai_v_ubicacion.MAGNITUD,
					icc_poai_v_ubicacion.RECURSOS
				);
			END LOOP;
		END LOOP;
	END LOOP;

	/**
	 * Procedimiento para tablas historicas
	 */
	FOR icc_poai_v_proyecto_his IN (SELECT * FROM SPDD.SPDD_PA_POAI_V_PROYECTO_HIS WHERE ID_PROY_INVERSION = p_idProyInversion) LOOP 
		UPDATE SPDD_PA_POAI_V_PROYECTO_HIS SET ID_PROY_INVERSION = p_idProyInversion WHERE ID_PA_POAI_V_PROY = icc_poai_v_proyecto_his.ID_PA_POAI_V_PROY;
	END LOOP;
END SP_SPDD_COPY_POAI;
/