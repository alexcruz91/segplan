--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVFILEFO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVFILEFO" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER, p_versionProyectoInversionNuevo IN NUMBER) AS
    c_BpProyInvFileFormula SYS_REFCURSOR;
    v_BpProyInvFileFormula SPDD_BP_PROY_INV_FILE_FORMULA%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvFileFormula
    */    
    OPEN c_BpProyInvFileFormula FOR SELECT * FROM SPDD_BP_PROY_INV_FILE_FORMULA WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvFileFormula INTO v_BpProyInvFileFormula;
    EXIT WHEN c_BpProyInvFileFormula%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_FILE_FORMULA(
        ID_ARCH_FORMUL,
        NOMBRE_ARCHIVO,
        FECHA,
        RUTA_TEMPORAL,
        ID_ARCH_UCM,
        PESO,
        VERSION,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvFileFormula.NOMBRE_ARCHIVO,
        v_BpProyInvFileFormula.FECHA,
        v_BpProyInvFileFormula.RUTA_TEMPORAL,
        v_BpProyInvFileFormula.ID_ARCH_UCM,
        v_BpProyInvFileFormula.PESO,
        p_versionProyectoInversionNuevo,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvFileFormula;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFILEFO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVFILEFO" TO "SPDD_CONSULTA"
