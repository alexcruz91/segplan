--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYIDENLOCAL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYIDENLOCAL" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvIdenLocal SYS_REFCURSOR;
    v_BpProyInvIdenLocal SPDD_BP_PROY_INV_IDEN_LOCAL%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvIdenLocal
    */
    OPEN c_BpProyInvIdenLocal FOR SELECT * FROM SPDD_BP_PROY_INV_IDEN_LOCAL WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvIdenLocal INTO v_BpProyInvIdenLocal;
    EXIT WHEN c_BpProyInvIdenLocal%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_IDEN_LOCAL(
        ID_IDENTIFICA_LOCALIZA,
        ID_PROY_INVERSION,
        ID_TERRITORIALIZACION
        ) VALUES (
        NULL,
        p_idProyInversionNuevo,
        v_BpProyInvIdenLocal.ID_TERRITORIALIZACION
        );
    END LOOP;
    CLOSE c_BpProyInvIdenLocal;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYIDENLOCAL" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYIDENLOCAL" TO "SPDD_CONSULTA"
