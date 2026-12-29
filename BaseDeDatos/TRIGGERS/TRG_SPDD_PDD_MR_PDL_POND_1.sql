--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_PDD_MR_PDL_POND
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_PDD_MR_PDL_POND" 
AFTER DELETE OR INSERT ON SPDD.SPDD_PDD_MR_PDL 
FOR EACH ROW
DECLARE
    --Version 01 04/02/2020
    v_sum_pond_aux SPDD_PDL_NIVEL_ATRIBUTO.sum_pond%TYPE;
    v_pond_old_aux SPDD_PDD_META_RESULTADO.ponderacion%TYPE;
    v_pond_new_aux SPDD_PDD_META_RESULTADO.ponderacion%TYPE;
BEGIN

    IF INSERTING THEN        
        SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDL_NIVEL_ATRIBUTO WHERE id_atributo = :NEW.ID_PROY_ESTRATEGICO_LOCAL;
        SELECT ponderacion INTO v_pond_new_aux FROM SPDD_PDD_META_RESULTADO WHERE ID_META_RESULTADO = :NEW.ID_META_RESULTADO;
        IF v_pond_new_aux is null THEN
            v_pond_new_aux := 0;
        END IF;

        UPDATE SPDD_PDL_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux)  WHERE id_atributo = :NEW.ID_PROY_ESTRATEGICO_LOCAL;
    END IF;

    IF DELETING THEN
        SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDL_NIVEL_ATRIBUTO WHERE id_atributo = :OLD.ID_PROY_ESTRATEGICO_LOCAL;
        SELECT ponderacion INTO v_pond_old_aux FROM SPDD_PDD_META_RESULTADO WHERE ID_META_RESULTADO = :OLD.ID_META_RESULTADO;
        IF v_pond_old_aux is null THEN
            v_pond_old_aux := 0;
        END IF;

        UPDATE SPDD_PDL_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux)  WHERE id_atributo = :OLD.ID_PROY_ESTRATEGICO_LOCAL;
    END IF;
END;




ALTER TRIGGER "SPDD"."TRG_SPDD_PDD_MR_PDL_POND" ENABLE
