--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVPOLIT
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVPOLIT" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvPolitica SYS_REFCURSOR;
    v_BpProyInvPolitica SPDD_BP_PROY_INV_POLITICA%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvPolitica
    */
    OPEN c_BpProyInvPolitica FOR SELECT * FROM SPDD_BP_PROY_INV_POLITICA WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvPolitica INTO v_BpProyInvPolitica;
    EXIT WHEN c_BpProyInvPolitica%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_POLITICA(
        ID_PROY_POLITICA,
        ID_POL_PUB,
        ID_PROY_INVERSION,
        ID_PROY_POLITICA_PADRE
        ) VALUES (
        NULL,
        v_BpProyInvPolitica.ID_POL_PUB,
        p_idProyInversionNuevo,
        v_BpProyInvPolitica.ID_PROY_POLITICA
        );
    END LOOP;
    CLOSE c_BpProyInvPolitica;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPOLIT" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPOLIT" TO "SPDD_CONSULTA"
