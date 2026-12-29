--------------------------------------------------------
--  DDL for Trigger TRG_SPDD_PDL_NIVELATRIB_POND
--------------------------------------------------------

  CREATE OR REPLACE NONEDITIONABLE TRIGGER "SPDD"."TRG_SPDD_PDL_NIVELATRIB_POND" 
FOR DELETE OR INSERT OR UPDATE ON SPDD.SPDD_PDL_NIVEL_ATRIBUTO
COMPOUND TRIGGER
    --Version 1 01/02/2020
    v_sum_pond_aux SPDD_PDL_NIVEL_ATRIBUTO.sum_pond%TYPE;
    v_pond_new_aux SPDD_PDL_NIVEL_ATRIBUTO.ponderacion%TYPE;
    v_pond_old_aux SPDD_PDL_NIVEL_ATRIBUTO.ponderacion%TYPE;
    v_id_atributo_padre_aux SPDD_PDL_NIVEL_ATRIBUTO.id_atributo_padre%TYPE := NULL;

    v_pond_new_temporal SPDD_PDL_NIVEL_ATRIBUTO.ponderacion%TYPE;
    v_pond_old_temporal SPDD_PDL_NIVEL_ATRIBUTO.ponderacion%TYPE;

    AFTER EACH ROW IS
    BEGIN
        IF INSERTING THEN
            IF :NEW.ponderacion IS NULL THEN 
                v_pond_new_temporal := 0;
            ELSE
                v_pond_new_temporal := :NEW.ponderacion;
            END IF;        

            IF :NEW.id_atributo_padre is null THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDL_NIVEL WHERE id_pdl_nivel = :NEW.id_pdl_nivel;
                UPDATE SPDD_PDL_NIVEL SET sum_pond = (v_sum_pond_aux + v_pond_new_temporal) WHERE id_pdl_nivel = :NEW.id_pdl_nivel;
            ELSE                
                v_pond_new_aux := v_pond_new_temporal;
                v_id_atributo_padre_aux := :NEW.id_atributo_padre;
            END IF;
        END IF;

        IF UPDATING('ponderacion') THEN
            IF :NEW.ponderacion IS NULL THEN 
                v_pond_new_temporal := 0;
            ELSE
                v_pond_new_temporal := :NEW.ponderacion;
            END IF;

            IF :OLD.ponderacion IS NULL THEN 
                v_pond_old_temporal := 0;
            ELSE
                v_pond_old_temporal := :OLD.ponderacion;
            END IF;

            IF :OLD.id_atributo_padre is null AND :NEW.id_atributo_padre is null THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDL_NIVEL WHERE id_pdl_nivel = :NEW.id_pdl_nivel;
                v_sum_pond_aux := v_sum_pond_aux - v_pond_old_temporal + v_pond_new_temporal;
                UPDATE SPDD_PDL_NIVEL SET sum_pond = v_sum_pond_aux WHERE id_pdl_nivel =:NEW.id_pdl_nivel;
            ELSE
                v_pond_new_aux := v_pond_new_temporal;
                v_pond_old_aux := v_pond_old_temporal;
                v_id_atributo_padre_aux := :NEW.id_atributo_padre;
            END IF;

        END IF;

        IF DELETING THEN        
            IF :OLD.ponderacion IS NULL THEN 
                v_pond_old_temporal := 0;
            ELSE
                v_pond_old_temporal := :OLD.ponderacion;
            END IF;

            IF :OLD.id_atributo_padre is null THEN
                SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDL_NIVEL WHERE id_pdl_nivel = :OLD.id_pdl_nivel;            
                UPDATE SPDD_PDL_NIVEL SET sum_pond = (v_sum_pond_aux - :OLD.ponderacion) WHERE id_pdl_nivel =:OLD.id_pdl_nivel;
            ELSE
                v_pond_old_aux := v_pond_old_temporal;
                v_id_atributo_padre_aux := :OLD.id_atributo_padre;
            END IF;
        END IF;    
    END AFTER EACH ROW;

    AFTER STATEMENT IS
    BEGIN               
        IF v_id_atributo_padre_aux is not null THEN
            SELECT sum_pond INTO v_sum_pond_aux FROM SPDD_PDL_NIVEL_ATRIBUTO WHERE id_atributo = v_id_atributo_padre_aux;

            IF INSERTING THEN                
                v_sum_pond_aux := v_sum_pond_aux + v_pond_new_aux;                
            END IF;

            IF UPDATING('ponderacion') THEN
                v_sum_pond_aux := v_sum_pond_aux - v_pond_old_aux + v_pond_new_aux;                
                DBMS_OUTPUT.PUT_LINE('UPDATING STATEMENT');
            END IF;

            IF DELETING THEN                
                v_sum_pond_aux := v_sum_pond_aux - v_pond_old_aux;                
                DBMS_OUTPUT.PUT_LINE('DELETING STATEMENT');
            END IF;       

            UPDATE SPDD_PDL_NIVEL_ATRIBUTO SET sum_pond = v_sum_pond_aux WHERE id_atributo = v_id_atributo_padre_aux;
        END IF;
    END AFTER STATEMENT;    

END;




ALTER TRIGGER "SPDD"."TRG_SPDD_PDL_NIVELATRIB_POND" ENABLE
