--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVATRIPDL
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVATRIPDL" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvAribPdl SYS_REFCURSOR;
    v_BpProyInvAtribPdl SPDD_BP_PROY_INV_ATRIB_PDL%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvPolitica
    */
    OPEN c_BpProyInvAribPdl FOR SELECT * FROM SPDD_BP_PROY_INV_ATRIB_PDL WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvAribPdl INTO v_BpProyInvAtribPdl;
    EXIT WHEN c_BpProyInvAribPdl%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_ATRIB_PDL(
        ID_INV_PDL,
        ID_ATRIBUTO,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvAtribPdl.ID_ATRIBUTO,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvAribPdl;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVATRIPDL" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVATRIPDL" TO "SPDD_CONSULTA"
