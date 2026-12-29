--------------------------------------------------------
--  DDL for Procedure SP_PDD_HIS_META_PRODUCTO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_PDD_HIS_META_PRODUCTO" (
P_ID_META_PRODUCTO in NUMBER,
P_PONDERACION_META_PRODUCTO in NUMBER,
P_MAGNITUD_META_PRODUCTO in NUMBER
)
AS

---------------------------------------------------------------------------------------
    -- VERSI??N   AUTOR       FECHA        MOTIVO
    ---------------------------------------------------------------------------------------
    -- 1.0.0.0   LCEBALLOSA 06-03-2023  Se crea PA para la creacion de historico de componente meta producto del PDD
    -- 1.0.0.2   LCEBALLOSA 20-04-2023  Se ajusta el proceso para evitar la varibale de plan de desarrollo
	--

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;
	existe_registro				NUMBER :=0;
	id_pdd_mr_pdl				VARCHAR(200);

BEGIN

	SELECT COUNT(*) into existe_registro FROM SPDD_PDD_META_PRODUCTO_HIS spmph WHERE spmph.ID_META_PRODUCTO  = P_ID_META_PRODUCTO;

	BEGIN
		SELECT spmp.ID_PDD_MR_PDL INTO id_pdd_mr_pdl FROM SPDD_PDD_META_PRODUCTO spmp WHERE SPMP.ID_META_PRODUCTO = P_ID_META_PRODUCTO;
	EXCEPTION WHEN NO_DATA_FOUND THEN 
		id_pdd_mr_pdl := NULL;
	END;

	IF existe_registro = 0 and id_pdd_mr_pdl IS NULL THEN

		BEGIN
			SELECT  ( sp.YEAR_FINAL - sp.YEAR_INICIO), sp.YEAR_INICIO  INTO anios,anio_inicial  FROM SPDD_PDD_META_PRODUCTO spmie 

						INNER JOIN SPDD_PDD_META_RESULTADO spmr ON spmr.ID_META_RESULTADO = spmie.ID_META_RESULTADO
						INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna ON spna.ID_ATRIBUTO = spmr.ID_PROY_ESTRATEGICO 
						INNER JOIN SPDD_PDD_NIVEL spn ON spn.ID_PDD_NIVEL = spna.ID_PDD_NIVEL 
						INNER JOIN SPDD_PDD sp ON spn.ID_PLAN_DESARROLLO = sp.ID_PLAN_DESARROLLO 

			WHERE  spmie.ID_META_PRODUCTO = P_ID_META_PRODUCTO;

			FOR counter in 0..anios

				LOOP

					INSERT INTO SPDD_PDD_META_PRODUCTO_HIS 
					VALUES(P_ID_META_PRODUCTO,null, P_PONDERACION_META_PRODUCTO, anio_inicial + counter);

			END LOOP;
		EXCEPTION WHEN OTHERS THEN
			 DBMS_OUTPUT.PUT_LINE('Se ha producido un error: ' || SQLERRM);
		END;

	ELSIF existe_registro > 0 THEN

		UPDATE SPDD_PDD_META_PRODUCTO_HIS spmph SET spmph.PONDERACION = P_PONDERACION_META_PRODUCTO WHERE SPMPH.ID_META_PRODUCTO = P_ID_META_PRODUCTO AND 
		spmph.VIGENCIA >= (SELECT pg.ARGUMENTO FROM SPDD_PARAMETRO_GENERAL pg WHERE pg.CODIGO_PARAMETRO = 8);

	END IF;


END SP_PDD_HIS_META_PRODUCTO;
  GRANT EXECUTE ON "SPDD"."SP_PDD_HIS_META_PRODUCTO" TO "SPDD_ADMIN"
