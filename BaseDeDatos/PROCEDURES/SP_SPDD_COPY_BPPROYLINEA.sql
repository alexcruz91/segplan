--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYLINEA
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYLINEA" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvLinea SYS_REFCURSOR;
    v_BpProyInvLinea SPDD_BP_PROY_INV_LINEA%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvLinea
    */
    OPEN c_BpProyInvLinea FOR SELECT * FROM SPDD_BP_PROY_INV_LINEA WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvLinea INTO v_BpProyInvLinea;
    EXIT WHEN c_BpProyInvLinea%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_LINEA(
        ID_PROY_LINEA,
        ID_PROY_INVERSION,
        ID_LINEA_INVERSION
        ) VALUES (
        NULL,
        p_idProyInversionNuevo,
        v_BpProyInvLinea.ID_LINEA_INVERSION
        );
    END LOOP;
    CLOSE c_BpProyInvLinea;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYLINEA" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYLINEA" TO "SPDD_CONSULTA"
