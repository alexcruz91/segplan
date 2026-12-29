--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVVIABILI
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVVIABILI" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvViabilidad SYS_REFCURSOR;
    v_BpProyInvViabilidad SPDD_BP_PROY_INV_VIABILIDAD%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvViabilidad
    */    
    OPEN c_BpProyInvViabilidad FOR SELECT * FROM SPDD_BP_PROY_INV_VIABILIDAD WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvViabilidad INTO v_BpProyInvViabilidad;
    EXIT WHEN c_BpProyInvViabilidad%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_VIABILIDAD(
        ID_VIABILIDAD,
        SUSTENTACION,
        OBSERVACION,
        NOMBRE,
        CARGO,
        TELEFONO,
        CORREO,
        AREA,
        FECHA,
        ID_PROY_INVERSION,
        ES_CABEZA_SECTOR
        ) VALUES (
        NULL,
        v_BpProyInvViabilidad.SUSTENTACION,
        v_BpProyInvViabilidad.OBSERVACION,
        v_BpProyInvViabilidad.NOMBRE,
        v_BpProyInvViabilidad.CARGO,
        v_BpProyInvViabilidad.TELEFONO,
        v_BpProyInvViabilidad.CORREO,
        v_BpProyInvViabilidad.AREA,
        v_BpProyInvViabilidad.FECHA,
        p_idProyInversionNuevo,
        v_BpProyInvViabilidad.ES_CABEZA_SECTOR
        );
    END LOOP;
    CLOSE c_BpProyInvViabilidad;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVVIABILI" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVVIABILI" TO "SPDD_CONSULTA"
