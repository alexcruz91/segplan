--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVATRIPDD
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVATRIPDD" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvAribPdd SYS_REFCURSOR;
    v_BpProyInvAtribPdd SPDD_BP_PROY_INV_ATRIB_PDD%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvPolitica
    */
    OPEN c_BpProyInvAribPdd FOR SELECT * FROM SPDD_BP_PROY_INV_ATRIB_PDD WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvAribPdd INTO v_BpProyInvAtribPdd;
    EXIT WHEN c_BpProyInvAribPdd%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_ATRIB_PDD(
        ID_INV_PDD,
        ID_ATRIBUTO,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvAtribPdd.ID_ATRIBUTO,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvAribPdd;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVATRIPDD" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVATRIPDD" TO "SPDD_CONSULTA"
