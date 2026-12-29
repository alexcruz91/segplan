CREATE OR REPLACE PROCEDURE SPDD.SP_TRASPASO_INDICADORES_REPRO(p_vigencia IN NUMBER)
AS
/**
 * @author Freddy Sabogal
 * @version 1.0 Traspasa la información de Seguimiento a Reprogramacion de indicadores 
 * Para las tipologías de indicadores tipo “suma” solo en caso que la ejecución sea inferior o igual a lo programado
 */
	v_tipologia_suma NUMBER;
	PRAGMA autonomous_transaction; -- Permite que el commit solo se aplique a las
                                 -- transacciones en el contexto del procedimiento
BEGIN
	SELECT VALOR INTO v_tipologia_suma FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'MP_ENT_ANUAL_SUMA';
	FOR iccind IN (SELECT DISTINCT IND.* FROM SPDD_PA_IND_SEGUIMIENTO SEG
					INNER JOIN SPDD_PA_INDICADOR_SEG INDSEG ON INDSEG.ID_PA_INDICADOR = SEG.ID_PA_INDICADOR AND INDSEG.VERSION = SEG.VERSION_INDICADOR_SEG 
					INNER JOIN SPDD_PA_INDICADOR IND ON IND.ID_PA_INDICADOR = INDSEG.ID_PA_INDICADOR 
					INNER JOIN SPDD_PDD_MP_INDICADOR_ENTIDAD MP ON MP.ID_MP_IND_ENTIDAD = IND.ID_MP_IND_ENTIDAD 
					WHERE SEG.VIGENCIA = p_vigencia AND MP.ID_LS_TIPO_ANUAL = v_tipologia_suma)
	LOOP --Obtiene los indicadores de tipologia suma que tienen seguimiento para la vigencia solicitada
		FOR icanua IN (SELECT * FROM SPDD_PA_INDICADOR_ANUALIZA WHERE ID_PA_INDICADOR = iccind.ID_PA_INDICADOR AND VIGENCIA = p_vigencia)
		LOOP
			FOR iccseg IN (SELECT * FROM SPDD_PA_IND_SEGUIMIENTO WHERE ID_PA_INDICADOR = iccind.ID_PA_INDICADOR AND VIGENCIA = p_vigencia)
			LOOP 
				IF iccseg.MAGNITUD <= icanua.MAGNITUD THEN 
					UPDATE SPDD_PA_INDICADOR_ANUALIZA SET MAGNITUD = iccseg.MAGNITUD WHERE ID_ANUALIZA_IND = icanua.ID_ANUALIZA_IND;
				END IF;
			END LOOP;
		END LOOP;
	END LOOP;
	COMMIT;
END SP_TRASPASO_INDICADORES_REPRO;
/