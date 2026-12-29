--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_PDD_METARESUL_POND
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_PDD_METARESUL_POND" 
AFTER DELETE OR INSERT OR UPDATE ON SPDD.SPDD_PDD_META_RESULTADO 
FOR EACH ROW
DECLARE
    --Version 1 04/02/2020
    v_sum_pond_aux SPDD_PDD_NIVEL_ATRIBUTO.sum_pond%TYPE;
    v_pond_old_aux SPDD_PDD_META_RESULTADO.ponderacion%TYPE;
    v_pond_new_aux SPDD_PDD_META_RESULTADO.ponderacion%TYPE;

    c_PddMrPdl SYS_REFCURSOR;
    v_pddMrPdl SPDD_PDD_MR_PDL%ROWTYPE;
BEGIN

    IF INSERTING AND :NEW.id_proy_estrategico is not null AND :NEW.ponderacion is not null THEN
        IF :NEW.ponderacion is null THEN
            v_pond_new_aux := 0;
        ELSE
            v_pond_new_aux := :NEW.ponderacion;
        END IF;

        SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE id_atributo = :NEW.id_proy_estrategico;
        UPDATE SPDD_PDD_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_atributo = :NEW.id_proy_estrategico;
    END IF;

    IF UPDATING('ponderacion') OR UPDATING('id_proy_estrategico') THEN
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

        IF :OLD.id_proy_estrategico is not null AND :NEW.id_proy_estrategico is not null THEN
            IF :OLD.id_proy_estrategico = :NEW.id_proy_estrategico AND v_pond_old_aux <> v_pond_new_aux THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE id_atributo = :OLD.id_proy_estrategico;
                UPDATE SPDD_PDD_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux + v_pond_new_aux) WHERE id_atributo = :OLD.id_proy_estrategico;
            ELSIF :OLD.id_proy_estrategico <> :NEW.id_proy_estrategico THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE id_atributo = :OLD.id_proy_estrategico;
                UPDATE SPDD_PDD_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_atributo = :OLD.id_proy_estrategico;

                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE id_atributo = :NEW.id_proy_estrategico;
                UPDATE SPDD_PDD_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_atributo = :NEW.id_proy_estrategico;        
            END IF;
        ELSIF :OLD.id_proy_estrategico is null AND :NEW.id_proy_estrategico is not null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE id_atributo = :NEW.id_proy_estrategico;
            UPDATE SPDD_PDD_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux + v_pond_new_aux) WHERE id_atributo = :NEW.id_proy_estrategico;
        ELSIF :OLD.id_proy_estrategico is not null AND :NEW.id_proy_estrategico is null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE id_atributo = :OLD.id_proy_estrategico;
            UPDATE SPDD_PDD_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_atributo = :OLD.id_proy_estrategico;
        END IF;

        -- Modificacion de la sumatoria de poderacion de los PdlNivelAtributo
        IF UPDATING('ponderacion') THEN        
            OPEN c_PddMrPdl FOR SELECT * FROM SPDD_PDD_MR_PDL WHERE ID_META_RESULTADO = :OLD.ID_META_RESULTADO;
            LOOP
            FETCH c_PddMrPdl INTO v_pddMrPdl;
            EXIT WHEN c_PddMrPdl%NOTFOUND;                
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDL_NIVEL_ATRIBUTO WHERE id_atributo = v_pddMrPdl.ID_PROY_ESTRATEGICO_LOCAL;
                UPDATE SPDD_PDL_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux + v_pond_new_aux)  WHERE id_atributo = v_pddMrPdl.ID_PROY_ESTRATEGICO_LOCAL;
            END LOOP;
            CLOSE c_PddMrPdl;        
        END IF;                
    END IF;

    IF DELETING AND :OLD.id_proy_estrategico is not null AND :OLD.ponderacion is not null THEN
        IF :OLD.ponderacion is null THEN
            v_pond_old_aux := 0;
        ELSE
            v_pond_old_aux := :OLD.ponderacion;
        END IF;

        SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDD_NIVEL_ATRIBUTO WHERE id_atributo = :OLD.id_proy_estrategico;
        UPDATE SPDD_PDD_NIVEL_ATRIBUTO SET sum_pond = (v_sum_pond_aux - v_pond_old_aux) WHERE id_atributo = :OLD.id_proy_estrategico;
    END IF;
END;






ALTER TRIGGER "SPDD"."TRG_SPDD_PDD_METARESUL_POND" ENABLE
