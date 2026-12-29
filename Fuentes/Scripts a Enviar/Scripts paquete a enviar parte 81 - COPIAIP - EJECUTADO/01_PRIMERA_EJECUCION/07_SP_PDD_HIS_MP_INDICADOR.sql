CREATE OR REPLACE PROCEDURE SPDD.SP_PDD_HIS_MP_INDICADOR(
P_ID_PLAN_DESARROLLO in NUMBER,
P_ID_META_PROD_IND in NUMBER, 
P_PONDERACION_INDICADOR in NUMBER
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
	
	select ( sp.YEAR_FINAL - sp.YEAR_INICIO), sp.YEAR_INICIO  
	into anios,anio_inicial  from SPDD_PDD sp 
	where sp.ID_PLAN_DESARROLLO  = P_ID_PLAN_DESARROLLO;

	FOR counter in 0..anios
		
		LOOP
			
			INSERT INTO SPDD_PDD_MP_INDICADOR_HIS  
			VALUES(null,P_ID_META_PROD_IND,P_PONDERACION_INDICADOR, anio_inicial + counter);
				
	END LOOP;
END SP_PDD_HIS_MP_INDICADOR;
/