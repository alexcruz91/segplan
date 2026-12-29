--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_PDD_METAPROD_POND
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_PDD_METAPROD_POND" 
AFTER DELETE OR INSERT OR UPDATE ON SPDD.SPDD_PDD_META_PRODUCTO 
FOR EACH ROW
DECLARE
    --Version 1 04/02/2020
    v_sum_pond_aux SPDD_PDD_META_RESULTADO.sum_pond%TYPE;
    v_pond_old_aux SPDD_PDD_META_PRODUCTO.ponderacion%TYPE;
    v_pond_new_aux SPDD_PDD_META_PRODUCTO.ponderacion%TYPE;
BEGIN    
    IF INSERTING AND :NEW.ponderacion is not null THEN
        IF :NEW.ponderacion is null THEN
            v_pond_new_aux := 0;
        ELSE
            v_pond_new_aux := :NEW.ponderacion;
        END IF;


        IF :NEW.ES_PDL = 0 AND :NEW.ID_PDD_MR_PDL IS NULL THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_RESULTADO WHERE id_meta_resultado = :NEW.id_meta_resultado;
            UPDATE SPDD_PDD_META_RESULTADO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_resultado = :NEW.id_meta_resultado;
        ELSIF :NEW.ES_PDL = 1 AND :NEW.ID_PDD_MR_PDL IS NOT NULL THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MR_PDL WHERE ID_PDD_MR_PDL = :NEW.ID_PDD_MR_PDL;
            UPDATE SPDD_PDD_MR_PDL SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE ID_PDD_MR_PDL = :NEW.ID_PDD_MR_PDL;
        END IF;        
    END IF;

    IF UPDATING('ponderacion') OR UPDATING('id_meta_resultado') THEN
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

        IF :OLD.id_meta_resultado is not null AND :NEW.id_meta_resultado is not null THEN
            IF :OLD.id_meta_resultado = :NEW.id_meta_resultado AND v_pond_old_aux <> v_pond_new_aux  THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_RESULTADO WHERE id_meta_resultado = :OLD.id_meta_resultado;
                UPDATE SPDD_PDD_META_RESULTADO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux + v_pond_new_aux) WHERE id_meta_resultado = :OLD.id_meta_resultado;
            ELSIF :OLD.id_meta_resultado <> :NEW.id_meta_resultado THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_RESULTADO WHERE id_meta_resultado = :OLD.id_meta_resultado;
                UPDATE SPDD_PDD_META_RESULTADO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_resultado = :OLD.id_meta_resultado;

                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_RESULTADO WHERE id_meta_resultado = :NEW.id_meta_resultado;
                UPDATE SPDD_PDD_META_RESULTADO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_resultado = :NEW.id_meta_resultado;        
            END IF;
        ELSIF :OLD.id_meta_resultado is null AND :NEW.id_meta_resultado is not null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_RESULTADO WHERE id_meta_resultado = :NEW.id_meta_resultado;
            UPDATE SPDD_PDD_META_RESULTADO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_meta_resultado = :NEW.id_meta_resultado;
        ELSIF :OLD.id_meta_resultado is not null AND :NEW.id_meta_resultado is null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_RESULTADO WHERE id_meta_resultado = :OLD.id_meta_resultado;
            UPDATE SPDD_PDD_META_RESULTADO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_resultado = :OLD.id_meta_resultado;
        END IF;
    END IF;

    -- Modificacion para cuando es un meta producto de PDL
    IF UPDATING('ponderacion') OR UPDATING('id_pdd_mr_pdl') THEN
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

        IF :OLD.id_pdd_mr_pdl is not null AND :NEW.id_pdd_mr_pdl is not null THEN
            IF :OLD.id_pdd_mr_pdl = :NEW.id_pdd_mr_pdl AND v_pond_old_aux <> v_pond_new_aux  THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MR_PDL WHERE id_pdd_mr_pdl = :OLD.id_pdd_mr_pdl;
                UPDATE SPDD_PDD_MR_PDL SET sum_pond = (v_sum_pond_aux - v_pond_old_aux + v_pond_new_aux) WHERE id_pdd_mr_pdl = :OLD.id_pdd_mr_pdl;
            ELSIF :OLD.id_pdd_mr_pdl <> :NEW.id_pdd_mr_pdl THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MR_PDL WHERE id_pdd_mr_pdl = :OLD.id_pdd_mr_pdl;
                UPDATE SPDD_PDD_MR_PDL SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_pdd_mr_pdl = :OLD.id_pdd_mr_pdl;

                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MR_PDL WHERE id_pdd_mr_pdl = :NEW.id_pdd_mr_pdl;
                UPDATE SPDD_PDD_MR_PDL SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_pdd_mr_pdl = :NEW.id_pdd_mr_pdl;        
            END IF;
        ELSIF :OLD.id_pdd_mr_pdl is null AND :NEW.id_pdd_mr_pdl is not null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MR_PDL WHERE id_pdd_mr_pdl = :NEW.id_pdd_mr_pdl;
            UPDATE SPDD_PDD_MR_PDL SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_pdd_mr_pdl = :NEW.id_pdd_mr_pdl;
        ELSIF :OLD.id_pdd_mr_pdl is not null AND :NEW.id_pdd_mr_pdl is null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MR_PDL WHERE id_pdd_mr_pdl = :OLD.id_pdd_mr_pdl;
            UPDATE SPDD_PDD_MR_PDL SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_pdd_mr_pdl = :OLD.id_pdd_mr_pdl;
        END IF;
    END IF;

    IF DELETING AND :OLD.ponderacion is not null THEN
        IF :OLD.ponderacion is null THEN
            v_pond_old_aux := 0;
        ELSE
            v_pond_old_aux := :OLD.ponderacion;
        END IF;

        IF :OLD.ES_PDL = 0 AND :OLD.ID_PDD_MR_PDL IS NULL THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_META_RESULTADO WHERE id_meta_resultado = :OLD.id_meta_resultado;
            UPDATE SPDD_PDD_META_RESULTADO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_meta_resultado = :OLD.id_meta_resultado;
        ELSIF :OLD.ES_PDL = 1 AND :OLD.ID_PDD_MR_PDL IS NOT NULL THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_MR_PDL WHERE ID_PDD_MR_PDL = :OLD.ID_PDD_MR_PDL;
            UPDATE SPDD_PDD_MR_PDL SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE ID_PDD_MR_PDL = :OLD.ID_PDD_MR_PDL;
        END IF;        
    END IF;

END;




ALTER TRIGGER "SPDD"."TRG_SPDD_PDD_METAPROD_POND" ENABLE
