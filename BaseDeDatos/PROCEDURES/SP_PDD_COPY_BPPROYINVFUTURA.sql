--------------------------------------------------------
--  DDL for Procedure SP_PDD_COPY_BPPROYINVFUTURA
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_PDD_COPY_BPPROYINVFUTURA" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvFutura SYS_REFCURSOR;
    v_BpProyInvFutura SPDD_BP_PROY_INV_FUTURA%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvFutura
    */    
    OPEN c_BpProyInvFutura FOR SELECT * FROM SPDD_BP_PROY_INV_FUTURA WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvFutura INTO v_BpProyInvFutura;
    EXIT WHEN c_BpProyInvFutura%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_FUTURA(
        ID_FUTURAS,
        ACTO_ADMINISTRATIVO,
        NUMERO,
        FECHA,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvFutura.ACTO_ADMINISTRATIVO,
        v_BpProyInvFutura.NUMERO,
        v_BpProyInvFutura.FECHA,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvFutura;
END;
  GRANT EXECUTE ON "SPDD"."SP_PDD_COPY_BPPROYINVFUTURA" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_PDD_COPY_BPPROYINVFUTURA" TO "SPDD_CONSULTA"
