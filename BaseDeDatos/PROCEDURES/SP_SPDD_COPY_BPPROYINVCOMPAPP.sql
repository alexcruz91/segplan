--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVCOMPAPP
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVCOMPAPP" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvCompApp SYS_REFCURSOR;
    v_BpProyInvCompApp SPDD_BP_PROY_INV_COMP_APP%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvCompApp
    */
    OPEN c_BpProyInvCompApp FOR SELECT * FROM SPDD_BP_PROY_INV_COMP_APP WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvCompApp INTO v_BpProyInvCompApp;
    EXIT WHEN c_BpProyInvCompApp%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_COMP_APP(
        ID_COMP_APP,
        CAPEX,
        OPEX,
        PLAZO_INICIAL,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvCompApp.CAPEX,
        v_BpProyInvCompApp.OPEX,
        v_BpProyInvCompApp.PLAZO_INICIAL,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvCompApp;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVCOMPAPP" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVCOMPAPP" TO "SPDD_CONSULTA"
