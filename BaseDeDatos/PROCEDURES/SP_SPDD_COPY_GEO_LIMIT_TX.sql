--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_GEO_LIMIT_TX
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_GEO_LIMIT_TX" (p_idProyInversion IN NUMBER, p_idProyInversionNuevo IN NUMBER) 
AS  
	c_geoLimitTx  SYS_REFCURSOR;
	geoLimitTx SPDD_GEO_LIMIT_TX%ROWTYPE;
BEGIN
	OPEN c_geoLimitTx FOR SELECT * FROM SPDD_GEO_LIMIT_TX WHERE ID_PROY_INVERSION = p_idProyInversion;
    LOOP
    FETCH c_geoLimitTx INTO geoLimitTx;
    EXIT WHEN c_geoLimitTx%NOTFOUND;
        INSERT INTO SPDD_GEO_LIMIT_TX(
        ID_GEO_LIMIT_TX,
        ID_PROY_INVERSION,
        FECHA,
        ID_GEO_LIMIT,
        OBJECTID,
        ID_GEO_LIMIT_TX_PADRE
        ) VALUES (
        NULL,
        p_idProyInversionNuevo,
        geoLimitTx.FECHA,
        geoLimitTx.ID_GEO_LIMIT,
        geoLimitTx.OBJECTID,
        geoLimitTx.ID_GEO_LIMIT_TX_PADRE
        );
    END LOOP;
    CLOSE c_geoLimitTx;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_GEO_LIMIT_TX" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_GEO_LIMIT_TX" TO "SPDD_CONSULTA"
