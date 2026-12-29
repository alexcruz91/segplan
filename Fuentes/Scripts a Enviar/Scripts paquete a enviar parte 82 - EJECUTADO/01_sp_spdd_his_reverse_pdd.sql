CREATE OR REPLACE PROCEDURE SPDD.sp_spdd_his_reverse_pdd (
    p_idplandesarrollo   IN   NUMBER,
    p_version            IN   VARCHAR2
) AS

    v_idplandesarrollo               spdd_his_v_pdd.id_plan_desarrollo%TYPE;
    v_idindicadorviejo               spdd_his_v_pdd_indicador.id_indicador%TYPE;

    /*variable cantPrbIndicador*/
    v_cant_prbindicador              spdd_pdd_prb_indicador.id_prob_ind%TYPE;

    /*variable cantProblematica*/
    v_cant_problematica              spdd_pdd_problematica.id_problematica%TYPE;

    /*variable cantCompromiso*/
    v_cant_compromiso                spdd_pdd_compromiso.id_compromiso%TYPE;

    /*Map indicador*/
    TYPE map_indicador IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_indicador                  map_indicador;

     /*Datos PDD_NIVEL*/
    v_pdd_nivel_id_pdd_nivel_viejo   spdd_his_v_pdd_nivel.id_pdd_nivel%TYPE;
    v_pdd_nivel_id_pdd_nivel_nuevo   spdd_pdd_nivel.id_pdd_nivel%TYPE;
    TYPE map_nivel IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_nivel                      map_nivel;

    /*Datos PDD_NIVEL_ATRIBUTO*/
    v_pdd_nivel_id_viejo             spdd_his_v_pdd_nivel_atributo.id_atributo%TYPE;
    v_pdd_nivel_id_nuevo             spdd_pdd_nivel_atributo.id_atributo%TYPE;
    TYPE map_nivel_atributo IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_nivel_atributo             map_nivel_atributo;

    /*Datos PDD_META_RESULTADO*/
    v_pdd_meta_resultado_id_viejo    spdd_his_v_pdd_meta_resultado.id_meta_resultado%TYPE;
    v_pdd_meta_resultado_id_nuevo    spdd_pdd_meta_resultado.id_meta_resultado%TYPE;
    TYPE map_meta_resultado IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_meta_resultado             map_meta_resultado;

     /*Datos PDD_META_PRODUCTO*/
    v_pdd_meta_producto_id_viejo     spdd_his_v_pdd_meta_producto.id_meta_producto%TYPE;
    v_pdd_meta_producto_id_nuevo     spdd_pdd_meta_producto.id_meta_producto%TYPE;
    TYPE map_meta_producto IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_meta_producto              map_meta_producto;

    /*Datos PDD_MP_ENTIDAD*/
    v_pdd_mp_entidad_id_viejo        spdd_his_v_pdd_mp_entidad.id_mp_entidad%TYPE;
    v_pdd_mp_entidad_id_nuevo        spdd_pdd_mp_entidad.id_mp_entidad%TYPE;
    TYPE map_mp_entidad IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_mp_entidad                 map_mp_entidad;

    /*Datos PDD_MP_ENTIDAD_POT*/
    v_pdd_mp_entidad_pot_id_viejo    spdd_his_v_pdd_mp_entidad_pot.id_mp_ent_pot%TYPE;
    v_pdd_mp_entidad_pot_id_nuevo    spdd_pdd_mp_entidad_pot.id_mp_ent_pot%TYPE;
    TYPE map_mp_entidad_pot IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_mp_entidad_pot             map_mp_entidad_pot;

    /*Datos PDD_COMPROMISO*/
    v_pdd_compromiso_id_viejo        spdd_his_v_pdd_compromiso.id_compromiso%TYPE;
    v_pdd_compromiso_id_nuevo        spdd_pdd_compromiso.id_compromiso%TYPE;
    TYPE map_compromiso IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_compromiso                 map_compromiso;

    /*Datos PDD_COMP_ESP*/
    v_pdd_comp_esp_id_viejo          spdd_his_v_pdd_comp_esp.id_especifico%TYPE;
    v_pdd_comp_esp_id_nuevo          spdd_pdd_comp_esp.id_especifico%TYPE;
    TYPE map_comp_esp IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_comp_esp                   map_comp_esp;

    /*Datos PDD_META*/
    v_pdd_meta_id_meta_viejo         spdd_his_v_pdd_meta.id_meta%TYPE;
    v_pdd_meta_id_meta_nuevo         spdd_pdd_meta.id_meta%TYPE;
    TYPE map_meta IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_meta                       map_meta;

    /*Datos PDD_PROBLEMATICA*/
    v_pdd_problematica_id_viejo      spdd_his_v_pdd_problematica.id_problematica%TYPE;
    v_pdd_problematica_id_nuevo      spdd_pdd_problematica.id_problematica%TYPE;
    TYPE map_problematica IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_problematica               map_problematica;

    /*Datos PDD_PRB_INDICADOR*/
    v_pdd_prb_indicador_id_viejo     spdd_his_v_pdd_prb_indicador.id_prob_ind%TYPE;
    v_pdd_prb_indicador_id_nuevo     spdd_pdd_prb_indicador.id_prob_ind%TYPE;
    TYPE map_prb_indicador IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_prb_indicador              map_prb_indicador;
    CURSOR c_his_v_pdd IS
    SELECT
        pdd.id_plan_desarrollo,
        pdd.nombre_plan,
        pdd.sigla_plan,
        pdd.id_ls_adoptado,
        pdd.acto_administrativo,
        pdd.fecha_acto,
        pdd.year_inicio,
        pdd.id_ls_niveles,
        pdd.id_ls_estado_plan,
        pdd.nombre_alcalde,
        pdd.correo_alcalde,
        pdd.programa_gobierno,
        pdd.id_ls_avance_sgr,
        pdd.year_final,
        pdd.estado_pg
    FROM
        spdd_his_v_pdd pdd
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pdd.version = p_version;

    CURSOR c_his_v_pdd_techo_hacienda IS
    SELECT
        pddtechohacienda.id_techo,
        pddtechohacienda.vigencia,
        pddtechohacienda.recursos,
        pddtechohacienda.codigo_entidad,
        pddtechohacienda.id_his_plan_desarrollo
    FROM
        spdd_his_v_pdd_techo_hacienda   pddtechohacienda
        JOIN spdd_his_v_pdd                  pdd ON pddtechohacienda.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddtechohacienda.version = p_version;
/*
Este cursor se hace con varias rutas debido a que pueden haber indicadores que no estan 
relacionados al pdd, pero si al prbindicador, metaResultado y mpIndicador.
*/

    CURSOR c_his_v_pdd_indicador IS
    SELECT
        pddindicador.id_indicador,
        pddindicador.nombre,
        pddindicador.tipo,
        pddindicador.linea_base_desc,
        pddindicador.fuente,
        pddindicador.year_linea_base,
        pddindicador.informacion_soporte,
        pddindicador.linea_base,
        pddindicador.magnitud_lb,
        pddindicador.magnitud,
        pddindicador.periodicidad,
        pddindicador.id_ls_estado,
        pddindicador.fuente_externa,
        pddindicador.id_archivo,
        pddindicador.fecha_creacion,
        pddindicador.id_ls_agregacion,
        pddindicador.ponderacion,
        pddindicador.cod_politica,
        pddindicador.politica,
        pddindicador.id_his_plan_desarrollo,
        pddindicador.origen,
        pddindicador.descripcion,
        pddindicador.unidad_de_medida,
        pddindicador.url_hv,
        pddindicador.cod_objetivo,
        pddindicador.objetivo,
        pddindicador.cod_obesp,
        pddindicador.especifico,
        pddindicador.cod_estrategia,
        pddindicador.estrategia,
        pddindicador.cod_meta,
        pddindicador.nombre_meta,
        pddindicador.cod_indicador,
        pddindicador.cod_descrip_ind,
        pddindicador.meta_intermedia,
        pddindicador.anio_meta_int,
        pddindicador.meta_proyectada,
        pddindicador.anio_meta_proyectada,
        pddindicador.indicador_trazador,
        pddindicador.sector,
        pddindicador.ent_responsable,
        pddindicador.ent_acompanante,
        pddindicador.area_tematica,
        pddindicador.id_file,
        pddindicador.id_indicador_origen
    FROM
        spdd_his_v_pdd_indicador       pddindicador
        JOIN spdd_his_v_pdd_prb_indicador   pddprbindicador ON pddindicador.id_indicador = pddprbindicador.id_indicador
        JOIN spdd_his_v_pdd_problematica    pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
        JOIN spdd_his_v_pdd_compromiso      pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd                 pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddindicador.version = p_version
    UNION
    SELECT
        pddindicador.id_indicador,
        pddindicador.nombre,
        pddindicador.tipo,
        pddindicador.linea_base_desc,
        pddindicador.fuente,
        pddindicador.year_linea_base,
        pddindicador.informacion_soporte,
        pddindicador.linea_base,
        pddindicador.magnitud_lb,
        pddindicador.magnitud,
        pddindicador.periodicidad,
        pddindicador.id_ls_estado,
        pddindicador.fuente_externa,
        pddindicador.id_archivo,
        pddindicador.fecha_creacion,
        pddindicador.id_ls_agregacion,
        pddindicador.ponderacion,
        pddindicador.cod_politica,
        pddindicador.politica,
        pddindicador.id_his_plan_desarrollo,
        pddindicador.origen,
        pddindicador.descripcion,
        pddindicador.unidad_de_medida,
        pddindicador.url_hv,
        pddindicador.cod_objetivo,
        pddindicador.objetivo,
        pddindicador.cod_obesp,
        pddindicador.especifico,
        pddindicador.cod_estrategia,
        pddindicador.estrategia,
        pddindicador.cod_meta,
        pddindicador.nombre_meta,
        pddindicador.cod_indicador,
        pddindicador.cod_descrip_ind,
        pddindicador.meta_intermedia,
        pddindicador.anio_meta_int,
        pddindicador.meta_proyectada,
        pddindicador.anio_meta_proyectada,
        pddindicador.indicador_trazador,
        pddindicador.sector,
        pddindicador.ent_responsable,
        pddindicador.ent_acompanante,
        pddindicador.area_tematica,
        pddindicador.id_file,
        pddindicador.id_indicador_origen
    FROM
        spdd_his_v_pdd_indicador        pddindicador
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddindicador.id_indicador = pddmetaresultado.id_indicador
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddindicador.version = p_version
    UNION
    SELECT
        pddindicador.id_indicador,
        pddindicador.nombre,
        pddindicador.tipo,
        pddindicador.linea_base_desc,
        pddindicador.fuente,
        pddindicador.year_linea_base,
        pddindicador.informacion_soporte,
        pddindicador.linea_base,
        pddindicador.magnitud_lb,
        pddindicador.magnitud,
        pddindicador.periodicidad,
        pddindicador.id_ls_estado,
        pddindicador.fuente_externa,
        pddindicador.id_archivo,
        pddindicador.fecha_creacion,
        pddindicador.id_ls_agregacion,
        pddindicador.ponderacion,
        pddindicador.cod_politica,
        pddindicador.politica,
        pddindicador.id_his_plan_desarrollo,
        pddindicador.origen,
        pddindicador.descripcion,
        pddindicador.unidad_de_medida,
        pddindicador.url_hv,
        pddindicador.cod_objetivo,
        pddindicador.objetivo,
        pddindicador.cod_obesp,
        pddindicador.especifico,
        pddindicador.cod_estrategia,
        pddindicador.estrategia,
        pddindicador.cod_meta,
        pddindicador.nombre_meta,
        pddindicador.cod_indicador,
        pddindicador.cod_descrip_ind,
        pddindicador.meta_intermedia,
        pddindicador.anio_meta_int,
        pddindicador.meta_proyectada,
        pddindicador.anio_meta_proyectada,
        pddindicador.indicador_trazador,
        pddindicador.sector,
        pddindicador.ent_responsable,
        pddindicador.ent_acompanante,
        pddindicador.area_tematica,
        pddindicador.id_file,
        pddindicador.id_indicador_origen
    FROM
        spdd_his_v_pdd_indicador        pddindicador
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddindicador.id_indicador = pddmetaresultado.id_indicador
        JOIN spdd_his_v_pdd_prb_indicador    pddprbindicador ON pddmetaresultado.id_prob_ind = pddprbindicador.id_prob_ind
        JOIN spdd_his_v_pdd_problematica     pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
        JOIN spdd_his_v_pdd_compromiso       pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd                  pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddindicador.version = p_version
    UNION
    SELECT
        pddindicador.id_indicador,
        pddindicador.nombre,
        pddindicador.tipo,
        pddindicador.linea_base_desc,
        pddindicador.fuente,
        pddindicador.year_linea_base,
        pddindicador.informacion_soporte,
        pddindicador.linea_base,
        pddindicador.magnitud_lb,
        pddindicador.magnitud,
        pddindicador.periodicidad,
        pddindicador.id_ls_estado,
        pddindicador.fuente_externa,
        pddindicador.id_archivo,
        pddindicador.fecha_creacion,
        pddindicador.id_ls_agregacion,
        pddindicador.ponderacion,
        pddindicador.cod_politica,
        pddindicador.politica,
        pddindicador.id_his_plan_desarrollo,
        pddindicador.origen,
        pddindicador.descripcion,
        pddindicador.unidad_de_medida,
        pddindicador.url_hv,
        pddindicador.cod_objetivo,
        pddindicador.objetivo,
        pddindicador.cod_obesp,
        pddindicador.especifico,
        pddindicador.cod_estrategia,
        pddindicador.estrategia,
        pddindicador.cod_meta,
        pddindicador.nombre_meta,
        pddindicador.cod_indicador,
        pddindicador.cod_descrip_ind,
        pddindicador.meta_intermedia,
        pddindicador.anio_meta_int,
        pddindicador.meta_proyectada,
        pddindicador.anio_meta_proyectada,
        pddindicador.indicador_trazador,
        pddindicador.sector,
        pddindicador.ent_responsable,
        pddindicador.ent_acompanante,
        pddindicador.area_tematica,
        pddindicador.id_file,
        pddindicador.id_indicador_origen
    FROM
        spdd_his_v_pdd_indicador        pddindicador
        JOIN spdd_his_v_pdd_mp_indicador     pddmpindicador ON pddindicador.id_indicador = pddmpindicador.id_indicador
        JOIN spdd_his_v_pdd_meta_producto    pddmetaproducto ON pddmpindicador.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_prb_indicador    pddprbindicador ON pddmetaresultado.id_prob_ind = pddprbindicador.id_prob_ind
        JOIN spdd_his_v_pdd_problematica     pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
        JOIN spdd_his_v_pdd_compromiso       pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd                  pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddindicador.version = p_version
    UNION
    SELECT
        pddindicador.id_indicador,
        pddindicador.nombre,
        pddindicador.tipo,
        pddindicador.linea_base_desc,
        pddindicador.fuente,
        pddindicador.year_linea_base,
        pddindicador.informacion_soporte,
        pddindicador.linea_base,
        pddindicador.magnitud_lb,
        pddindicador.magnitud,
        pddindicador.periodicidad,
        pddindicador.id_ls_estado,
        pddindicador.fuente_externa,
        pddindicador.id_archivo,
        pddindicador.fecha_creacion,
        pddindicador.id_ls_agregacion,
        pddindicador.ponderacion,
        pddindicador.cod_politica,
        pddindicador.politica,
        pddindicador.id_his_plan_desarrollo,
        pddindicador.origen,
        pddindicador.descripcion,
        pddindicador.unidad_de_medida,
        pddindicador.url_hv,
        pddindicador.cod_objetivo,
        pddindicador.objetivo,
        pddindicador.cod_obesp,
        pddindicador.especifico,
        pddindicador.cod_estrategia,
        pddindicador.estrategia,
        pddindicador.cod_meta,
        pddindicador.nombre_meta,
        pddindicador.cod_indicador,
        pddindicador.cod_descrip_ind,
        pddindicador.meta_intermedia,
        pddindicador.anio_meta_int,
        pddindicador.meta_proyectada,
        pddindicador.anio_meta_proyectada,
        pddindicador.indicador_trazador,
        pddindicador.sector,
        pddindicador.ent_responsable,
        pddindicador.ent_acompanante,
        pddindicador.area_tematica,
        pddindicador.id_file,
        pddindicador.id_indicador_origen
    FROM
        spdd_his_v_pdd_indicador        pddindicador
        JOIN spdd_his_v_pdd_mp_indicador     pddmpindicador ON pddindicador.id_indicador = pddmpindicador.id_indicador
        JOIN spdd_his_v_pdd_meta_producto    pddmetaproducto ON pddmpindicador.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddindicador.version = p_version;

    CURSOR c_his_v_pdd_compromiso IS
    SELECT
        pddcompromiso.id_compromiso,
        pddcompromiso.id_estrategico_lc,
        pddcompromiso.id_his_plan_desarrollo
    FROM
        spdd_his_v_pdd_compromiso   pddcompromiso
        JOIN spdd_his_v_pdd              pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddcompromiso.version = p_version;

    CURSOR c_his_v_pdd_nivel IS
    SELECT DISTINCT
        pddnivel.id_pdd_nivel,
        pddnivel.cod_nivel,
        pddnivel.id_his_plan_desarrollo,
        pddnivel.descripcion,
        pddnivel.obligatorio_pdl,
        pddnivel.sum_pond
    FROM
        spdd_his_v_pdd_nivel   pddnivel
        JOIN spdd_his_v_pdd         pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddnivel.version = p_version;

    CURSOR c_his_v_pdd_problematica IS
    SELECT DISTINCT
        pddproblematica.id_problematica,
        pddproblematica.id_compromiso,
        pddproblematica.problematica,
        pddproblematica.descripcion,
        pddproblematica.id_ls_localizacion,
        pddproblematica.id_ls_sublocalizacion,
        pddproblematica.id_lz_upz_upr,
        pddproblematica.objetivo,
        to_char(pddproblematica.causas) AS causas,
        to_char(pddproblematica.consecuencias) AS consecuencias
    FROM
        spdd_his_v_pdd_problematica   pddproblematica
        JOIN spdd_his_v_pdd_compromiso     pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd                pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddproblematica.version = p_version;

    CURSOR c_his_v_pdd_comp_esp IS
    SELECT DISTINCT
        pddcompesp.id_especifico,
        pddcompesp.id_compromiso,
        pddcompesp.descripcion
    FROM
        spdd_his_v_pdd_comp_esp     pddcompesp
        JOIN spdd_his_v_pdd_compromiso   pddcompromiso ON pddcompesp.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd              pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddcompesp.version = p_version;

    CURSOR c_his_v_pdd_meta IS
    SELECT DISTINCT
        pddmeta.id_meta,
        pddmeta.id_especifico,
        pddmeta.meta,
        pddmeta.id_tipo_meta_ls,
        pddmeta.magnitud
    FROM
        spdd_his_v_pdd_meta         pddmeta
        JOIN spdd_his_v_pdd_comp_esp     pddcompesp ON pddmeta.id_especifico = pddcompesp.id_especifico
        JOIN spdd_his_v_pdd_compromiso   pddcompromiso ON pddcompesp.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd              pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmeta.version = p_version;

    CURSOR c_his_v_pdd_obra_concreta IS
    SELECT DISTINCT
        pddobraconcreta.id_concreta,
        pddobraconcreta.obra_concreta,
        pddobraconcreta.id_meta
    FROM
        spdd_his_v_pdd_obra_concreta   pddobraconcreta
        JOIN spdd_his_v_pdd_meta            pddmeta ON pddobraconcreta.id_meta = pddmeta.id_meta
        JOIN spdd_his_v_pdd_comp_esp        pddcompesp ON pddmeta.id_especifico = pddcompesp.id_especifico
        JOIN spdd_his_v_pdd_compromiso      pddcompromiso ON pddcompesp.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd                 pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddobraconcreta.version = p_version;

    CURSOR c_his_v_pdd_prb_valoracion IS
    SELECT DISTINCT
        pddprbvaloracion.id_valoracion,
        pddprbvaloracion.gravedad,
        pddprbvaloracion.duracion,
        pddprbvaloracion.impacto,
        pddprbvaloracion.debilidad,
        pddprbvaloracion.balance_inicial,
        pddprbvaloracion.observaciones,
        pddprbvaloracion.id_ls_sector,
        pddprbvaloracion.id_ls_competencia_1,
        pddprbvaloracion.id_ls_competencia_2,
        pddprbvaloracion.id_ls_dimension,
        pddprbvaloracion.id_problematica,
        pddprbvaloracion.momento
    FROM
        spdd_his_v_pdd_prb_valoracion   pddprbvaloracion
        JOIN spdd_his_v_pdd_problematica     pddproblematica ON pddprbvaloracion.id_problematica = pddproblematica.id_problematica
        JOIN spdd_his_v_pdd_compromiso       pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd                  pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddprbvaloracion.version = p_version;

    CURSOR c_his_v_pdd_prb_poblacion IS
    SELECT DISTINCT
        pddprbpoblacion.id_poblacion,
        pddprbpoblacion.id_problematica,
        pddprbpoblacion.descripcion
    FROM
        spdd_his_v_pdd_prb_poblacion   pddprbpoblacion
        JOIN spdd_his_v_pdd_problematica    pddproblematica ON pddprbpoblacion.id_problematica = pddproblematica.id_problematica
        JOIN spdd_his_v_pdd_compromiso      pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd                 pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddprbpoblacion.version = p_version;

    CURSOR c_his_v_pdd_prb_indicador IS
    SELECT DISTINCT
        pddprbindicador.id_prob_ind,
        pddprbindicador.id_indicador,
        pddprbindicador.id_problematica
    FROM
        spdd_his_v_pdd_prb_indicador   pddprbindicador
        JOIN spdd_his_v_pdd_problematica    pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
        JOIN spdd_his_v_pdd_compromiso      pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
        JOIN spdd_his_v_pdd                 pdd ON pddcompromiso.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddprbindicador.version = p_version;

/*
nivelAtributo es especial ya que se llama asi mismo.
*/

    CURSOR c_his_v_pdd_nivel_atributo IS
    SELECT DISTINCT
        pddnivelatributo.id_atributo,
        pddnivelatributo.numero,
        pddnivelatributo.denominacion,
        pddnivelatributo.ponderacion,
        pddnivelatributo.nombre_gerente,
        pddnivelatributo.correo_gerente,
        pddnivelatributo.id_ls_genero_gerente,
        pddnivelatributo.id_pdd_nivel,
        pddnivelatributo.id_atributo_padre,
        pddnivelatributo.proyecto_estrategico,
        pddnivelatributo.sum_pond
    FROM
        spdd_his_v_pdd_nivel_atributo   pddnivelatributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddnivelatributo.version = p_version
    ORDER BY
        pddnivelatributo.id_atributo_padre NULLS FIRST;

    CURSOR c_his_pdd_nivel_atrib_ent_ppi IS
    SELECT DISTINCT
        pddnivelatribentppi.id_nivel_ent_ppi,
        pddnivelatribentppi.id_atributo,
        pddnivelatribentppi.codigo_entidad,
        pddnivelatribentppi.monto,
        pddnivelatribentppi.vigencia
    FROM
        spdd_his_v_pdd_niv_atr_ent_ppi   pddnivelatribentppi
        JOIN spdd_his_v_pdd_nivel_atributo    pddnivelatributo ON pddnivelatribentppi.id_atributo = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel             pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                   pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddnivelatribentppi.version = p_version;

/*
Se deja de lado el campo ID_PROY_ESTRATEGICO_LOCAL, puesto que no es necesario tener el historico de este campo
Solo se deja una ruta ya que los metaResultado solo se asocian al pdd mediante niveles.
*/

    CURSOR c_his_v_pdd_meta_resultado IS
    SELECT DISTINCT
        pddmetaresultado.id_meta_resultado,
        pddmetaresultado.id_prob_ind,
        pddmetaresultado.id_ls_verbo,
        pddmetaresultado.magnitud,
        pddmetaresultado.id_ls_unidad_medida,
        pddmetaresultado.complemento,
        pddmetaresultado.id_ls_tipo_anualizacion,
        pddmetaresultado.es_formulacion,
        pddmetaresultado.id_indicador,
        pddmetaresultado.id_proy_estrategico,
        pddmetaresultado.ponderacion,
        pddmetaresultado.id_ls_estado,
        pddmetaresultado.fecha_creacion,
        pddmetaresultado.sum_pond,
        pddmetaresultado.es_pdd
    FROM
        spdd_his_v_pdd_meta_resultado   pddmetaresultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaresultado.version = p_version;

    CURSOR c_his_v_pdd_meta_producto IS
    SELECT DISTINCT
        pddmetaproducto.id_meta_resultado,
        pddmetaproducto.id_meta_producto,
        pddmetaproducto.id_ls_verbo,
        pddmetaproducto.magnitud,
        pddmetaproducto.id_ls_unidad_medida,
        pddmetaproducto.complemento,
        pddmetaproducto.id_ls_tipo_anualizacion,
        pddmetaproducto.meta_pdd,
        pddmetaproducto.observaciones,
        pddmetaproducto.es_formulacion,
        pddmetaproducto.bloquea_ppi,
        pddmetaproducto.ponderacion,
        pddmetaproducto.id_ls_estado,
        pddmetaproducto.activa,
        pddmetaproducto.fecha_creacion,
        pddmetaproducto.sum_pond,
        pddmetaproducto.es_pdl,
        pddmetaproducto.es_pdd
    FROM
        spdd_his_v_pdd_meta_producto    pddmetaproducto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaproducto.version = p_version;

    CURSOR c_his_v_pdd_mp_indicador IS
    SELECT DISTINCT
        pddmpindicador.id_meta_prod_ind,
        pddmpindicador.id_indicador,
        pddmpindicador.id_meta_producto,
        pddmpindicador.es_pdd,
        pddmpindicador.fecha_creacion,
        pddmpindicador.sum_pond,
        pddmpindicador.ponderacion,
        pddmpindicador.id_ls_agregacion,
        pddmpindicador.es_formulacion
    FROM
        spdd_his_v_pdd_mp_indicador     pddmpindicador
        JOIN spdd_his_v_pdd_meta_producto    pddmetaproducto ON pddmpindicador.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmpindicador.version = p_version;

    CURSOR c_his_v_pdd_mp_anualizar IS
    SELECT DISTINCT
        pddmpanualizar.id_anualizar,
        pddmpanualizar.id_meta_producto,
        pddmpanualizar.vigencia,
        pddmpanualizar.magnitud,
        pddmpanualizar.recursos
    FROM
        spdd_his_v_pdd_mp_anualizar     pddmpanualizar
        JOIN spdd_his_v_pdd_meta_producto    pddmetaproducto ON pddmpanualizar.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmpanualizar.version = p_version;

    CURSOR c_his_v_pdd_mp_entidad IS
    SELECT DISTINCT
        pddmpentidad.id_mp_entidad,
        pddmpentidad.magnitud,
        pddmpentidad.id_meta_producto,
        pddmpentidad.codigo_entidad,
        pddmpentidad.estado
    FROM
        spdd_his_v_pdd_mp_entidad       pddmpentidad
        JOIN spdd_his_v_pdd_meta_producto    pddmetaproducto ON pddmpentidad.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmpentidad.version = p_version;

    CURSOR c_his_v_pdd_mp_entidad_anu IS
    SELECT DISTINCT
        pddmpentidadanualizar.id_mp_ent_anualiza,
        pddmpentidadanualizar.id_mp_entidad,
        pddmpentidadanualizar.vigencia,
        pddmpentidadanualizar.magnitud,
        pddmpentidadanualizar.valor
    FROM
        spdd_his_v_pdd_mp_ent_anual     pddmpentidadanualizar
        JOIN spdd_his_v_pdd_mp_entidad       pddmpentidad ON pddmpentidadanualizar.id_mp_entidad = pddmpentidad.id_mp_entidad
        JOIN spdd_his_v_pdd_meta_producto    pddmetaproducto ON pddmpentidad.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmpentidadanualizar.version = p_version;

    CURSOR c_his_v_pdd_mp_entidad_pot IS
    SELECT DISTINCT
        pddmpentidadpot.id_mp_ent_pot,
        pddmpentidadpot.id_mp_entidad,
        pddmpentidadpot.id_obra_proy_pot
    FROM
        spdd_his_v_pdd_mp_entidad_pot   pddmpentidadpot
        JOIN spdd_his_v_pdd_mp_entidad       pddmpentidad ON pddmpentidadpot.id_mp_entidad = pddmpentidad.id_mp_entidad
        JOIN spdd_his_v_pdd_meta_producto    pddmetaproducto ON pddmpentidad.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmpentidadpot.version = p_version;

    CURSOR c_his_v_pdd_mp_ent_pot_anua IS
    SELECT DISTINCT
        pddmpentpotanualiza.id_anualiza_pot,
        pddmpentpotanualiza.vigencia,
        pddmpentpotanualiza.recursos,
        pddmpentpotanualiza.id_mp_ent_pot
    FROM
        spdd_his_v_pdd_ent_pot_anual    pddmpentpotanualiza
        JOIN spdd_his_v_pdd_mp_entidad_pot   pddmpentidadpot ON pddmpentpotanualiza.id_mp_ent_pot = pddmpentidadpot.id_mp_ent_pot
        JOIN spdd_his_v_pdd_mp_entidad       pddmpentidad ON pddmpentidadpot.id_mp_entidad = pddmpentidad.id_mp_entidad
        JOIN spdd_his_v_pdd_meta_producto    pddmetaproducto ON pddmpentidad.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_his_v_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_his_v_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_his_v_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
        JOIN spdd_his_v_pdd                  pdd ON pddnivel.id_his_plan_desarrollo = pdd.id_his_plan_desarrollo
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo
        AND pddmpentpotanualiza.version = p_version;

    PRAGMA autonomous_transaction; -- Permite que el commit solo se aplique a las
                                 -- transacciones en el contexto del procedimiento

-------------------------------------------------------------------------------
BEGIN
    SELECT
        id_plan_desarrollo
    INTO v_idplandesarrollo
    FROM
        spdd_his_v_pdd hpdd
    WHERE
        hpdd.id_plan_desarrollo = p_idplandesarrollo
        AND hpdd.version = p_version;

    /* Elimina los datos de la tabla PDD_MP_ENT_POT_ANUALIZA */

    DELETE (
        SELECT
            epa.*
        FROM
            spdd_pdd_mp_ent_pot_anualiza   epa
            JOIN spdd_pdd_mp_entidad_pot        mep ON epa.id_mp_ent_pot = mep.id_mp_ent_pot
            JOIN spdd_pdd_mp_entidad            me ON mep.id_mp_entidad = me.id_mp_entidad
            JOIN spdd_pdd_meta_producto         mp ON me.id_meta_producto = mp.id_meta_producto
            JOIN spdd_pdd_meta_resultado        mr ON mp.id_meta_resultado = mr.id_meta_resultado
            JOIN spdd_pdd_nivel_atributo        na ON mr.id_proy_estrategico = na.id_atributo
            JOIN spdd_pdd_nivel                 ni ON na.id_pdd_nivel = ni.id_pdd_nivel
        WHERE
            mr.es_formulacion = 1
            AND ni.id_plan_desarrollo = v_idplandesarrollo
    );

     /* Elimina los datos de la tabla PDD_MP_ENTIDAD_POT */

    DELETE (
        SELECT
            mpep.*
        FROM
            spdd_pdd                  pdd
            JOIN spdd_pdd_nivel            ni ON pdd.id_plan_desarrollo = ni.id_plan_desarrollo
            JOIN spdd_pdd_nivel_atributo   na ON ni.id_pdd_nivel = na.id_pdd_nivel
            JOIN spdd_pdd_meta_resultado   mr ON na.id_atributo = mr.id_proy_estrategico
            JOIN spdd_pdd_meta_producto    mp ON mr.id_meta_resultado = mp.id_meta_resultado
            JOIN spdd_pdd_mp_entidad       mpe ON mp.id_meta_producto = mpe.id_meta_producto
            JOIN spdd_pdd_mp_entidad_pot   mpep ON mpe.id_mp_entidad = mpep.id_mp_entidad
        WHERE
            mr.es_formulacion = 1
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_MP_ENTIDAD_ANUALIZAR */

    DELETE (
        SELECT
            mpea.*
        FROM
            spdd_pdd                        pdd
            JOIN spdd_pdd_nivel                  ni ON pdd.id_plan_desarrollo = ni.id_plan_desarrollo
            JOIN spdd_pdd_nivel_atributo         na ON ni.id_pdd_nivel = na.id_pdd_nivel
            JOIN spdd_pdd_meta_resultado         mr ON na.id_atributo = mr.id_proy_estrategico
            JOIN spdd_pdd_meta_producto          mp ON mr.id_meta_resultado = mp.id_meta_resultado
            JOIN spdd_pdd_mp_entidad             mpe ON mp.id_meta_producto = mpe.id_meta_producto
            JOIN spdd_pdd_mp_entidad_anualizar   mpea ON mpe.id_mp_entidad = mpea.id_mp_entidad
        WHERE
            mr.es_formulacion = 1
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_MP_ENTIDAD */

    DELETE (
        SELECT
            mpe.*
        FROM
            spdd_pdd                  pdd
            JOIN spdd_pdd_nivel            ni ON pdd.id_plan_desarrollo = ni.id_plan_desarrollo
            JOIN spdd_pdd_nivel_atributo   na ON ni.id_pdd_nivel = na.id_pdd_nivel
            JOIN spdd_pdd_meta_resultado   mr ON na.id_atributo = mr.id_proy_estrategico
            JOIN spdd_pdd_meta_producto    mp ON mr.id_meta_resultado = mp.id_meta_resultado
            JOIN spdd_pdd_mp_entidad       mpe ON mp.id_meta_producto = mpe.id_meta_producto
        WHERE
            mr.es_formulacion = 1
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_MP_ANUALIZAR */

    DELETE (
        SELECT
            mpa.*
        FROM
            spdd_pdd                  pdd
            JOIN spdd_pdd_nivel            ni ON pdd.id_plan_desarrollo = ni.id_plan_desarrollo
            JOIN spdd_pdd_nivel_atributo   na ON ni.id_pdd_nivel = na.id_pdd_nivel
            JOIN spdd_pdd_meta_resultado   mr ON na.id_atributo = mr.id_proy_estrategico
            JOIN spdd_pdd_meta_producto    mp ON mr.id_meta_resultado = mp.id_meta_resultado
            JOIN spdd_pdd_mp_anualizar     mpa ON mp.id_meta_producto = mpa.id_meta_producto
        WHERE
            mr.es_formulacion = 1
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_MP_INDICADOR */

    DELETE (
        SELECT
            mpi.*
        FROM
            spdd_pdd                  pdd
            JOIN spdd_pdd_nivel            ni ON pdd.id_plan_desarrollo = ni.id_plan_desarrollo
            JOIN spdd_pdd_nivel_atributo   na ON ni.id_pdd_nivel = na.id_pdd_nivel
            JOIN spdd_pdd_meta_resultado   mr ON na.id_atributo = mr.id_proy_estrategico
            JOIN spdd_pdd_meta_producto    mp ON mr.id_meta_resultado = mp.id_meta_resultado
            JOIN spdd_pdd_mp_indicador     mpi ON mp.id_meta_producto = mpi.id_meta_producto
        WHERE
            mr.es_formulacion = 1
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_META_PRODUCTO */

    DELETE (
        SELECT
            mp.*
        FROM
            spdd_pdd                  pdd
            JOIN spdd_pdd_nivel            ni ON pdd.id_plan_desarrollo = ni.id_plan_desarrollo
            JOIN spdd_pdd_nivel_atributo   na ON ni.id_pdd_nivel = na.id_pdd_nivel
            JOIN spdd_pdd_meta_resultado   mr ON na.id_atributo = mr.id_proy_estrategico
            JOIN spdd_pdd_meta_producto    mp ON mr.id_meta_resultado = mp.id_meta_resultado
        WHERE
            mp.es_formulacion = 1
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_META_RESULTADO */

    DELETE (
        SELECT
            mr.*
        FROM
            spdd_pdd                  pdd
            JOIN spdd_pdd_nivel            ni ON pdd.id_plan_desarrollo = ni.id_plan_desarrollo
            JOIN spdd_pdd_nivel_atributo   na ON ni.id_pdd_nivel = na.id_pdd_nivel
            JOIN spdd_pdd_meta_resultado   mr ON na.id_atributo = mr.id_proy_estrategico
        WHERE
            mr.es_formulacion = 1
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_PRB_INDICADOR */

    DELETE (
        SELECT
            pi.*
        FROM
            spdd_pdd                 pdd
            JOIN spdd_pdd_compromiso      co ON pdd.id_plan_desarrollo = co.id_plan_desarrollo
            JOIN spdd_pdd_problematica    pr ON co.id_compromiso = pr.id_compromiso
            JOIN spdd_pdd_prb_indicador   pi ON pr.id_problematica = pi.id_problematica
        WHERE
            pi.id_prob_ind NOT IN (
                SELECT
                    pddprbindicador.id_prob_ind
                FROM
                    spdd_pdd_meta_resultado   pddmetaresultado
                    JOIN spdd_pdd_prb_indicador    pddprbindicador ON pddmetaresultado.id_prob_ind = pddprbindicador.id_prob_ind
                    JOIN spdd_pdd_problematica     pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
                    JOIN spdd_pdd_compromiso       pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
                WHERE
                    pddcompromiso.id_plan_desarrollo = v_idplandesarrollo
            )
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_PRB_POBLACION */

    DELETE (
        SELECT
            pp.*
        FROM
            spdd_pdd                 pdd
            JOIN spdd_pdd_compromiso      co ON pdd.id_plan_desarrollo = co.id_plan_desarrollo
            JOIN spdd_pdd_problematica    pr ON co.id_compromiso = pr.id_compromiso
            JOIN spdd_pdd_prb_poblacion   pp ON pr.id_problematica = pp.id_problematica
        WHERE
            pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_PRB_VALORACION */

    DELETE (
        SELECT
            pv.*
        FROM
            spdd_pdd                  pdd
            JOIN spdd_pdd_compromiso       co ON pdd.id_plan_desarrollo = co.id_plan_desarrollo
            JOIN spdd_pdd_problematica     pr ON co.id_compromiso = pr.id_compromiso
            JOIN spdd_pdd_prb_valoracion   pv ON pr.id_problematica = pv.id_problematica
        WHERE
            pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_PROBLEMATICA */

    DELETE (
        SELECT
            pr.*
        FROM
            spdd_pdd                pdd
            JOIN spdd_pdd_compromiso     co ON pdd.id_plan_desarrollo = co.id_plan_desarrollo
            JOIN spdd_pdd_problematica   pr ON co.id_compromiso = pr.id_compromiso
        WHERE
            pr.id_problematica NOT IN (
                SELECT
                    pddproblematica.id_problematica
                FROM
                    spdd_pdd_prb_indicador   pddprbindicador
                    JOIN spdd_pdd_problematica    pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
                    JOIN spdd_pdd_compromiso      pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
                WHERE
                    pddcompromiso.id_plan_desarrollo = v_idplandesarrollo
            )
            AND pr.ID_PROBLEMATICA NOT IN (
            	SELECT pddproblematicasublocal.id_problematica
            	FROM SPDD_PDD_PROBLEMATICA_SUBLOCAL pddproblematicasublocal
            	JOIN spdd_pdd_problematica    pddproblematica ON pddproblematicasublocal.id_problematica = pddproblematica.id_problematica
            	JOIN spdd_pdd_compromiso      pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
            	 WHERE
                    pddcompromiso.id_plan_desarrollo = v_idplandesarrollo
            )
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_OBRA_CONCRETA */

    DELETE (
        SELECT
            oc.*
        FROM
            spdd_pdd                 pdd
            JOIN spdd_pdd_compromiso      co ON pdd.id_plan_desarrollo = co.id_plan_desarrollo
            JOIN spdd_pdd_comp_esp        ce ON co.id_compromiso = ce.id_compromiso
            JOIN spdd_pdd_meta            me ON ce.id_especifico = me.id_especifico
            JOIN spdd_pdd_obra_concreta   oc ON me.id_meta = oc.id_meta
        WHERE
            pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_COMP_META */

    DELETE (
        SELECT
            me.*
        FROM
            spdd_pdd              pdd
            JOIN spdd_pdd_compromiso   co ON pdd.id_plan_desarrollo = co.id_plan_desarrollo
            JOIN spdd_pdd_comp_esp     ce ON co.id_compromiso = ce.id_compromiso
            JOIN spdd_pdd_meta         me ON ce.id_especifico = me.id_especifico
        WHERE
            pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_COMP_ESP */

    DELETE (
        SELECT
            ce.*
        FROM
            spdd_pdd              pdd
            JOIN spdd_pdd_compromiso   co ON pdd.id_plan_desarrollo = co.id_plan_desarrollo
            JOIN spdd_pdd_comp_esp     ce ON co.id_compromiso = ce.id_compromiso
        WHERE
            pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_COMPROMISO */

    DELETE (
        SELECT
            co.*
        FROM
            spdd_pdd              pdd
            JOIN spdd_pdd_compromiso   co ON pdd.id_plan_desarrollo = co.id_plan_desarrollo
        WHERE
            co.id_compromiso NOT IN (
                SELECT
                    pddcompromiso.id_compromiso
                FROM
                    spdd_pdd_problematica   pddproblematica
                    JOIN spdd_pdd_compromiso     pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
                WHERE
                    pddcompromiso.id_plan_desarrollo = v_idplandesarrollo
            )
            AND pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD_NIVEL_ATRIBUTO */
/*
    DELETE (
        SELECT
            na.*
        FROM
            spdd_pdd_nivel_atributo   na
            JOIN spdd_pdd_nivel            ni ON na.id_pdd_nivel = ni.id_pdd_nivel
        WHERE
            ni.id_plan_desarrollo = v_idplandesarrollo
        ORDER BY
            na.id_atributo_padre DESC NULLS LAST
    );
*/
    /* Elimina los datos de la tabla PDD_NIVEL */
/*
    DELETE (
        SELECT
            ni.*
        FROM
            spdd_pdd         pdd
            JOIN spdd_pdd_nivel   ni ON pdd.id_plan_desarrollo = ni.id_plan_desarrollo
        WHERE
            pdd.id_plan_desarrollo = v_idplandesarrollo
    );
*/  
    /* Elimina los datos de la tabla PDD_TECHO_HACIENDA */

    DELETE (
        SELECT
            th.*
        FROM
            spdd_pdd                  pdd
            JOIN spdd_pdd_techo_hacienda   th ON pdd.id_plan_desarrollo = th.id_plan_desarrollo
        WHERE
            pdd.id_plan_desarrollo = v_idplandesarrollo
    );

    /* Elimina los datos de la tabla PDD */
/*
    DELETE (
        SELECT
            pdd.*
        FROM
            spdd_pdd pdd
        WHERE
            pdd.id_plan_desarrollo = v_idplandesarrollo
    );
*/

    FOR icc IN c_his_v_pdd LOOP UPDATE spdd_pdd
    SET
        id_plan_desarrollo = icc.id_plan_desarrollo,
        nombre_plan = icc.nombre_plan,
        sigla_plan = icc.sigla_plan,
        id_ls_adoptado = icc.id_ls_adoptado,
        acto_administrativo = icc.acto_administrativo,
        fecha_acto = icc.fecha_acto,
        year_inicio = icc.year_inicio,
        id_ls_niveles = icc.id_ls_niveles,
        id_ls_estado_plan = icc.id_ls_estado_plan,
        nombre_alcalde = icc.nombre_alcalde,
        correo_alcalde = icc.correo_alcalde,
        programa_gobierno = icc.programa_gobierno,
        id_ls_avance_sgr = icc.id_ls_avance_sgr,
        year_final = icc.year_final,
        version = '5',
        bloqueo_carga = '0',
        estado_pg = icc.estado_pg
    WHERE
        id_plan_desarrollo = icc.id_plan_desarrollo;

    END LOOP;

    FOR icc IN c_his_v_pdd_techo_hacienda LOOP INSERT INTO spdd_pdd_techo_hacienda (
        id_techo,
        vigencia,
        recursos,
        codigo_entidad,
        id_plan_desarrollo
    ) VALUES (
        icc.id_techo,
        icc.vigencia,
        icc.recursos,
        icc.codigo_entidad,
        v_idplandesarrollo
    );

    END LOOP;
/*
    FOR icc IN c_his_v_pdd_nivel LOOP
        v_pdd_nivel_id_pdd_nivel_viejo := icc.id_pdd_nivel;
        INSERT INTO spdd_pdd_nivel (
            id_pdd_nivel,
            cod_nivel,
            id_plan_desarrollo,
            descripcion,
            obligatorio_pdl,
            sum_pond
        ) VALUES (
            icc.id_pdd_nivel,
            icc.cod_nivel,
            v_idplandesarrollo,
            icc.descripcion,
            icc.obligatorio_pdl,
            icc.sum_pond
        ) RETURNING id_pdd_nivel INTO v_pdd_nivel_id_pdd_nivel_nuevo;

        v_map_nivel(v_pdd_nivel_id_pdd_nivel_viejo) := v_pdd_nivel_id_pdd_nivel_nuevo;
    END LOOP;
*/
/*
    FOR icc IN c_his_v_pdd_nivel_atributo LOOP
        v_pdd_nivel_id_viejo := icc.id_atributo;
        INSERT INTO spdd_pdd_nivel_atributo (
            id_atributo,
            numero,
            denominacion,
            nombre_gerente,
            correo_gerente,
            id_ls_genero_gerente,
            id_pdd_nivel,
            id_atributo_padre,
            proyecto_estrategico,
            ponderacion,
            sum_pond
        ) VALUES (
            icc.id_atributo,
            icc.numero,
            icc.denominacion,
            icc.nombre_gerente,
            icc.correo_gerente,
            icc.id_ls_genero_gerente,
            v_map_nivel(icc.id_pdd_nivel),
            icc.id_atributo_padre,
            icc.proyecto_estrategico,
            icc.ponderacion,
            icc.sum_pond
        ) RETURNING id_atributo INTO v_pdd_nivel_id_nuevo;

        v_map_nivel_atributo(v_pdd_nivel_id_viejo) := v_pdd_nivel_id_nuevo;
    END LOOP;
*/
/*
    FOR icc IN c_his_pdd_nivel_atrib_ent_ppi LOOP INSERT INTO spdd_pdd_nivel_atrib_ent_ppi (
        id_nivel_ent_ppi,
        id_atributo,
        codigo_entidad,
        monto,
        vigencia
    ) VALUES (
        icc.id_nivel_ent_ppi,
        v_map_nivel_atributo(icc.id_atributo),
        icc.codigo_entidad,
        icc.monto,
        icc.vigencia
    );

    END LOOP;
*/
/* Esta tabla se actualiza con los datos de las tablas his, para evitar que se duplique información */

    FOR icc IN c_his_v_pdd_indicador LOOP
        v_map_indicador(icc.id_indicador) := icc.id_indicador_origen;
        UPDATE spdd_pdd_indicador
        SET
            nombre = icc.nombre,
            tipo = icc.tipo,
            linea_base_desc = icc.linea_base_desc,
            fuente = icc.fuente,
            year_linea_base = icc.year_linea_base,
            informacion_soporte = icc.informacion_soporte,
            linea_base = icc.linea_base,
            magnitud_lb = icc.magnitud_lb,
            magnitud = icc.magnitud,
            periodicidad = icc.periodicidad,
            id_archivo = icc.id_archivo,
            id_ls_estado = icc.id_ls_estado,
            fuente_externa = icc.fuente_externa,
            id_ls_agregacion = icc.id_ls_agregacion,
            ponderacion = icc.ponderacion,
            cod_politica = icc.cod_politica,
            politica = icc.politica,
            origen = icc.origen,
            descripcion = icc.descripcion,
            unidad_de_medida = icc.unidad_de_medida,
            url_hv = icc.url_hv,
            cod_objetivo = icc.cod_objetivo,
            objetivo = icc.objetivo,
            cod_obesp = icc.cod_obesp,
            especifico = icc.especifico,
            cod_estrategia = icc.cod_estrategia,
            estrategia = icc.estrategia,
            cod_meta = icc.cod_meta,
            nombre_meta = icc.nombre_meta,
            cod_indicador = icc.cod_indicador,
            cod_descrip_ind = icc.cod_descrip_ind,
            meta_intermedia = icc.meta_intermedia,
            anio_meta_int = icc.anio_meta_int,
            meta_proyectada = icc.meta_proyectada,
            anio_meta_proyectada = icc.anio_meta_proyectada,
            indicador_trazador = icc.indicador_trazador,
            sector = icc.sector,
            ent_responsable = icc.ent_responsable,
            ent_acompanante = icc.ent_acompanante,
            area_tematica = icc.area_tematica,
            fecha_creacion = icc.fecha_creacion,
            id_file = icc.id_file
        WHERE
            id_indicador = icc.id_indicador;

    END LOOP;

    FOR icc IN c_his_v_pdd_compromiso LOOP
        SELECT
            COUNT(pi.id_compromiso)
        INTO v_cant_compromiso
        FROM
            spdd_pdd_compromiso pi
        WHERE
            pi.id_compromiso = icc.id_compromiso;

        IF v_cant_compromiso = 0 THEN
            v_pdd_compromiso_id_viejo := icc.id_compromiso;
            INSERT INTO spdd_pdd_compromiso (
                id_compromiso,
                id_estrategico_lc,
                id_plan_desarrollo
            ) VALUES (
                icc.id_compromiso,
                icc.id_estrategico_lc,
                v_idplandesarrollo
            ) RETURNING id_compromiso INTO v_pdd_compromiso_id_nuevo;

            v_map_compromiso(v_pdd_compromiso_id_viejo) := v_pdd_compromiso_id_nuevo;
        ELSE
        	 v_map_compromiso(icc.id_compromiso) := icc.id_compromiso;
        END IF;

    END LOOP;

    FOR icc IN c_his_v_pdd_comp_esp LOOP
        v_pdd_comp_esp_id_viejo := icc.id_especifico;
        INSERT INTO spdd_pdd_comp_esp (
            id_especifico,
            id_compromiso,
            descripcion
        ) VALUES (
            icc.id_especifico,
            v_map_compromiso(icc.id_compromiso),
            icc.descripcion
        ) RETURNING id_especifico INTO v_pdd_comp_esp_id_nuevo;

        v_map_comp_esp(v_pdd_comp_esp_id_viejo) := v_pdd_comp_esp_id_nuevo;
    END LOOP;

    FOR icc IN c_his_v_pdd_meta LOOP
        v_pdd_meta_id_meta_viejo := icc.id_meta;
        INSERT INTO spdd_pdd_meta (
            id_meta,
            id_especifico,
            meta,
            id_tipo_meta_ls,
            magnitud
        ) VALUES (
            icc.id_meta,
            v_map_comp_esp(icc.id_especifico),
            icc.meta,
            icc.id_tipo_meta_ls,
            icc.magnitud
        ) RETURNING id_meta INTO v_pdd_meta_id_meta_nuevo;

        v_map_meta(v_pdd_meta_id_meta_viejo) := v_pdd_meta_id_meta_nuevo;
    END LOOP;

    FOR icc IN c_his_v_pdd_obra_concreta LOOP INSERT INTO spdd_pdd_obra_concreta (
        id_concreta,
        obra_concreta,
        id_meta
    ) VALUES (
        icc.id_concreta,
        icc.obra_concreta,
        v_map_meta(icc.id_meta)
    );

    END LOOP;

    FOR icc IN c_his_v_pdd_problematica LOOP
        SELECT
            COUNT(pi.id_problematica)
        INTO v_cant_problematica
        FROM
            spdd_pdd_problematica pi
        WHERE
            pi.id_problematica = icc.id_problematica;

        IF v_cant_problematica = 0 THEN
            v_pdd_problematica_id_viejo := icc.id_problematica;
            INSERT INTO spdd_pdd_problematica (
                id_problematica,
                id_compromiso,
                problematica,
                descripcion,
                id_ls_localizacion,
                id_ls_sublocalizacion,
                id_lz_upz_upr,
                causas,
                consecuencias,
                objetivo
            ) VALUES (
                icc.id_problematica,
                v_map_compromiso(icc.id_compromiso),
                icc.problematica,
                icc.descripcion,
                icc.id_ls_localizacion,
                icc.id_ls_sublocalizacion,
                icc.id_lz_upz_upr,
                icc.causas,
                icc.consecuencias,
                icc.objetivo
            ) RETURNING id_problematica INTO v_pdd_problematica_id_nuevo;

            v_map_problematica(v_pdd_problematica_id_viejo) := v_pdd_problematica_id_nuevo;
        ELSE
            v_pdd_problematica_id_viejo := icc.id_problematica;
            UPDATE spdd_pdd_problematica
            SET
                problematica = icc.problematica,
                descripcion = icc.descripcion,
                causas = icc.causas,
                consecuencias = icc.consecuencias,
                objetivo = icc.objetivo
            WHERE
                id_problematica = icc.id_problematica;

            v_map_problematica(v_pdd_problematica_id_viejo) := v_pdd_problematica_id_viejo;
        END IF;

    END LOOP;

    FOR icc IN c_his_v_pdd_prb_valoracion LOOP INSERT INTO spdd_pdd_prb_valoracion (
        id_valoracion,
        gravedad,
        duracion,
        impacto,
        debilidad,
        balance_inicial,
        observaciones,
        id_ls_sector,
        id_ls_competencia_1,
        id_ls_competencia_2,
        id_ls_dimension,
        id_problematica,
        momento
    ) VALUES (
        icc.id_valoracion,
        icc.gravedad,
        icc.duracion,
        icc.impacto,
        icc.debilidad,
        icc.balance_inicial,
        icc.observaciones,
        icc.id_ls_sector,
        icc.id_ls_competencia_1,
        icc.id_ls_competencia_2,
        icc.id_ls_dimension,
        v_map_problematica(icc.id_problematica),
        icc.momento
    );

    END LOOP;

    FOR icc IN c_his_v_pdd_prb_poblacion LOOP INSERT INTO spdd_pdd_prb_poblacion (
        id_poblacion,
        id_problematica,
        descripcion
    ) VALUES (
        icc.id_poblacion,
        v_map_problematica(icc.id_problematica),
        icc.descripcion
    );

    END LOOP;

    FOR icc IN c_his_v_pdd_prb_indicador LOOP
        SELECT
            COUNT(pi.id_prob_ind)
        INTO v_cant_prbindicador
        FROM
            spdd_pdd_prb_indicador pi
        WHERE
            pi.id_prob_ind = icc.id_prob_ind;

        IF v_cant_prbindicador = 0 THEN
            v_pdd_prb_indicador_id_viejo := icc.id_prob_ind;
            INSERT INTO spdd_pdd_prb_indicador (
                id_prob_ind,
                id_indicador,
                id_problematica
            ) VALUES (
                icc.id_prob_ind,
                v_map_indicador(icc.id_indicador),
                v_map_problematica(icc.id_problematica)
            ) RETURNING id_prob_ind INTO v_pdd_prb_indicador_id_nuevo;

            v_map_prb_indicador(v_pdd_prb_indicador_id_viejo) := v_pdd_prb_indicador_id_nuevo;
        END IF;

    END LOOP;

    FOR icc IN c_his_v_pdd_meta_resultado LOOP
        v_pdd_meta_resultado_id_viejo := icc.id_meta_resultado;
        IF icc.id_indicador IS NOT NULL AND icc.id_prob_ind IS NOT NULL THEN
            INSERT INTO spdd_pdd_meta_resultado (
                id_meta_resultado,
                id_prob_ind,
                id_ls_verbo,
                magnitud,
                id_ls_unidad_medida,
                complemento,
                id_ls_tipo_anualizacion,
                es_formulacion,
                id_indicador,
                id_proy_estrategico,
                id_ls_estado,
                fecha_creacion,
                ponderacion,
                sum_pond,
                es_pdd
            ) VALUES (
                icc.id_meta_resultado,
                v_map_prb_indicador(icc.id_prob_ind),
                icc.id_ls_verbo,
                icc.magnitud,
                icc.id_ls_unidad_medida,
                icc.complemento,
                icc.id_ls_tipo_anualizacion,
                icc.es_formulacion,
                v_map_indicador(icc.id_indicador),
                icc.id_proy_estrategico,
                icc.id_ls_estado,
                icc.fecha_creacion,
                icc.ponderacion,
                icc.sum_pond,
                icc.es_pdd
            ) RETURNING id_meta_resultado INTO v_pdd_meta_resultado_id_nuevo;

        ELSIF icc.id_indicador IS NOT NULL THEN
            INSERT INTO spdd_pdd_meta_resultado (
                id_meta_resultado,
                id_prob_ind,
                id_ls_verbo,
                magnitud,
                id_ls_unidad_medida,
                complemento,
                id_ls_tipo_anualizacion,
                es_formulacion,
                id_indicador,
                id_proy_estrategico,
                id_ls_estado,
                fecha_creacion,
                ponderacion,
                sum_pond,
                es_pdd
            ) VALUES (
                icc.id_meta_resultado,
                NULL,
                icc.id_ls_verbo,
                icc.magnitud,
                icc.id_ls_unidad_medida,
                icc.complemento,
                icc.id_ls_tipo_anualizacion,
                icc.es_formulacion,
                v_map_indicador(icc.id_indicador),
                icc.id_proy_estrategico,
                icc.id_ls_estado,
                icc.fecha_creacion,
                icc.ponderacion,
                icc.sum_pond,
                icc.es_pdd
            ) RETURNING id_meta_resultado INTO v_pdd_meta_resultado_id_nuevo;

        ELSE
            INSERT INTO spdd_pdd_meta_resultado (
                id_meta_resultado,
                id_prob_ind,
                id_ls_verbo,
                magnitud,
                id_ls_unidad_medida,
                complemento,
                id_ls_tipo_anualizacion,
                es_formulacion,
                id_indicador,
                id_proy_estrategico,
                id_ls_estado,
                fecha_creacion,
                ponderacion,
                sum_pond,
                es_pdd
            ) VALUES (
                icc.id_meta_resultado,
                v_map_prb_indicador(icc.id_prob_ind),
                icc.id_ls_verbo,
                icc.magnitud,
                icc.id_ls_unidad_medida,
                icc.complemento,
                icc.id_ls_tipo_anualizacion,
                icc.es_formulacion,
                NULL,
                icc.id_proy_estrategico,
                icc.id_ls_estado,
                icc.fecha_creacion,
                icc.ponderacion,
                icc.sum_pond,
                icc.es_pdd
            ) RETURNING id_meta_resultado INTO v_pdd_meta_resultado_id_nuevo;

        END IF;

        v_map_meta_resultado(v_pdd_meta_resultado_id_viejo) := v_pdd_meta_resultado_id_nuevo;
    END LOOP;

    FOR icc IN c_his_v_pdd_meta_producto LOOP
        v_pdd_meta_producto_id_viejo := icc.id_meta_producto;
        INSERT INTO spdd_pdd_meta_producto (
            id_meta_resultado,
            id_meta_producto,
            id_ls_verbo,
            magnitud,
            id_ls_unidad_medida,
            complemento,
            id_ls_tipo_anualizacion,
            meta_pdd,
            observaciones,
            es_formulacion,
            ponderacion,
            bloquea_ppi,
            id_ls_estado,
            activa,
            fecha_creacion,
            es_pdl,
            sum_pond,
            es_pdd
        ) VALUES (
            v_map_meta_resultado(icc.id_meta_resultado),
            icc.id_meta_producto,
            icc.id_ls_verbo,
            icc.magnitud,
            icc.id_ls_unidad_medida,
            icc.complemento,
            icc.id_ls_tipo_anualizacion,
            icc.meta_pdd,
            icc.observaciones,
            icc.es_formulacion,
            icc.ponderacion,
            icc.bloquea_ppi,
            icc.id_ls_estado,
            icc.activa,
            icc.fecha_creacion,
            icc.es_pdl,
            icc.sum_pond,
            icc.es_pdd
        ) RETURNING id_meta_producto INTO v_pdd_meta_producto_id_nuevo;

        v_map_meta_producto(v_pdd_meta_producto_id_viejo) := v_pdd_meta_producto_id_nuevo;
       
       SP_PDD_HIS_META_PRODUCTO(p_idplandesarrollo,icc.id_meta_producto,icc.ponderacion,icc.magnitud);
      
      
    END LOOP;

    FOR icc IN c_his_v_pdd_mp_indicador LOOP 
	    INSERT INTO spdd_pdd_mp_indicador (
        id_meta_prod_ind,
        id_indicador,
        id_meta_producto,
        es_pdd,
        fecha_creacion,
        sum_pond,
        ponderacion,
        id_ls_agregacion,
        es_formulacion
    ) VALUES (
        icc.id_meta_prod_ind,
        v_map_indicador(icc.id_indicador),
        v_map_meta_producto(icc.id_meta_producto),
        icc.es_pdd,
        icc.fecha_creacion,
        icc.sum_pond,
        icc.ponderacion,
        icc.id_ls_agregacion,
        icc.es_formulacion
    );
   
   SP_PDD_HIS_MP_INDICADOR(p_idplandesarrollo,icc.id_meta_prod_ind,icc.ponderacion);

    END LOOP;

    FOR icc IN c_his_v_pdd_mp_entidad LOOP
        v_pdd_mp_entidad_id_viejo := icc.id_mp_entidad;
        INSERT INTO spdd_pdd_mp_entidad (
            id_mp_entidad,
            magnitud,
            id_meta_producto,
            codigo_entidad,
            estado
        ) VALUES (
            icc.id_mp_entidad,
            icc.magnitud,
            v_map_meta_producto(icc.id_meta_producto),
            icc.codigo_entidad,
            icc.estado
        ) RETURNING id_mp_entidad INTO v_pdd_mp_entidad_id_nuevo;

        v_map_mp_entidad(v_pdd_mp_entidad_id_viejo) := v_pdd_mp_entidad_id_nuevo;
    END LOOP;

    FOR icc IN c_his_v_pdd_mp_anualizar LOOP INSERT INTO spdd_pdd_mp_anualizar (
        id_anualizar,
        id_meta_producto,
        vigencia,
        magnitud,
        recursos
    ) VALUES (
        icc.id_anualizar,
        v_map_meta_producto(icc.id_meta_producto),
        icc.vigencia,
        icc.magnitud,
        icc.recursos
    );

    END LOOP;

    FOR icc IN c_his_v_pdd_mp_entidad_anu LOOP INSERT INTO spdd_pdd_mp_entidad_anualizar (
        id_mp_ent_anualiza,
        id_mp_entidad,
        vigencia,
        magnitud,
        valor
    ) VALUES (
        icc.id_mp_ent_anualiza,
        v_map_mp_entidad(icc.id_mp_entidad),
        icc.vigencia,
        icc.magnitud,
        icc.valor
    );

    END LOOP;

    FOR icc IN c_his_v_pdd_mp_entidad_pot LOOP
        v_pdd_mp_entidad_pot_id_viejo := icc.id_mp_ent_pot;
        INSERT INTO spdd_pdd_mp_entidad_pot (
            id_mp_ent_pot,
            id_mp_entidad,
            id_obra_proy_pot
        ) VALUES (
            icc.id_mp_ent_pot,
            v_map_mp_entidad(icc.id_mp_entidad),
            icc.id_obra_proy_pot
        ) RETURNING id_mp_ent_pot INTO v_pdd_mp_entidad_pot_id_nuevo;

        v_map_mp_entidad_pot(v_pdd_mp_entidad_pot_id_viejo) := v_pdd_mp_entidad_pot_id_nuevo;
    END LOOP;

    FOR icc IN c_his_v_pdd_mp_ent_pot_anua LOOP INSERT INTO spdd_pdd_mp_ent_pot_anualiza (
        id_anualiza_pot,
        vigencia,
        recursos,
        id_mp_ent_pot
    ) VALUES (
        icc.id_anualiza_pot,
        icc.vigencia,
        icc.recursos,
        v_map_mp_entidad_pot(icc.id_mp_ent_pot)
    );

    END LOOP;

    COMMIT;
END;


CREATE OR REPLACE PROCEDURE SPDD.SP_PDD_HIS_MP_INDICADOR(
P_ID_PLAN_DESARROLLO in NUMBER,
P_ID_META_PROD_IND in NUMBER, 
P_PONDERACION_INDICADOR in NUMBER
)
AS
---------------------------------------------------------------------------------------
    -- VERSIÓN   AUTOR       FECHA        MOTIVO
    ---------------------------------------------------------------------------------------
    -- 1.0.0.0   LCEBALLOSA 06-03-2023  Se crea PA para la creación de histOrico de componente meta producto del PDD
	-- 1.0.0.2   LCEBALLOSA 20-04-2023  Se ajusta el proceso para evitar la variable de plan de desarrollo

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;
	existe_registro				NUMBER :=0;

BEGIN
	
	SELECT COUNT(*) into existe_registro FROM SPDD_PDD_MP_INDICADOR_HIS spmih WHERE SPMIH .ID_META_PROD_IND  = P_ID_META_PROD_IND;


	IF existe_registro = 0 THEN
	
		SELECT  ( sp.YEAR_FINAL - sp.YEAR_INICIO), sp.YEAR_INICIO INTO anios,anio_inicial  FROM SPDD_PDD_MP_INDICADOR spmie 
	
					INNER JOIN SPDD_PDD_META_PRODUCTO spmp ON spmp.ID_META_PRODUCTO = spmie.ID_META_PRODUCTO 
					INNER JOIN SPDD_PDD_META_RESULTADO spmr ON spmr.ID_META_RESULTADO = spmp.ID_META_RESULTADO
					INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna ON spna.ID_ATRIBUTO = spmr.ID_PROY_ESTRATEGICO 
					INNER JOIN SPDD_PDD_NIVEL spn ON spn.ID_PDD_NIVEL = spna.ID_PDD_NIVEL 
					INNER JOIN SPDD_PDD sp ON spn.ID_PLAN_DESARROLLO = sp.ID_PLAN_DESARROLLO 
	
		WHERE  spmie.ID_META_PROD_IND = P_ID_META_PROD_IND;
	
		FOR counter in 0..anios
			
			LOOP
				
				INSERT INTO SPDD_PDD_MP_INDICADOR_HIS  
				VALUES(null,P_ID_META_PROD_IND,P_PONDERACION_INDICADOR, anio_inicial + counter);
					
		END LOOP;
	
	ELSE
	
		UPDATE SPDD_PDD_MP_INDICADOR_HIS spmi SET SPMI.PONDERACION = P_PONDERACION_INDICADOR WHERE SPMI.ID_META_PROD_IND  =P_ID_META_PROD_IND
		AND spmi.VIGENCIA >= (SELECT pg.ARGUMENTO FROM SPDD_PARAMETRO_GENERAL pg WHERE pg.CODIGO_PARAMETRO = 8);
		
	END IF;
	
	
END SP_PDD_HIS_MP_INDICADOR;


CREATE OR REPLACE PROCEDURE SPDD.SP_PDD_HIS_META_PRODUCTO(
P_ID_PLAN_DESARROLLO in NUMBER,
P_ID_META_PRODUCTO in NUMBER,
P_PONDERACION_META_PRODUCTO in NUMBER,
P_MAGNITUD_META_PRODUCTO in NUMBER
)
AS

---------------------------------------------------------------------------------------
    -- VERSIÃ“N   AUTOR       FECHA        MOTIVO
    ---------------------------------------------------------------------------------------
    -- 1.0.0.0   LCEBALLOSA 06-03-2023  Se crea PA para la creacion de historico de componente meta producto del PDD
    -- 1.0.0.2   LCEBALLOSA 20-04-2023  Se ajusta el proceso para evitar la varibale de plan de desarrollo
	--

	anios 				        NUMBER :=0;
	anio_inicial		        NUMBER :=0;
	counter				        NUMBER :=0;
	existe_registro				NUMBER :=0;
	id_pdd_mr_pdl				VARCHAR(200);

BEGIN
	
	SELECT COUNT(*) into existe_registro FROM SPDD_PDD_META_PRODUCTO_HIS spmph WHERE spmph.ID_META_PRODUCTO  = P_ID_META_PRODUCTO;

	SELECT spmp.ID_PDD_MR_PDL INTO id_pdd_mr_pdl FROM SPDD_PDD_META_PRODUCTO spmp WHERE SPMP.ID_META_PRODUCTO = P_ID_META_PRODUCTO;

	IF existe_registro = 0 and id_pdd_mr_pdl IS NULL THEN
	
	SELECT  ( sp.YEAR_FINAL - sp.YEAR_INICIO), sp.YEAR_INICIO  INTO anios,anio_inicial  FROM SPDD_PDD_META_PRODUCTO spmie 
	
					INNER JOIN SPDD_PDD_META_RESULTADO spmr ON spmr.ID_META_RESULTADO = spmie.ID_META_RESULTADO
					INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO spna ON spna.ID_ATRIBUTO = spmr.ID_PROY_ESTRATEGICO 
					INNER JOIN SPDD_PDD_NIVEL spn ON spn.ID_PDD_NIVEL = spna.ID_PDD_NIVEL 
					INNER JOIN SPDD_PDD sp ON spn.ID_PLAN_DESARROLLO = sp.ID_PLAN_DESARROLLO 
	
	WHERE  spmie.ID_META_PRODUCTO = P_ID_META_PRODUCTO;
	
		FOR counter in 0..anios
	
			LOOP
	
				INSERT INTO SPDD_PDD_META_PRODUCTO_HIS 
				VALUES(P_ID_META_PRODUCTO,null, P_PONDERACION_META_PRODUCTO, anio_inicial + counter);
	
		END LOOP;
	
	ELSIF existe_registro > 0 THEN
	
		UPDATE SPDD_PDD_META_PRODUCTO_HIS spmph SET spmph.PONDERACION = P_PONDERACION_META_PRODUCTO WHERE SPMPH.ID_META_PRODUCTO = P_ID_META_PRODUCTO AND 
		spmph.VIGENCIA >= (SELECT pg.ARGUMENTO FROM SPDD_PARAMETRO_GENERAL pg WHERE pg.CODIGO_PARAMETRO = 8);
		
	END IF;


END SP_PDD_HIS_META_PRODUCTO;