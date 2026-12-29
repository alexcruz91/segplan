--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYLOCALIZA
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYLOCALIZA" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvLocaliza SYS_REFCURSOR;
    v_BpProyInvLocaliza SPDD_BP_PROY_INV_LOCALIZA%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvLocaliza
    */
    OPEN c_BpProyInvLocaliza FOR SELECT * FROM SPDD_BP_PROY_INV_LOCALIZA WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvLocaliza INTO v_BpProyInvLocaliza;
    EXIT WHEN c_BpProyInvLocaliza%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_LOCALIZA(
        ID_PROY_LOCALIZA,
        ID_PROY_INVERSION,
        ID_TERRITORIALIZACION
        ) VALUES (
        NULL,
        p_idProyInversionNuevo,
        v_BpProyInvLocaliza.ID_TERRITORIALIZACION
        );
    END LOOP;
    CLOSE c_BpProyInvLocaliza;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYLOCALIZA" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYLOCALIZA" TO "SPDD_CONSULTA"
