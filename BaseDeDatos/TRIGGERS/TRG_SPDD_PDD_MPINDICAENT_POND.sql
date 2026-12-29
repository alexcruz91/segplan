--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_PDD_MPINDICAENT_POND
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_PDD_MPINDICAENT_POND" 
AFTER DELETE OR INSERT OR UPDATE ON SPDD.SPDD_PDD_MP_INDICADOR_ENTIDAD 
FOR EACH ROW 
DECLARE
    --Version 1 04/02/2020
    v_sum_pond_aux SPDD_PDD_MP_INDICADOR.sum_pond%TYPE;
    v_pond_old_aux SPDD_PDD_MP_INDICADOR_ENTIDAD.ponderacion%TYPE;
    v_pond_new_aux SPDD_PDD_MP_INDICADOR_ENTIDAD.ponderacion%TYPE;
BEGIN
    IF INSERTING AND :NEW.id_meta_prod_ind is not null AND :NEW.ponderacion is not null THEN
        IF :NEW.ponderacion is null THEN
            v_pond_new_aux := 0;
        ELSE
            v_pond_new_aux := :NEW.ponderacion;
        END IF;

        SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MP_INDICADOR WHERE id_meta_prod_ind = :NEW.id_meta_prod_ind;
        UPDATE SPDD_PDD_MP_INDICADOR SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_prod_ind = :NEW.id_meta_prod_ind;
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

        IF :OLD.id_meta_prod_ind is not null AND :NEW.id_meta_prod_ind is not null THEN
            IF :OLD.id_meta_prod_ind = :NEW.id_meta_prod_ind AND v_pond_old_aux <> v_pond_new_aux  THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MP_INDICADOR WHERE id_meta_prod_ind = :OLD.id_meta_prod_ind;
                UPDATE SPDD_PDD_MP_INDICADOR SET sum_pond = (v_sum_pond_aux - v_pond_old_aux + v_pond_new_aux) WHERE id_meta_prod_ind = :OLD.id_meta_prod_ind;
            ELSIF :OLD.id_meta_prod_ind <> :NEW.id_meta_prod_ind THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MP_INDICADOR WHERE id_meta_prod_ind = :OLD.id_meta_prod_ind;
                UPDATE SPDD_PDD_MP_INDICADOR SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_prod_ind = :OLD.id_meta_prod_ind;

                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MP_INDICADOR WHERE id_meta_prod_ind = :NEW.id_meta_prod_ind;
                UPDATE SPDD_PDD_MP_INDICADOR SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_prod_ind = :NEW.id_meta_prod_ind;        
            END IF;
        ELSIF :OLD.id_meta_prod_ind is null AND :NEW.id_meta_prod_ind is not null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MP_INDICADOR WHERE id_meta_prod_ind = :NEW.id_meta_prod_ind;
            UPDATE SPDD_PDD_MP_INDICADOR SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_prod_ind = :NEW.id_meta_prod_ind;
        ELSIF :OLD.id_meta_prod_ind is not null AND :NEW.id_meta_prod_ind is null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MP_INDICADOR WHERE id_meta_prod_ind = :OLD.id_meta_prod_ind;
            UPDATE SPDD_PDD_MP_INDICADOR SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_prod_ind = :OLD.id_meta_prod_ind;
        END IF;
    END IF;

    IF DELETING AND :OLD.id_meta_prod_ind is not null AND :OLD.ponderacion is not null THEN
        IF :OLD.ponderacion is null THEN
            v_pond_old_aux := 0;
        ELSE
            v_pond_old_aux := :OLD.ponderacion;
        END IF;

        SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MP_INDICADOR WHERE id_meta_prod_ind = :OLD.id_meta_prod_ind;
        UPDATE SPDD_PDD_MP_INDICADOR SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_prod_ind = :OLD.id_meta_prod_ind;
    END IF;
END;




ALTER TRIGGER "SPDD"."TRG_SPDD_PDD_MPINDICAENT_POND" ENABLE
