--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVFILERES
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVFILERES" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER, p_versionProyectoInversionNuevo IN NUMBER) AS
    c_BpProyInvFileResp SYS_REFCURSOR;
    v_BpProyInvFileResp SPDD_BP_PROY_INV_FILE_RESP%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvFileResp
    */    
    OPEN c_BpProyInvFileResp FOR SELECT * FROM SPDD_BP_PROY_INV_FILE_RESP WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvFileResp INTO v_BpProyInvFileResp;
    EXIT WHEN c_BpProyInvFileResp%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_FILE_RESP(
        ID_VIAB_RESP,
        CONSECUTIVO,
        NOMBRE,
        REALIZADO,
        FECHA,
        ID_ARCH_UCM,
        ID_PROY_INVERSION,
        PESO,
        RUTA_TEMPORAL,
        VERSION,
        NOMBRE_ARCHIVO,
        ESTADO_CERTIFICADOR
        ) VALUES (
        NULL,
        v_BpProyInvFileResp.CONSECUTIVO,
        v_BpProyInvFileResp.NOMBRE,
        v_BpProyInvFileResp.REALIZADO,
        v_BpProyInvFileResp.FECHA,
        v_BpProyInvFileResp.ID_ARCH_UCM,
        p_idProyInversionNuevo,
        v_BpProyInvFileResp.PESO,
        v_BpProyInvFileResp.RUTA_TEMPORAL,
        p_versionProyectoInversionNuevo,
        v_BpProyInvFileResp.NOMBRE_ARCHIVO,
        v_BpProyInvFileResp.ESTADO_CERTIFICADOR
        );
    END LOOP;
    CLOSE c_BpProyInvFileResp;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFILERES" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFILERES" TO "SPDD_CONSULTA"
