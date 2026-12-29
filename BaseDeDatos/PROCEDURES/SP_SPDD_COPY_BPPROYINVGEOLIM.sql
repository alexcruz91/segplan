--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BPPROYINVGEOLIM
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BPPROYINVGEOLIM" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) AS
    c_GeoLimitTx SYS_REFCURSOR;
    v_GeoLimitTx SPDD_GEO_LIMIT_TX%ROWTYPE;
BEGIN
    /*
    Se crea la copia de seguridad de la tabla BpProyInvCompApp
    */
    OPEN c_GeoLimitTx FOR SELECT * FROM SPDD_GEO_LIMIT_TX WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_GeoLimitTx INTO v_GeoLimitTx;
    EXIT WHEN c_GeoLimitTx%NOTFOUND;
        INSERT INTO SPDD_GEO_LIMIT_TX(
        ID_GEO_LIMIT_TX,
        ID_PROY_INVERSION,
        FECHA,
        ID_GEO_LIMIT,
        ID_GEO_LIMIT_TX_PADRE
        ) VALUES (
        NULL,
        p_idProyInversionNuevo,
        v_GeoLimitTx.FECHA,
        v_GeoLimitTx.ID_GEO_LIMIT,
        v_GeoLimitTx.ID_GEO_LIMIT_TX
        );
    END LOOP;
    CLOSE c_GeoLimitTx;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVGEOLIM" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BPPROYINVGEOLIM" TO "SPDD_CONSULTA"
