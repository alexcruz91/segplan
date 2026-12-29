--------------------------------------------------------
--  DDL for Procedure SP_PDD_HIS_INDICADOR_ENTIDAD
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_PDD_HIS_INDICADOR_ENTIDAD" (
P_ID_MP_IND_ENTIDAD IN NUMBER, 
P_MAGNITUD_ENTIDAD IN NUMBER
)
AS
---------------------------------------------------------------------------------------
    -- VERSIÓN   AUTOR       FECHA        MOTIVO
    ---------------------------------------------------------------------------------------
    -- 1.0.0.0   LCEBALLOSA 06-03-2023  Se crea PA para la creación de histórico de componente indicador entidad del PDD
    -- 1.0.0.2   LCEBALLOSA 20-04-2023  Se ajusta el proceso evitar agregar registros que ya se encuentran.

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;
	ponderacion 				NUMBER :=0;
	existe_registro				NUMBER :=0;

BEGIN

	SELECT COUNT(*) into existe_registro FROM SPDD_PDD_MP_INDICADOR_ENTIDAD_HIS_ spmpie WHERE spmpie.ID_MP_IND_ENTIDAD  = P_ID_MP_IND_ENTIDAD;

	IF existe_registro = 0 THEN

		SELECT  ( sp.YEAR_FINAL - sp.YEAR_INICIO), sp.YEAR_INICIO, spmie.PONDERACION  INTO anios,anio_inicial,ponderacion  FROM SPDD_PDD_MP_INDICADOR_ENTIDAD spmie 

					INNER JOIN SPDD_PDD_MP_INDICADOR spmi ON  SPMIE .ID_META_PROD_IND  = SPMI.ID_META_PROD_IND 
					INNER JOIN SPDD_PDD_META_PRODUCTO spmp ON spmp.ID_META_PRODUCTO = spmi.ID_META_PRODUCTO 
					INNER JOIN SPDD_PDD_META_RESULTADO spmr ON spmr.ID_META_RESULTADO = spmp.ID_META_RESULTADO
					INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna ON spna.ID_ATRIBUTO = spmr.ID_PROY_ESTRATEGICO 
					INNER JOIN SPDD_PDD_NIVEL spn ON spn.ID_PDD_NIVEL = spna.ID_PDD_NIVEL 
					INNER JOIN SPDD_PDD sp ON spn.ID_PLAN_DESARROLLO = sp.ID_PLAN_DESARROLLO 

		WHERE  spmie.ID_MP_IND_ENTIDAD = P_ID_MP_IND_ENTIDAD;


		FOR counter in 0..anios

			LOOP

			INSERT INTO SPDD_PDD_MP_INDICADOR_ENTIDAD_HIS_ 
			VALUES (null,P_ID_MP_IND_ENTIDAD,ponderacion , anio_inicial + counter,P_MAGNITUD_ENTIDAD);

		END LOOP;

	END IF;


END SP_PDD_HIS_INDICADOR_ENTIDAD;
  GRANT EXECUTE ON "SPDD"."SP_PDD_HIS_INDICADOR_ENTIDAD" TO "SPDD_ADMIN"
