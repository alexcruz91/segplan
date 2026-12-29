CREATE OR REPLACE PROCEDURE SPDD."SP_SPDD_COPY_BPPROY_ARMONIZA" (p_idProyInversion IN NUMBER, p_idpddnuevo IN NUMBER, p_idProyInversionNuevo OUT NUMBER) AS
    v_proyecto_inversion SPDD_BP_PROYECTO_INVERSION%ROWTYPE;
BEGIN
    SELECT * INTO v_proyecto_inversion FROM SPDD_BP_PROYECTO_INVERSION WHERE id_proy_inversion = p_idProyInversion;

    INSERT INTO SPDD_BP_PROYECTO_INVERSION(
    ID_PROY_INVERSION,
    CODIGO,
    NOMBRE,
    CODIGO_BPIN,
    CODIGO_ENTIDAD,
    NOMBRE_BPIN,
    ID_LS_ETAPA,
    NOMBRE_POAI,
    ANTECEDENTE,
    SITUACION,
    DESCRIPCION_UNIVERSO,
    CUANTIFICACION,
    ID_LS_UNIDAD,
    DESCRIPCION,
    OBJETIVO,
    OBSERVACION,
    NOMBRE_GERENTE,
    CORREO,
    TELEFONO,
    CARGO,
    AREA,
    FECHA_RESPONSABLE,
    OBSERACION_REG,    
    VERSION,
    APORTE_CIUDADANO,
    BLOQUEO,
    ID_LS_ESTADO,
    FECHA_ESTADO,
    FECHA_VERSION,
    ID_ARCH_UCM,
    PESO,
    ENFOQUE_GENERO,
    ID_PLAN_DESARROLLO,
    ID_LS_SECTOR_AL,
    ID_PLAN_LOCAL,
    VIG_FUTURAS,
    ACTUALIZADO,
    PESTANA,
    USUARIO_INSCRIPCION,
    APLICA_POT,
    APLICA_PMR
    ) VALUES (
    NULL,
    v_proyecto_inversion.codigo,
    v_proyecto_inversion.NOMBRE,
    v_proyecto_inversion.CODIGO_BPIN,
    v_proyecto_inversion.CODIGO_ENTIDAD,
    v_proyecto_inversion.NOMBRE_BPIN,
    v_proyecto_inversion.ID_LS_ETAPA,
    v_proyecto_inversion.NOMBRE_POAI,
    v_proyecto_inversion.ANTECEDENTE,
    v_proyecto_inversion.SITUACION,
    v_proyecto_inversion.DESCRIPCION_UNIVERSO,
    v_proyecto_inversion.CUANTIFICACION,
    v_proyecto_inversion.ID_LS_UNIDAD,
    v_proyecto_inversion.DESCRIPCION,
    v_proyecto_inversion.OBJETIVO,
    v_proyecto_inversion.OBSERVACION,
    v_proyecto_inversion.NOMBRE_GERENTE,
    v_proyecto_inversion.CORREO,
    v_proyecto_inversion.TELEFONO,
    v_proyecto_inversion.CARGO,
    v_proyecto_inversion.AREA,
    v_proyecto_inversion.FECHA_RESPONSABLE,
    v_proyecto_inversion.OBSERACION_REG,    
    v_proyecto_inversion.version+1,
    v_proyecto_inversion.APORTE_CIUDADANO,
    v_proyecto_inversion.BLOQUEO,
    v_proyecto_inversion.ID_LS_ESTADO,
    v_proyecto_inversion.FECHA_ESTADO,
    SYSDATE,
    v_proyecto_inversion.ID_ARCH_UCM,
    v_proyecto_inversion.PESO,
    v_proyecto_inversion.ENFOQUE_GENERO,
    p_idpddnuevo,
    v_proyecto_inversion.ID_LS_SECTOR_AL,
    v_proyecto_inversion.ID_PLAN_LOCAL,
    v_proyecto_inversion.VIG_FUTURAS,
    0,
    v_proyecto_inversion.PESTANA,
    v_proyecto_inversion.USUARIO_INSCRIPCION,
    v_proyecto_inversion.APLICA_POT,
    v_proyecto_inversion.APLICA_PMR
    ) RETURNING ID_PROY_INVERSION INTO p_idProyInversionNuevo;
END;
/

CREATE OR REPLACE PROCEDURE SPDD.SP_SPDD_CREAR_FICHA_ARMONIZA (p_idProyInversion IN NUMBER, p_idpddnuevo IN NUMBER, p_out_idProyInversionNuevo OUT NUMBER) AS
    v_proyecto_inversion SPDD_BP_PROYECTO_INVERSION%ROWTYPE;
    v_id_proyecto_inversion_nuevo SPDD_BP_PROYECTO_INVERSION.id_proy_inversion%TYPE;
    v_version_proyecto_inversion SPDD_BP_PROYECTO_INVERSION.version%TYPE;
BEGIN  
    SELECT * INTO v_proyecto_inversion FROM SPDD_BP_PROYECTO_INVERSION WHERE id_proy_inversion = p_idProyInversion;

    IF v_proyecto_inversion.ID_PROY_INVERSION IS NOT NULL THEN
        v_version_proyecto_inversion := v_proyecto_inversion.version + 1;

         --Copia de BpProyectoInversion
        SP_SPDD_COPY_BPPROY_ARMONIZA(p_idProyInversion, p_idpddnuevo, v_id_proyecto_inversion_nuevo);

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
        --sp_spdd_copy_bpproyinvatripdl(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de BpProyInvAtribPdd
        --sp_spdd_copy_bpproyinvatripdd(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copiar de BpProyInvPreguntaVia
        sp_spdd_copy_bpproyinvpregvia(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de Cadena de valor y BpProyInvComponente
        --sp_spdd_copy_cadenavalor(p_idProyInversion,v_id_proyecto_inversion_nuevo);

        --Copia de ubicacion de la inversion
        SP_SPDD_COPY_GEO_LIMIT_TX(p_idProyInversion, v_id_proyecto_inversion_nuevo);
       
       --Copia de ubicacion de la inversion a tabla historica para comparativo en Versionamiento
        SP_SPDD_COPY_BP_UBICACION_HIS(p_idProyInversion);

    END IF;

    COMMIT;
END;
/

CREATE OR REPLACE PUBLIC SYNONYM SP_SPDD_COPY_BPPROY_ARMONIZA FOR SPDD.SP_SPDD_COPY_BPPROY_ARMONIZA;
GRANT EXECUTE ON SPDD.SP_SPDD_COPY_BPPROY_ARMONIZA TO SPDD_ADMIN;
/

CREATE OR REPLACE PUBLIC SYNONYM SP_SPDD_CREAR_FICHA_ARMONIZA FOR SPDD.SP_SPDD_CREAR_FICHA_ARMONIZA;
GRANT EXECUTE ON SPDD.SP_SPDD_CREAR_FICHA_ARMONIZA TO SPDD_ADMIN;
/