--------------------------------------------------------
--  DDL for Procedure SP_ACTUALIZA_CON_MAESTRO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_ACTUALIZA_CON_MAESTRO" 
(
P_ID_SOLICITUD SPDD_BP_CONSOLIDADO_MAESTRO.ID_SOLICITUD%TYPE,
P_URL_DESCARGA_PUBLICA SPDD_BP_CONSOLIDADO_MAESTRO.URL_DESCARGA_PUBLICA%TYPE,
P_URL_DESCARGA_PRIVADA SPDD_BP_CONSOLIDADO_MAESTRO.URL_DESCARGA_PRIVADA%TYPE,
P_MENSAJE OUT VARCHAR2,
P_VALIDACION OUT INT
)
IS
/***************************************************************************
Módulo: Reportes - Ficha Ebi
Creado por: Andrés Morales - SoftManagement S.A
Fecha Creación: 27/09/2021
Fecha Actualización:
Función: Actualiza el estado de la descarga para habilitar la visualización en el módulo de reportes - Ficha Ebi
****************************************************************************/
v_code NUMBER;
v_errm VARCHAR2(220);
V_MensajeNotificacion VARCHAR2(220);
----- ----
V_UsuarioNotificacion VARCHAR2(220);
V_AsuntoNotificacion VARCHAR2(220);
V_URLNotificacion VARCHAR2(220);
BEGIN
    UPDATE SPDD_BP_CONSOLIDADO_MAESTRO
    SET URL_DESCARGA_PUBLICA = P_URL_DESCARGA_PUBLICA, 
        URL_DESCARGA_PRIVADA = P_URL_DESCARGA_PRIVADA,
        ESTADO = 1
    WHERE 
        ID_SOLICITUD = P_ID_SOLICITUD;

----CREA LA NOTIFICACIÓN
V_MensajeNotificacion:='Ya está dispoible el archivo para la descarga';
SELECT USUARIO INTO V_UsuarioNotificacion FROM SPDD_BP_CONSOLIDADO_MAESTRO WHERE ID_SOLICITUD = P_ID_SOLICITUD;
V_AsuntoNotificacion:='Descarga Ficha EBI';
V_URLNotificacion:='https://spdd.sdp.gov.co/Segplan/reporte-consolidado-fichasEBI-bp';

INSERT INTO SPDD_BUZON_NOTIFICACIONES(
    ID_CONFIG_NOTIFICACION,MENSAJE,CODIGO_USUARIO_DESTINO,CODIGO_USUARIO_ORIGINA,TIPO_MENSAJE,FECHA_ESCRITURA,ESTADO,ASUNTO,URL_UBICACION)  
    VALUES ('27',V_MensajeNotificacion,V_UsuarioNotificacion,'SISTEMA','0',to_date(SYSDATE,'DD/MM/RR'),'0',V_AsuntoNotificacion,V_URLNotificacion);
----FIN CREA LA NOTIFICACIÓN
UPDATE SPDD_BP_CONSOLIDADO_MAESTRO
    SET ESTADO = 2 
WHERE 
    TO_DATE(FECHA_SOLICITUD,'DD/MM,YYYY') <= (TO_DATE(SYSDATE,'DD/MM/YYYY') - INTERVAL '1' DAY);

P_VALIDACION:=1;
P_MENSAJE:= 'SP_ACTUALIZA_CON_MAESTRO OK';
EXCEPTION
    WHEN VALUE_ERROR THEN
        P_VALIDACION:=0;
        v_code := SQLCODE;
        v_errm := SUBSTR(SQLERRM, 1 , 2000);
        P_MENSAJE:= 'Error ' || v_code || ': ' || v_errm;
    WHEN OTHERS THEN
       P_VALIDACION:=0;
       v_code := SQLCODE;
       v_errm := SUBSTR(SQLERRM, 1 , 2000);
       P_MENSAJE:= 'Error ' || v_code || ': ' || v_errm;
END;
  GRANT EXECUTE ON "SPDD"."SP_ACTUALIZA_CON_MAESTRO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_ACTUALIZA_CON_MAESTRO" TO "SPDD_CONSULTA"
