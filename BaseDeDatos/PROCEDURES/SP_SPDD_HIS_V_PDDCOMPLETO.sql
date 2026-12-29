--------------------------------------------------------
--  DDL for Procedure SP_SPDD_HIS_V_PDDCOMPLETO
--------------------------------------------------------
set define off;

  CREATE OR REPLACE NONEDITIONABLE PROCEDURE "SPDD"."SP_SPDD_HIS_V_PDDCOMPLETO" (
    p_idplandesarrollo   IN   NUMBER,
    p_version            IN   VARCHAR2
) AS

    v_idhisplandesarrollo   spdd_his_v_pdd.id_his_plan_desarrollo%TYPE;
    v_idindicadornuevo      spdd_his_v_pdd_indicador.id_indicador%TYPE;
    v_idindicadorviejo      spdd_pdd_indicador.id_indicador%TYPE;
    TYPE map_indicador IS
        TABLE OF NUMBER(10) INDEX BY PLS_INTEGER;
    v_map_indicador         map_indicador;
    CURSOR c_pdd IS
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
        spdd_pdd pdd
    WHERE
        pdd.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_techo_hacienda IS
    SELECT
        pddtechohacienda.id_techo,
        pddtechohacienda.vigencia,
        pddtechohacienda.recursos,
        pddtechohacienda.codigo_entidad,
        pddtechohacienda.id_plan_desarrollo
    FROM
        spdd_pdd_techo_hacienda pddtechohacienda
    WHERE
        pddtechohacienda.id_plan_desarrollo = p_idplandesarrollo;
/*
Este cursor se hace con varias rutas debido a que pueden haber indicadores que no estan 
relacionados al pdd, pero si al prbindicador, metaResultado y mpIndicador.
*/

    CURSOR c_pdd_indicador IS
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
        pddindicador.id_plan_desarrollo,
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
        pddindicador.id_file
    FROM
        spdd_pdd_indicador       pddindicador
        JOIN spdd_pdd_prb_indicador   pddprbindicador ON pddindicador.id_indicador = pddprbindicador.id_indicador
        JOIN spdd_pdd_problematica    pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
        JOIN spdd_pdd_compromiso      pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo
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
        pddindicador.id_plan_desarrollo,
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
        pddindicador.id_file
    FROM
        spdd_pdd_indicador        pddindicador
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddindicador.id_indicador = pddmetaresultado.id_indicador
        JOIN spdd_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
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
        pddindicador.id_plan_desarrollo,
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
        pddindicador.id_file
    FROM
        spdd_pdd_indicador        pddindicador
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddindicador.id_indicador = pddmetaresultado.id_indicador
        JOIN spdd_pdd_prb_indicador    pddprbindicador ON pddmetaresultado.id_prob_ind = pddprbindicador.id_prob_ind
        JOIN spdd_pdd_problematica     pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
        JOIN spdd_pdd_compromiso       pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo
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
        pddindicador.id_plan_desarrollo,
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
        pddindicador.id_file
    FROM
        spdd_pdd_indicador        pddindicador
        JOIN spdd_pdd_mp_indicador     pddmpindicador ON pddindicador.id_indicador = pddmpindicador.id_indicador
        JOIN spdd_pdd_meta_producto    pddmetaproducto ON pddmpindicador.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_prb_indicador    pddprbindicador ON pddmetaresultado.id_prob_ind = pddprbindicador.id_prob_ind
        JOIN spdd_pdd_problematica     pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
        JOIN spdd_pdd_compromiso       pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo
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
        pddindicador.id_plan_desarrollo,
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
        pddindicador.id_file
    FROM
        spdd_pdd_indicador        pddindicador
        JOIN spdd_pdd_mp_indicador     pddmpindicador ON pddindicador.id_indicador = pddmpindicador.id_indicador
        JOIN spdd_pdd_meta_producto    pddmetaproducto ON pddmpindicador.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_compromiso IS
    SELECT
        pddcompromiso.id_compromiso,
        pddcompromiso.id_estrategico_lc,
        pddcompromiso.id_plan_desarrollo
    FROM
        spdd_pdd_compromiso pddcompromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_nivel IS
    SELECT
        pddnivel.id_pdd_nivel,
        pddnivel.cod_nivel,
        pddnivel.id_plan_desarrollo,
        pddnivel.descripcion,
        pddnivel.obligatorio_pdl,
        pddnivel.sum_pond
    FROM
        spdd_pdd_nivel pddnivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_problematica IS
    SELECT
        pddproblematica.id_problematica,
        pddproblematica.id_compromiso,
        pddproblematica.problematica,
        pddproblematica.descripcion,
        pddproblematica.id_ls_localizacion,
        pddproblematica.id_ls_sublocalizacion,
        pddproblematica.id_lz_upz_upr,
        pddproblematica.objetivo,
        pddproblematica.causas,
        pddproblematica.consecuencias
    FROM
        spdd_pdd_problematica   pddproblematica
        JOIN spdd_pdd_compromiso     pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_comp_esp IS
    SELECT
        pddcompesp.id_especifico,
        pddcompesp.id_compromiso,
        pddcompesp.descripcion
    FROM
        spdd_pdd_comp_esp     pddcompesp
        JOIN spdd_pdd_compromiso   pddcompromiso ON pddcompesp.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_meta IS
    SELECT
        pddmeta.id_meta,
        pddmeta.id_especifico,
        pddmeta.meta,
        pddmeta.id_tipo_meta_ls,
        pddmeta.magnitud
    FROM
        spdd_pdd_meta         pddmeta
        JOIN spdd_pdd_comp_esp     pddcompesp ON pddmeta.id_especifico = pddcompesp.id_especifico
        JOIN spdd_pdd_compromiso   pddcompromiso ON pddcompesp.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_obra_concreta IS
    SELECT
        pddobraconcreta.id_concreta,
        pddobraconcreta.obra_concreta,
        pddobraconcreta.id_meta
    FROM
        spdd_pdd_obra_concreta   pddobraconcreta
        JOIN spdd_pdd_meta            pddmeta ON pddobraconcreta.id_meta = pddmeta.id_meta
        JOIN spdd_pdd_comp_esp        pddcompesp ON pddmeta.id_especifico = pddcompesp.id_especifico
        JOIN spdd_pdd_compromiso      pddcompromiso ON pddcompesp.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_prb_valoracion IS
    SELECT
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
        pddprbvaloracion.momento,
        pddprbvaloracion.agrava,
        pddprbvaloracion.contrarresta
    FROM
        spdd_pdd_prb_valoracion   pddprbvaloracion
        JOIN spdd_pdd_problematica     pddproblematica ON pddprbvaloracion.id_problematica = pddproblematica.id_problematica
        JOIN spdd_pdd_compromiso       pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_prb_poblacion IS
    SELECT
        pddprbpoblacion.id_poblacion,
        pddprbpoblacion.id_problematica,
        pddprbpoblacion.descripcion
    FROM
        spdd_pdd_prb_poblacion   pddprbpoblacion
        JOIN spdd_pdd_problematica    pddproblematica ON pddprbpoblacion.id_problematica = pddproblematica.id_problematica
        JOIN spdd_pdd_compromiso      pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo;

    CURSOR c_pdd_prb_indicador IS
    SELECT
        pddprbindicador.id_prob_ind,
        pddprbindicador.id_indicador,
        pddprbindicador.id_problematica
    FROM
        spdd_pdd_prb_indicador   pddprbindicador
        JOIN spdd_pdd_problematica    pddproblematica ON pddprbindicador.id_problematica = pddproblematica.id_problematica
        JOIN spdd_pdd_compromiso      pddcompromiso ON pddproblematica.id_compromiso = pddcompromiso.id_compromiso
    WHERE
        pddcompromiso.id_plan_desarrollo = p_idplandesarrollo;

/*
nivelAtributo es especial ya que se llama asi mismo.
*/

    CURSOR c_pdd_nivel_atributo IS
    SELECT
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
        spdd_pdd_nivel_atributo   pddnivelatributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
    ORDER BY
        pddnivelatributo.id_atributo_padre NULLS FIRST;

    CURSOR c_pdd_nivel_atrib_ent_ppi IS
    SELECT
        pddnivelatribentppi.id_nivel_ent_ppi,
        pddnivelatribentppi.id_atributo,
        pddnivelatribentppi.codigo_entidad,
        pddnivelatribentppi.monto,
        pddnivelatribentppi.vigencia
    FROM
        spdd_pdd_nivel_atrib_ent_ppi   pddnivelatribentppi
        JOIN spdd_pdd_nivel_atributo        pddnivelatributo ON pddnivelatribentppi.id_atributo = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel                 pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo;

/*
Se deja de lado el campo ID_PROY_ESTRATEGICO_LOCAL, puesto que no es necesario tener el historico de este campo
Solo se deja una ruta ya que los metaResultado solo se asocian al pdd mediante niveles.
*/

    CURSOR c_pdd_meta_resultado IS
    SELECT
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
        pddmetaresultado.id_ls_estado,
        pddmetaresultado.fecha_creacion,
        pddmetaresultado.ponderacion,
        pddmetaresultado.sum_pond,
        pddmetaresultado.es_pdd
    FROM
        spdd_pdd_meta_resultado   pddmetaresultado
        JOIN spdd_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaresultado.es_formulacion != 0;

    CURSOR c_pdd_meta_producto IS
    SELECT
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
        pddmetaproducto.es_pdl,
        pddmetaproducto.sum_pond,
        pddmetaproducto.es_pdd
    FROM
        spdd_pdd_meta_producto    pddmetaproducto
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaproducto.es_formulacion != 0
        AND pddmetaresultado.es_formulacion != 0;

    CURSOR c_pdd_mp_indicador IS
    SELECT
        pddmpindicador.id_meta_prod_ind,
        pddmpindicador.id_indicador,
        pddmpindicador.id_meta_producto,
        pddmpindicador.es_pdd,
        pddmpindicador.fecha_creacion,
        pddmpindicador.es_formulacion,
        pddmpindicador.sum_pond,
        pddmpindicador.ponderacion,
        pddmpindicador.id_ls_agregacion
    FROM
        spdd_pdd_mp_indicador     pddmpindicador
        JOIN spdd_pdd_meta_producto    pddmetaproducto ON pddmpindicador.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
        AND pddmpindicador.es_formulacion != 0
        AND pddmetaproducto.es_formulacion != 0
        AND pddmetaresultado.es_formulacion != 0;

    CURSOR c_pdd_mp_anualizar IS
    SELECT
        pddmpanualizar.id_anualizar,
        pddmpanualizar.id_meta_producto,
        pddmpanualizar.vigencia,
        pddmpanualizar.magnitud,
        pddmpanualizar.recursos
    FROM
        spdd_pdd_mp_anualizar     pddmpanualizar
        JOIN spdd_pdd_meta_producto    pddmetaproducto ON pddmpanualizar.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaproducto.es_formulacion != 0
        AND pddmetaresultado.es_formulacion != 0;

    CURSOR c_pdd_mp_entidad IS
    SELECT
        pddmpentidad.id_mp_entidad,
        pddmpentidad.magnitud,
        pddmpentidad.id_meta_producto,
        pddmpentidad.codigo_entidad,
        pddmpentidad.estado
    FROM
        spdd_pdd_mp_entidad       pddmpentidad
        JOIN spdd_pdd_meta_producto    pddmetaproducto ON pddmpentidad.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaproducto.es_formulacion != 0
        AND pddmetaresultado.es_formulacion != 0;

    CURSOR c_pdd_mp_entidad_anualizar IS
    SELECT
        pddmpentidadanualizar.id_mp_ent_anualiza,
        pddmpentidadanualizar.id_mp_entidad,
        pddmpentidadanualizar.vigencia,
        pddmpentidadanualizar.magnitud,
        pddmpentidadanualizar.valor
    FROM
        spdd_pdd_mp_entidad_anualizar   pddmpentidadanualizar
        JOIN spdd_pdd_mp_entidad             pddmpentidad ON pddmpentidadanualizar.id_mp_entidad = pddmpentidad.id_mp_entidad
        JOIN spdd_pdd_meta_producto          pddmetaproducto ON pddmpentidad.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_pdd_meta_resultado         pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_nivel_atributo         pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel                  pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaproducto.es_formulacion != 0
        AND pddmetaresultado.es_formulacion != 0;

    CURSOR c_pdd_mp_entidad_pot IS
    SELECT
        pddmpentidadpot.id_mp_ent_pot,
        pddmpentidadpot.id_mp_entidad,
        pddmpentidadpot.id_obra_proy_pot
    FROM
        spdd_pdd_mp_entidad_pot   pddmpentidadpot
        JOIN spdd_pdd_mp_entidad       pddmpentidad ON pddmpentidadpot.id_mp_entidad = pddmpentidad.id_mp_entidad
        JOIN spdd_pdd_meta_producto    pddmetaproducto ON pddmpentidad.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_pdd_meta_resultado   pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_nivel_atributo   pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel            pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaproducto.es_formulacion != 0
        AND pddmetaresultado.es_formulacion != 0;

    CURSOR c_pdd_mp_ent_pot_anualiza IS
    SELECT
        pddmpentpotanualiza.id_anualiza_pot,
        pddmpentpotanualiza.vigencia,
        pddmpentpotanualiza.recursos,
        pddmpentpotanualiza.id_mp_ent_pot
    FROM
        spdd_pdd_mp_ent_pot_anualiza   pddmpentpotanualiza
        JOIN spdd_pdd_mp_entidad_pot        pddmpentidadpot ON pddmpentpotanualiza.id_mp_ent_pot = pddmpentidadpot.id_mp_ent_pot
        JOIN spdd_pdd_mp_entidad            pddmpentidad ON pddmpentidadpot.id_mp_entidad = pddmpentidad.id_mp_entidad
        JOIN spdd_pdd_meta_producto         pddmetaproducto ON pddmpentidad.id_meta_producto = pddmetaproducto.id_meta_producto
        JOIN spdd_pdd_meta_resultado        pddmetaresultado ON pddmetaproducto.id_meta_resultado = pddmetaresultado.id_meta_resultado
        JOIN spdd_pdd_nivel_atributo        pddnivelatributo ON pddmetaresultado.id_proy_estrategico = pddnivelatributo.id_atributo
        JOIN spdd_pdd_nivel                 pddnivel ON pddnivelatributo.id_pdd_nivel = pddnivel.id_pdd_nivel
    WHERE
        pddnivel.id_plan_desarrollo = p_idplandesarrollo
        AND pddmetaproducto.es_formulacion != 0
        AND pddmetaresultado.es_formulacion != 0;

    --PRAGMA autonomous_transaction; -- Permite que el commit solo se aplique a las
                                 -- transacciones en el contexto del procedimiento

-------------------------------------------------------------------------------
BEGIN
    FOR icc IN c_pdd LOOP INSERT INTO spdd_his_v_pdd (
        id_plan_desarrollo,
        nombre_plan,
        sigla_plan,
        id_ls_adoptado,
        acto_administrativo,
        fecha_acto,
        year_inicio,
        id_ls_niveles,
        id_ls_estado_plan,
        nombre_alcalde,
        correo_alcalde,
        programa_gobierno,
        id_ls_avance_sgr,
        year_final,
        id_his_plan_desarrollo,
        version,
        bloqueo_carga,
        estado_pg
    ) VALUES (
        icc.id_plan_desarrollo,
        icc.nombre_plan,
        icc.sigla_plan,
        icc.id_ls_adoptado,
        icc.acto_administrativo,
        icc.fecha_acto,
        icc.year_inicio,
        icc.id_ls_niveles,
        icc.id_ls_estado_plan,
        icc.nombre_alcalde,
        icc.correo_alcalde,
        icc.programa_gobierno,
        icc.id_ls_avance_sgr,
        icc.year_final,
        icc.id_plan_desarrollo,
        p_version,
        '0',
        icc.estado_pg
    );

    END LOOP;

    SELECT hpdd.id_his_plan_desarrollo INTO v_idhisplandesarrollo
    FROM spdd_his_v_pdd hpdd
    WHERE hpdd.id_plan_desarrollo = p_idplandesarrollo AND hpdd.version = p_version
   	AND ROWNUM=1;


    FOR icc IN c_pdd_techo_hacienda LOOP INSERT INTO spdd_his_v_pdd_techo_hacienda (
        id_techo,
        vigencia,
        recursos,
        codigo_entidad,
        id_his_plan_desarrollo,
        version
    ) VALUES (
        icc.id_techo,
        icc.vigencia,
        icc.recursos,
        icc.codigo_entidad,
        v_idhisplandesarrollo,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_nivel LOOP INSERT INTO spdd_his_v_pdd_nivel (
        id_pdd_nivel,
        cod_nivel,
        id_his_plan_desarrollo,
        descripcion,
        obligatorio_pdl,
        sum_pond,
        version
    ) VALUES (
        icc.id_pdd_nivel,
        icc.cod_nivel,
        v_idhisplandesarrollo,
        icc.descripcion,
        icc.obligatorio_pdl,
        icc.sum_pond,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_nivel_atributo LOOP INSERT INTO spdd_his_v_pdd_nivel_atributo (
        id_atributo,
        numero,
        denominacion,
        ponderacion,
        nombre_gerente,
        correo_gerente,
        id_ls_genero_gerente,
        id_pdd_nivel,
        id_atributo_padre,
        proyecto_estrategico,
        sum_pond,
        version
    ) VALUES (
        icc.id_atributo,
        icc.numero,
        icc.denominacion,
        icc.ponderacion,
        icc.nombre_gerente,
        icc.correo_gerente,
        icc.id_ls_genero_gerente,
        icc.id_pdd_nivel,
        icc.id_atributo_padre,
        icc.proyecto_estrategico,
        icc.sum_pond,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_nivel_atrib_ent_ppi LOOP INSERT INTO spdd_his_v_pdd_niv_atr_ent_ppi (
        id_nivel_ent_ppi,
        id_atributo,
        version,
        codigo_entidad,
        monto,
        vigencia
    ) VALUES (
        icc.id_nivel_ent_ppi,
        icc.id_atributo,
        p_version,
        icc.codigo_entidad,
        icc.monto,
        icc.vigencia
    );

    END LOOP;

    FOR icc IN c_pdd_indicador LOOP
        v_idindicadorviejo := icc.id_indicador;
        INSERT INTO spdd_his_v_pdd_indicador (
            nombre,
            tipo,
            linea_base_desc,
            fuente,
            year_linea_base,
            informacion_soporte,
            linea_base,
            magnitud_lb,
            magnitud,
            periodicidad,
            id_ls_estado,
            fuente_externa,
            id_archivo,
            version,
            id_ls_agregacion,
            ponderacion,
            cod_politica,
            politica,
            id_his_plan_desarrollo,
            origen,
            descripcion,
            unidad_de_medida,
            url_hv,
            cod_objetivo,
            objetivo,
            cod_obesp,
            especifico,
            cod_estrategia,
            estrategia,
            cod_meta,
            nombre_meta,
            cod_indicador,
            cod_descrip_ind,
            meta_intermedia,
            anio_meta_int,
            meta_proyectada,
            anio_meta_proyectada,
            indicador_trazador,
            sector,
            ent_responsable,
            ent_acompanante,
            area_tematica,
            fecha_creacion,
            id_file,
            id_indicador_origen
        ) VALUES (
            icc.nombre,
            icc.tipo,
            icc.linea_base_desc,
            icc.fuente,
            icc.year_linea_base,
            icc.informacion_soporte,
            icc.linea_base,
            icc.magnitud_lb,
            icc.magnitud,
            icc.periodicidad,
            icc.id_ls_estado,
            icc.fuente_externa,
            icc.id_archivo,
            p_version,
            icc.id_ls_agregacion,
            icc.ponderacion,
            icc.cod_politica,
            icc.politica,
            v_idhisplandesarrollo,
            icc.origen,
            icc.descripcion,
            icc.unidad_de_medida,
            icc.url_hv,
            icc.cod_objetivo,
            icc.objetivo,
            icc.cod_obesp,
            icc.especifico,
            icc.cod_estrategia,
            icc.estrategia,
            icc.cod_meta,
            icc.nombre_meta,
            icc.cod_indicador,
            icc.cod_descrip_ind,
            icc.meta_intermedia,
            icc.anio_meta_int,
            icc.meta_proyectada,
            icc.anio_meta_proyectada,
            icc.indicador_trazador,
            icc.sector,
            icc.ent_responsable,
            icc.ent_acompanante,
            icc.area_tematica,
            icc.fecha_creacion,
            icc.id_file,
            icc.id_indicador
        ) RETURNING id_indicador INTO v_idindicadornuevo;

        v_map_indicador(v_idindicadorviejo) := v_idindicadornuevo;
    END LOOP;

    FOR icc IN c_pdd_compromiso LOOP INSERT INTO spdd_his_v_pdd_compromiso (
        id_compromiso,
        id_estrategico_lc,
        id_his_plan_desarrollo,
        version
    ) VALUES (
        icc.id_compromiso,
        icc.id_estrategico_lc,
        v_idhisplandesarrollo,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_comp_esp LOOP INSERT INTO spdd_his_v_pdd_comp_esp (
        id_especifico,
        id_compromiso,
        descripcion,
        version
    ) VALUES (
        icc.id_especifico,
        icc.id_compromiso,
        icc.descripcion,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_meta LOOP INSERT INTO spdd_his_v_pdd_meta (
        id_meta,
        id_especifico,
        meta,
        id_tipo_meta_ls,
        magnitud,
        version
    ) VALUES (
        icc.id_meta,
        icc.id_especifico,
        icc.meta,
        icc.id_tipo_meta_ls,
        icc.magnitud,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_obra_concreta LOOP INSERT INTO spdd_his_v_pdd_obra_concreta (
        id_concreta,
        obra_concreta,
        id_meta,
        version
    ) VALUES (
        icc.id_concreta,
        icc.obra_concreta,
        icc.id_meta,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_problematica LOOP INSERT INTO spdd_his_v_pdd_problematica (
        id_problematica,
        id_compromiso,
        problematica,
        descripcion,
        id_ls_localizacion,
        id_ls_sublocalizacion,
        id_lz_upz_upr,
        causas,
        consecuencias,
        objetivo,
        version
    ) VALUES (
        icc.id_problematica,
        icc.id_compromiso,
        icc.problematica,
        icc.descripcion,
        icc.id_ls_localizacion,
        icc.id_ls_sublocalizacion,
        icc.id_lz_upz_upr,
        icc.causas,
        icc.consecuencias,
        icc.objetivo,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_prb_valoracion LOOP INSERT INTO spdd_his_v_pdd_prb_valoracion (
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
        momento,
        id_ls_agrava,
        id_ls_contrarresta,
        version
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
        icc.id_problematica,
        icc.momento,
        icc.agrava,
        icc.contrarresta,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_prb_poblacion LOOP INSERT INTO spdd_his_v_pdd_prb_poblacion (
        id_poblacion,
        id_problematica,
        descripcion,
        version
    ) VALUES (
        icc.id_poblacion,
        icc.id_problematica,
        icc.descripcion,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_prb_indicador LOOP INSERT INTO spdd_his_v_pdd_prb_indicador (
        id_prob_ind,
        id_indicador,
        id_problematica,
        version
    ) VALUES (
        icc.id_prob_ind,
        v_map_indicador(icc.id_indicador),
        icc.id_problematica,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_meta_resultado LOOP IF icc.id_indicador IS NOT NULL THEN
        INSERT INTO spdd_his_v_pdd_meta_resultado (
            id_meta_resultado,
            id_prob_ind,
            id_ls_verbo,
            magnitud,
            id_ls_unidad_medida,
            complemento,
            id_ls_tipo_anualizacion,
            es_formulacion,
            ponderacion,
            id_ls_estado,
            id_indicador,
            fecha_creacion,
            id_proy_estrategico,
            version,
            sum_pond,
            es_pdd
        ) VALUES (
            icc.id_meta_resultado,
            icc.id_prob_ind,
            icc.id_ls_verbo,
            icc.magnitud,
            icc.id_ls_unidad_medida,
            icc.complemento,
            icc.id_ls_tipo_anualizacion,
            icc.es_formulacion,
            icc.ponderacion,
            icc.id_ls_estado,
            v_map_indicador(icc.id_indicador),
            icc.fecha_creacion,
            icc.id_proy_estrategico,
            p_version,
            icc.sum_pond,
            icc.es_pdd
        );

    ELSE
        INSERT INTO spdd_his_v_pdd_meta_resultado (
            id_meta_resultado,
            id_prob_ind,
            id_ls_verbo,
            magnitud,
            id_ls_unidad_medida,
            complemento,
            id_ls_tipo_anualizacion,
            es_formulacion,
            ponderacion,
            id_ls_estado,
            id_indicador,
            fecha_creacion,
            id_proy_estrategico,
            sum_pond,
            version
        ) VALUES (
            icc.id_meta_resultado,
            icc.id_prob_ind,
            icc.id_ls_verbo,
            icc.magnitud,
            icc.id_ls_unidad_medida,
            icc.complemento,
            icc.id_ls_tipo_anualizacion,
            icc.es_formulacion,
            icc.ponderacion,
            icc.id_ls_estado,
            icc.id_indicador,
            icc.fecha_creacion,
            icc.id_proy_estrategico,
            icc.sum_pond,
            p_version
        );

    END IF;
    END LOOP;

    FOR icc IN c_pdd_meta_producto LOOP INSERT INTO spdd_his_v_pdd_meta_producto (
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
        bloquea_ppi,
        id_ls_estado,
        activa,
        fecha_creacion,
        version,
        es_pdl,
        ponderacion,
        sum_pond,
        es_pdd
    ) VALUES (
        icc.id_meta_resultado,
        icc.id_meta_producto,
        icc.id_ls_verbo,
        icc.magnitud,
        icc.id_ls_unidad_medida,
        icc.complemento,
        icc.id_ls_tipo_anualizacion,
        icc.meta_pdd,
        icc.observaciones,
        icc.es_formulacion,
        icc.bloquea_ppi,
        icc.id_ls_estado,
        icc.activa,
        icc.fecha_creacion,
        p_version,
        icc.es_pdl,
        icc.ponderacion,
        icc.sum_pond,
        icc.es_pdd
    );

    END LOOP;

    FOR icc IN c_pdd_mp_indicador LOOP IF icc.id_indicador IS NOT NULL THEN
        INSERT INTO spdd_his_v_pdd_mp_indicador (
            id_meta_prod_ind,
            id_indicador,
            id_meta_producto,
            version,
            es_pdd,
            fecha_creacion,
            sum_pond,
            ponderacion,
            id_ls_agregacion,
            es_formulacion
        ) VALUES (
            icc.id_meta_prod_ind,
            v_map_indicador(icc.id_indicador),
            icc.id_meta_producto,
            p_version,
            icc.es_pdd,
            icc.fecha_creacion,
            icc.sum_pond,
            icc.ponderacion,
            icc.id_ls_agregacion,
            icc.es_formulacion
        );

    ELSE
        INSERT INTO spdd_his_v_pdd_mp_indicador (
            id_meta_prod_ind,
            id_indicador,
            id_meta_producto,
            version
        ) VALUES (
            icc.id_meta_prod_ind,
            icc.id_indicador,
            icc.id_meta_producto,
            p_version
        );

    END IF;
    END LOOP;

    FOR icc IN c_pdd_mp_entidad LOOP INSERT INTO spdd_his_v_pdd_mp_entidad (
        id_mp_entidad,
        magnitud,
        id_meta_producto,
        codigo_entidad,
        estado,
        version
    ) VALUES (
        icc.id_mp_entidad,
        icc.magnitud,
        icc.id_meta_producto,
        icc.codigo_entidad,
        icc.estado,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_mp_anualizar LOOP INSERT INTO spdd_his_v_pdd_mp_anualizar (
        id_anualizar,
        id_meta_producto,
        vigencia,
        magnitud,
        recursos,
        version
    ) VALUES (
        icc.id_anualizar,
        icc.id_meta_producto,
        icc.vigencia,
        icc.magnitud,
        icc.recursos,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_mp_entidad_anualizar LOOP INSERT INTO spdd_his_v_pdd_mp_ent_anual (
        id_mp_ent_anualiza,
        id_mp_entidad,
        vigencia,
        magnitud,
        valor,
        version
    ) VALUES (
        icc.id_mp_ent_anualiza,
        icc.id_mp_entidad,
        icc.vigencia,
        icc.magnitud,
        icc.valor,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_mp_entidad_pot LOOP INSERT INTO spdd_his_v_pdd_mp_entidad_pot (
        id_mp_ent_pot,
        id_mp_entidad,
        id_obra_proy_pot,
        version
    ) VALUES (
        icc.id_mp_ent_pot,
        icc.id_mp_entidad,
        icc.id_obra_proy_pot,
        p_version
    );

    END LOOP;

    FOR icc IN c_pdd_mp_ent_pot_anualiza LOOP INSERT INTO spdd_his_v_pdd_ent_pot_anual (
        id_anualiza_pot,
        vigencia,
        recursos,
        id_mp_ent_pot,
        version
    ) VALUES (
        icc.id_anualiza_pot,
        icc.vigencia,
        icc.recursos,
        icc.id_mp_ent_pot,
        p_version
    );

    END LOOP;

    COMMIT;
END;
  GRANT EXECUTE ON "SPDD"."SP_SPDD_HIS_V_PDDCOMPLETO" TO "SPDD_ADMIN"
  GRANT EXECUTE ON "SPDD"."SP_SPDD_HIS_V_PDDCOMPLETO" TO "SPDD_CONSULTA"
