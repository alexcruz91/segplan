CREATE OR REPLACE PROCEDURE SPDD.SP_SPDD_COPY_CRONOGRAMA_TAREAS(p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) 
AS

	--------------------------------------------------------------------------------
	-- VERSION    AUTOR    FECHA       MOTIVO
	--------------------------------------------------------------------------------
	-- 1.0.0.0    SOFTM    ?  		   CREACION
	-- 1.1.0.0    FSABOGAL 22/02/2022  Se agregan tablas historicas
	--------------------------------------------------------------------------------
	c_cronograma  SYS_REFCURSOR;
	c_cronogramaTarea  SYS_REFCURSOR;
	c_cronogramaTareaSegundoNivel  SYS_REFCURSOR;
	c_cronogramaTareaTercerNivel  SYS_REFCURSOR;
	c_cronogramaPrograma  SYS_REFCURSOR;
	c_cronogramaTareaAct  SYS_REFCURSOR;
	
	cronograma SPDD_PA_CRONOGRAMA%ROWTYPE;
	cronogramaTarea SPDD_PA_CRONOGRAMA_TAREA%ROWTYPE;
	cronogramaTareaSegundoNivel SPDD_PA_CRONOGRAMA_TAREA%ROWTYPE;
	cronogramaTareaTercerNivel SPDD_PA_CRONOGRAMA_TAREA%ROWTYPE;
	cronogramaPrograma SPDD_PA_CRONOGRAMA_PROGRAMA%ROWTYPE;
	cronogramaTareaAct SPDD_PA_CRONOGRAMA_TAREA_ACT%ROWTYPE;
	
	v_id_cronograma_nuevo SPDD_PA_CRONOGRAMA.ID_PA_CRONOGRAMA%TYPE;
	v_id_cronograma_tarea_nue SPDD_PA_CRONOGRAMA_TAREA.ID_TAREA%TYPE;
	v_id_cronograma_tarea_segundo SPDD_PA_CRONOGRAMA_TAREA.ID_TAREA%TYPE;
	v_id_cronograma_tarea_tercer SPDD_PA_CRONOGRAMA_TAREA.ID_TAREA%TYPE;

	v_id_actividad_proy_nuevo SPDD_PA_CRONOGRAMA_TAREA_ACT.ID_ACTIVIDAD%TYPE;

	/**
	 * Variables para tablas historicas
	 */
	c_cronograma_his  SYS_REFCURSOR;
	cronograma_his SPDD_PA_CRONOGRAMA_HIS%ROWTYPE;

BEGIN
	/*
    Se crea la copia de la tablas relacionadas con cronograma
    */
    OPEN c_cronograma FOR SELECT * FROM SPDD_PA_CRONOGRAMA WHERE ID_PROY_INVERSION = p_idProyInversion;
	LOOP
		FETCH c_cronograma INTO cronograma;
		EXIT WHEN c_cronograma%NOTFOUND;
		INSERT INTO SPDD_PA_CRONOGRAMA (
			ID_PA_CRONOGRAMA,
			VIGENCIA,
			SUM_POND,
			ID_PROY_INVERSION
		)
		VALUES(
			NULL,
			cronograma.VIGENCIA,
			cronograma.SUM_POND,
			p_idProyInversionNuevo
		)RETURNING ID_PA_CRONOGRAMA INTO v_id_cronograma_nuevo;
		/*
		Se crea la copia de la tablas relacionadas con cronograma primer nivel
		*/
		OPEN c_cronogramaTarea FOR SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA WHERE ID_PA_CRONOGRAMA = cronograma.ID_PA_CRONOGRAMA AND ID_TAREA_PADRE IS NULL;
		LOOP
			FETCH c_cronogramaTarea INTO cronogramaTarea;
			EXIT WHEN c_cronogramaTarea%NOTFOUND;
			INSERT INTO SPDD_PA_CRONOGRAMA_TAREA(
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
				ACTIVIDAD
			)
			VALUES(
				NULL,
				cronogramaTarea.CODIGO,
				v_id_cronograma_nuevo,
				cronogramaTarea.ID_TAREA_PADRE,
				cronogramaTarea.PONDERACION,
				cronogramaTarea.ID_LS_TIPO_TAREA,
				cronogramaTarea.HITO,
				cronogramaTarea.DESCRIPCION,
				cronogramaTarea.ID_LS_ESTADO_TAREA,
				cronogramaTarea.LOGRO,
				cronogramaTarea.ACTIVIDAD
			)RETURNING ID_TAREA INTO v_id_cronograma_tarea_nue;

			OPEN c_cronogramaPrograma FOR SELECT * FROM SPDD_PA_CRONOGRAMA_PROGRAMA WHERE ID_TAREA = cronogramaTarea.ID_TAREA;
			LOOP
				FETCH c_cronogramaPrograma INTO cronogramaPrograma;
				EXIT WHEN c_cronogramaPrograma%NOTFOUND;
				INSERT INTO SPDD_PA_CRONOGRAMA_PROGRAMA(
					ID_PROGRAMACION,
					MES,
					VIGENCIA,
					VALOR,
					ID_TAREA
				)VALUES(
					NULL,
					cronogramaPrograma.MES,
					cronogramaPrograma.VIGENCIA,
					cronogramaPrograma.VALOR,
					v_id_cronograma_tarea_nue
				);
			END LOOP;
			CLOSE c_cronogramaPrograma;


			OPEN c_cronogramaTareaAct FOR SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_ACT WHERE ID_TAREA = cronogramaTarea.ID_TAREA;
			LOOP
				FETCH c_cronogramaTareaAct INTO cronogramaTareaAct;
				EXIT WHEN c_cronogramaTareaAct%NOTFOUND;
				BEGIN
					SELECT ID_ACTIVIDAD INTO v_id_actividad_proy_nuevo FROM (SELECT ID_ACTIVIDAD FROM SPDD_BP_PROY_INV_ACTIVIDAD WHERE ID_ACTIVIDAD_PADRE = cronogramaTareaAct.ID_ACTIVIDAD ORDER BY ID_ACTIVIDAD DESC) WHERE rownum=1;
                EXCEPTION
                  WHEN NO_DATA_FOUND THEN
                    v_id_actividad_proy_nuevo := NULL;
                END;
				IF v_id_actividad_proy_nuevo IS NULL THEN
					INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
						ID_PA_TAREA_ACT,
						ID_TAREA,
						ID_ACTIVIDAD
					)VALUES(
						NULL,
						v_id_cronograma_tarea_nue,
						cronogramaTareaAct.ID_ACTIVIDAD
					);
				ELSE
					INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
						ID_PA_TAREA_ACT,
						ID_TAREA,
						ID_ACTIVIDAD
					)VALUES(
						NULL,
						v_id_cronograma_tarea_nue,
						v_id_actividad_proy_nuevo
					);
				END IF;
			END LOOP;
			CLOSE c_cronogramaTareaAct;

			/*
			Se crea la copia de la tablas relacionadas con cronograma segundo nivel
			*/
			OPEN c_cronogramaTareaSegundoNivel FOR SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA WHERE ID_PA_CRONOGRAMA = cronograma.ID_PA_CRONOGRAMA AND ID_TAREA_PADRE = cronogramaTarea.ID_TAREA;
			LOOP
				FETCH c_cronogramaTareaSegundoNivel INTO cronogramaTareaSegundoNivel;
				EXIT WHEN c_cronogramaTareaSegundoNivel%NOTFOUND;
				INSERT INTO SPDD_PA_CRONOGRAMA_TAREA(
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
					ACTIVIDAD
				)
				VALUES(
					NULL,
					cronogramaTareaSegundoNivel.CODIGO,
					v_id_cronograma_nuevo,
					v_id_cronograma_tarea_nue,
					cronogramaTareaSegundoNivel.PONDERACION,
					cronogramaTareaSegundoNivel.ID_LS_TIPO_TAREA,
					cronogramaTareaSegundoNivel.HITO,
					cronogramaTareaSegundoNivel.DESCRIPCION,
					cronogramaTareaSegundoNivel.ID_LS_ESTADO_TAREA,
					cronogramaTareaSegundoNivel.LOGRO,
					cronogramaTareaSegundoNivel.ACTIVIDAD
				)RETURNING ID_TAREA INTO v_id_cronograma_tarea_segundo;


				OPEN c_cronogramaPrograma FOR SELECT * FROM SPDD_PA_CRONOGRAMA_PROGRAMA WHERE ID_TAREA = cronogramaTareaSegundoNivel.ID_TAREA;
				LOOP
					FETCH c_cronogramaPrograma INTO cronogramaPrograma;
					EXIT WHEN c_cronogramaPrograma%NOTFOUND;
					INSERT INTO SPDD_PA_CRONOGRAMA_PROGRAMA(
						ID_PROGRAMACION,
						MES,
						VIGENCIA,
						VALOR,
						ID_TAREA
					)VALUES(
						NULL,
						cronogramaPrograma.MES,
						cronogramaPrograma.VIGENCIA,
						cronogramaPrograma.VALOR,
						v_id_cronograma_tarea_segundo
					);
				END LOOP;
				CLOSE c_cronogramaPrograma;

				OPEN c_cronogramaTareaAct FOR SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_ACT WHERE ID_TAREA = cronogramaTareaSegundoNivel.ID_TAREA;
				LOOP
					FETCH c_cronogramaTareaAct INTO cronogramaTareaAct;
					EXIT WHEN c_cronogramaTareaAct%NOTFOUND;
                    BEGIN
                        SELECT ID_ACTIVIDAD INTO v_id_actividad_proy_nuevo FROM SPDD_BP_PROY_INV_ACTIVIDAD WHERE ID_ACTIVIDAD_PADRE = cronogramaTareaAct.ID_ACTIVIDAD;
                    EXCEPTION
                      WHEN NO_DATA_FOUND THEN
                        v_id_actividad_proy_nuevo := NULL;
                    END;
					IF v_id_actividad_proy_nuevo IS NULL THEN
						INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
							ID_PA_TAREA_ACT,
							ID_TAREA,
							ID_ACTIVIDAD
						)VALUES(
							NULL,
							v_id_cronograma_tarea_segundo,
							cronogramaTareaAct.ID_ACTIVIDAD
						);
					ELSE
						INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
							ID_PA_TAREA_ACT,
							ID_TAREA,
							ID_ACTIVIDAD
						)VALUES(
							NULL,
							v_id_cronograma_tarea_segundo,
							v_id_actividad_proy_nuevo
						);
					END IF;
				END LOOP;
				CLOSE c_cronogramaTareaAct;

				/*
				Se crea la copia de la tablas relacionadas con cronograma tercer nivel
				*/
				OPEN c_cronogramaTareaTercerNivel FOR SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA WHERE ID_TAREA_PADRE = cronogramaTareaSegundoNivel.ID_TAREA;
				LOOP
					FETCH c_cronogramaTareaTercerNivel INTO cronogramaTareaTercerNivel;
					EXIT WHEN c_cronogramaTareaTercerNivel%NOTFOUND;
					INSERT INTO SPDD_PA_CRONOGRAMA_TAREA(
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
						ACTIVIDAD
					)
					VALUES(
						NULL,
						cronogramaTareaTercerNivel.CODIGO,
						v_id_cronograma_nuevo,
						v_id_cronograma_tarea_segundo,
						cronogramaTareaTercerNivel.PONDERACION,
						cronogramaTareaTercerNivel.ID_LS_TIPO_TAREA,
						cronogramaTareaTercerNivel.HITO,
						cronogramaTareaTercerNivel.DESCRIPCION,
						cronogramaTareaTercerNivel.ID_LS_ESTADO_TAREA,
						cronogramaTareaTercerNivel.LOGRO,
						cronogramaTareaTercerNivel.ACTIVIDAD
					)RETURNING ID_TAREA INTO v_id_cronograma_tarea_tercer;

					OPEN c_cronogramaPrograma FOR SELECT * FROM SPDD_PA_CRONOGRAMA_PROGRAMA WHERE ID_TAREA = cronogramaTareaTercerNivel.ID_TAREA;
					LOOP
						FETCH c_cronogramaPrograma INTO cronogramaPrograma;
						EXIT WHEN c_cronogramaPrograma%NOTFOUND;
						INSERT INTO SPDD_PA_CRONOGRAMA_PROGRAMA(
							ID_PROGRAMACION,
							MES,
							VIGENCIA,
							VALOR,
							ID_TAREA
						)VALUES(
							NULL,
							cronogramaPrograma.MES,
							cronogramaPrograma.VIGENCIA,
							cronogramaPrograma.VALOR,
							v_id_cronograma_tarea_tercer
						);
					END LOOP;
					CLOSE c_cronogramaPrograma;

					OPEN c_cronogramaTareaAct FOR SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_ACT WHERE ID_TAREA = cronogramaTareaTercerNivel.ID_TAREA;
					LOOP
						FETCH c_cronogramaTareaAct INTO cronogramaTareaAct;
						EXIT WHEN c_cronogramaTareaAct%NOTFOUND;
                        BEGIN
                            SELECT ID_ACTIVIDAD INTO v_id_actividad_proy_nuevo FROM SPDD_BP_PROY_INV_ACTIVIDAD WHERE ID_ACTIVIDAD_PADRE = cronogramaTareaAct.ID_ACTIVIDAD;
                        EXCEPTION
                          WHEN NO_DATA_FOUND THEN
                            v_id_actividad_proy_nuevo := NULL;
                        END;
						IF v_id_actividad_proy_nuevo IS NULL THEN
							INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
								ID_PA_TAREA_ACT,
								ID_TAREA,
								ID_ACTIVIDAD
							)VALUES(
								NULL,
								v_id_cronograma_tarea_tercer,
								cronogramaTareaAct.ID_ACTIVIDAD
							);
						ELSE
							INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
								ID_PA_TAREA_ACT,
								ID_TAREA,
								ID_ACTIVIDAD
							)VALUES(
								NULL,
								v_id_cronograma_tarea_tercer,
								v_id_actividad_proy_nuevo
							);
						END IF;
					END LOOP;
					CLOSE c_cronogramaTareaAct;
				END LOOP;
				CLOSE c_cronogramaTareaTercerNivel;
			END LOOP;
			CLOSE c_cronogramaTareaSegundoNivel;
		END LOOP;
		CLOSE c_cronogramaTarea;
	END LOOP;
	CLOSE c_cronograma;


	/**
	 * Proceso para tablas historicas
	 */
	OPEN c_cronograma_his FOR SELECT * FROM SPDD_PA_CRONOGRAMA_HIS WHERE ID_PROY_INVERSION = p_idProyInversion;
	LOOP
		FETCH c_cronograma_his INTO cronograma_his;
		EXIT WHEN c_cronograma_his%NOTFOUND;
		UPDATE SPDD_PA_CRONOGRAMA_HIS SET ID_PROY_INVERSION = p_idProyInversionNuevo
		WHERE ID_PA_CRONOGRAMA = cronograma_his.ID_PA_CRONOGRAMA AND VERSION = cronograma_his.VERSION;
	END LOOP;
	CLOSE c_cronograma_his;
END SP_SPDD_COPY_CRONOGRAMA_TAREAS;
/