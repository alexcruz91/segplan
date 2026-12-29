--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVINICIA
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVINICIA" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvIniciativa SYS_REFCURSOR;
    v_BpProyInvIniciativa SPDD_BP_PROY_INV_INICIATIVA%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvInciativa
    */    
    OPEN c_BpProyInvIniciativa FOR SELECT * FROM SPDD_BP_PROY_INV_INICIATIVA WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvIniciativa INTO v_BpProyInvIniciativa;
    EXIT WHEN c_BpProyInvIniciativa%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_INICIATIVA(
        ID_INICIATIVA_INV,
        ID_INICIATIVA,
        ID_PROY_INVERSION,
        FECHA
        ) VALUES (
        NULL,
        v_BpProyInvIniciativa.ID_INICIATIVA,
        p_idProyInversionNuevo,
        v_BpProyInvIniciativa.FECHA
        );
    END LOOP;
    CLOSE c_BpProyInvIniciativa;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVINICIA" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVINICIA" TO "SPDD_CONSULTA"
