--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVGRUPO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVGRUPO" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvGrupo SYS_REFCURSOR;
    v_BpProyInvGrupo SPDD_BP_PROY_INV_GRUPO%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvInciativa
    */    
    OPEN c_BpProyInvGrupo FOR SELECT * FROM SPDD_BP_PROY_INV_GRUPO WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvGrupo INTO v_BpProyInvGrupo;
    EXIT WHEN c_BpProyInvGrupo%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_GRUPO(
        ID_GRUPO_PROY,
        ID_LS_GRUPO,
        NUMERO,
        DESCRIPCION,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvGrupo.ID_LS_GRUPO,
        v_BpProyInvGrupo.NUMERO,
        v_BpProyInvGrupo.DESCRIPCION,
        p_idProyInversionNuevo        
        );
    END LOOP;
    CLOSE c_BpProyInvGrupo;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVGRUPO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVGRUPO" TO "SPDD_CONSULTA"
