CREATE OR REPLACE PROCEDURE SPDD.SP_SPDD_COPY_CRONOGRAMA_TAREAS(p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) 
AS

	--------------------------------------------------------------------------------
	-- VERSION    AUTOR    FECHA       MOTIVO
	--------------------------------------------------------------------------------
	-- 1.0.0.0    SOFTM    ?  		   CREACION
	-- 1.1.0.0    FSABOGAL 22/02/2022  Se agregan tablas historicas
	-- 1.1.0.1    FSABOGAL 18/03/2022  Se agregan tablas historicas y de seguimiento en sus ciclos correspondientes
	-- 1.1.0.2    FSABOGAL 12/04/2022  Se agregan variables para ID_CRONOGRAMA para historicos y seguimiento
	-- 1.1.0.3    FSABOGAL 12/04/2022  Se ajusta insert de cronograma_tarea_his para nivel 3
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
    
    cronogramaTareaSegDos SPDD_PA_CRONOGRAMA_TAREA_SEG%ROWTYPE;
	
	v_id_cronograma_nuevo SPDD_PA_CRONOGRAMA.ID_PA_CRONOGRAMA%TYPE;
	v_id_cronograma_nuevo_his SPDD_PA_CRONOGRAMA_HIS.ID_PA_CRONOGRAMA%TYPE;
	v_id_cronograma_nuevo_seg SPDD_PA_CRONOGRAMA_SEG.ID_PA_CRONOGRAMA%TYPE;
	v_id_cronograma_programa_nuevo SPDD_PA_CRONOGRAMA_PROGRAMA.ID_PROGRAMACION%TYPE;
	v_id_cronograma_tarea_nue SPDD_PA_CRONOGRAMA_TAREA.ID_TAREA%TYPE;
    v_version_cronograma_tarea_nue SPDD_PA_CRONOGRAMA_TAREA_SEG.VERSION%TYPE;
	v_id_cronograma_tarea_segundo SPDD_PA_CRONOGRAMA_TAREA.ID_TAREA%TYPE;
	v_id_cronograma_tarea_tercer SPDD_PA_CRONOGRAMA_TAREA.ID_TAREA%TYPE;
	v_id_cronograma_programa_act_nuevo SPDD_PA_CRONOGRAMA_TAREA_ACT.ID_PA_TAREA_ACT%TYPE;

	v_id_actividad_proy_nuevo SPDD_PA_CRONOGRAMA_TAREA_ACT.ID_ACTIVIDAD%TYPE;
	v_idtareaseg_nuevo SPDD_PA_TAREA_SEG.ID_SEG_TAREA%TYPE;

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
		 * Se realiza copia de historicos y seguimiento historico
		 */
		FOR icccronohis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_HIS WHERE ID_PA_CRONOGRAMA = cronograma.ID_PA_CRONOGRAMA)
		LOOP 
			INSERT INTO SPDD_PA_CRONOGRAMA_HIS(
				ID_PA_CRONOGRAMA,
				VIGENCIA,
				SUM_POND,
				ID_PROY_INVERSION,
				VERSION,
				ID_LS_ETAPA,
				ID_VALIDACION
			) VALUES(
				v_id_cronograma_nuevo,
				icccronohis.VIGENCIA,
				icccronohis.SUM_POND,
				p_idProyInversionNuevo,
				icccronohis.VERSION,
				icccronohis.ID_LS_ETAPA,
				icccronohis.ID_VALIDACION
			) RETURNING ID_PA_CRONOGRAMA INTO v_id_cronograma_nuevo_his;
		END LOOP;
	
		FOR icccronohis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_SEG WHERE ID_PA_CRONOGRAMA = cronograma.ID_PA_CRONOGRAMA)
		LOOP 
			INSERT INTO SPDD_PA_CRONOGRAMA_SEG(
				ID_PA_CRONOGRAMA,
				VIGENCIA,
				SUM_POND,
				ID_PROY_INVERSION,
				VERSION
			) VALUES(
				v_id_cronograma_nuevo,
				icccronohis.VIGENCIA,
				icccronohis.SUM_POND,
				p_idProyInversionNuevo,
				icccronohis.VERSION
			) RETURNING ID_PA_CRONOGRAMA INTO v_id_cronograma_nuevo_seg;
		END LOOP;
		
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
		
		
			/*
			 * Se realiza copia de historicos y seguimiento historico
			 */
			FOR icctareahis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_HIS WHERE ID_TAREA = cronogramaTarea.ID_TAREA)
			LOOP 
				dbms_output.put_line('ID_PA_CRONOGRAMA: '||v_id_cronograma_nuevo_his);
				INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_HIS(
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
					VERSION,
					ID_LS_ETAPA,
					VERSION_TAREA,
					ID_VALIDACION,
					VERSION_CRONO,
					ACTIVIDAD
				)VALUES(
					v_id_cronograma_tarea_nue,
					icctareahis.CODIGO,
					v_id_cronograma_nuevo_his,
					icctareahis.ID_TAREA_PADRE,
					icctareahis.PONDERACION,
					icctareahis.ID_LS_TIPO_TAREA,
					icctareahis.HITO,
					icctareahis.DESCRIPCION,
					icctareahis.ID_LS_ESTADO_TAREA,
					icctareahis.LOGRO,
					icctareahis.VERSION,
					icctareahis.ID_LS_ETAPA,
					icctareahis.VERSION_TAREA,
					icctareahis.ID_VALIDACION,
					icctareahis.VERSION_CRONO,
					icctareahis.ACTIVIDAD
				);
			END LOOP;
		
			FOR icctareahis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_SEG WHERE ID_TAREA = cronogramaTarea.ID_TAREA)
			LOOP 
				INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_SEG(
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
				)VALUES(
					v_id_cronograma_tarea_nue,
					icctareahis.CODIGO,
					v_id_cronograma_nuevo_seg,
					icctareahis.ID_TAREA_PADRE,
					icctareahis.PONDERACION,
					icctareahis.ID_LS_TIPO_TAREA,
					icctareahis.HITO,
					icctareahis.DESCRIPCION,
					icctareahis.ID_LS_ESTADO_TAREA,
					icctareahis.LOGRO,
					icctareahis.ACTIVIDAD,
					icctareahis.VERSION,
					icctareahis.VERSION_CRONO_SEG,
					icctareahis.VERSION_TAREAPADRE_SEG
				)RETURNING VERSION INTO v_version_cronograma_tarea_nue;
			END LOOP;
		
			FOR icctareaseg IN (SELECT * FROM SPDD_PA_TAREA_SEG spts WHERE ID_TAREA = cronogramaTarea.ID_TAREA)
			LOOP 
				INSERT INTO SPDD_PA_TAREA_SEG(
					ID_SEG_TAREA,
					ID_TAREA,
					MES,
					EJECUTADO,
					FECHA_CORTE,
					VIGENCIA,
					VERSION_CRONOTAREA_SEG
				)VALUES(
					NULL,
					v_id_cronograma_tarea_nue,
					icctareaseg.MES,
					icctareaseg.EJECUTADO,
					icctareaseg.FECHA_CORTE,
					icctareaseg.VIGENCIA,
					icctareaseg.VERSION_CRONOTAREA_SEG
				) RETURNING ID_SEG_TAREA INTO v_idtareaseg_nuevo;
			
				FOR icctareaseghis IN (SELECT * FROM SPDD_PA_TAREA_SEG_HIS WHERE ID_SEG_TAREA = icctareaseg.ID_SEG_TAREA)
				LOOP 
					INSERT INTO SPDD_PA_TAREA_SEG_HIS(
						ID_SEG_TAREA,
						ID_TAREA,
						MES,
						EJECUTADO,
						FECHA_CORTE,
						VIGENCIA,
						VERSION,
						VERSION_TAREA
					)VALUES(
						v_idtareaseg_nuevo,
						v_id_cronograma_tarea_nue,
						icctareaseghis.MES,
						icctareaseghis.EJECUTADO,
						icctareaseghis.FECHA_CORTE,
						icctareaseghis.VIGENCIA,
						icctareaseghis.VERSION,
						icctareaseghis.VERSION_TAREA
					);
				END LOOP;
				
			END LOOP;
		
		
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
				) RETURNING ID_PROGRAMACION INTO v_id_cronograma_programa_nuevo;
				/*
				 * Se realiza copia de historicos y seguimiento historico
				 */
				FOR icccronoprogramhis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_PROGAMA_HIS WHERE ID_PROGRAMACION = cronogramaPrograma.ID_PROGRAMACION)
				LOOP 
					INSERT INTO SPDD_PA_CRONOGRAMA_PROGAMA_HIS(
						ID_PROGRAMACION,
						MES,
						VIGENCIA,
						VALOR,
						ID_TAREA,
						VERSION,
						ID_LS_ETAPA,
						ID_VALIDACION,
						VERSION_TAREA
					)VALUES(
						v_id_cronograma_programa_nuevo,
						icccronoprogramhis.MES,
						icccronoprogramhis.VIGENCIA,
						icccronoprogramhis.VALOR,
						v_id_cronograma_tarea_nue,
						icccronoprogramhis.VERSION,
						icccronoprogramhis.ID_LS_ETAPA,
						icccronoprogramhis.ID_VALIDACION,
						icccronoprogramhis.VERSION_TAREA
					);
				END LOOP;
				FOR icccronoprogramhis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_PROGRAM_SEG WHERE ID_PROGRAMACION = cronogramaPrograma.ID_PROGRAMACION)
				LOOP 
					INSERT INTO SPDD_PA_CRONOGRAMA_PROGRAM_SEG(
						ID_PROGRAMACION,
						MES,
						VIGENCIA,
						VALOR,
						ID_TAREA,
						VERSION,
						VERSION_CRONOTAREA_SEG
					)VALUES(
						v_id_cronograma_programa_nuevo,
						icccronoprogramhis.MES,
						icccronoprogramhis.VIGENCIA,
						icccronoprogramhis.VALOR,
						v_id_cronograma_tarea_nue,
						icccronoprogramhis.VERSION,
						icccronoprogramhis.VERSION_CRONOTAREA_SEG
					);
				END LOOP;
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
					) RETURNING ID_PA_TAREA_ACT INTO v_id_cronograma_programa_act_nuevo;
					/*
					 * Se realiza paso información a historicos y seguimientos historicos
					 */
					FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS WHERE ID_PA_TAREA_ACT = cronogramaTareaAct.ID_PA_TAREA_ACT)
					LOOP 
						INSERT INTO SPDD_PA_CRONOGRA_TAREA_ACT_HIS(
							ID_PA_TAREA_ACT,
							ID_TAREA,
							ID_ACTIVIDAD,
							VERSION,
							ID_LS_ETAPA,
							ID_VALIDACION,
							VERSION_TAREA
						)VALUES(
							v_id_cronograma_programa_act_nuevo,
							v_id_cronograma_tarea_nue,
							icccronoact.ID_ACTIVIDAD,
							icccronoact.VERSION,
							icccronoact.ID_LS_ETAPA,
							icccronoact.ID_VALIDACION,
							icccronoact.VERSION_TAREA
						);
					END LOOP;
					FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONO_TAREA_ACT_SEG WHERE ID_TAREA = cronogramaTarea.ID_TAREA)
					LOOP 
						UPDATE SPDD_PA_CRONO_TAREA_ACT_SEG 
						SET ID_TAREA = v_id_cronograma_tarea_nue, version_cronotarea_seg = v_version_cronograma_tarea_nue
						WHERE ID_PA_TAREA_ACT = icccronoact.ID_PA_TAREA_ACT AND VERSION = icccronoact.VERSION;
					END LOOP; 
				ELSE
					INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
						ID_PA_TAREA_ACT,
						ID_TAREA,
						ID_ACTIVIDAD
					)VALUES(
						NULL,
						v_id_cronograma_tarea_nue,
						v_id_actividad_proy_nuevo
					) RETURNING ID_PA_TAREA_ACT INTO v_id_cronograma_programa_act_nuevo;
					/*
					 * Se realiza paso información a historicos y seguimientos historicos
					 */
					FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS WHERE ID_PA_TAREA_ACT = cronogramaTareaAct.ID_PA_TAREA_ACT)
					LOOP 
						INSERT INTO SPDD_PA_CRONOGRA_TAREA_ACT_HIS(
							ID_PA_TAREA_ACT,
							ID_TAREA,
							ID_ACTIVIDAD,
							VERSION,
							ID_LS_ETAPA,
							ID_VALIDACION,
							VERSION_TAREA
						)VALUES(
							v_id_cronograma_programa_act_nuevo,
							v_id_cronograma_tarea_nue,
							v_id_actividad_proy_nuevo,
							icccronoact.VERSION,
							icccronoact.ID_LS_ETAPA,
							icccronoact.ID_VALIDACION,
							icccronoact.VERSION_TAREA
						);
					END LOOP;
					FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONO_TAREA_ACT_SEG WHERE ID_PA_TAREA_ACT = cronogramaTarea.ID_TAREA)
					LOOP 
                        DBMS_OUTPUT.PUT_LINE('id_tarea_nueva SPDD_PA_CRONO_TAREA_ACT_SEG: '||v_id_cronograma_tarea_nue);
						DBMS_OUTPUT.PUT_LINE('ID_ACTIVIDAD SPDD_PA_CRONO_TAREA_ACT_SEG: '||v_id_actividad_proy_nuevo);
						DBMS_OUTPUT.PUT_LINE('ID_PA_TAREA_ACT SPDD_PA_CRONO_TAREA_ACT_SEG: '||icccronoact.ID_PA_TAREA_ACT);
						UPDATE SPDD_PA_CRONO_TAREA_ACT_SEG 
						SET ID_TAREA = v_id_cronograma_tarea_nue, version_cronotarea_seg = v_version_cronograma_tarea_nue, ID_ACTIVIDAD = v_id_actividad_proy_nuevo
						WHERE ID_PA_TAREA_ACT = icccronoact.ID_PA_TAREA_ACT AND VERSION = icccronoact.VERSION;
					END LOOP; 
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
			
				/*
				 * Se realiza copia de historicos y seguimiento historico
				 */
				FOR icctareahis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_HIS WHERE ID_TAREA = cronogramaTareaSegundoNivel.ID_TAREA)
				LOOP 
					INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_HIS(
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
						VERSION,
						ID_LS_ETAPA,
						VERSION_TAREA,
						ID_VALIDACION,
						VERSION_CRONO,
						ACTIVIDAD
					)VALUES(
						v_id_cronograma_tarea_segundo,
						icctareahis.CODIGO,
						v_id_cronograma_nuevo_his,
						v_id_cronograma_tarea_nue,
						icctareahis.PONDERACION,
						icctareahis.ID_LS_TIPO_TAREA,
						icctareahis.HITO,
						icctareahis.DESCRIPCION,
						icctareahis.ID_LS_ESTADO_TAREA,
						icctareahis.LOGRO,
						icctareahis.VERSION,
						icctareahis.ID_LS_ETAPA,
						icctareahis.VERSION_TAREA,
						icctareahis.ID_VALIDACION,
						icctareahis.VERSION_CRONO,
						icctareahis.ACTIVIDAD
					);
				END LOOP;
			
				FOR icctareahis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_SEG WHERE ID_TAREA = cronogramaTareaSegundoNivel.ID_TAREA)
				LOOP 
					INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_SEG(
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
					)VALUES(
						v_id_cronograma_tarea_segundo,
						icctareahis.CODIGO,
						v_id_cronograma_nuevo_seg,
						v_id_cronograma_tarea_nue,
						icctareahis.PONDERACION,
						icctareahis.ID_LS_TIPO_TAREA,
						icctareahis.HITO,
						icctareahis.DESCRIPCION,
						icctareahis.ID_LS_ESTADO_TAREA,
						icctareahis.LOGRO,
						icctareahis.ACTIVIDAD,
						icctareahis.VERSION,
						icctareahis.VERSION_CRONO_SEG,
						icctareahis.VERSION_TAREAPADRE_SEG
					);
				END LOOP;
			
				FOR icctareaseg IN (SELECT * FROM SPDD_PA_TAREA_SEG spts WHERE ID_TAREA = cronogramaTareaSegundoNivel.ID_TAREA)
				LOOP 
					INSERT INTO SPDD_PA_TAREA_SEG(
						ID_SEG_TAREA,
						ID_TAREA,
						MES,
						EJECUTADO,
						FECHA_CORTE,
						VIGENCIA,
						VERSION_CRONOTAREA_SEG
					)VALUES(
						NULL,
						v_id_cronograma_tarea_segundo,
						icctareaseg.MES,
						icctareaseg.EJECUTADO,
						icctareaseg.FECHA_CORTE,
						icctareaseg.VIGENCIA,
						icctareaseg.VERSION_CRONOTAREA_SEG
					) RETURNING ID_SEG_TAREA INTO v_idtareaseg_nuevo;
			
					FOR icctareaseghis IN (SELECT * FROM SPDD_PA_TAREA_SEG_HIS WHERE ID_SEG_TAREA = icctareaseg.ID_SEG_TAREA)
					LOOP 
						INSERT INTO SPDD_PA_TAREA_SEG_HIS(
							ID_SEG_TAREA,
							ID_TAREA,
							MES,
							EJECUTADO,
							FECHA_CORTE,
							VIGENCIA,
							VERSION,
							VERSION_TAREA
						)VALUES(
							v_idtareaseg_nuevo,
							v_id_cronograma_tarea_segundo,
							icctareaseghis.MES,
							icctareaseghis.EJECUTADO,
							icctareaseghis.FECHA_CORTE,
							icctareaseghis.VIGENCIA,
							icctareaseghis.VERSION,
							icctareaseghis.VERSION_TAREA
						);
					END LOOP;
				END LOOP;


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
					) RETURNING ID_PROGRAMACION INTO v_id_cronograma_programa_nuevo;
					
					/*
					 * Se realiza copia de historicos y seguimiento historico
					 */
					FOR icccronoprogramhis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_PROGAMA_HIS WHERE ID_PROGRAMACION = cronogramaPrograma.ID_PROGRAMACION)
					LOOP 
						INSERT INTO SPDD_PA_CRONOGRAMA_PROGAMA_HIS(
							ID_PROGRAMACION,
							MES,
							VIGENCIA,
							VALOR,
							ID_TAREA,
							VERSION,
							ID_LS_ETAPA,
							ID_VALIDACION,
							VERSION_TAREA
						)VALUES(
							v_id_cronograma_programa_nuevo,
							icccronoprogramhis.MES,
							icccronoprogramhis.VIGENCIA,
							icccronoprogramhis.VALOR,
							v_id_cronograma_tarea_segundo,
							icccronoprogramhis.VERSION,
							icccronoprogramhis.ID_LS_ETAPA,
							icccronoprogramhis.ID_VALIDACION,
							icccronoprogramhis.VERSION_TAREA
						);
					END LOOP;
					FOR icccronoprogramhis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_PROGRAM_SEG WHERE ID_PROGRAMACION = cronogramaPrograma.ID_PROGRAMACION)
					LOOP 
						INSERT INTO SPDD_PA_CRONOGRAMA_PROGRAM_SEG(
							ID_PROGRAMACION,
							MES,
							VIGENCIA,
							VALOR,
							ID_TAREA,
							VERSION,
							VERSION_CRONOTAREA_SEG
						)VALUES(
							v_id_cronograma_programa_nuevo,
							icccronoprogramhis.MES,
							icccronoprogramhis.VIGENCIA,
							icccronoprogramhis.VALOR,
							v_id_cronograma_tarea_segundo,
							icccronoprogramhis.VERSION,
							icccronoprogramhis.VERSION_CRONOTAREA_SEG
						);
					END LOOP;
				
				END LOOP;
				CLOSE c_cronogramaPrograma;

				OPEN c_cronogramaTareaAct FOR SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_ACT WHERE ID_TAREA = cronogramaTareaSegundoNivel.ID_TAREA;
				LOOP
					FETCH c_cronogramaTareaAct INTO cronogramaTareaAct;
					EXIT WHEN c_cronogramaTareaAct%NOTFOUND;
                    BEGIN
	                    SELECT ID_ACTIVIDAD INTO v_id_actividad_proy_nuevo FROM SPDD_BP_PROY_INV_ACTIVIDAD ACT
						INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PRO ON PRO.ID_PRODUCTO = ACT.ID_PRODUCTO 
						INNER JOIN SPDD_BP_PROY_INV_META_PLAN META ON META.ID_PROY_META_PLAN = PRO.ID_PROY_META_PLAN 
						INNER JOIN SPDD_BP_PROY_INV_ESPECIF OBJ ON OBJ.ID_PROY_OBJ_ESPECIF = META.ID_PROY_OBJ_ESPECIF
						WHERE OBJ.ID_PROY_INVERSION = p_idProyInversionNuevo
                       	AND ACT.ID_ACTIVIDAD_PADRE = cronogramaTareaAct.ID_ACTIVIDAD;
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
						) RETURNING ID_PA_TAREA_ACT INTO v_id_cronograma_programa_act_nuevo;
						/*
						 * Se realiza paso información a historicos y seguimientos historicos
						 */
						FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS WHERE ID_PA_TAREA_ACT = cronogramaTareaAct.ID_PA_TAREA_ACT)
						LOOP 
							INSERT INTO SPDD_PA_CRONOGRA_TAREA_ACT_HIS(
								ID_PA_TAREA_ACT,
								ID_TAREA,
								ID_ACTIVIDAD,
								VERSION,
								ID_LS_ETAPA,
								ID_VALIDACION,
								VERSION_TAREA
							)VALUES(
								v_id_cronograma_programa_act_nuevo,
								v_id_cronograma_tarea_segundo,
								icccronoact.ID_ACTIVIDAD,
								icccronoact.VERSION,
								icccronoact.ID_LS_ETAPA,
								icccronoact.ID_VALIDACION,
								icccronoact.VERSION_TAREA
							);
						END LOOP;
						FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONO_TAREA_ACT_SEG WHERE ID_TAREA = cronogramaTareaSegundoNivel.ID_TAREA)
						LOOP 
							UPDATE SPDD_PA_CRONO_TAREA_ACT_SEG 
							SET ID_TAREA = v_id_cronograma_tarea_segundo
							WHERE ID_PA_TAREA_ACT = icccronoact.ID_PA_TAREA_ACT AND version = icccronoact.VERSION;
						END LOOP; 
					ELSE
						INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
							ID_PA_TAREA_ACT,
							ID_TAREA,
							ID_ACTIVIDAD
						)VALUES(
							NULL,
							v_id_cronograma_tarea_segundo,
							v_id_actividad_proy_nuevo
						) RETURNING ID_PA_TAREA_ACT INTO v_id_cronograma_programa_act_nuevo;
						/*
						 * Se realiza paso información a historicos y seguimientos historicos
						 */
						FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS WHERE ID_PA_TAREA_ACT = cronogramaTareaAct.ID_PA_TAREA_ACT)
						LOOP 
							INSERT INTO SPDD_PA_CRONOGRA_TAREA_ACT_HIS(
								ID_PA_TAREA_ACT,
								ID_TAREA,
								ID_ACTIVIDAD,
								VERSION,
								ID_LS_ETAPA,
								ID_VALIDACION,
								VERSION_TAREA
							)VALUES(
								v_id_cronograma_programa_act_nuevo,
								v_id_cronograma_tarea_segundo,
								v_id_actividad_proy_nuevo,
								icccronoact.VERSION,
								icccronoact.ID_LS_ETAPA,
								icccronoact.ID_VALIDACION,
								icccronoact.VERSION_TAREA
							);
						END LOOP;
						FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONO_TAREA_ACT_SEG WHERE ID_TAREA = cronogramaTareaSegundoNivel.ID_TAREA)
						LOOP 
							UPDATE SPDD_PA_CRONO_TAREA_ACT_SEG 
							SET ID_TAREA = v_id_cronograma_tarea_segundo, ID_ACTIVIDAD = v_id_actividad_proy_nuevo
							WHERE ID_PA_TAREA_ACT = icccronoact.ID_PA_TAREA_ACT AND VERSION = icccronoact.VERSION;
						END LOOP; 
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
				
					/*
					 * Se realiza copia de historicos y seguimiento historico
					 */
					FOR icctareahis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_HIS WHERE ID_TAREA = cronogramaTareaTercerNivel.ID_TAREA)
					LOOP 
						INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_HIS(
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
							VERSION,
							ID_LS_ETAPA,
							VERSION_TAREA,
							ID_VALIDACION,
							VERSION_CRONO,
							ACTIVIDAD
						)VALUES(
							v_id_cronograma_tarea_tercer,
							icctareahis.CODIGO,
							v_id_cronograma_nuevo_his,
							v_id_cronograma_tarea_segundo,
							icctareahis.PONDERACION,
							icctareahis.ID_LS_TIPO_TAREA,
							icctareahis.HITO,
							icctareahis.DESCRIPCION,
							icctareahis.ID_LS_ESTADO_TAREA,
							icctareahis.LOGRO,
							icctareahis.VERSION,
							icctareahis.ID_LS_ETAPA,
							icctareahis.VERSION_TAREA,
							icctareahis.ID_VALIDACION,
							icctareahis.VERSION_CRONO,
							icctareahis.ACTIVIDAD
						);
					END LOOP;
				
					FOR icctareahis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_SEG WHERE ID_TAREA = cronogramaTareaTercerNivel.ID_TAREA)
					LOOP 
						INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_SEG(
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
						)VALUES(
							v_id_cronograma_tarea_tercer,
							icctareahis.CODIGO,
							v_id_cronograma_nuevo_seg,
							v_id_cronograma_tarea_segundo,
							icctareahis.PONDERACION,
							icctareahis.ID_LS_TIPO_TAREA,
							icctareahis.HITO,
							icctareahis.DESCRIPCION,
							icctareahis.ID_LS_ESTADO_TAREA,
							icctareahis.LOGRO,
							icctareahis.ACTIVIDAD,
							icctareahis.VERSION,
							icctareahis.VERSION_CRONO_SEG,
							icctareahis.VERSION_TAREAPADRE_SEG
						);
					END LOOP;
				
					FOR icctareaseg IN (SELECT * FROM SPDD_PA_TAREA_SEG spts WHERE ID_TAREA = cronogramaTareaTercerNivel.ID_TAREA)
					LOOP 
						INSERT INTO SPDD_PA_TAREA_SEG(
							ID_SEG_TAREA,
							ID_TAREA,
							MES,
							EJECUTADO,
							FECHA_CORTE,
							VIGENCIA,
							VERSION_CRONOTAREA_SEG
						)VALUES(
							NULL,
							v_id_cronograma_tarea_tercer,
							icctareaseg.MES,
							icctareaseg.EJECUTADO,
							icctareaseg.FECHA_CORTE,
							icctareaseg.VIGENCIA,
							icctareaseg.VERSION_CRONOTAREA_SEG
						)RETURNING ID_SEG_TAREA INTO v_idtareaseg_nuevo;
			
						FOR icctareaseghis IN (SELECT * FROM SPDD_PA_TAREA_SEG_HIS WHERE ID_SEG_TAREA = icctareaseg.ID_SEG_TAREA)
						LOOP 
							INSERT INTO SPDD_PA_TAREA_SEG_HIS(
								ID_SEG_TAREA,
								ID_TAREA,
								MES,
								EJECUTADO,
								FECHA_CORTE,
								VIGENCIA,
								VERSION,
								VERSION_TAREA
							)VALUES(
								v_idtareaseg_nuevo,
								v_id_cronograma_tarea_tercer,
								icctareaseghis.MES,
								icctareaseghis.EJECUTADO,
								icctareaseghis.FECHA_CORTE,
								icctareaseghis.VIGENCIA,
								icctareaseghis.VERSION,
								icctareaseghis.VERSION_TAREA
							);
						END LOOP;
					END LOOP;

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
						) RETURNING ID_PROGRAMACION INTO v_id_cronograma_programa_nuevo;
						/*
						 * Se realiza copia de historicos y seguimiento historico
						 */
						FOR icccronoprogramhis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_PROGAMA_HIS WHERE ID_PROGRAMACION = cronogramaPrograma.ID_PROGRAMACION)
						LOOP 
							INSERT INTO SPDD_PA_CRONOGRAMA_PROGAMA_HIS(
								ID_PROGRAMACION,
								MES,
								VIGENCIA,
								VALOR,
								ID_TAREA,
								VERSION,
								ID_LS_ETAPA,
								ID_VALIDACION,
								VERSION_TAREA
							)VALUES(
								v_id_cronograma_programa_nuevo,
								icccronoprogramhis.MES,
								icccronoprogramhis.VIGENCIA,
								icccronoprogramhis.VALOR,
								v_id_cronograma_tarea_tercer,
								icccronoprogramhis.VERSION,
								icccronoprogramhis.ID_LS_ETAPA,
								icccronoprogramhis.ID_VALIDACION,
								icccronoprogramhis.VERSION_TAREA
							);
						END LOOP;
						FOR icccronoprogramhis IN (SELECT * FROM SPDD_PA_CRONOGRAMA_PROGRAM_SEG WHERE ID_PROGRAMACION = cronogramaPrograma.ID_PROGRAMACION)
						LOOP 
							INSERT INTO SPDD_PA_CRONOGRAMA_PROGRAM_SEG(
								ID_PROGRAMACION,
								MES,
								VIGENCIA,
								VALOR,
								ID_TAREA,
								VERSION,
								VERSION_CRONOTAREA_SEG
							)VALUES(
								v_id_cronograma_programa_nuevo,
								icccronoprogramhis.MES,
								icccronoprogramhis.VIGENCIA,
								icccronoprogramhis.VALOR,
								v_id_cronograma_tarea_tercer,
								icccronoprogramhis.VERSION,
								icccronoprogramhis.VERSION_CRONOTAREA_SEG
							);
						END LOOP;
					END LOOP;
					CLOSE c_cronogramaPrograma;

					OPEN c_cronogramaTareaAct FOR SELECT * FROM SPDD_PA_CRONOGRAMA_TAREA_ACT WHERE ID_TAREA = cronogramaTareaTercerNivel.ID_TAREA;
					LOOP
						FETCH c_cronogramaTareaAct INTO cronogramaTareaAct;
						EXIT WHEN c_cronogramaTareaAct%NOTFOUND;
                        BEGIN
                            SELECT ID_ACTIVIDAD INTO v_id_actividad_proy_nuevo FROM SPDD_BP_PROY_INV_ACTIVIDAD ACT
							INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PRO ON PRO.ID_PRODUCTO = ACT.ID_PRODUCTO 
							INNER JOIN SPDD_BP_PROY_INV_META_PLAN META ON META.ID_PROY_META_PLAN = PRO.ID_PROY_META_PLAN 
							INNER JOIN SPDD_BP_PROY_INV_ESPECIF OBJ ON OBJ.ID_PROY_OBJ_ESPECIF = META.ID_PROY_OBJ_ESPECIF
							WHERE OBJ.ID_PROY_INVERSION = p_idProyInversionNuevo
                           	AND ACT.ID_ACTIVIDAD_PADRE = cronogramaTareaAct.ID_ACTIVIDAD;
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
							) RETURNING ID_PA_TAREA_ACT INTO v_id_cronograma_programa_act_nuevo;
							/*
							 * Se realiza paso información a historicos y seguimientos historicos
							 */
							FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS WHERE ID_PA_TAREA_ACT = cronogramaTareaAct.ID_PA_TAREA_ACT)
							LOOP 
								INSERT INTO SPDD_PA_CRONOGRA_TAREA_ACT_HIS(
									ID_PA_TAREA_ACT,
									ID_TAREA,
									ID_ACTIVIDAD,
									VERSION,
									ID_LS_ETAPA,
									ID_VALIDACION,
									VERSION_TAREA
								)VALUES(
									v_id_cronograma_programa_act_nuevo,
									v_id_cronograma_tarea_tercer,
									icccronoact.VERSION,
									icccronoact.ID_ACTIVIDAD,
									icccronoact.ID_LS_ETAPA,
									icccronoact.ID_VALIDACION,
									icccronoact.VERSION_TAREA
								);
							END LOOP;
							FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONO_TAREA_ACT_SEG WHERE ID_TAREA = cronogramaTareaTercerNivel.ID_TAREA)
							LOOP 
								UPDATE SPDD_PA_CRONO_TAREA_ACT_SEG 
								SET ID_TAREA = v_id_cronograma_tarea_tercer
								WHERE ID_PA_TAREA_ACT = icccronoact.ID_PA_TAREA_ACT AND VERSION = icccronoact.VERSION;
							END LOOP;
						ELSE
							INSERT INTO SPDD_PA_CRONOGRAMA_TAREA_ACT(
								ID_PA_TAREA_ACT,
								ID_TAREA,
								ID_ACTIVIDAD
							)VALUES(
								NULL,
								v_id_cronograma_tarea_tercer,
								v_id_actividad_proy_nuevo
							) RETURNING ID_PA_TAREA_ACT INTO v_id_cronograma_programa_act_nuevo;
							/*
							 * Se realiza paso información a historicos y seguimientos historicos
							 */
							FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONOGRA_TAREA_ACT_HIS WHERE ID_PA_TAREA_ACT = cronogramaTareaAct.ID_PA_TAREA_ACT)
							LOOP 
								DBMS_OUTPUT.PUT_LINE('version SPDD_PA_CRONOGRA_TAREA_ACT_HIS: '||icccronoact.VERSION);
								INSERT INTO SPDD_PA_CRONOGRA_TAREA_ACT_HIS(
									ID_PA_TAREA_ACT,
									ID_TAREA,
									ID_ACTIVIDAD,
									VERSION,
									ID_LS_ETAPA,
									ID_VALIDACION,
									VERSION_TAREA
								)VALUES(
									v_id_cronograma_programa_act_nuevo,
									v_id_cronograma_tarea_tercer,
									icccronoact.ID_ACTIVIDAD,
									icccronoact.VERSION,
									icccronoact.ID_LS_ETAPA,
									icccronoact.ID_VALIDACION,
									icccronoact.VERSION_TAREA
								);
							END LOOP;
							FOR icccronoact IN (SELECT * FROM SPDD_PA_CRONO_TAREA_ACT_SEG WHERE ID_TAREA = cronogramaTareaTercerNivel.ID_TAREA)
							LOOP 
								UPDATE SPDD_PA_CRONO_TAREA_ACT_SEG 
								SET ID_TAREA = v_id_cronograma_tarea_tercer , ID_ACTIVIDAD = v_id_actividad_proy_nuevo
								WHERE ID_PA_TAREA_ACT = icccronoact.ID_PA_TAREA_ACT AND VERSION = icccronoact.VERSION;
							END LOOP;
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
END SP_SPDD_COPY_CRONOGRAMA_TAREAS;
/