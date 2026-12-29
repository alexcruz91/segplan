--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYAPORTE
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYAPORTE" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvAporte SYS_REFCURSOR;
    v_BpProyInvAporte SPDD_BP_PROY_INV_APORTE%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvLinea
    */
    OPEN c_BpProyInvAporte FOR SELECT * FROM SPDD_BP_PROY_INV_APORTE WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvAporte INTO v_BpProyInvAporte;
    EXIT WHEN c_BpProyInvAporte%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_APORTE(
        ID_PROY_APORTE,
        ID_APORTE,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvAporte.ID_APORTE,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvAporte;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYAPORTE" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYAPORTE" TO "SPDD_CONSULTA"
