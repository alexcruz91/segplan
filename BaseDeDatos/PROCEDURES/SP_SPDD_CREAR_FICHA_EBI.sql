--------------------------------------------------------
--  DDL for Procedure SP_SPDD_CREAR_FICHA_EBI
--------------------------------------------------------
set define off;

  CREATE OR REPLACE EDITIONABLE PROCEDURE "SPDD"."SP_SPDD_CREAR_FICHA_EBI" (p_idProyInversion IN NUMBER, p_out_idProyInversionNuevo OUT NUMBER) AS
    v_proyecto_inversion SPDD_BP_PROYECTO_INVERSION%ROWTYPE;
    v_id_proyecto_inversion_nuevo SPDD_BP_PROYECTO_INVERSION.id_proy_inversion%TYPE;
    v_version_proyecto_inversion SPDD_BP_PROYECTO_INVERSION.version%TYPE;
BEGIN  
    SELECT * INTO v_proyecto_inversion FROM SPDD_BP_PROYECTO_INVERSION WHERE id_proy_inversion = p_idProyInversion;

    IF v_proyecto_inversion.ID_PROY_INVERSION IS NOT NULL THEN
        v_version_proyecto_inversion := v_proyecto_inversion.version + 1;

         --Copia de BpProyectoInversion
        sp_spdd_copy_bpproyinv(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Se asigna el identificador del proyecto de inversion nuevo a la variable de salida
        p_out_idProyInversionNuevo := v_id_proyecto_inversion_nuevo;

        --Copia de BpProyInvPoblacion y BpProyInvEtnico
        sp_spdd_copy_bpproyinvpobl(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvFinancia y BpProyInvAnualiza
        sp_spdd_copy_bpproyinvfinan(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvTipo
        sp_spdd_copy_bpproyinvtipo(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvFileEstudio
        sp_spdd_copy_bpproyinvfileest(p_idProyInversion,v_id_proyecto_inversion_nuevo,v_version_proyecto_inversion);

        --Copia de BpProyInvFileResp
        sp_spdd_copy_bpproyinvfileres(p_idProyInversion,v_id_proyecto_inversion_nuevo,v_version_proyecto_inversion);

        --Copia de BpProyInvViabilidad
        sp_spdd_copy_bpproyinvviabili(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvFileArbol
        sp_spdd_copy_bpproyinvfilearb(p_idProyInversion,v_id_proyecto_inversion_nuevo,v_version_proyecto_inversion);

        --Copia de BpProyInvFileFormula
        sp_spdd_copy_bpproyinvfilefo(p_idProyInversion,v_id_proyecto_inversion_nuevo,v_version_proyecto_inversion);

        --Copia de BpProyInvFutura
        sp_pdd_copy_bpproyinvfutura(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvIniciativa
        sp_spdd_copy_bpproyinvinicia(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvGrupo
        sp_spdd_copy_bpproyinvgrupo(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvObraPot
        sp_spdd_copy_bpproyinvobrapot(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvPmr
        sp_spdd_copy_bpproyinvpmr(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvLinea
        sp_spdd_copy_bpproylinea(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvAporte
        sp_spdd_copy_bpproyaporte(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvLocaliza
        sp_spdd_copy_bpproylocaliza(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvIdenLocal
        sp_spdd_copy_bpproyidenlocal(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvCompApp
        sp_spdd_copy_bpproyinvcompapp(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de GeoLimitTx
        --sp_spdd_copy_bpproyinvgeolim(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvPolitica
        sp_spdd_copy_bpproyinvpolit(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvPosterior
        sp_spdd_copy_bpproyinvpost(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvAtribPdl
        sp_spdd_copy_bpproyinvatripdl(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvAtribPdd
        sp_spdd_copy_bpproyinvatripdd(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copiar de BpProyInvPreguntaVia
        sp_spdd_copy_bpproyinvpregvia(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de Cadena de valor y BpProyInvComponente
        sp_spdd_copy_cadenavalor(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de ubicacion de la inversion
        SP_SPDD_COPY_GEO_LIMIT_TX(p_idProyInversion, v_id_proyecto_inversion_nuevo);

       --Copia de ubicacion de la inversion a tabla historica para comparativo en Versionamiento
        SP_SPDD_COPY_BP_UBICACION_HIS(p_idProyInversion);

       -- Copia UPL BpProyInvUpl
        sp_spdd_copy_bpproyinvupl(p_idProyInversion,v_id_proyecto_inversion_nuevo);

    END IF;

    COMMIT;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_CREAR_FICHA_EBI" TO "SPDD_CONSULTA"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_CREAR_FICHA_EBI" TO "SPDD_ADMIN"
