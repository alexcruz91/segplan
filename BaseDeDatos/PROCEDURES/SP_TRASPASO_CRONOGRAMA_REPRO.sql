--------------------------------------------------------
--  DDL for Procedure SP_TRASPASO_CRONOGRAMA_REPRO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_TRASPASO_CRONOGRAMA_REPRO" (p_idProyInversion IN NUMBER, p_vigencia IN NUMBER, p_idvalidacion IN NUMBER)
AS
/*
 * @author Freddy Sabogal
 * @version 1.0 Traspasa la ejecucion de cronograma (seguimiento) a las tablas de edicion (reprogramacion) 
 * en los meses determinados por la planificacion de seguimiento
*/
	V_MES NUMBER;
	V_LIMITE NUMBER;
	V_MES_REAL NUMBER;
	PRAGMA autonomous_transaction; -- Permite que el commit solo se aplique a las
                                 -- transacciones en el contexto del procedimiento
BEGIN
	SELECT EXTRACT(MONTH FROM plan.FECHA_REPORTE) INTO V_MES FROM SPDD_PA_AFS_PLANIFICACION plan 
	INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION val ON val.ID_PLANIFICACION = plan.ID_PLANIFICACION 
	WHERE val.ID_VALIDACION = p_idvalidacion;
	V_LIMITE := V_MES - 2;
	V_MES := V_MES + 1;
	WHILE V_MES > V_LIMITE LOOP
		V_MES := V_MES - 1;
		V_MES_REAL := V_MES;
		IF V_MES <= 0 THEN
			V_MES_REAL := V_MES + 12;
		END IF;
	-- Obtener los seguimientos de un proyecto y por mes de vigencia
		FOR iccseg IN (SELECT DISTINCT SEG.* FROM SPDD_PA_TAREA_SEG SEG 
						INNER JOIN SPDD_PA_CRONOGRAMA_TAREA_SEG TAREA ON TAREA.ID_TAREA = SEG.ID_TAREA AND SEG.VERSION_CRONOTAREA_SEG = TAREA.VERSION
						INNER JOIN SPDD_PA_CRONOGRAMA_SEG CRONO ON CRONO.ID_PA_CRONOGRAMA = TAREA.ID_PA_CRONOGRAMA AND CRONO.VERSION = TAREA.VERSION_CRONO_SEG
						WHERE CRONO.ID_PROY_INVERSION = p_idProyInversion AND SEG.MES = V_MES_REAL AND SEG.VIGENCIA = p_vigencia
						AND SEG.ID_VALIDACION = p_idvalidacion)
		LOOP 
			FOR iccprog IN (SELECT * FROM SPDD_PA_CRONOGRAMA_PROGRAMA WHERE ID_TAREA = iccseg.ID_TAREA AND MES = iccseg.MES AND VIGENCIA = p_vigencia)
			LOOP 
				-- Si el ejecutado es inferior a lo programado hace el reemplazo
				IF iccseg.EJECUTADO IS NOT NULL AND iccseg.EJECUTADO < iccprog.VALOR THEN
					--DBMS_OUTPUT.PUT_LINE('TAREA: '||iccseg.ID_TAREA||'PROGRAMADO: '||iccprog.VALOR||' EJECUTADO: '||iccseg.EJECUTADO);
					UPDATE SPDD_PA_CRONOGRAMA_PROGRAMA SET VALOR = iccseg.EJECUTADO WHERE ID_PROGRAMACION = iccprog.ID_PROGRAMACION;
				END IF;
			END LOOP;
		END LOOP;
	END LOOP;
	COMMIT;
END SP_TRASPASO_CRONOGRAMA_REPRO;
  GRANT EXECUTE ON "SPDD"."SP_TRASPASO_CRONOGRAMA_REPRO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_TRASPASO_CRONOGRAMA_REPRO" TO "SPDD_CONSULTA"
