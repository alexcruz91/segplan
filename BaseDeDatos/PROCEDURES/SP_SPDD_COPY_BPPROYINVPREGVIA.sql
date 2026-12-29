--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVPREGVIA
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVPREGVIA" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_BpProyInvPreguntaVia SYS_REFCURSOR;
    v_BpProyInvPreguntaVia SPDD_BP_PROY_INV_PREGUNTA_VIA%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvPolitica
    */
    OPEN c_BpProyInvPreguntaVia FOR SELECT * FROM SPDD_BP_PROY_INV_PREGUNTA_VIA WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_BpProyInvPreguntaVia INTO v_BpProyInvPreguntaVia;
    EXIT WHEN c_BpProyInvPreguntaVia%NOTFOUND;
        INSERT INTO SPDD_BP_PROY_INV_PREGUNTA_VIA(
        ID_PREGUNTA_ESTADO,
        ESTADO,
        ID_PREG_DIRIG,
        ID_PROY_INVERSION
        ) VALUES (
        NULL,
        v_BpProyInvPreguntaVia.ESTADO,
        v_BpProyInvPreguntaVia.ID_PREG_DIRIG,
        p_idProyInversionNuevo
        );
    END LOOP;
    CLOSE c_BpProyInvPreguntaVia;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPREGVIA" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVPREGVIA" TO "SPDD_CONSULTA"
