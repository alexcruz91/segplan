--------------------------------------------------------
--  DDL for Procedure SP_COPIA_SUMA_REPRO_ENTIDAD
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_COPIA_SUMA_REPRO_ENTIDAD" (p_idProyInversion IN NUMBER, p_vigencia IN NUMBER, p_idvalidacion IN NUMBER)
AS
/*
 * @author Freddy Sabogal
 * @version 1.0 Traspasa la ejecucion de magnitud y recursos (seguimiento) a las tablas de edicion (reprogramacion)
 * @version 1.1 Traspasa la ejecucion de magnitud (seguimiento) a las tablas de edicion (reprogramacion) cuando la ejecucion no es mayor a lo programado
*/
	v_tipologia_suma NUMBER;
	v_vigencia_posterior NUMBER;
	v_magnitud_contratada NUMBER;

	PRAGMA autonomous_transaction; -- Permite que el commit solo se aplique a las
                                 -- transacciones en el contexto del procedimiento
BEGIN
		SELECT VALOR INTO v_tipologia_suma FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'MP_ENT_ANUAL_SUMA';
		SELECT VALOR INTO v_vigencia_posterior FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PA_PROGRAMADO_VIGENCIA_POSTERIOR';
		FOR iccact IN (SELECT DISTINCT ACT.* FROM SPDD_BP_PROY_INV_ACTIVIDAD ACT 
						INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PRO ON PRO.ID_PRODUCTO = ACT.ID_PRODUCTO 
						INNER JOIN SPDD_BP_PROY_INV_META_PLAN META ON META.ID_PROY_META_PLAN = PRO.ID_PROY_META_PLAN 
						INNER JOIN SPDD_BP_PROY_INV_ESPECIF OBJ ON OBJ.ID_PROY_OBJ_ESPECIF = META.ID_PROY_OBJ_ESPECIF 
						WHERE OBJ.ID_PROY_INVERSION = p_idProyInversion) 
		LOOP 
			FOR iccpaact IN (SELECT DISTINCT paaa.* FROM SPDD_PA_ACT_UBI_DESAGREGAC_HIS paud
							INNER JOIN SPDD_PA_ACT_UBI_DESAG_ANUA_HIS pauda ON pauda.ID_DESAGREGA = paud.ID_DESAGREGA AND paud.VERSION_DESAG_ANUA = pauda.VERSION
							INNER JOIN SPDD_PA_ACT_UBICACION_HIS paau ON paau.ID_PA_UBICACION = pauda.ID_PA_UBICACION AND paau.VERSION = pauda.VERSION_UBI
							INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS paaa ON paaa.ID_PA_ACTIVIDAD = paau.ID_PA_ACTIVIDAD AND paaa.VERSION = paau.VERSION_ACT
							WHERE paaa.ID_ACTIVIDAD = iccact.ID_ACTIVIDAD AND paud.VIGENCIA = p_vigencia AND (paud.RECURSOS IS NOT NULL OR paud.MAGNITUD IS NOT NULL) 
							AND paud.ID_VALIDACION = p_idvalidacion AND paaa.ID_VALIDACION IS NOT NULL AND paud.VERSION = (SELECT MAX(m.VERSION) FROM SPDD_PA_ACT_UBI_DESAGREGAC_HIS m
							INNER JOIN SPDD_PA_ACT_UBI_DESAG_ANUA_HIS pauda ON pauda.ID_DESAGREGA = m.ID_DESAGREGA AND m.VERSION_DESAG_ANUA = pauda.VERSION
							INNER JOIN SPDD_PA_ACT_UBICACION_HIS paau ON paau.ID_PA_UBICACION = pauda.ID_PA_UBICACION AND paau.VERSION = pauda.VERSION_UBI
							INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS paaa ON paaa.ID_PA_ACTIVIDAD = paau.ID_PA_ACTIVIDAD AND paaa.VERSION = paau.VERSION_ACT
							WHERE paaa.ID_ACTIVIDAD = iccact.ID_ACTIVIDAD AND paud.VIGENCIA = p_vigencia AND (paud.RECURSOS IS NOT NULL OR paud.MAGNITUD IS NOT NULL) 
							AND paud.ID_VALIDACION = p_idvalidacion AND paaa.ID_VALIDACION IS NOT NULL)) 
			LOOP 
				IF iccpaact.ID_LS_TIPO_ANUA = v_tipologia_suma AND iccpaact.ID_LS_TIPO_PROGR <> v_vigencia_posterior THEN 
					FOR iccubi IN (SELECT * FROM SPDD_PA_ACT_UBICACION_HIS 
									WHERE ID_PA_ACTIVIDAD = iccpaact.ID_PA_ACTIVIDAD 
									AND ID_VALIDACION = p_idvalidacion ORDER BY ID_PA_UBICACION DESC)
					LOOP 
						v_magnitud_contratada := null;
						FOR iccsegmag IN (SELECT DISTINCT SEGMAG.* FROM SPDD_PA_ACT_UBI_SEG_MAG_HIS SEGMAG WHERE SEGMAG.ID_PA_UBICACION = iccubi.ID_PA_UBICACION
											AND SEGMAG.YEAR_FINANCIACION = p_vigencia AND SEGMAG.VERSION = p_idvalidacion
											ORDER BY SEGMAG.ID_UBI_SEG DESC FETCH FIRST 1 ROWS ONLY)
						LOOP

							BEGIN 
								SELECT VIG.MAGNITUD_CONT INTO v_magnitud_contratada FROM SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS VIG
								WHERE VIG.ID_UBI_SEG = iccsegmag.ID_UBI_SEG AND VIG.VIGENCIA = p_vigencia AND VIG.VERSION = p_idvalidacion;
								EXCEPTION WHEN NO_DATA_FOUND THEN 
									v_magnitud_contratada := NULL; 
							END;
						END LOOP;

						FOR iccdes IN (SELECT DISTINCT DES.* FROM SPDD_PA_ACT_UBI_DESAGREGA_ANUA anua 
										INNER JOIN SPDD_PA_ACT_UBI_DESAGREGACION DES ON DES.ID_DESAGREGA = anua.ID_DESAGREGA 
										WHERE anua.ID_PA_UBICACION = iccubi.ID_PA_UBICACION AND anua.VIGENCIA = p_vigencia
										AND DES.VIGENCIA = p_vigencia)
						LOOP 
							IF iccdes.MAGNITUD >= NVL(v_magnitud_contratada,0) THEN
								UPDATE SPDD_PA_ACT_UBI_DESAGREGACION DES SET DES.MAGNITUD = NVL(v_magnitud_contratada,0)
								WHERE DES.ID_DESAGREGA_ANUA =  iccdes.ID_DESAGREGA_ANUA;
							END IF;
						END LOOP;

					END LOOP;
				END IF;
			END LOOP;
		END LOOP;
	COMMIT;
END SP_COPIA_SUMA_REPRO_ENTIDAD;
  GRANT EXECUTE ON "SPDD"."SP_COPIA_SUMA_REPRO_ENTIDAD" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_COPIA_SUMA_REPRO_ENTIDAD" TO "SPDD_CONSULTA"
