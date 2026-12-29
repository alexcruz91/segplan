--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVFILEEST
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVFILEEST" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER, p_versionProyectoInversionNuevo IN NUMBER) AS
    c_BpProyInvFileEstudio SYS_REFCURSOR;
    v_BpProyInvFileEstudio SPDD_BP_PROY_INV_FILE_ESTUDIO%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvFileEstudio
    */    
    OPEN c_BpProyInvFileEstudio FOR SELECT * FROM SPDD_BP_PROY_INV_FILE_ESTUDIO WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvFileEstudio INTO v_BpProyInvFileEstudio;
    EXIT WHEN c_BpProyInvFileEstudio%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_FILE_ESTUDIO(
        ID_ESTUDIO,
        CONSECUTIVO,
        NOMBRE,
        REALIZADO,
        FECHA,
        ID_ARCH_UCM,
        ID_PROY_INVERSION,
        PESO,
        RUTA_TEMPORAL,
        VERSION,
        NOMBRE_ARCHIVO
        ) VALUES (
        NULL,
        v_BpProyInvFileEstudio.CONSECUTIVO,
        v_BpProyInvFileEstudio.NOMBRE,
        v_BpProyInvFileEstudio.REALIZADO,
        v_BpProyInvFileEstudio.FECHA,
        v_BpProyInvFileEstudio.ID_ARCH_UCM,
        p_idProyInversionNuevo,
        v_BpProyInvFileEstudio.PESO,
        v_BpProyInvFileEstudio.RUTA_TEMPORAL,
        p_versionProyectoInversionNuevo,
        v_BpProyInvFileEstudio.NOMBRE_ARCHIVO
        );
    END LOOP;
    CLOSE c_BpProyInvFileEstudio;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFILEEST" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFILEEST" TO "SPDD_CONSULTA"
