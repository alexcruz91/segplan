--------------------------------------------------------
--  DDL for Function FN_NIVELES_POT_HIS
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE FUNCTION "SPDD"."FN_NIVELES_POT_HIS" (P_ID_PROY_INVERSION NUMBER, P_CODIGO_ENTIDAD VARCHAR, P_VIGENCIA NUMBER, P_PLAN_APERTURA_ANTERIOR NUMBER) RETURN T_TABLE_NIVELES PIPELINED
IS
	V_RET T_TABLE_NIVELES := T_TABLE_NIVELES();
	NIVEL_CON_DATO NUMBER;
	L_INDEX NUMBER;

	CURSOR cursor_niveles IS SELECT DISTINCT
	SPDD_PDD.NOMBRE_PLAN AS PLAN_DESARROLLO,
	SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD || ' - ' || SPDD_REPORTE_ENTIDAD.NOMBRE AS ENTIDAD,   
	SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD,
	'PROYECTO ' || SPDD_BP_PROYECTO_INVERSION.CODIGO || ' '|| SPDD_BP_PROYECTO_INVERSION.NOMBRE AS PROYECTO,
	SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION AS ID_PROY_INVERSION,
	SPDD_BP_PROYECTO_INVERSION.CODIGO || ' - ' ||  SPDD_BP_PROYECTO_INVERSION.NOMBRE AS PROYECTO_INVERSION,
	SPDD_BP_PROYECTO_INVERSION.VERSION,
	SPDD_POT_OBRA.ID_OBRA_PROY_POT,
	SPDD_POT_OBRA.OBRA,
	SPDD_POT_RAMA.NOMBRE AS RAMA,
	NIVEL_OBRA.DESCRIPCION AS NIVEL_OBRA,
	SPDD_BP_PROYECTO_INVERSION.CODIGO,
CASE
    WHEN 
        NIVEL_20.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_20.DESCRIPCION
    END NIVEL_20,
CASE
    WHEN 
        NIVEL_19.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_19.DESCRIPCION
    END NIVEL_19,
CASE
    WHEN 
        NIVEL_18.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_18.DESCRIPCION
    END NIVEL_18,    
CASE
    WHEN 
        NIVEL_17.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_17.DESCRIPCION
    END NIVEL_17,
CASE
    WHEN 
        NIVEL_16.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_16.DESCRIPCION
    END NIVEL_16,
CASE
    WHEN 
        NIVEL_15.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_15.DESCRIPCION
    END NIVEL_15,    
CASE
    WHEN 
        NIVEL_14.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_14.DESCRIPCION
    END NIVEL_14,    
CASE
    WHEN 
        NIVEL_13.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_13.DESCRIPCION
    END NIVEL_13,    
CASE
    WHEN 
        NIVEL_12.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_12.DESCRIPCION
    END NIVEL_12,
CASE
    WHEN 
        NIVEL_11.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_11.DESCRIPCION
    END NIVEL_11,
CASE
    WHEN 
        NIVEL_10.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_10.DESCRIPCION
    END NIVEL_10,
CASE
    WHEN 
        NIVEL_9.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_9.DESCRIPCION
    END NIVEL_9,
CASE
    WHEN 
        NIVEL_8.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_8.DESCRIPCION
    END NIVEL_8,
CASE
    WHEN 
        NIVEL_7.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_7.DESCRIPCION
    END NIVEL_7,
CASE
    WHEN 
        NIVEL_6.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_6.DESCRIPCION
    END NIVEL_6,
CASE
    WHEN 
        NIVEL_5.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_5.DESCRIPCION
    END NIVEL_5,
CASE
    WHEN 
        NIVEL_4.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_4.DESCRIPCION
    END NIVEL_4,    
CASE
    WHEN 
        NIVEL_3.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_3.DESCRIPCION
    END NIVEL_3,
CASE
    WHEN 
        NIVEL_2.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_2.DESCRIPCION
    END NIVEL_2,
CASE
    WHEN 
        NIVEL_1.DESCRIPCION IS NULL THEN 'N/A'
    ELSE
        NIVEL_1.DESCRIPCION
    END NIVEL_1,
SPDD_INFORMACION_PRESUPUESTAL.YEAR AS VIGENCIA,    
(SELECT ARGUMENTO FROM SPDD_PARAMETRO_GENERAl WHERE NOMBRE = 'NOMBRE_SISTEMA' AND ROWNUM = 1) SISTEMA,
CASE WHEN FN_RETORNA_VERSION(SPDD_INFORMACION_PRESUPUESTAL.YEAR,SPDD_BP_PROYECTO_INVERSION.id_plan_desarrollo,SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD) IS NULL
    THEN 'N/A'
ELSE
    FN_RETORNA_VERSION(SPDD_INFORMACION_PRESUPUESTAL.YEAR,SPDD_BP_PROYECTO_INVERSION.id_plan_desarrollo,SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD)
END
    VERSION_REPORTE
FROM 
    SPDD_POT_OBRA
    INNER JOIN SPDD_POT_NIVEL NIVEL_OBRA
    ON NIVEL_OBRA.ID_NIVEL_POT = SPDD_POT_OBRA.ID_NIVEL_POT
    INNER JOIN SPDD_POT_RAMA
    ON SPDD_POT_RAMA.ID_RAMA_POT = NIVEL_OBRA.ID_RAMA_POT
    LEFT JOIN SPDD_POT_NIVEL NIVEL_1
    ON NIVEL_1.ID_NIVEL_POT = NIVEL_OBRA.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_2
    ON NIVEL_2.ID_NIVEL_POT = NIVEL_1.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_3
    ON NIVEL_3.ID_NIVEL_POT = NIVEL_2.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_4
    ON NIVEL_4.ID_NIVEL_POT = NIVEL_3.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_5
    ON NIVEL_5.ID_NIVEL_POT = NIVEL_4.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_6
    ON NIVEL_6.ID_NIVEL_POT = NIVEL_5.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_7
    ON NIVEL_7.ID_NIVEL_POT = NIVEL_6.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_8
    ON NIVEL_8.ID_NIVEL_POT = NIVEL_7.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_9
    ON NIVEL_9.ID_NIVEL_POT = NIVEL_8.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_10
    ON NIVEL_10.ID_NIVEL_POT = NIVEL_9.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_11
    ON NIVEL_11.ID_NIVEL_POT = NIVEL_10.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_12
    ON NIVEL_12.ID_NIVEL_POT = NIVEL_11.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_13
    ON NIVEL_13.ID_NIVEL_POT = NIVEL_12.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_14
    ON NIVEL_14.ID_NIVEL_POT = NIVEL_13.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_15
    ON NIVEL_15.ID_NIVEL_POT = NIVEL_14.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_16
    ON NIVEL_16.ID_NIVEL_POT = NIVEL_15.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_17
    ON NIVEL_17.ID_NIVEL_POT = NIVEL_16.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_18
    ON NIVEL_18.ID_NIVEL_POT = NIVEL_17.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_19
    ON NIVEL_19.ID_NIVEL_POT = NIVEL_18.ID_NIVEL_PADRE
    LEFT JOIN SPDD_POT_NIVEL NIVEL_20
    ON NIVEL_20.ID_NIVEL_POT = NIVEL_19.ID_NIVEL_PADRE
    INNER JOIN SPDD_BP_PROY_INV_OBRA_POT
    ON SPDD_BP_PROY_INV_OBRA_POT.ID_OBRA_PROY_POT = SPDD_POT_OBRA.ID_OBRA_PROY_POT
    INNER JOIN SPDD_BP_PROYECTO_INVERSION
    ON SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = SPDD_BP_PROY_INV_OBRA_POT.ID_PROY_INVERSION
    INNER JOIN SPDD_PDD
    ON SPDD_PDD.ID_PLAN_DESARROLLO = SPDD_BP_PROYECTO_INVERSION.ID_PLAN_DESARROLLO
    INNER JOIN SPDD_REPORTE_ENTIDAD 
    ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = SPDD_BP_PROYECTO_INVERSION.CODIGO    
    AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD
WHERE
    SPDD_PDD.ID_LS_ESTADO_PLAN = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE  = 'PDD_ESTADO_VIGENTE') AND
    SPDD_BP_PROYECTO_INVERSION.ACTUALIZADO = 0 
    AND SPDD_INFORMACION_PRESUPUESTAL.YEAR = p_vigencia 
    AND CASE 
         WHEN  p_ID_PROY_INVERSION = 0 
           THEN 1
         WHEN  SPDD_BP_PROYECTO_INVERSION.ID_PROY_INVERSION = p_ID_PROY_INVERSION 
           THEN 1
         ELSE 0
      END = 1
    AND SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD = p_CODIGO_ENTIDAD
    AND SPDD_BP_PROYECTO_INVERSION.VERSION = (SELECT MAX(PROY.VERSION) FROM SPDD_BP_PROYECTO_INVERSION PROY WHERE PROY.CODIGO = SPDD_BP_PROYECTO_INVERSION.CODIGO AND PROY.CODIGO_ENTIDAD = SPDD_BP_PROYECTO_INVERSION.CODIGO_ENTIDAD AND PROY.ACTUALIZADO = 0 )
    AND  SPDD_BP_PROY_INV_OBRA_POT.ID_PI_OBRA_POT NOT IN
     (SELECT
        SPDD_PA_ACT_UBI_POT_OBRA_HIS.ID_PI_OBRA_POT
FROM 
    SPDD_BP_PROYECTO_INVERSION PRO
    INNER JOIN SPDD_PDD
    ON PRO.id_plan_desarrollo =  SPDD_PDD.ID_PLAN_DESARROLLO
    INNER JOIN SPDD_REPORTE_ENTIDAD
    ON SPDD_REPORTE_ENTIDAD.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
    INNER JOIN SPDD_BP_PROY_INV_ESPECIF
    ON SPDD_BP_PROY_INV_ESPECIF.ID_PROY_INVERSION = PRO.ID_PROY_INVERSION
    INNER JOIN SPDD_BP_PROY_INV_META_PLAN
    ON SPDD_BP_PROY_INV_META_PLAN.ID_PROY_OBJ_ESPECIF = SPDD_BP_PROY_INV_ESPECIF.ID_PROY_OBJ_ESPECIF 
    INNER JOIN SPDD_BP_PROY_INV_PRODUCTO
    ON SPDD_BP_PROY_INV_PRODUCTO.ID_PROY_META_PLAN = SPDD_BP_PROY_INV_META_PLAN.ID_PROY_META_PLAN
    INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD
    ON SPDD_BP_PROY_INV_ACTIVIDAD.ID_PRODUCTO = SPDD_BP_PROY_INV_PRODUCTO.ID_PRODUCTO
    INNER JOIN spdd_pa_actividad_asociada_his
    ON spdd_pa_actividad_asociada_his.ID_ACTIVIDAD = SPDD_BP_PROY_INV_ACTIVIDAD.ID_ACTIVIDAD
    INNER JOIN spdd_pa_act_ubicacion_his
    ON spdd_pa_act_ubicacion_his.ID_PA_ACTIVIDAD = spdd_pa_actividad_asociada_his.ID_PA_ACTIVIDAD AND spdd_pa_actividad_asociada_his.VERSION = spdd_pa_act_ubicacion_his.VERSION_ACT 
    INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE
    ON SPDD_BP_PROY_INV_ACTIVIDAD.ID_LS_UNIDAD_MEDIDA = SPDD_ARGUMENTO_LISTA_SIMPLE.ID_ARGUMENTO
    INNER JOIN SPDD_INFORMACION_PRESUPUESTAL ON SPDD_INFORMACION_PRESUPUESTAL.CODIGO_PROYECTO = PRO.CODIGO    
    AND SPDD_INFORMACION_PRESUPUESTAL.CODIGO_DISTRITAL = PRO.CODIGO_ENTIDAD
    INNER JOIN SPDD_PA_ACT_UBI_POT_OBRA_HIS
    ON SPDD_PA_ACT_UBI_POT_OBRA_HIS.id_pa_ubicacion = spdd_pa_act_ubicacion_his.ID_PA_UBICACION AND spdd_pa_act_ubicacion_his.VERSION= SPDD_PA_ACT_UBI_POT_OBRA_HIS.VERSION_UBI
   WHERE SPDD_PA_ACT_UBI_POT_OBRA_HIS.VERSION=P_PLAN_APERTURA_ANTERIOR);
BEGIN
	FOR variables IN cursor_niveles LOOP
			CASE
			    WHEN 
			        variables.NIVEL_20 <> 'N/A' THEN nivel_con_dato := 20;
		        WHEN
		        	variables.NIVEL_19 <> 'N/A' THEN nivel_con_dato := 19;
		        WHEN
		        	variables.NIVEL_18 <> 'N/A' THEN nivel_con_dato := 18;
		        WHEN
		        	variables.NIVEL_17 <> 'N/A' THEN nivel_con_dato := 17;
		        WHEN
		        	variables.NIVEL_16 <> 'N/A' THEN nivel_con_dato := 16;
		        WHEN
		        	variables.NIVEL_15 <> 'N/A' THEN nivel_con_dato := 15;
		        WHEN
		        	variables.NIVEL_14 <> 'N/A' THEN nivel_con_dato := 14;
		        WHEN
		        	variables.NIVEL_13 <> 'N/A' THEN nivel_con_dato := 13;
		        WHEN
		        	variables.NIVEL_12 <> 'N/A' THEN nivel_con_dato := 12;
		        WHEN
		        	variables.NIVEL_11 <> 'N/A' THEN nivel_con_dato := 11;
		        WHEN
		        	variables.NIVEL_10 <> 'N/A' THEN nivel_con_dato := 10;
		        WHEN
		        	variables.NIVEL_9 <> 'N/A' THEN nivel_con_dato := 9;
		        WHEN
		        	variables.NIVEL_8 <> 'N/A' THEN nivel_con_dato := 8;
		        WHEN
		        	variables.NIVEL_7 <> 'N/A' THEN nivel_con_dato := 7;
		        WHEN
		        	variables.NIVEL_6 <> 'N/A' THEN nivel_con_dato := 6;
		        WHEN
		        	variables.NIVEL_5 <> 'N/A' THEN nivel_con_dato := 5;
		        WHEN
		        	variables.NIVEL_4 <> 'N/A' THEN nivel_con_dato := 4;
		        WHEN
		        	variables.NIVEL_3 <> 'N/A' THEN nivel_con_dato := 3;
		        WHEN
		        	variables.NIVEL_2 <> 'N/A' THEN nivel_con_dato := 2;
		        WHEN
		        	variables.NIVEL_1 <> 'N/A' THEN nivel_con_dato := 1;
			    ELSE
			        nivel_con_dato := NULL;
			END CASE;

			IF nivel_con_dato = 19 THEN
				variables.NIVEL_20 := variables.NIVEL_19;
				variables.NIVEL_19 := variables.NIVEL_18;
				variables.NIVEL_18 := variables.NIVEL_17;
				variables.NIVEL_17 := variables.NIVEL_16;
				variables.NIVEL_16 := variables.NIVEL_15;
				variables.NIVEL_15 := variables.NIVEL_14;
				variables.NIVEL_14 := variables.NIVEL_13;
				variables.NIVEL_13 := variables.NIVEL_12;
				variables.NIVEL_12 := variables.NIVEL_11;
				variables.NIVEL_11 := variables.NIVEL_10;
				variables.NIVEL_10 := variables.NIVEL_9;
				variables.NIVEL_9 := variables.NIVEL_8;
				variables.NIVEL_8 := variables.NIVEL_7;
				variables.NIVEL_7 := variables.NIVEL_6;
				variables.NIVEL_6 := variables.NIVEL_5;
				variables.NIVEL_5 := variables.NIVEL_4;
				variables.NIVEL_4 := variables.NIVEL_3;
				variables.NIVEL_3 := variables.NIVEL_2;
				variables.NIVEL_2 := variables.NIVEL_1;
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 18 THEN
				variables.NIVEL_20 := variables.NIVEL_18;
				variables.NIVEL_19 := variables.NIVEL_17;
				variables.NIVEL_18 := variables.NIVEL_16;
				variables.NIVEL_17 := variables.NIVEL_15;
				variables.NIVEL_16 := variables.NIVEL_14;
				variables.NIVEL_15 := variables.NIVEL_13;
				variables.NIVEL_14 := variables.NIVEL_12;
				variables.NIVEL_13 := variables.NIVEL_11;
				variables.NIVEL_12 := variables.NIVEL_10;
				variables.NIVEL_11 := variables.NIVEL_9;
				variables.NIVEL_10 := variables.NIVEL_8;
				variables.NIVEL_9 := variables.NIVEL_7;
				variables.NIVEL_8 := variables.NIVEL_6;
				variables.NIVEL_7 := variables.NIVEL_5;
				variables.NIVEL_6 := variables.NIVEL_4;
				variables.NIVEL_5 := variables.NIVEL_3;
				variables.NIVEL_4 := variables.NIVEL_2;
				variables.NIVEL_3 := variables.NIVEL_1;
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 17 THEN
				variables.NIVEL_20 := variables.NIVEL_17;
				variables.NIVEL_19 := variables.NIVEL_16;
				variables.NIVEL_18 := variables.NIVEL_15;
				variables.NIVEL_17 := variables.NIVEL_14;
				variables.NIVEL_16 := variables.NIVEL_13;
				variables.NIVEL_15 := variables.NIVEL_12;
				variables.NIVEL_14 := variables.NIVEL_11;
				variables.NIVEL_13 := variables.NIVEL_10;
				variables.NIVEL_12 := variables.NIVEL_9;
				variables.NIVEL_11 := variables.NIVEL_8;
				variables.NIVEL_10 := variables.NIVEL_7;
				variables.NIVEL_9 := variables.NIVEL_6;
				variables.NIVEL_8 := variables.NIVEL_5;
				variables.NIVEL_7 := variables.NIVEL_4;
				variables.NIVEL_6 := variables.NIVEL_3;
				variables.NIVEL_5 := variables.NIVEL_2;
				variables.NIVEL_4 := variables.NIVEL_1;
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 16 THEN
				variables.NIVEL_20 := variables.NIVEL_16;
				variables.NIVEL_19 := variables.NIVEL_15;
				variables.NIVEL_18 := variables.NIVEL_14;
				variables.NIVEL_17 := variables.NIVEL_13;
				variables.NIVEL_16 := variables.NIVEL_12;
				variables.NIVEL_15 := variables.NIVEL_11;
				variables.NIVEL_14 := variables.NIVEL_10;
				variables.NIVEL_13 := variables.NIVEL_9;
				variables.NIVEL_12 := variables.NIVEL_8;
				variables.NIVEL_11 := variables.NIVEL_7;
				variables.NIVEL_10 := variables.NIVEL_6;
				variables.NIVEL_9 := variables.NIVEL_5;
				variables.NIVEL_8 := variables.NIVEL_4;
				variables.NIVEL_7 := variables.NIVEL_3;
				variables.NIVEL_6 := variables.NIVEL_2;
				variables.NIVEL_5 := variables.NIVEL_1;
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 15 THEN
				variables.NIVEL_20 := variables.NIVEL_15;
				variables.NIVEL_19 := variables.NIVEL_14;
				variables.NIVEL_18 := variables.NIVEL_13;
				variables.NIVEL_17 := variables.NIVEL_12;
				variables.NIVEL_16 := variables.NIVEL_11;
				variables.NIVEL_15 := variables.NIVEL_10;
				variables.NIVEL_14 := variables.NIVEL_9;
				variables.NIVEL_13 := variables.NIVEL_8;
				variables.NIVEL_12 := variables.NIVEL_7;
				variables.NIVEL_11 := variables.NIVEL_6;
				variables.NIVEL_10 := variables.NIVEL_5;
				variables.NIVEL_9 := variables.NIVEL_4;
				variables.NIVEL_8 := variables.NIVEL_3;
				variables.NIVEL_7 := variables.NIVEL_2;
				variables.NIVEL_6 := variables.NIVEL_1;
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 14 THEN
				variables.NIVEL_20 := variables.NIVEL_14;
				variables.NIVEL_19 := variables.NIVEL_13;
				variables.NIVEL_18 := variables.NIVEL_12;
				variables.NIVEL_17 := variables.NIVEL_11;
				variables.NIVEL_16 := variables.NIVEL_10;
				variables.NIVEL_15 := variables.NIVEL_9;
				variables.NIVEL_14 := variables.NIVEL_8;
				variables.NIVEL_13 := variables.NIVEL_7;
				variables.NIVEL_12 := variables.NIVEL_6;
				variables.NIVEL_11 := variables.NIVEL_5;
				variables.NIVEL_10 := variables.NIVEL_4;
				variables.NIVEL_9 := variables.NIVEL_3;
				variables.NIVEL_8 := variables.NIVEL_2;
				variables.NIVEL_7 := variables.NIVEL_1;
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 13 THEN
				variables.NIVEL_20 := variables.NIVEL_13;
				variables.NIVEL_19 := variables.NIVEL_12;
				variables.NIVEL_18 := variables.NIVEL_11;
				variables.NIVEL_17 := variables.NIVEL_10;
				variables.NIVEL_16 := variables.NIVEL_9;
				variables.NIVEL_15 := variables.NIVEL_8;
				variables.NIVEL_14 := variables.NIVEL_7;
				variables.NIVEL_13 := variables.NIVEL_6;
				variables.NIVEL_12 := variables.NIVEL_5;
				variables.NIVEL_11 := variables.NIVEL_4;
				variables.NIVEL_10 := variables.NIVEL_3;
				variables.NIVEL_9 := variables.NIVEL_2;
				variables.NIVEL_8 := variables.NIVEL_1;
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 12 THEN
				variables.NIVEL_20 := variables.NIVEL_12;
				variables.NIVEL_19 := variables.NIVEL_11;
				variables.NIVEL_18 := variables.NIVEL_10;
				variables.NIVEL_17 := variables.NIVEL_9;
				variables.NIVEL_16 := variables.NIVEL_8;
				variables.NIVEL_15 := variables.NIVEL_7;
				variables.NIVEL_14 := variables.NIVEL_6;
				variables.NIVEL_13 := variables.NIVEL_5;
				variables.NIVEL_12 := variables.NIVEL_4;
				variables.NIVEL_11 := variables.NIVEL_3;
				variables.NIVEL_10 := variables.NIVEL_2;
				variables.NIVEL_9 := variables.NIVEL_1;
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 11 THEN
				variables.NIVEL_20 := variables.NIVEL_11;
				variables.NIVEL_19 := variables.NIVEL_10;
				variables.NIVEL_18 := variables.NIVEL_9;
				variables.NIVEL_17 := variables.NIVEL_8;
				variables.NIVEL_16 := variables.NIVEL_7;
				variables.NIVEL_15 := variables.NIVEL_6;
				variables.NIVEL_14 := variables.NIVEL_5;
				variables.NIVEL_13 := variables.NIVEL_4;
				variables.NIVEL_12 := variables.NIVEL_3;
				variables.NIVEL_11 := variables.NIVEL_2;
				variables.NIVEL_10 := variables.NIVEL_1;
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 10 THEN
				variables.NIVEL_20 := variables.NIVEL_10;
				variables.NIVEL_19 := variables.NIVEL_9;
				variables.NIVEL_18 := variables.NIVEL_8;
				variables.NIVEL_17 := variables.NIVEL_7;
				variables.NIVEL_16 := variables.NIVEL_6;
				variables.NIVEL_15 := variables.NIVEL_5;
				variables.NIVEL_14 := variables.NIVEL_4;
				variables.NIVEL_13 := variables.NIVEL_3;
				variables.NIVEL_12 := variables.NIVEL_2;
				variables.NIVEL_11 := variables.NIVEL_1;
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 9 THEN
				variables.NIVEL_20 := variables.NIVEL_9;
				variables.NIVEL_19 := variables.NIVEL_8;
				variables.NIVEL_18 := variables.NIVEL_7;
				variables.NIVEL_17 := variables.NIVEL_6;
				variables.NIVEL_16 := variables.NIVEL_5;
				variables.NIVEL_15 := variables.NIVEL_4;
				variables.NIVEL_14 := variables.NIVEL_3;
				variables.NIVEL_13 := variables.NIVEL_2;
				variables.NIVEL_12 := variables.NIVEL_1;
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 8 THEN
				variables.NIVEL_20 := variables.NIVEL_8;
				variables.NIVEL_19 := variables.NIVEL_7;
				variables.NIVEL_18 := variables.NIVEL_6;
				variables.NIVEL_17 := variables.NIVEL_5;
				variables.NIVEL_16 := variables.NIVEL_4;
				variables.NIVEL_15 := variables.NIVEL_3;
				variables.NIVEL_14 := variables.NIVEL_2;
				variables.NIVEL_13 := variables.NIVEL_1;
				variables.NIVEL_12 := 'N/A';
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 7 THEN
				variables.NIVEL_20 := variables.NIVEL_7;
				variables.NIVEL_19 := variables.NIVEL_6;
				variables.NIVEL_18 := variables.NIVEL_5;
				variables.NIVEL_17 := variables.NIVEL_4;
				variables.NIVEL_16 := variables.NIVEL_3;
				variables.NIVEL_15 := variables.NIVEL_2;
				variables.NIVEL_14 := variables.NIVEL_1;
				variables.NIVEL_13 := 'N/A';
				variables.NIVEL_12 := 'N/A';
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 6 THEN
				variables.NIVEL_20 := variables.NIVEL_6;
				variables.NIVEL_19 := variables.NIVEL_5;
				variables.NIVEL_18 := variables.NIVEL_4;
				variables.NIVEL_17 := variables.NIVEL_3;
				variables.NIVEL_16 := variables.NIVEL_2;
				variables.NIVEL_15 := variables.NIVEL_1;
				variables.NIVEL_14 := 'N/A';
				variables.NIVEL_13 := 'N/A';
				variables.NIVEL_12 := 'N/A';
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 5 THEN
				variables.NIVEL_20 := variables.NIVEL_5;
				variables.NIVEL_19 := variables.NIVEL_4;
				variables.NIVEL_18 := variables.NIVEL_3;
				variables.NIVEL_17 := variables.NIVEL_2;
				variables.NIVEL_16 := variables.NIVEL_1;
				variables.NIVEL_15 := 'N/A';
				variables.NIVEL_14 := 'N/A';
				variables.NIVEL_13 := 'N/A';
				variables.NIVEL_12 := 'N/A';
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 4 THEN
				variables.NIVEL_20 := variables.NIVEL_4;
				variables.NIVEL_19 := variables.NIVEL_3;
				variables.NIVEL_18 := variables.NIVEL_2;
				variables.NIVEL_17 := variables.NIVEL_1;
				variables.NIVEL_16 := 'N/A';
				variables.NIVEL_15 := 'N/A';
				variables.NIVEL_14 := 'N/A';
				variables.NIVEL_13 := 'N/A';
				variables.NIVEL_12 := 'N/A';
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 3 THEN
				variables.NIVEL_20 := variables.NIVEL_3;
				variables.NIVEL_19 := variables.NIVEL_2;
				variables.NIVEL_18 := variables.NIVEL_1;
				variables.NIVEL_17 := 'N/A';
				variables.NIVEL_16 := 'N/A';
				variables.NIVEL_15 := 'N/A';
				variables.NIVEL_14 := 'N/A';
				variables.NIVEL_13 := 'N/A';
				variables.NIVEL_12 := 'N/A';
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 2 THEN
				variables.NIVEL_20 := variables.NIVEL_2;
				variables.NIVEL_19 := variables.NIVEL_1;
				variables.NIVEL_18 := 'N/A';
				variables.NIVEL_17 := 'N/A';
				variables.NIVEL_16 := 'N/A';
				variables.NIVEL_15 := 'N/A';
				variables.NIVEL_14 := 'N/A';
				variables.NIVEL_13 := 'N/A';
				variables.NIVEL_12 := 'N/A';
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			ELSIF nivel_con_dato = 1 THEN
				variables.NIVEL_20 := variables.NIVEL_1;
				variables.NIVEL_19 := 'N/A';
				variables.NIVEL_18 := 'N/A';
				variables.NIVEL_17 := 'N/A';
				variables.NIVEL_16 := 'N/A';
				variables.NIVEL_15 := 'N/A';
				variables.NIVEL_14 := 'N/A';
				variables.NIVEL_13 := 'N/A';
				variables.NIVEL_12 := 'N/A';
				variables.NIVEL_11 := 'N/A';
				variables.NIVEL_10 := 'N/A';
				variables.NIVEL_9 := 'N/A';
				variables.NIVEL_8 := 'N/A';
				variables.NIVEL_7 := 'N/A';
				variables.NIVEL_6 := 'N/A';
				variables.NIVEL_5 := 'N/A';
				variables.NIVEL_4 := 'N/A';
				variables.NIVEL_3 := 'N/A';
				variables.NIVEL_2 := 'N/A';
				variables.NIVEL_1 := 'N/A';
			END IF;
		l_index := v_ret.count; 
		PIPE ROW (t_niveles (
			variables.PLAN_DESARROLLO,
			variables.ENTIDAD,
			variables.CODIGO_ENTIDAD,
			variables.PROYECTO,
			variables.ID_PROY_INVERSION,
			variables.PROYECTO_INVERSION,
			variables.VERSION,
			variables.ID_OBRA_PROY_POT,
			variables.OBRA,
			variables.RAMA,
			variables.NIVEL_OBRA,
			variables.CODIGO,
			variables.NIVEL_20,
			variables.NIVEL_19,
			variables.NIVEL_18,
			variables.NIVEL_17,
			variables.NIVEL_16,
			variables.NIVEL_15,
			variables.NIVEL_14,
			variables.NIVEL_13,
			variables.NIVEL_12,
			variables.NIVEL_11,
			variables.NIVEL_10,
			variables.NIVEL_9,
			variables.NIVEL_8,
			variables.NIVEL_7,
			variables.NIVEL_6,
			variables.NIVEL_5,
			variables.NIVEL_4,
			variables.NIVEL_3,
			variables.NIVEL_2,
			variables.NIVEL_1,
			variables.VIGENCIA,
			variables.SISTEMA,
			variables.VERSION_REPORTE
		));
	END LOOP;
RETURN;
END FN_NIVELES_POT_HIS;
  GRANT EXECUTE ON "SPDD"."FN_NIVELES_POT_HIS" TO "SPDD_ADMIN"
