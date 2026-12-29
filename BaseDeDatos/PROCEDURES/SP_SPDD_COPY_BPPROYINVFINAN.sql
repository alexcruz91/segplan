--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVFINAN
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVFINAN" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvFinancia SYS_REFCURSOR;
    v_BpProyInvFinancia SPDD_BP_PROY_INV_FINANCIA%ROWTYPE;
    v_id_fuente_nuevo SPDD_BP_PROY_INV_FINANCIA.ID_FUENTE%TYPE;

    --Cursor Bp_Proy_Inv_Anualiza
    c_BpProyInvAnualiza SYS_REFCURSOR;
    v_BpProyInvAnualiza SPDD_BP_PROY_INV_ANUALIZA%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tablas relacionadas BpProyInvFinancia y BpProyInvAnualiza
    */    
    OPEN c_BpProyInvFinancia FOR SELECT * FROM SPDD_BP_PROY_INV_FINANCIA WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvFinancia INTO v_BpProyInvFinancia;
    EXIT WHEN c_BpProyInvFinancia%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_FINANCIA(
        ID_FUENTE,
        ID_LS_FUENTE,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvFinancia.ID_LS_FUENTE,
        p_idProyInversionNuevo
        ) RETURNING ID_FUENTE INTO v_id_fuente_nuevo;

        OPEN c_BpProyInvAnualiza FOR SELECT * FROM SPDD_BP_PROY_INV_ANUALIZA WHERE ID_FUENTE = v_BpProyInvFinancia.ID_FUENTE;
        LOOP
        FETCH c_BpProyInvAnualiza INTO v_BpProyInvAnualiza;
        EXIT WHEN c_BpProyInvAnualiza%NOTFOUND;
            INSERT INTO SPDD_BP_PROY_INV_ANUALIZA(
            ID_PRY_ANUALIZA,
            VIGENCIA,
            MONTO,
            ID_FUENTE
            ) VALUES (
            NULL,
            v_BpProyInvAnualiza.VIGENCIA,
            v_BpProyInvAnualiza.MONTO,
            v_id_fuente_nuevo
            );
        END LOOP;
        CLOSE c_BpProyInvAnualiza;

    END LOOP;
    CLOSE c_BpProyInvFinancia;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFINAN" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFINAN" TO "SPDD_CONSULTA"
