--------------------------------------------------------
--  DDL for Procedure SP_PDD_HIS_MP_INDICADOR
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_PDD_HIS_MP_INDICADOR" (
P_ID_META_PROD_IND in NUMBER, 
P_PONDERACION_INDICADOR in NUMBER
)
AS
---------------------------------------------------------------------------------------
    -- VERSION   AUTOR       FECHA        MOTIVO
    ---------------------------------------------------------------------------------------
    -- 1.0.0.0   LCEBALLOSA 06-03-2023  Se crea PA para la creacion de histOrico de componente meta producto del PDD
	-- 1.0.0.2   LCEBALLOSA 20-04-2023  Se ajusta el proceso para evitar la variable de plan de desarrollo

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;
	existe_registro				NUMBER :=0;

BEGIN

	SELECT COUNT(*) into existe_registro FROM SPDD_PDD_MP_INDICADOR_HIS spmih WHERE SPMIH .ID_META_PROD_IND  = P_ID_META_PROD_IND;


	IF existe_registro = 0 THEN

		BEGIN 
			SELECT  ( sp.YEAR_FINAL - sp.YEAR_INICIO), sp.YEAR_INICIO INTO anios,anio_inicial  FROM SPDD_PDD_MP_INDICADOR spmie 

						INNER JOIN SPDD_PDD_META_PRODUCTO spmp ON spmp.ID_META_PRODUCTO = spmie.ID_META_PRODUCTO 
						INNER JOIN SPDD_PDD_META_RESULTADO spmr ON spmr.ID_META_RESULTADO = spmp.ID_META_RESULTADO
						INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna ON spna.ID_ATRIBUTO = spmr.ID_PROY_ESTRATEGICO 
						INNER JOIN SPDD_PDD_NIVEL spn ON spn.ID_PDD_NIVEL = spna.ID_PDD_NIVEL 
						INNER JOIN SPDD_PDD sp ON spn.ID_PLAN_DESARROLLO = sp.ID_PLAN_DESARROLLO 

			WHERE  spmie.ID_META_PROD_IND = P_ID_META_PROD_IND;

			FOR counter in 0..anios

				LOOP

					INSERT INTO SPDD_PDD_MP_INDICADOR_HIS  
					VALUES(null,P_ID_META_PROD_IND,P_PONDERACION_INDICADOR, anio_inicial + counter);

			END LOOP;
		EXCEPTION WHEN OTHERS THEN
			 DBMS_OUTPUT.PUT_LINE('Se ha producido un error: ' || SQLERRM);
		END;

	ELSE

		UPDATE SPDD_PDD_MP_INDICADOR_HIS spmi SET SPMI.PONDERACION = P_PONDERACION_INDICADOR WHERE SPMI.ID_META_PROD_IND  =P_ID_META_PROD_IND
		AND spmi.VIGENCIA >= (SELECT pg.ARGUMENTO FROM SPDD_PARAMETRO_GENERAL pg WHERE pg.CODIGO_PARAMETRO = 8);

	END IF;


END SP_PDD_HIS_MP_INDICADOR;
  GRANT EXECUTE ON "SPDD"."SP_PDD_HIS_MP_INDICADOR" TO "SPDD_CONSULTA"
  GRANT EXECUTE ON "SPDD"."SP_PDD_HIS_MP_INDICADOR" TO "SPDD_ADMIN"
