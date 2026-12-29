CREATE OR REPLACE PROCEDURE SPDD.SP_PDD_HIS_META_PRODUCTO(
P_ID_PLAN_DESARROLLO in NUMBER,
P_ID_META_PRODUCTO in NUMBER,
P_PONDERACION_META_PRODUCTO in NUMBER,
P_MAGNITUD_META_PRODUCTO in NUMBER
)
AS

---------------------------------------------------------------------------------------
    -- VERSIÓN   AUTOR       FECHA        MOTIVO
    ---------------------------------------------------------------------------------------
    -- 1.0.0.0   LCEBALLOSA 06-03-2023  Se crea PA para la creación de histórico de componente meta producto del PDD
	--

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;

BEGIN
	
	select ( sp.YEAR_FINAL - sp.YEAR_INICIO), sp.YEAR_INICIO  into anios,anio_inicial from SPDD_PDD sp where ID_PLAN_DESARROLLO = P_ID_PLAN_DESARROLLO;

	FOR counter in 0..anios
		
		LOOP
		
			INSERT INTO SPDD_PDD_META_PRODUCTO_HIS 
			VALUES(P_ID_META_PRODUCTO,null, P_PONDERACION_META_PRODUCTO, anio_inicial + counter);
				
	END LOOP;
	
	
END SP_PDD_HIS_META_PRODUCTO;
/