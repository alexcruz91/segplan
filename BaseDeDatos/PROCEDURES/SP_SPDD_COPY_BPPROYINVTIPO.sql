--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVTIPO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVTIPO" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvTipo SYS_REFCURSOR;
    v_BpProyInvTipo SPDD_BP_PROY_INV_TIPO%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvTipo
    */    
    OPEN c_BpProyInvTipo FOR SELECT * FROM SPDD_BP_PROY_INV_TIPO WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvTipo INTO v_BpProyInvTipo;
    EXIT WHEN c_BpProyInvTipo%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_TIPO(
        ID_TIPO,
        ID_LS_TIPO,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvTipo.ID_LS_TIPO,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvTipo;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVTIPO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVTIPO" TO "SPDD_CONSULTA"
