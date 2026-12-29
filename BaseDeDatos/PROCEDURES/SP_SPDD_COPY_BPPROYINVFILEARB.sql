--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVFILEARB
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVFILEARB" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER, p_versionProyectoInversionNuevo IN NUMBER) AS
    c_BpProyInvFileArbol SYS_REFCURSOR;
    v_BpProyInvFileArbol SPDD_BP_PROY_INV_FILE_ARBOL%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvFileArbol
    */    
    OPEN c_BpProyInvFileArbol FOR SELECT * FROM SPDD_BP_PROY_INV_FILE_ARBOL WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvFileArbol INTO v_BpProyInvFileArbol;
    EXIT WHEN c_BpProyInvFileArbol%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_FILE_ARBOL(
        ID_ARCHIVO_ARBOL,
        CONSECUTIVO,
        ID_PROY_INVERSION,
        NOMBRE,
        FECHA,
        PESO,
        ID_ARCH_UCM,
        RUTA_TEMPORAL,
        VERSION
        ) VALUES (
        NULL,
        v_BpProyInvFileArbol.CONSECUTIVO,
        p_idProyInversionNuevo,
        v_BpProyInvFileArbol.NOMBRE,
        v_BpProyInvFileArbol.FECHA,
        v_BpProyInvFileArbol.PESO,
        v_BpProyInvFileArbol.ID_ARCH_UCM,
        v_BpProyInvFileArbol.RUTA_TEMPORAL,
        p_versionProyectoInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvFileArbol;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFILEARB" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFILEARB" TO "SPDD_CONSULTA"
