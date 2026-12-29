--------------------------------------------------------
--  DDL for Procedure SP_PDD_COPY_IP
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_PDD_COPY_IP" 
IS

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;

---------------------------------------------------------------------------------------
    -- VERSIÓN   AUTOR       FECHA        MOTIVO
    ---------------------------------------------------------------------------------------
    -- 1.0.0.0   LCEBALLOSA 06-03-2023  Se crea PA para la creación de histórico de componentes del PDD
    -- 1.0.0.2   LCEBALLOSA 20-04-2023  Se ajusta el proceso evitar agregar registros que ya se encuentran.

	CURSOR c_spdd_pdd IS
		SELECT pdd.* FROM SPDD_PDD pdd;

	CURSOR c_pdds_indicador_entidad (id_pdd NUMBER :=0) IS 

			SELECT DISTINCT 
			spmie.ID_MP_IND_ENTIDAD as ID_MP_IND_ENTIDAD,
			spmie.PONDERACION as PONDERACION_ENTIDAD,
			spmie.MAGNITUD as MAGNITUD_ENTIDAD

			FROM SPDD_PDD_MP_INDICADOR_ENTIDAD spmie 

			INNER JOIN SPDD_PDD_MP_INDICADOR spmi ON  SPMIE .ID_META_PROD_IND  = SPMI.ID_META_PROD_IND 
			INNER JOIN SPDD_PDD_META_PRODUCTO spmp ON spmp.ID_META_PRODUCTO = spmi.ID_META_PRODUCTO 
			INNER JOIN SPDD_PDD_META_RESULTADO spmr ON spmr.ID_META_RESULTADO = spmp.ID_META_RESULTADO
			INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna ON spna.ID_ATRIBUTO = spmr.ID_PROY_ESTRATEGICO 
			INNER JOIN SPDD_PDD_NIVEL spn ON spn.ID_PDD_NIVEL = spna.ID_PDD_NIVEL 

			WHERE spn.ID_PLAN_DESARROLLO = id_pdd;

	CURSOR c_pdds_indicador (id_pdd NUMBER :=0) IS 

			SELECT DISTINCT 
			spmi.ID_META_PROD_IND as ID_META_PROD_IND, 
			spmi.PONDERACION as PONDERACION_INDICADOR

			FROM SPDD_PDD_MP_INDICADOR_ENTIDAD spmie 

			INNER JOIN SPDD_PDD_MP_INDICADOR spmi ON  SPMIE .ID_META_PROD_IND  = SPMI.ID_META_PROD_IND 
			INNER JOIN SPDD_PDD_META_PRODUCTO spmp ON spmp.ID_META_PRODUCTO = spmi.ID_META_PRODUCTO 
			INNER JOIN SPDD_PDD_META_RESULTADO spmr ON spmr.ID_META_RESULTADO = spmp.ID_META_RESULTADO
			INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna ON spna.ID_ATRIBUTO = spmr.ID_PROY_ESTRATEGICO 
			INNER JOIN SPDD_PDD_NIVEL spn ON spn.ID_PDD_NIVEL = spna.ID_PDD_NIVEL 

			WHERE spn.ID_PLAN_DESARROLLO = id_pdd;

	CURSOR c_pdds_meta_producto (id_pdd NUMBER :=0) IS 

			SELECT DISTINCT 
			spmp.ID_META_PRODUCTO as ID_META_PRODUCTO,
			spmp.PONDERACION as PONDERACION_META_PRODUCTO,
			spmp.MAGNITUD as MAGNITUD_META_PRODUCTO

			FROM SPDD_PDD_MP_INDICADOR_ENTIDAD spmie 

			INNER JOIN SPDD_PDD_MP_INDICADOR spmi ON  SPMIE .ID_META_PROD_IND  = SPMI.ID_META_PROD_IND 
			INNER JOIN SPDD_PDD_META_PRODUCTO spmp ON spmp.ID_META_PRODUCTO = spmi.ID_META_PRODUCTO 
			INNER JOIN SPDD_PDD_META_RESULTADO spmr ON spmr.ID_META_RESULTADO = spmp.ID_META_RESULTADO
			INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna ON spna.ID_ATRIBUTO = spmr.ID_PROY_ESTRATEGICO 
			INNER JOIN SPDD_PDD_NIVEL spn ON spn.ID_PDD_NIVEL = spna.ID_PDD_NIVEL 

			WHERE spn.ID_PLAN_DESARROLLO = id_pdd;


BEGIN

	FOR pdd IN c_spdd_pdd LOOP

		anio_inicial := TO_NUMBER(pdd.YEAR_INICIO);

		anios := (pdd.YEAR_FINAL - pdd.YEAR_INICIO);

		FOR niv IN c_pdds_indicador_entidad(pdd.ID_PLAN_DESARROLLO)

		LOOP

			FOR counter in 0..anios

			LOOP

				INSERT INTO SPDD_PDD_MP_INDICADOR_ENTIDAD_HIS_ 
				VALUES (null, niv.ID_MP_IND_ENTIDAD, niv.PONDERACION_ENTIDAD , anio_inicial + counter, niv.MAGNITUD_ENTIDAD);

			END LOOP;

		END LOOP;

	FOR niv IN c_pdds_indicador(pdd.ID_PLAN_DESARROLLO)

		LOOP

			FOR counter in 0..anios

			LOOP

				INSERT INTO SPDD_PDD_MP_INDICADOR_HIS  
				VALUES(null,niv.ID_META_PROD_IND,niv.PONDERACION_INDICADOR, anio_inicial + counter);

			END LOOP;

		END LOOP;

	FOR niv IN c_pdds_meta_producto(pdd.ID_PLAN_DESARROLLO)

		LOOP

			FOR counter in 0..anios

			LOOP
				INSERT INTO SPDD_PDD_META_PRODUCTO_HIS 
				VALUES(niv.ID_META_PRODUCTO,null, niv.PONDERACION_META_PRODUCTO, anio_inicial + counter);

			END LOOP;

		END LOOP;





	END LOOP;

COMMIT;
END SP_PDD_COPY_IP;
  GRANT EXECUTE ON "SPDD"."SP_PDD_COPY_IP" TO "SPDD_ADMIN"
