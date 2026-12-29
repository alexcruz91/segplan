--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVUPL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVUPL" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvUpl SYS_REFCURSOR;
    v_BpProyInvUpl SPDD_BP_PROY_INV_UPL%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvUpl
    */    
    OPEN c_BpProyInvUpl FOR SELECT * FROM SPDD_BP_PROY_INV_UPL WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvUpl INTO v_BpProyInvUpl;
    EXIT WHEN c_BpProyInvUpl%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_UPL(
        ID_UPL,
        ID_LS_UPL,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvUpl.ID_LS_UPL,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvUpl;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVUPL" TO "SPDD_ADMIN"
