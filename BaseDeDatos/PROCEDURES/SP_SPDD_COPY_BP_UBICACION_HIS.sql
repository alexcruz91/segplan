--------------------------------------------------------
--  DDL for Procedure SP_SPDD_COPY_BP_UBICACION_HIS
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_SPDD_COPY_BP_UBICACION_HIS" (p_idProyInversion IN NUMBER) 
AS 
/**
 * @author Freddy Sabogal
 * @version 1.0 06/12/2021 procedimiento almacenado que copia las ubicaciones del proyecto actual a la tabla historica - issue 25018
 */
	c_geolimitevw  SYS_REFCURSOR;
	geoLimitEvw SPDD_GEO_LIMIT%ROWTYPE;
BEGIN
	OPEN c_geolimitevw FOR SELECT * FROM SPDD_GEO_LIMIT WHERE OBJECTID 
							IN(SELECT geo.OBJECTID FROM SPDD_GEO_LIMIT_TX geotx, SPDD_GEO_LIMIT geo WHERE geo.OBJECTID=geotx.ID_GEO_LIMIT
								AND geotx.ID_PROY_INVERSION=p_idProyInversion);
	LOOP
	FETCH c_geolimitevw INTO geoLimitEvw;
	EXIT WHEN c_geolimitevw%NOTFOUND;
		INSERT INTO SPDD_BP_UBICACION_HIS (
			ID_PROY_INVERSION,
			NIVEL_GEOGRAFICO,
			NOMBRE
		)VALUES(
			p_idProyInversion,
			geoLimitEvw.NIVEL_GEOGRAFICO,
			geoLimitEvw.NOMBRE
		);
	END LOOP;
END SP_SPDD_COPY_BP_UBICACION_HIS;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BP_UBICACION_HIS" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_COPY_BP_UBICACION_HIS" TO "SPDD_CONSULTA"
