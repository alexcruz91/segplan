
CREATE OR REPLACE PROCEDURE SPDD.SP_PDD_COPY_IP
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
/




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
	-- 1.0.0.2   LCEBALLOSA 20-04-2023  Se ajusta el proceso para evitar la varibale de plan de desarrollo

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;
	existe_registro				NUMBER :=0;

BEGIN
	
	SELECT COUNT(*) into existe_registro FROM SPDD_PDD_MP_INDICADOR_HIS spmih WHERE SPMIH .ID_META_PROD_IND  = P_ID_META_PROD_IND;


	IF existe_registro = 0 THEN
	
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
		
	END IF;
	
	
END SP_PDD_HIS_MP_INDICADOR;
/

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
    -- 1.0.0.2   LCEBALLOSA 20-04-2023  Se ajusta el proceso para evitar la varibale de plan de desarrollo
	--

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;
	existe_registro				NUMBER :=0;
	id_pdd_mr_pdl				VARCHAR(200);

BEGIN
	
	SELECT COUNT(*) into existe_registro FROM SPDD_PDD_META_PRODUCTO_HIS spmph WHERE spmph.ID_META_PRODUCTO  = P_ID_META_PRODUCTO;

	SELECT spmp.ID_PDD_MR_PDL INTO id_pdd_mr_pdl FROM SPDD_PDD_META_PRODUCTO spmp WHERE SPMP.ID_META_PRODUCTO = P_ID_META_PRODUCTO;

	IF existe_registro = 0 and id_pdd_mr_pdl IS NULL THEN
	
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
		
	END IF;


END SP_PDD_HIS_META_PRODUCTO;
/



CREATE OR REPLACE PROCEDURE SPDD.SP_PDD_HIS_INDICADOR_ENTIDAD(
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
/

CREATE OR REPLACE PROCEDURE SPDD."SP_SPDD_CAL_POND_MPINDENT" (p_idMetaProdIndicador IN NUMBER) AS
    c_mpIndicadorEntidad SYS_REFCURSOR;
    v_mpIndicadorEntidad SPDD_PDD_MP_INDICADOR_ENTIDAD%ROWTYPE;
    v_total_magnitud NUMBER(30,2);
BEGIN
    /*
     * Procedimiento que permite caluclar la ponderacion de la tabla MpIndicadorEntidad dependiendo de la magnitud. Este procedimiento se
     * ejecuta cuando el padre de un MpIndicadorEntidad tiene la opcion de "No Agrega"
     */
    SELECT sum(magnitud) INTO v_total_magnitud FROM SPDD_PDD_MP_INDICADOR_ENTIDAD WHERE id_meta_prod_ind = p_idMetaProdIndicador;


    OPEN c_mpIndicadorEntidad FOR SELECT * FROM SPDD_PDD_MP_INDICADOR_ENTIDAD WHERE id_meta_prod_ind = p_idMetaProdIndicador;
    LOOP
    FETCH c_mpIndicadorEntidad INTO v_mpIndicadorEntidad;
    EXIT WHEN c_mpIndicadorEntidad%NOTFOUND;

        UPDATE SPDD_PDD_MP_INDICADOR_ENTIDAD SET PONDERACION = (v_mpIndicadorEntidad.MAGNITUD / v_total_magnitud) *100 WHERE ID_MP_IND_ENTIDAD = v_mpIndicadorEntidad.ID_MP_IND_ENTIDAD;

       --Se actualizar el histórico
      	UPDATE SPDD_PDD_MP_INDICADOR_ENTIDAD_HIS_ 
        SET PONDERACION = (v_mpIndicadorEntidad.MAGNITUD / v_total_magnitud) *100
        WHERE ID_MP_IND_ENTIDAD = v_mpIndicadorEntidad.ID_MP_IND_ENTIDAD
        AND VIGENCIA >= (SELECT spg.ARGUMENTO  from  SPDD_PARAMETRO_GENERAL spg where spg.CODIGO_PARAMETRO = 8);
       
    END LOOP;
    CLOSE c_mpIndicadorEntidad;
END;
/


