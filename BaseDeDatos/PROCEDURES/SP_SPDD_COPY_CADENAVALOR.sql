--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_CADENAVALOR
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_CADENAVALOR" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) 
AS
	--------------------------------------------------------------------------------
	-- VERSIÃ“N    AUTOR    FECHA       MOTIVO
	--------------------------------------------------------------------------------
	-- 1.0.0.0    SOFTM    06/01/2021  Ajustes
	--------------------------------------------------------------------------------
    --Cursor de BpProyInvEspecific
    c_BpProyInvEspecific SYS_REFCURSOR;
    v_BpProyInvEspecific SPDD_BP_PROY_INV_ESPECIF%ROWTYPE;
    v_id_proy_obj_especif_nuevo spdd_bp_proy_inv_especif.id_proy_obj_especif%TYPE;

    --Cursor de BpProyInvMetaPlan
    c_BpProyInvMetaPlan SYS_REFCURSOR;
    v_BpProyInvMetaPlan SPDD_BP_PROY_INV_META_PLAN%ROWTYPE;
    v_id_proy_inv_meta_plan_nuevo SPDD_BP_PROY_INV_META_PLAN.ID_PROY_META_PLAN%TYPE;

    --Cursor de BpProyInvMpInd
    c_BpProyInvMpInd SYS_REFCURSOR;
    v_BpProyInvMpInd SPDD_BP_PROY_INV_MP_IND%ROWTYPE;
    v_BpProyInvMpInd_nuevo SPDD_BP_PROY_INV_MP_IND.ID_PROY_INV_IND%TYPE;

    --Cursor de BpProyInvProducto
    c_BpProyInvProducto SYS_REFCURSOR;
    v_BpProyInvProducto SPDD_BP_PROY_INV_PRODUCTO%ROWTYPE;
    v_id_producto_nuevo SPDD_BP_PROY_INV_PRODUCTO.ID_PRODUCTO%TYPE;

    --Cursor de BpProyInvActividad
    c_BpProyInvActividad SYS_REFCURSOR;
    v_BpProyInvActividad SPDD_BP_PROY_INV_ACTIVIDAD%ROWTYPE;
    v_id_actividad_nuevo SPDD_BP_PROY_INV_ACTIVIDAD.ID_ACTIVIDAD%TYPE;

    --Cusror de BpProyInvComponente
    c_BpProyInvComponente SYS_REFCURSOR;
    v_BpProyInvComponente SPDD_BP_PROY_INV_COMPONENTE%ROWTYPE;
    v_id_componente_inv_nuevo SPDD_BP_PROY_INV_COMPONENTE.ID_COMPONENTE_INV%TYPE;

    --Cusror de BpProyInvComponente
    c_BpProyInvFlujo SYS_REFCURSOR;
    v_BpProyInvFlujo SPDD_BP_PROY_INV_FLUJO%ROWTYPE;

    TYPE map_producto IS TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_producto map_producto;

    TYPE map_actividad IS TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_actividad map_actividad;
BEGIN
    /*
    Se crea la copia de la tablas relacionadas con cadena de valor
    */
    OPEN c_BpProyInvEspecific FOR SELECT * FROM SPDD_BP_PROY_INV_ESPECIF WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvEspecific INTO v_BpProyInvEspecific;
    EXIT WHEN c_BpProyInvEspecific%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_ESPECIF(
        id_proy_obj_especif,
        ESPECIFICO,
        ID_PROY_INVERSION,
        ESTADO_BALANCEO
        ) VALUES (
        NULL,
        v_BpProyInvEspecific.ESPECIFICO,
        p_idProyInversionNuevo,
        v_BpProyInvEspecific.ESTADO_BALANCEO
        ) RETURNING id_proy_obj_especif INTO v_id_proy_obj_especif_nuevo;

        OPEN c_BpProyInvMetaPlan FOR SELECT * FROM SPDD_BP_PROY_INV_META_PLAN WHERE ID_PROY_OBJ_ESPECIF = v_BpProyInvEspecific.id_proy_obj_especif;
        LOOP
        FETCH c_BpProyInvMetaPlan INTO v_BpProyInvMetaPlan;
        EXIT WHEN c_BpProyInvMetaPlan%NOTFOUND;
            INSERT INTO SPDD_BP_PROY_INV_META_PLAN(
            ID_PROY_META_PLAN,
            ID_PROY_OBJ_ESPECIF,
            ID_META_PRODUCTO
            ) VALUES (
            NULL,
            v_id_proy_obj_especif_nuevo,
            v_BpProyInvMetaPlan.ID_META_PRODUCTO
            )RETURNING ID_PROY_META_PLAN INTO v_id_proy_inv_meta_plan_nuevo;

            OPEN c_BpProyInvMpInd FOR SELECT * FROM SPDD_BP_PROY_INV_MP_IND WHERE ID_PROY_META_PLAN = v_BpProyInvMetaPlan.ID_PROY_META_PLAN;
            LOOP
            FETCH c_BpProyInvMpInd INTO v_BpProyInvMpInd;
            EXIT WHEN c_BpProyInvMpInd%NOTFOUND;
                INSERT INTO SPDD_BP_PROY_INV_MP_IND(
                ID_PROY_INV_IND,
                ID_PROY_META_PLAN,
                ID_META_PROD_IND
                ) VALUES (
                NULL,
                v_id_proy_inv_meta_plan_nuevo,
                v_BpProyInvMpInd.ID_META_PROD_IND
                ) RETURNING ID_PROY_INV_IND INTO v_BpProyInvMpInd_nuevo;
            END LOOP;
            CLOSE c_BpProyInvMpInd;

            OPEN c_BpProyInvProducto FOR SELECT * FROM SPDD_BP_PROY_INV_PRODUCTO WHERE  ID_PROY_META_PLAN = v_BpProyInvMetaPlan.ID_PROY_META_PLAN;
            LOOP
            FETCH c_BpProyInvProducto INTO v_BpProyInvProducto;
            EXIT WHEN c_BpProyInvProducto%NOTFOUND;
                INSERT INTO SPDD_BP_PROY_INV_PRODUCTO(
                ID_PRODUCTO,
                ID_LS_DENOMINACION,
                MAGNITUD,
                ID_PROY_META_PLAN
                ) VALUES (
                NULL,
                v_BpProyInvProducto.ID_LS_DENOMINACION,
                v_BpProyInvProducto.MAGNITUD,
                v_id_proy_inv_meta_plan_nuevo
                ) RETURNING ID_PRODUCTO INTO v_id_producto_nuevo;

                v_map_producto(v_BpProyInvProducto.ID_PRODUCTO) := v_id_producto_nuevo;

                OPEN c_BpProyInvActividad FOR SELECT * FROM SPDD_BP_PROY_INV_ACTIVIDAD WHERE ID_PRODUCTO = v_BpProyInvProducto.ID_PRODUCTO;
                LOOP
                FETCH c_BpProyInvActividad INTO v_BpProyInvActividad;
                EXIT WHEN c_BpProyInvActividad%NOTFOUND;
                    INSERT INTO SPDD_BP_PROY_INV_ACTIVIDAD(
                    ID_ACTIVIDAD,
                    CONSECUTIVO,
                    PROCESO,
                    MAGNITUD,
                    ID_LS_UNIDAD_MEDIDA,
                    DESCRIPCION,
                    LINEA_BASE,
                    ID_LS_ESTADO,
                    ID_PRODUCTO,
                    JUSTIFICACION,
                    ID_ACTIVIDAD_PADRE
                    ) VALUES (
                    NULL,
                    v_BpProyInvActividad.CONSECUTIVO,
                    v_BpProyInvActividad.PROCESO,
                    v_BpProyInvActividad.MAGNITUD,
                    v_BpProyInvActividad.ID_LS_UNIDAD_MEDIDA,
                    v_BpProyInvActividad.DESCRIPCION,
                    v_BpProyInvActividad.LINEA_BASE,
                    v_BpProyInvActividad.ID_LS_ESTADO,
                    v_id_producto_nuevo,
                    v_BpProyInvActividad.JUSTIFICACION,
                    v_BpProyInvActividad.ID_ACTIVIDAD
                    ) RETURNING ID_ACTIVIDAD INTO v_id_actividad_nuevo;

                    v_map_actividad(v_BpProyInvActividad.ID_ACTIVIDAD) := v_id_actividad_nuevo;
                END LOOP;
                CLOSE c_BpProyInvActividad; 



            END LOOP;
            CLOSE c_BpProyInvProducto;


        END LOOP;
        CLOSE c_BpProyInvMetaPlan;

    END LOOP;
    CLOSE c_BpProyInvEspecific;

    /*
    Se crea la copia de la BpProyInvComponente
    */    
    OPEN c_BpProyInvComponente FOR SELECT * FROM SPDD_BP_PROY_INV_COMPONENTE WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvComponente INTO v_BpProyInvComponente;
    EXIT WHEN c_BpProyInvComponente%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_COMPONENTE(
        ID_COMPONENTE_INV,
        ID_LS_INSUMO,
        ID_PROY_INVERSION,
        ID_PRODUCTO,
        ID_ACTIVIDAD
        ) VALUES (
        NULL,
        v_BpProyInvComponente.ID_LS_INSUMO,
        p_idProyInversionNuevo,
        v_map_producto(v_BpProyInvComponente.ID_PRODUCTO),
        v_map_actividad(v_BpProyInvComponente.ID_ACTIVIDAD)
        )RETURNING ID_COMPONENTE_INV INTO v_id_componente_inv_nuevo;

        OPEN c_BpProyInvFlujo FOR SELECT * FROM SPDD_BP_PROY_INV_FLUJO WHERE ID_COMPONENTE_INV = v_BpProyInvComponente.ID_COMPONENTE_INV;
        LOOP
        FETCH c_BpProyInvFlujo INTO v_BpProyInvFlujo;
        EXIT WHEN c_BpProyInvFlujo%NOTFOUND;
            INSERT INTO SPDD_BP_PROY_INV_FLUJO(
            ID_FLUJO_PROY_INV,
            VIGENCIA,
            VALOR,
            ID_COMPONENTE_INV
            ) VALUES (
            NULL,
            v_BpProyInvFlujo.VIGENCIA,
            v_BpProyInvFlujo.VALOR,
            v_id_componente_inv_nuevo
            );
        END LOOP;
        CLOSE c_BpProyInvFlujo;

    END LOOP;
    CLOSE c_BpProyInvComponente;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_CADENAVALOR" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_CADENAVALOR" TO "SPDD_CONSULTA"
