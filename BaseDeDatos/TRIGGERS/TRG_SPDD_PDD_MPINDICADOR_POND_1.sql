--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_PDD_MPINDICADOR_POND
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_PDD_MPINDICADOR_POND" 
AFTER DELETE OR INSERT OR UPDATE ON SPDD.SPDD_PDD_MP_INDICADOR 
FOR EACH ROW 
DECLARE
    --Version 1 04/02/2020
    v_sum_pond_aux SPDD_PDD_META_PRODUCTO.sum_pond%TYPE;
    v_pond_old_aux SPDD_PDD_MP_INDICADOR.ponderacion%TYPE;
    v_pond_new_aux SPDD_PDD_MP_INDICADOR.ponderacion%TYPE;
BEGIN
    IF INSERTING THEN        
        IF :NEW.ponderacion is null THEN
            v_pond_new_aux := 0;
        ELSE
            v_pond_new_aux := :NEW.ponderacion;
        END IF;

        SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_PRODUCTO WHERE id_meta_producto = :NEW.id_meta_producto;
        UPDATE SPDD_PDD_META_PRODUCTO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_producto = :NEW.id_meta_producto;        

    END IF;

    IF UPDATING THEN
        IF :OLD.ponderacion is null THEN
            v_pond_old_aux := 0;
        ELSE
            v_pond_old_aux := :OLD.ponderacion;
        END IF;

        IF :NEW.ponderacion is null THEN
            v_pond_new_aux := 0;
        ELSE
            v_pond_new_aux := :NEW.ponderacion;
        END IF;

        IF :OLD.id_meta_producto is not null AND :NEW.id_meta_producto is not null THEN
            IF :OLD.id_meta_producto = :NEW.id_meta_producto AND v_pond_old_aux <> v_pond_new_aux  THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_PRODUCTO WHERE id_meta_producto = :OLD.id_meta_producto;
                UPDATE SPDD_PDD_META_PRODUCTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux + v_pond_new_aux) WHERE id_meta_producto = :OLD.id_meta_producto;
            ELSIF :OLD.id_meta_producto <> :NEW.id_meta_producto THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_PRODUCTO WHERE id_meta_producto = :OLD.id_meta_producto;
                UPDATE SPDD_PDD_META_PRODUCTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_producto = :OLD.id_meta_producto;

                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_PRODUCTO WHERE id_meta_producto = :NEW.id_meta_producto;
                UPDATE SPDD_PDD_META_PRODUCTO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_producto = :NEW.id_meta_producto;        
            END IF;
        ELSIF :OLD.id_meta_producto is null AND :NEW.id_meta_producto is not null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_PRODUCTO WHERE id_meta_producto = :NEW.id_meta_producto;
            UPDATE SPDD_PDD_META_PRODUCTO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_producto = :NEW.id_meta_producto;
        ELSIF :OLD.id_meta_producto is not null AND :NEW.id_meta_producto is null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_PRODUCTO WHERE id_meta_producto = :OLD.id_meta_producto;
            UPDATE SPDD_PDD_META_PRODUCTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_producto = :OLD.id_meta_producto;
        END IF;
    END IF;


    IF DELETING THEN
        IF :OLD.ponderacion is null THEN
            v_pond_old_aux := 0;
        ELSE
            v_pond_old_aux := :OLD.ponderacion;
        END IF;

        SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_PRODUCTO WHERE id_meta_producto = :OLD.id_meta_producto;
        UPDATE SPDD_PDD_META_PRODUCTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_producto = :OLD.id_meta_producto;

    END IF;  
END;




ALTER TRIGGER "SPDD"."TRG_SPDD_PDD_MPINDICADOR_POND" ENABLE
