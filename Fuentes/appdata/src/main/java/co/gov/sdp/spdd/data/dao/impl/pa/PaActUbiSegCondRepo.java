package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.GenericSelectDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaActUbiSegCondServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaActUbiSegCondRepo;
import co.gov.sdp.spdd.data.mapper.PaActUbiSegCondMapper;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegCond;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.Tuple;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaActUbiSegCond
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/09/2020
 */
@Service
public class PaActUbiSegCondRepo extends OperacionesBasicasFacade<PaActUbiSegCond, Long> implements IPaActUbiSegCondServiceRepo, Serializable {

    @Autowired
    IPaActUbiSegCondRepo paActUbiSegCondRepository;

    // Mapper de informacion presupuestal
    @Autowired
    PaActUbiSegCondMapper paActUbiSegCondMapper;


    @Override
    public List<PaActUbiSegCond> obtenerPorIdEtGrupo(Long idEtGrupo) {
        return paActUbiSegCondRepository.obtenerPorIdEtGrupo(idEtGrupo);
    }

    @Override
    public GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPob(Long idSegPob) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegCond> lista = paActUbiSegCondRepository.consultarTodosPaActUbiSegCondPorIdSegPob(idSegPob);
        List<PaActUbiSegCondDTO> listaRespuesta = paActUbiSegCondMapper.paActUbiSegCondEntitiesToDTO(lista);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_DESARROLLO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public List<PaActUbiSegCond> consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(Long idSegPob, Long idEtGrupo) {
        return paActUbiSegCondRepository.consultarTodosPaActUbiSegCondPorIdSegPobYIdEtGrupo(idSegPob, idEtGrupo);
    }

    @Override
    public CrudRepository<PaActUbiSegCond, Long> getRepo() {
        return paActUbiSegCondRepository;
    }

    //********************* Junior Bonilla - Savne SAS - Reportes PA CRP*********************
    @PersistenceContext
    transient EntityManager em;

    @Override
    public List<GenericSelectDTO> getCRPSelectPdd() {
        String consulta = "SELECT ID_PLAN_DESARROLLO AS valor, ID_PLAN_DESARROLLO ||' - '||NOMBRE_PLAN as nombre FROM SPDD_PDD sp";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPACRPSelectEntidad() {
        String consulta = "SELECT sre.CODIGO_DISTRITAL as valor, sre.CODIGO_DISTRITAL||' - '||sre.NOMBRE AS nombre "
                + "FROM SPDD_ENTIDAD se "
                + "INNER JOIN SPDD_REPORTE_ENTIDAD sre "
                + "ON sre.CODIGO_DISTRITAL =se.CODIGO_ENTIDAD "
                + "WHERE se.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL') order by valor ";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPACRPGetParameters(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];
        String entidad = sp[1];
        String consulta = "WITH planificacion AS ( SELECT MAX(spap.ID_PLANIFICACION) AS planificacion, "
                + "spapv.CODIGO_ENTIDAD FROM SPDD_PA_AFS_PLANIFICACION spap LEFT JOIN SPDD_PA_AFS_PLAN_VALIDACION spapv   "
                + "ON spap.ID_PLANIFICACION = spapv.ID_PLANIFICACION WHERE spap.ID_PLAN_DESARROLLO = " + pdd + " GROUP BY spapv.CODIGO_ENTIDAD )  "
                + "SELECT spap.ID_LS_PROCESO ||'-'||spap.ID_PLANIFICACION ||'-'|| planificacion.CODIGO_ENTIDAD||'-'|| spap.VIGENCIA AS nombre "
                + "FROM planificacion INNER JOIN SPDD_PA_AFS_PLANIFICACION spap ON spap.ID_PLANIFICACION = planificacion.planificacion  "
                + "INNER JOIN SPDD_ENTIDAD se  ON se.CODIGO_ENTIDAD = planificacion.CODIGO_ENTIDAD   "
                + "WHERE ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PA_AFS_PLANIFICACION_SEGUIMIENTO')  "
                + "AND spap.ID_PLAN_DESARROLLO = " + pdd + " AND planificacion.CODIGO_ENTIDAD = " + entidad
                + "OR( " + entidad + "=0 AND se.ID_LS_CLASIFICACION =(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL')) "
                + "ORDER BY spap.ID_PLANIFICACION DESC";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("nombre").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPACRPSelectProject(String param) {
        String[] sp = param.split("-");
        String id_entidad = sp[0].replace("_", "-");
        String consulta = "SELECT DISTINCT proyecto.CODIGO as valor, proyecto.CODIGO ||' - '||proyecto.NOMBRE AS nombre "
                + " FROM SPDD_BP_PROYECTO_INVERSION proyecto "
                + " INNER JOIN SPDD_ENTIDAD entidad "
                + " ON entidad.CODIGO_ENTIDAD = proyecto.CODIGO_ENTIDAD "
                + " WHERE entidad.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS srnl WHERE "
                + " LLAVE = 'CLASIFICACION_AL') "
                + " AND (entidad.CODIGO_ENTIDAD = " + id_entidad + " OR " + id_entidad + "=0) "
                + " AND proyecto.CODIGO IS NOT NULL "
                + " ORDER BY nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    //*********************Junior Bonilla - Savne SAS - Reportes PA POAI*********************

    @Override
    public List<GenericSelectDTO> getPaPOAISelectAnio(String pdd) {
        String consulta = "SELECT  fpdd.YEAR_INICIO AS valor, fpdd.YEAR_INICIO AS nombre FROM SPDD.SPDD_PDD fpdd WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " UNION "
                + "SELECT fpdd.YEAR_FINAL AS valor, fpdd.YEAR_FINAL AS nombre FROM SPDD.SPDD_PDD fpdd WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectEntidad() {
        String consulta = "SELECT reporte_entidad.CODIGO_DISTRITAL as valor, reporte_entidad.CODIGO_DISTRITAL||' - '||reporte_entidad.NOMBRE AS nombre "
                + " FROM SPDD_ENTIDAD entidad "
                + " INNER JOIN SPDD_REPORTE_ENTIDAD reporte_entidad "
                + " ON reporte_entidad.CODIGO_DISTRITAL =  entidad.CODIGO_ENTIDAD "
                + " order by valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectValidarEntidad(String entidad) {
        String consulta = "SELECT (CASE ID_LS_CLASIFICACION WHEN (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS srnl "
                + " WHERE LLAVE LIKE 'CLASIFICACION_AL') THEN 1 ELSE 0 END) AS ALCALDIA "
                + " FROM SPDD_ENTIDAD se "
                + " WHERE CODIGO_ENTIDAD = " + entidad;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("ALCALDIA").toString();
            String nombre = res.get("ALCALDIA").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectLocalidad() {
        String consulta = "SELECT DISTINCT COD_LOCALIDAD, COD_LOCALIDAD as valor, COD_LOCALIDAD||' - '||NOMBRE AS nombre "
                + " FROM V_LOCALIDADES_EVW"
                + " ORDER BY COD_LOCALIDAD";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectUpz(String localidad) {
        String consulta = "SELECT DISTINCT UPZ, UPZ AS valor "
                + " FROM V_DATOS_UBICACION vista_ubicaciones "
                + " INNER JOIN V_LOCALIDADES_EVW vista_localidades "
                + "	ON vista_localidades.NOMBRE = vista_ubicaciones.LOCALIDAD "
                + " WHERE (vista_ubicaciones.LOCALIDAD = '" + localidad + "' OR '0'= '" + localidad + "' ) "
                + " AND UPZ IS NOT NULL ";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("valor").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectUpr(String localidad) {
        String consulta = "SELECT DISTINCT UPR, UPR AS valor "
                + " FROM V_DATOS_UBICACION vista_ubicaciones "
                + " INNER JOIN V_LOCALIDADES_EVW vista_localidades "
                + " ON vista_localidades.NOMBRE = vista_ubicaciones.LOCALIDAD "
                + " WHERE (vista_ubicaciones.LOCALIDAD = '" + localidad + "' OR '0'= '" + localidad + "') "
                + " AND UPR IS NOT NULL ";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("valor").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectDepartamento() {
        String consulta = "SELECT valor, nombre "
                + " FROM( "
                + " SELECT DISTINCT nombre_linea.COD_DEPARTAMENTO AS valor, nombre_linea.NOM_DEPARTAMENTO AS nombre "
                + " FROM SPDD_GEO_UBICACION_PL_ACT_TX ubicacion_linea, SPDD_UBI_DETALLE_DEPARTAMEN_PL nombre_linea, SPDD_PA_ACT_UBICACION ubicacion "
                + " WHERE ubicacion.ID_PA_UBICACION = ubicacion_linea.COD_ACTIVITY "
                + " AND ubicacion_linea.ID_UBIC_PL_TX =nombre_linea.ID_UBIC_PL_TX "
                + " UNION "
                + " SELECT DISTINCT nombre_poligono.COD_DEPARTAMENTO AS valor, nombre_poligono.NOM_DEPARTAMENTO AS nombre "
                + " FROM SPDD_GEO_UBICACION_PG_ACT_TX ubicacion_poligono, SPDD_UBI_DETALLE_DEPARTAMEN_PG nombre_poligono, SPDD_PA_ACT_UBICACION ubicacion "
                + " WHERE ubicacion.ID_PA_UBICACION = ubicacion_poligono.COD_ACTIVITY "
                + " AND nombre_poligono.ID_UBIC_PG_TX =ubicacion_poligono.ID_UBIC_PG_TX "
                + " UNION "
                + " SELECT DISTINCT nombre_punto.COD_DEPARTAMENTO AS valor,nombre_punto.NOM_DEPARTAMENTO AS nombre "
                + " FROM SPDD_PA_ACT_UBICACION ubicacion, SPDD_GEO_UBICACION_PT_ACT_TX ubicacion_punto, SPDD_UBI_DETALLE_DEPARTAMEN_PT nombre_punto "
                + " WHERE ubicacion.ID_PA_UBICACION = ubicacion_punto.COD_ACTIVITY "
                + " AND ubicacion_punto.ID_UBIC_PT_TX =nombre_punto.ID_UBIC_PT_TX	) "
                + " WHERE valor != 11 ORDER BY nombre";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }


    @Override
    public List<GenericSelectDTO> getPaPOAISelectMunicipio(String departamento) {
        String consulta = "SELECT nombre, valor "
                + " FROM( "
                + " SELECT DISTINCT  "
                + " nombre_linea.NOM_MUNICIPIO AS nombre,  "
                + " nombre_linea.COD_MUNICIPIO AS valor "
                + " FROM SPDD_GEO_UBICACION_PL_ACT_TX ubicacion_linea, SPDD_UBI_DETALLE_DEPARTAMEN_PL nombre_linea, SPDD_PA_ACT_UBICACION ubicacion "
                + " WHERE ubicacion.ID_PA_UBICACION = ubicacion_linea.COD_ACTIVITY AND nombre_linea.COD_DEPARTAMENTO = " + departamento
                + " AND ubicacion_linea.ID_UBIC_PL_TX =nombre_linea.ID_UBIC_PL_TX "
                + " UNION "
                + " SELECT DISTINCT "
                + " nombre_poligono.NOM_MUNICIPIO AS nombre, "
                + " nombre_poligono.COD_MUNICIPIO AS valor "
                + " FROM SPDD_GEO_UBICACION_PG_ACT_TX ubicacion_poligono, SPDD_UBI_DETALLE_DEPARTAMEN_PG nombre_poligono, SPDD_PA_ACT_UBICACION ubicacion "
                + " WHERE ubicacion.ID_PA_UBICACION = ubicacion_poligono.COD_ACTIVITY AND nombre_poligono.COD_DEPARTAMENTO = " + departamento
                + " AND nombre_poligono.ID_UBIC_PG_TX =ubicacion_poligono.ID_UBIC_PG_TX "
                + " UNION "
                + " SELECT DISTINCT "
                + " nombre_punto.NOM_MUNICIPIO AS nombre,  "
                + " nombre_punto.COD_MUNICIPIO AS valor "
                + " FROM SPDD_PA_ACT_UBICACION ubicacion, SPDD_GEO_UBICACION_PT_ACT_TX ubicacion_punto, SPDD_UBI_DETALLE_DEPARTAMEN_PT nombre_punto "
                + " WHERE ubicacion.ID_PA_UBICACION = ubicacion_punto.COD_ACTIVITY AND nombre_punto.COD_DEPARTAMENTO = " + departamento
                + " AND ubicacion_punto.ID_UBIC_PT_TX =nombre_punto.ID_UBIC_PT_TX) "
                + " WHERE nombre IS NOT NULL AND valor IS NOT null "
                + " ORDER BY nombre";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectUbicaciones(String param) {
        String[] sp = param.split("-");
        String departamento = sp[0];
        String municipio = sp[1];
        String consulta = "SELECT ID_UBICACION AS valor FROM "
                + " (SELECT nombre_linea.COD_DEPARTAMENTO AS cod_dpto, ubicacion.ID_PA_UBICACION AS id_ubicacion,  nombre_linea.COD_MUNICIPIO AS cod_municipio "
                + "         FROM SPDD_GEO_UBICACION_PL_ACT_TX ubicacion_linea, SPDD_UBI_DETALLE_DEPARTAMEN_PL nombre_linea, SPDD_PA_ACT_UBICACION ubicacion "
                + "         WHERE ubicacion.ID_PA_UBICACION = ubicacion_linea.COD_ACTIVITY  "
                + "         AND ubicacion_linea.ID_UBIC_PL_TX =nombre_linea.ID_UBIC_PL_TX "
                + "         UNION ALL "
                + "         SELECT nombre_poligono.COD_DEPARTAMENTO AS cod_dpto, ubicacion.ID_PA_UBICACION AS id_ubicacion,  nombre_poligono.COD_MUNICIPIO AS cod_municipio "
                + "         FROM SPDD_GEO_UBICACION_PG_ACT_TX ubicacion_poligono, SPDD_UBI_DETALLE_DEPARTAMEN_PG nombre_poligono, SPDD_PA_ACT_UBICACION ubicacion "
                + "         WHERE ubicacion.ID_PA_UBICACION = ubicacion_poligono.COD_ACTIVITY  "
                + "         AND nombre_poligono.ID_UBIC_PG_TX =ubicacion_poligono.ID_UBIC_PG_TX "
                + "         UNION ALL "
                + "         SELECT nombre_punto.COD_DEPARTAMENTO AS cod_dpto,ubicacion.ID_PA_UBICACION AS id_ubicacion,nombre_punto.COD_MUNICIPIO AS cod_municipio "
                + "         FROM SPDD_PA_ACT_UBICACION ubicacion, SPDD_GEO_UBICACION_PT_ACT_TX ubicacion_punto, SPDD_UBI_DETALLE_DEPARTAMEN_PT nombre_punto  "
                + "         WHERE ubicacion.ID_PA_UBICACION = ubicacion_punto.COD_ACTIVITY  "
                + "         AND ubicacion_punto.ID_UBIC_PT_TX =nombre_punto.ID_UBIC_PT_TX) "
                + " WHERE  cod_dpto = " + departamento
                + " AND (cod_municipio = " + municipio + " OR " + municipio + "=0)";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("valor").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectProyecto(String para) {
        String[] sp = para.split("-");
        String id_entidad = sp[0].replace("_", "-");
        String anio = sp[1];
        String pdd = sp[2];
        String anio_vigencia = sp[3];
        String sector = sp[4];
        String consulta = "SELECT DISTINCT proyecto_inversion.CODIGO, proyecto_inversion.CODIGO||' - '||proyecto_inversion.NOMBRE nombre, "
                + "	proyecto_inversion.ID_PROY_INVERSION as valor "
                + "	FROM SPDD_BP_PROYECTO_INVERSION proyecto_inversion "
                + "	INNER JOIN SPDD_PDD pdd "
                + "	ON pdd.ID_PLAN_DESARROLLO = proyecto_inversion.ID_PLAN_DESARROLLO "
                + "	INNER JOIN SPDD_ENTIDAD entidad "
                + "	ON entidad.CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD "
                + "	INNER JOIN SPDD_REPORTE_ENTIDAD sre "
                + "	ON sre.CODIGO_DISTRITAL = entidad.CODIGO_ENTIDAD "
                + "	WHERE pdd.ID_PLAN_DESARROLLO= " + pdd
                + "	AND (entidad.CODIGO_ENTIDAD = " + id_entidad
                + "	OR " + id_entidad + "=0 "
                + "	OR " + id_entidad + "=-1 AND entidad.ID_LS_CLASIFICACION =(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL') "
                + "	OR " + id_entidad + "=-2 AND entidad.ID_LS_CLASIFICACION <>(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL')) "
                + "	AND proyecto_inversion.VERSION = (SELECT MAX(VERSION) "
                + "								FROM SPDD_BP_PROYECTO_INVERSION "
                + "								WHERE CODIGO = proyecto_inversion.CODIGO "
                + "								AND CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD "
                + "								AND ACTUALIZADO = 0) "
                + "	ORDER BY proyecto_inversion.CODIGO";
        if (!sector.equals("null")) {
            consulta = "SELECT " +
                    "DISTINCT proyecto_inversion.CODIGO, " +
                    "proyecto_inversion.CODIGO || ' - ' || proyecto_inversion.NOMBRE AS nombre, " +
                    "proyecto_inversion.ID_PROY_INVERSION AS valor " +
                    "FROM SPDD_BP_PROYECTO_INVERSION proyecto_inversion " +
                    "INNER JOIN SPDD_PDD pdd ON pdd.ID_PLAN_DESARROLLO = proyecto_inversion.ID_PLAN_DESARROLLO " +
                    "INNER JOIN SPDD_PA_POAI_V_PROYECTO_HIS poai_proyecto ON poai_proyecto.ID_PROY_INVERSION = proyecto_inversion.ID_PROY_INVERSION " +
                    "INNER JOIN SPDD_PA_AFS_PLAN_APERTURA APE ON APE.ID_APERTURA = poai_proyecto.ID_APERTURA " +
                    "INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION  " +
                    "INNER JOIN SPDD_ENTIDAD entidad ON entidad.CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD " +
                    "INNER JOIN SPDD_REPORTE_ENTIDAD sre ON entidad.CODIGO_ENTIDAD = sre.CODIGO_DISTRITAL " +
                    "WHERE pdd.ID_PLAN_DESARROLLO = " + pdd +
                    "AND poai_proyecto.VIGENCIA =  " + anio +
                    "AND PLAN.VIGENCIA = " + anio +
                    "AND (entidad.CODIGO_ENTIDAD = " + id_entidad +
                    "OR " + id_entidad + " = 0 " +
                    "OR(" + id_entidad + " =-1 " +
                    "AND entidad.ID_LS_CLASIFICACION =(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL')) " +
                    "OR(" + id_entidad + " =-2 " +
                    "AND entidad.ID_LS_CLASIFICACION <>(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL'))) " +
                    "AND POAI_PROYECTO.ID_APERTURA = (SELECT MAX(poai_proyecto.ID_APERTURA)  " +
                    "FROM SPDD_BP_PROYECTO_INVERSION proyecto_inversion2 " +
                    "INNER JOIN SPDD_PDD pdd ON pdd.ID_PLAN_DESARROLLO = proyecto_inversion2.ID_PLAN_DESARROLLO " +
                    "INNER JOIN SPDD_PA_POAI_V_PROYECTO_HIS poai_proyecto ON poai_proyecto.ID_PROY_INVERSION = proyecto_inversion2.ID_PROY_INVERSION " +
                    "INNER JOIN SPDD_PA_AFS_PLAN_APERTURA APE ON APE.ID_APERTURA = poai_proyecto.ID_APERTURA " +
                    "INNER JOIN SPDD_PA_AFS_PLANIFICACION PLAN ON PLAN.ID_PLANIFICACION = APE.ID_PLANIFICACION  " +
                    "INNER JOIN SPDD_ENTIDAD entidad ON entidad.CODIGO_ENTIDAD = proyecto_inversion2.CODIGO_ENTIDAD " +
                    "INNER JOIN SPDD_REPORTE_ENTIDAD sre ON entidad.CODIGO_ENTIDAD = sre.CODIGO_DISTRITAL " +
                    "WHERE pdd.ID_PLAN_DESARROLLO = " + pdd +
                    "AND poai_proyecto.VIGENCIA = " + anio +
                    "AND PLAN.VIGENCIA = " + anio +
                    "AND proyecto_inversion.CODIGO = proyecto_inversion2.CODIGO " +
                    "AND proyecto_inversion.CODIGO_ENTIDAD = proyecto_inversion2.CODIGO_ENTIDAD " +
                    "AND proyecto_inversion.ID_PLAN_DESARROLLO = proyecto_inversion2.ID_PLAN_DESARROLLO " +
                    "AND (entidad.CODIGO_ENTIDAD = " + id_entidad +
                    "OR " + id_entidad + " = 0 " +
                    "OR(" + id_entidad + " =-1 " +
                    "AND entidad.ID_LS_CLASIFICACION =(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL')) " +
                    "OR(" + id_entidad + " =-2 " +
                    "AND entidad.ID_LS_CLASIFICACION <>(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL')))) " +
                    "AND (sre.CODIGO_SECTOR = " + sector + " OR " + sector + " = 0) " +
                    "ORDER BY proyecto_inversion.CODIGO";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectSector() {
        String consulta = "SELECT CODIGO_SECTOR as valor, CODIGO_SECTOR||' - '||DESCRIPCION as nombre "
                + " FROM SPDD_REPORTE_SECTOR order by valor ";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectEntidadSec(String sector) {
        String consulta = "SELECT entidad.CODIGO_ENTIDAD as valor, entidad.CODIGO_ENTIDAD||' - '||reporte_entidad.NOMBRE as nombre "
                + " FROM SPDD_ENTIDAD entidad "
                + " INNER JOIN SPDD_REPORTE_ENTIDAD reporte_entidad "
                + " 		ON reporte_entidad.CODIGO_DISTRITAL =  entidad.CODIGO_ENTIDAD "
                + " 	INNER JOIN SPDD_REPORTE_SECTOR sector "
                + " 		ON sector.CODIGO_SECTOR = reporte_entidad.CODIGO_SECTOR "
                + " 	WHERE (sector.CODIGO_SECTOR = " + sector + " OR 0 = " + sector + ") order by valor ";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectNivel1(String para) {
        String[] sp = para.split("-");
        String pdd = sp[0];

        String consulta = "SELECT DISTINCT 'Nivel 1 - '||pdd_pilar.DESCRIPCION AS pilar, "
                + " nombre_pilar.NUMERO ||' - '||nombre_pilar.DENOMINACION AS nombre, "
                + " nombre_pilar.NUMERO AS valor "
                + " FROM SPDD_PDD pdd "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_pilar "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_pilar.ID_PLAN_DESARROLLO "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_pilar "
                + " ON pdd_pilar.ID_PDD_NIVEL = nombre_pilar.ID_PDD_NIVEL "
                + " WHERE pdd.ID_PLAN_DESARROLLO = " + pdd
                + " AND pdd_pilar.COD_NIVEL = 1 ORDER BY nombre_pilar.NUMERO";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString() + "_&_" + res.get("pilar").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaPOAISelectNivel2(String para) {

        String[] sp = para.split("-");
        String pdd = sp[0];
        String nivel1 = sp[1];
        String consulta = "SELECT DISTINCT 'Nivel 2 - '||pdd_programa.DESCRIPCION AS pilar, "
                + " nombre_programa.NUMERO||' - '||nombre_programa.DENOMINACION AS nombre, "
                + " nombre_programa.NUMERO AS valor "
                + " FROM SPDD_PDD pdd  "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_pilar "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_pilar.ID_PLAN_DESARROLLO "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_pilar "
                + " ON pdd_pilar.ID_PDD_NIVEL = nombre_pilar.ID_PDD_NIVEL "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_programa "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_programa.ID_PLAN_DESARROLLO  "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_programa "
                + " ON nombre_pilar.ID_ATRIBUTO  = nombre_programa.ID_ATRIBUTO_PADRE  "
                + " WHERE pdd.ID_PLAN_DESARROLLO =  " + pdd
                + " AND pdd_pilar.COD_NIVEL = 1 "
                + " AND pdd_programa.COD_NIVEL = 2 "
                + " AND (nombre_pilar.NUMERO = " + nivel1 + "OR  " + nivel1 + "=0)"
                + " order by nombre_programa.NUMERO";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString() + "_&_" + res.get("pilar").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    //*********************Junior Bonilla - Savne SAS - Reportes PA IA*********************

    @Override
    public List<GenericSelectDTO> getPaIaSelectVersion(String param) {

        String[] sp = param.split("-");
        String reporte = sp[0];
        String consulta = "SELECT DISTINCT planificacion.ID_LS_PROCESO as valor, argumento.RESULTADO as nombre  "
                + " FROM SPDD_PA_AFS_PLANIFICACION planificacion   "
                + " INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE argumento  "
                + " ON planificacion.ID_LS_PROCESO = argumento.ID_ARGUMENTO   "
                + " WHERE planificacion.ID_LS_PROCESO != (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE='PA_AFS_PLANIFICACION_SEGUIMIENTO')";

        if (reporte.equals("4")) {
            consulta = "SELECT DISTINCT planificacion.ID_LS_PROCESO AS valor, argumento.RESULTADO AS nombre  "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + "  INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE argumento  "
                    + "  ON planificacion.ID_LS_PROCESO = argumento.ID_ARGUMENTO  "
                    + "  WHERE planificacion.ID_LS_PROCESO != (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'PA_AFS_PLANIFICACION_POAI')";
        }

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaIaSelectProyecto(String param) {

        String[] sp = param.split("-");
        String pdd = sp[0];
        String anio = sp[1];
        String entidad = sp[2].replace("_", "-");
        String consulta = "SELECT "
                + " DISTINCT proyecto_inversion.ID_PROY_INVERSION AS valor, proyecto_inversion.codigo||' - '||proyecto_inversion.NOMBRE AS nombre, proyecto_inversion.codigo "
                + " FROM "
                + " SPDD_BP_PROYECTO_INVERSION proyecto_inversion "
                + " INNER JOIN SPDD_ENTIDAD se ON "
                + " se.CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD "
                + " INNER JOIN SPDD_REPORTE_ENTIDAD sre ON "
                + " sre.CODIGO_DISTRITAL = proyecto_inversion.CODIGO_ENTIDAD "
                + " INNER JOIN SPDD_INFORMACION_PRESUPUESTAL info ON info.CODIGO_DISTRITAL = proyecto_inversion.CODIGO_ENTIDAD "
                + " AND info.CODIGO_PROYECTO = proyecto_inversion.CODIGO "
                + " WHERE "
                + " (proyecto_inversion.CODIGO_ENTIDAD = " + entidad + " OR " + entidad + " = 0  "
                + " OR(" + entidad + " =-1 AND se.ID_LS_CLASIFICACION =(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL')) "
                + " OR(" + entidad + " =-2 AND se.ID_LS_CLASIFICACION <>(SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL'))) "
                + " AND proyecto_inversion.ID_PLAN_DESARROLLO = " + pdd
                + " AND info.YEAR = " + anio
                + " AND proyecto_inversion.VERSION = ( "
                + " SELECT    MAX(VERSION)   FROM  SPDD_BP_PROYECTO_INVERSION WHERE "
                + " CODIGO = proyecto_inversion.CODIGO "
                + " AND CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD "
                + " AND ACTUALIZADO = 0) "
                + " ORDER BY proyecto_inversion.codigo";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaIaSelectTipo() {

        String consulta = "SELECT DISTINCT (CASE spi.TIPO "
                + "  WHEN 1 THEN 'Alerta' "
                + "  WHEN 0 THEN 'Inconsistencia' "
                + "  ELSE ' ' END) AS nombre, spi.TIPO as valor "
                + "  FROM SPDD_PA_INCONSISTENCIA_HIS spi";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaIaSelectFecha(String param) {

        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String anio = sp[2];
        String consulta = "";

        if (reporte.equals("1")) {
            String version = sp[3];
            consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION AS valor, planificacion.FECHA_REPORTE,TO_CHAR(planificacion.FECHA_REPORTE,'DD/MM/YYYY')||' '||(CASE WHEN entidad_clasif.ID_LS_CLASIFICACION = (SELECT VALOR FROM   "
                    + "  SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'CLASIFICACION_AL') THEN '(Local)' ELSE  "
                    + "  '(Distrital)' END) AS nombre  "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion  "
                    + "  INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura  "
                    + "  ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION  "
                    + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad  "
                    + "  ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD  "
                    + "  INNER JOIN SPDD_ENTIDAD entidad_clasif  "
                    + "  ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL  "
                    + "  WHERE planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND planificacion.VIGENCIA = " + anio
                    + "  AND planificacion.ID_LS_PROCESO = " + version +
                    " ORDER BY planificacion.FECHA_REPORTE DESC";
        }

        if (reporte.equals("2")) {
            consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION as valor, planificacion.FECHA_REPORTE, TO_CHAR(planificacion.FECHA_REPORTE,'DD/MM/YYYY') ||' '||(CASE  "
                    + "  WHEN entidad.ID_LS_CLASIFICACION = (SELECT VALOR FROM  "
                    + "  SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'CLASIFICACION_AL') THEN '(Local)' ELSE  "
                    + "  '(Distrital)' END) as nombre"
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion  "
                    + "  INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                    + "  				ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                    + "  INNER JOIN SPDD_ENTIDAD entidad "
                    + "  				ON validacion.CODIGO_ENTIDAD = entidad.CODIGO_ENTIDAD  "
                    + "  WHERE planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE  "
                    + "  LLAVE='PA_AFS_PLANIFICACION_SEGUIMIENTO')  "
                    + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND planificacion.VIGENCIA = " + anio +
                    " ORDER BY planificacion.FECHA_REPORTE DESC";
        }

        if (reporte.equals("3")) {
            consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION as valor, planificacion.FECHA_REPORTE, TO_CHAR(planificacion.FECHA_REPORTE,'DD/MM/YYYY') ||' '||(CASE  "
                    + "  WHEN entidad.ID_LS_CLASIFICACION = (SELECT VALOR FROM  "
                    + "  SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'CLASIFICACION_AL') THEN '(Local)' ELSE  "
                    + "  '(Distrital)' END)  as nombre"
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion  "
                    + "  INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                    + "  				ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                    + "  INNER JOIN SPDD_ENTIDAD entidad "
                    + "  				ON validacion.CODIGO_ENTIDAD = entidad.CODIGO_ENTIDAD  "
                    + "  WHERE planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE  "
                    + "  LLAVE='PA_AFS_PLANIFICACION_SEGUIMIENTO')  "
                    + "  AND entidad.ID_LS_CLASIFICACION != (SELECT VALOR FROM  "
                    + "  SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'CLASIFICACION_AL') "
                    + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND planificacion.VIGENCIA = " + anio +
                    " ORDER BY planificacion.FECHA_REPORTE DESC";
        }
        if (reporte.equals("4")) {
            String version = sp[3];
            consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION AS valor, planificacion.FECHA_REPORTE,TO_CHAR(planificacion.FECHA_REPORTE,'DD/MM/YYYY')||' '||(CASE  "
                    + "  WHEN entidad_clasif_valid.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'CLASIFICACION_AL')   "
                    + "  	AND planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'PA_AFS_PLANIFICACION_SEGUIMIENTO')  "
                    + "  	THEN '(Local)' "
                    + "  WHEN planificacion.ID_LS_PROCESO != (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'PA_AFS_PLANIFICACION_SEGUIMIENTO')   "
                    + "  	AND entidad_clasif.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'CLASIFICACION_AL')   "
                    + "  	THEN '(Local)' ELSE '(Distrital)' END) as nombre "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion  "
                    + "  LEFT JOIN SPDD_PA_AFS_PLAN_APERTURA apertura  "
                    + "  ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                    + "  LEFT JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion  "
                    + "  ON planificacion.ID_PLANIFICACION = validacion.ID_PLANIFICACION   "
                    + "  AND planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'PA_AFS_PLANIFICACION_SEGUIMIENTO')  "
                    + "  LEFT JOIN SPDD_REPORTE_ENTIDAD entidad  "
                    + "  ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD  "
                    + "  LEFT JOIN SPDD_REPORTE_ENTIDAD entidad_valid  "
                    + "  ON entidad_valid.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD  "
                    + "  LEFT JOIN SPDD_ENTIDAD entidad_clasif  "
                    + "  ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL  "
                    + "  LEFT JOIN SPDD_ENTIDAD entidad_clasif_valid  "
                    + "  ON entidad_clasif_valid.CODIGO_ENTIDAD = validacion.CODIGO_ENTIDAD "
                    + "  WHERE planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND planificacion.VIGENCIA = " + anio
                    + "  AND planificacion.ID_LS_PROCESO = " + version +
                    " ORDER BY planificacion.FECHA_REPORTE DESC";
        }

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaIaSelectEntidad(String param) {

        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String anio = sp[2];

        String consulta = "";
        if (reporte.equals("1")) {
            String version = sp[3];
            String planificacion = sp[4];
            consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION,apertura.CODIGO_ENTIDAD as valor , apertura.CODIGO_ENTIDAD||' - '||entidad.NOMBRE AS nombre "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + "  INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura "
                    + "  ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                    + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                    + "  ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD "
                    + "  WHERE planificacion.ID_LS_PROCESO != (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE "
                    + "  LLAVE='PA_AFS_PLANIFICACION_SEGUIMIENTO') "
                    + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND planificacion.VIGENCIA = " + anio
                    + "  AND planificacion.ID_LS_PROCESO = " + version
                    + "  AND planificacion.ID_PLANIFICACION = " + planificacion
                    + "  ORDER BY valor";
        }

        if (reporte.equals("2")) {
            String planificacion = sp[3];
            consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION, validacion.CODIGO_ENTIDAD as valor, validacion.CODIGO_ENTIDAD||' - '||reporte_entidad.NOMBRE AS nombre "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + "  INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                    + "  ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                    + "  INNER JOIN SPDD_REPORTE_ENTIDAD reporte_entidad "
                    + "  ON reporte_entidad.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD "
                    + "  INNER JOIN SPDD_ENTIDAD entidad "
                    + "  ON entidad.CODIGO_ENTIDAD = reporte_entidad.CODIGO_DISTRITAL "
                    + "  WHERE planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE "
                    + "  LLAVE='PA_AFS_PLANIFICACION_SEGUIMIENTO') "
                    + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND planificacion.VIGENCIA = " + anio
                    + "  AND planificacion.ID_PLANIFICACION = " + planificacion
                    + "  ORDER BY valor";
        }

        if (reporte.equals("4")) {
            String version = sp[3];
            String planificacion = sp[4];
            consulta = "SELECT DISTINCT (CASE  "
                    + "  WHEN planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'PA_AFS_PLANIFICACION_SEGUIMIENTO') "
                    + "  THEN entidad_valid.CODIGO_DISTRITAL "
                    + "  ELSE entidad.CODIGO_DISTRITAL END) AS valor, "
                    + "  (CASE  "
                    + "  	WHEN planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'PA_AFS_PLANIFICACION_SEGUIMIENTO') "
                    + "  		THEN entidad_valid.CODIGO_DISTRITAL||' - '||entidad_valid.NOMBRE  "
                    + "  	ELSE entidad.CODIGO_DISTRITAL||' - '||entidad.NOMBRE END) AS nombre "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + "  LEFT JOIN SPDD_PA_AFS_PLAN_APERTURA apertura "
                    + "  				ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                    + "  LEFT JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                    + "  				ON planificacion.ID_PLANIFICACION = validacion.ID_PLANIFICACION  "
                    + "  				AND planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'PA_AFS_PLANIFICACION_SEGUIMIENTO') "
                    + "  LEFT JOIN SPDD_REPORTE_ENTIDAD entidad "
                    + "  				ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD "
                    + "  LEFT JOIN SPDD_REPORTE_ENTIDAD entidad_valid "
                    + "  				ON entidad_valid.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD "
                    + "  LEFT JOIN SPDD_ENTIDAD entidad_clasif "
                    + "  				ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL "
                    + "  LEFT JOIN SPDD_ENTIDAD entidad_clasif_valid "
                    + "  				ON entidad_clasif_valid.CODIGO_ENTIDAD = validacion.CODIGO_ENTIDAD "
                    + "  WHERE planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND planificacion.VIGENCIA = " + anio
                    + "  AND planificacion.ID_LS_PROCESO = " + version
                    + "  AND planificacion.ID_PLANIFICACION = " + planificacion
                    + "  ORDER BY valor";
        }

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaIaDateByPlan(String planificacion) {
        String consulta = "SELECT DISTINCT FECHA_INICIO_EAL AS valor, FECHA_FINAL_EAL AS nombre "
                + "  FROM SPDD_PA_AFS_PLANIFICACION spap  "
                + "  WHERE ID_PLANIFICACION = " + planificacion;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    //*********************Junior Bonilla - Savne SAS - Reportes PA CT*********************

    @Override
    public List<GenericSelectDTO> getPaCtSelectProyecto(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String anio = sp[2];
        String entidad = sp[3].replace("_", "-");
        String consulta = "";

        consulta = "SELECT DISTINCT (bpproyecto0_.codigo), bpproyecto0_.ID_PROY_INVERSION as valor, bpproyecto0_.codigo || ' - ' || bpproyecto0_.nombre as nombre"
                + "  from"
                + "  spdd_bp_proyecto_inversion bpproyecto0_ "
                + "  where"
                + "  bpproyecto0_.id_ls_estado= (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'BP_PROY_INV_ESTADO_REGISTRADO') and "
                + "  bpproyecto0_.id_plan_desarrollo= " + pdd
                + "  and bpproyecto0_.codigo_entidad= " + entidad
                + "  AND bpproyecto0_.ACTUALIZADO = 0 "
                + "  AND bpproyecto0_.VERSION = (SELECT MAX(W.VERSION) FROM spdd_bp_proyecto_inversion W WHERE W.CODIGO=bpproyecto0_.CODIGO"
                + "  AND bpproyecto0_.CODIGO_ENTIDAD=W.CODIGO_ENTIDAD AND W.ACTUALIZADO=0 AND W.ID_PLAN_DESARROLLO=bpproyecto0_.ID_PLAN_DESARROLLO)";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCtSelectNivel1(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];

        String consulta = "SELECT DISTINCT 'Nivel 1 - '||pdd_pilar.DESCRIPCION AS pilar, "
                + " nombre_pilar.NUMERO ||' - '||nombre_pilar.DENOMINACION AS nombre, "
                + " nombre_pilar.NUMERO AS valor "
                + " FROM SPDD_PDD pdd "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_pilar "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_pilar.ID_PLAN_DESARROLLO "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_pilar "
                + " ON pdd_pilar.ID_PDD_NIVEL = nombre_pilar.ID_PDD_NIVEL "
                + " WHERE pdd.ID_PLAN_DESARROLLO = " + pdd
                + " AND pdd_pilar.COD_NIVEL = 1"
                + " ORDER BY valor";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString() + "_&_" + res.get("pilar").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCtSelectNivel2(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];
        String nivel1 = sp[1];

        String consulta = "SELECT DISTINCT 'Nivel 2 - '||pdd_programa.DESCRIPCION AS pilar, "
                + " nombre_programa.NUMERO||' - '||nombre_programa.DENOMINACION AS nombre, "
                + " nombre_programa.NUMERO AS valor "
                + " FROM SPDD_PDD pdd  "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_pilar "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_pilar.ID_PLAN_DESARROLLO "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_pilar "
                + " ON pdd_pilar.ID_PDD_NIVEL = nombre_pilar.ID_PDD_NIVEL "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_programa "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_programa.ID_PLAN_DESARROLLO  "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_programa "
                + " ON nombre_pilar.ID_ATRIBUTO  = nombre_programa.ID_ATRIBUTO_PADRE  "
                + " WHERE pdd.ID_PLAN_DESARROLLO = " + pdd
                + " AND pdd_pilar.COD_NIVEL = 1 "
                + " AND pdd_programa.COD_NIVEL = 2 "
                + " AND (nombre_pilar.NUMERO = " + nivel1 + " OR " + nivel1 + "=0)  "
                + " order by nombre_programa.NUMERO";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString() + "_&_" + res.get("pilar").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCtSelectNivel3(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String nivel1 = sp[2];
        String nivel2 = sp[3];
        String consulta = "";

        consulta = "SELECT DISTINCT fnivel.ID_PLAN_DESARROLLO, "
                + "  (CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE 'Nivel 3 - '||fnivel3.DESCRIPCION END) AS NIVEL3, "
                + "  (CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION "
                + "  END) AS SUB_NIVEL3, "
                + "  fatri3.NUMERO AS COD_SUBNIVEL3 "
                + "  FROM SPDD_PDD_NIVEL fnivel "
                + "  INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + "  LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                + "  LEFT JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                + "  LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                + "  LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL "
                + "  LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                + "  WHERE fnivel.ID_PLAN_DESARROLLO = " + pdd
                + "  AND (fatri1.NUMERO = " + nivel1 + " OR " + nivel1 + "=0) "
                + "  AND (fatri2.NUMERO = " + nivel2 + " OR " + nivel2 + "=0) "
                + "  AND fatri3.NUMERO IS NOT NULL  "
                + "  ORDER BY fatri3.NUMERO";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("COD_SUBNIVEL3").toString();
            String nombre = res.get("SUB_NIVEL3").toString() + "_&_" + res.get("NIVEL3").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCtSelectnivelsPdd(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String consulta = "";

        consulta = "SELECT count(*) as total"
                + "  FROM SPDD_PDD_NIVEL pdd_nivel "
                + "  WHERE COD_NIVEL = 3 "
                + "  AND ID_PLAN_DESARROLLO = " + pdd;

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("total").toString();
            String nombre = res.get("total").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }
    //*********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de inversion*********************

    @Override
    public List<GenericSelectDTO> getPaUISelectEntidad(String param) {
        String[] sp = param.split("-");
        String historico = sp[0];
        String pdd = sp[1];
        String upr = sp[2];
        String upz = sp[3];
        String localidad = sp[4];
        String depmuni = sp[5];
        String consulta = "";

        if (!historico.equals("si")) {
            consulta = "SELECT DISTINCT PROY.CODIGO_ENTIDAD AS valor, (PROY.CODIGO_ENTIDAD ||' - '|| sre.NOMBRE) AS nombre FROM V_DATOS_UBICACION vdu "
                    + " INNER JOIN SPDD_PA_ACT_UBICACION UBI ON UBI.ID_PA_UBICACION = vdu.ID_PA_UBICACION "
                    + " INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA PAACT ON PAACT.ID_PA_ACTIVIDAD = UBI.ID_PA_ACTIVIDAD "
                    + " INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD ACT ON ACT.ID_ACTIVIDAD = PAACT.ID_ACTIVIDAD "
                    + " INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PRO ON PRO.ID_PRODUCTO = ACT.ID_PRODUCTO "
                    + " INNER JOIN SPDD_BP_PROY_INV_META_PLAN META ON META.ID_PROY_META_PLAN = PRO.ID_PROY_META_PLAN "
                    + " INNER JOIN SPDD_BP_PROY_INV_ESPECIF OBJ ON OBJ.ID_PROY_OBJ_ESPECIF = META.ID_PROY_OBJ_ESPECIF "
                    + " INNER JOIN SPDD_BP_PROYECTO_INVERSION PROY ON PROY.ID_PROY_INVERSION = OBJ.ID_PROY_INVERSION "
                    + " INNER JOIN SPDD_REPORTE_ENTIDAD sre ON sre.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD  "
                    + " WHERE PROY.ID_PLAN_DESARROLLO = " + pdd
                    + "     AND (vdu.DEP_MUNI='" + depmuni + "' OR '0/0'='" + depmuni + "') "
                    + "     AND (vdu.UPR='" + upr + "' OR '0'='" + upr + "') "
                    + "     AND (vdu.UPZ='" + upz + "' OR '0'='" + upz + "') "
                    + "     AND (vdu.LOCALIDAD ='" + localidad + "' OR '0'='" + localidad + "') "
                    + " ORDER BY valor";
        } else {
            consulta = " SELECT DISTINCT PROY.CODIGO_ENTIDAD AS valor, (PROY.CODIGO_ENTIDAD ||' - '|| sre.NOMBRE) AS nombre FROM V_DATOS_UBICACION vdu "
                    + " INNER JOIN SPDD_PA_ACT_UBICACION_HIS UBI ON UBI.ID_PA_UBICACION = vdu.ID_PA_UBICACION "
                    + " INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS PAACT ON PAACT.ID_PA_ACTIVIDAD = UBI.ID_PA_ACTIVIDAD AND PAACT.VERSION = UBI.VERSION  "
                    + " INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD ACT ON ACT.ID_ACTIVIDAD = PAACT.ID_ACTIVIDAD "
                    + " INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PRO ON PRO.ID_PRODUCTO = ACT.ID_PRODUCTO "
                    + " INNER JOIN SPDD_BP_PROY_INV_META_PLAN META ON META.ID_PROY_META_PLAN = PRO.ID_PROY_META_PLAN "
                    + " INNER JOIN SPDD_BP_PROY_INV_ESPECIF OBJ ON OBJ.ID_PROY_OBJ_ESPECIF = META.ID_PROY_OBJ_ESPECIF "
                    + " INNER JOIN SPDD_BP_PROYECTO_INVERSION PROY ON PROY.ID_PROY_INVERSION = OBJ.ID_PROY_INVERSION "
                    + " INNER JOIN SPDD_REPORTE_ENTIDAD sre ON sre.CODIGO_DISTRITAL = PROY.CODIGO_ENTIDAD  "
                    + " WHERE PROY.ID_PLAN_DESARROLLO = " + pdd
                    + "     AND (vdu.DEP_MUNI='" + depmuni + "' OR '0/0'='" + depmuni + "') "
                    + "     AND (vdu.UPR='" + upr + "' OR '0'='" + upr + "') "
                    + "     AND (vdu.UPZ='" + upz + "' OR '0'='" + upz + "') "
                    + "     AND (vdu.LOCALIDAD ='" + localidad + "' OR '0'='" + localidad + "') "
                    + " ORDER BY valor";
        }


        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUISelectProyecto(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String anio = sp[2];
        String entidad = sp[3].replace("_", "-");
        String consulta = "";

        consulta = " SELECT "
                + " DISTINCT proyecto_inversion.ID_PROY_INVERSION AS valor, proyecto_inversion.codigo||' - '||proyecto_inversion.NOMBRE AS nombre "
                + " FROM "
                + "     SPDD_BP_PROYECTO_INVERSION proyecto_inversion "
                + " INNER JOIN SPDD_ENTIDAD se ON "
                + "     se.CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD "
                + " INNER JOIN SPDD_REPORTE_ENTIDAD sre ON"
                + " sre.CODIGO_DISTRITAL = proyecto_inversion.CODIGO_ENTIDAD"
                + " INNER JOIN SPDD_INFORMACION_PRESUPUESTAL info ON info.CODIGO_DISTRITAL = proyecto_inversion.CODIGO_ENTIDAD AND info.CODIGO_PROYECTO = proyecto_inversion.CODIGO"
                + " WHERE"
                + " (proyecto_inversion.CODIGO_ENTIDAD = " + entidad + " or 0=" + entidad + " )"
                + " AND proyecto_inversion.ID_PLAN_DESARROLLO = " + pdd
                + " AND info.YEAR = " + anio
                + " AND proyecto_inversion.VERSION = (SELECT  MAX(VERSION) FROM SPDD_BP_PROYECTO_INVERSION WHERE CODIGO = proyecto_inversion.CODIGO "
                + " AND CODIGO_ENTIDAD = proyecto_inversion.CODIGO_ENTIDAD "
                + " AND ACTUALIZADO = 0)";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUISelectMetas(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String nivel1 = sp[2];
        String nivel2 = sp[3];
        String nivel3 = sp[4];
        String nivel4 = sp[5];
        String nivel5 = sp[6];
        String nivel6 = sp[7];
        String nivel7 = sp[8];
        String consulta = "";

        consulta = "SELECT DISTINCT meta_producto.ID_META_PRODUCTO AS valor, (meta_producto.ID_META_PRODUCTO||' - '|| "
                + " (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = meta_producto.ID_LS_VERBO)||' '||meta_producto.MAGNITUD||' '|| "
                + " (SELECT RESULTADO FROM SPDD_ARGUMENTO_LISTA_SIMPLE WHERE ID_ARGUMENTO = meta_producto.ID_LS_UNIDAD_MEDIDA)||' '||meta_producto.COMPLEMENTO) AS nombre "
                + " FROM  "
                + " (SELECT fnivel.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS COD_NIVEL, "
                + " fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1  ,  "
                + " fatri1.NUMERO AS COD_SUBNIVEL1, "
                + " (CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2, fatri2.ID_ATRIBUTO AS ID_SUBNIVEL2, "
                + " (CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2,  "
                + " fatri2.NUMERO AS COD_SUBNIVEL2, "
                + " (CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS NIVEL3,  "
                + " (CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, fatri3.NUMERO AS COD_SUBNIVEL3, "
                + " (CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS NIVEL4,  "
                + " (CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, fatri4.NUMERO AS COD_SUBNIVEL4, "
                + " (CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5,  "
                + " (CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, fatri5.NUMERO AS COD_SUBNIVEL5, "
                + " (CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6,  "
                + " (CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, fatri6.NUMERO AS COD_SUBNIVEL6, "
                + " (CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7,  "
                + " (CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7, fatri7.NUMERO AS COD_SUBNIVEL7 "
                + " FROM SPDD_PDD_NIVEL fnivel "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE  "
                + " INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL  "
                + " WHERE fnivel.ID_PLAN_DESARROLLO = " + pdd + ") PDD_NIVELES, "
                + " (SELECT PDL.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS COD_NIVEL, "
                + " fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1  ,  "
                + " fatri1.NUMERO AS COD_SUBNIVEL_1, "
                + " (CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2,  "
                + " (CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2,  "
                + " fatri2.NUMERO AS COD_SUBNIVEL2, "
                + " fatri2.ID_ATRIBUTO AS ID_SUBNIVEL2, "
                + " (CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS NIVEL3, "
                + " (CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, "
                + " (CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS NIVEL4, "
                + " (CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4,"
                + " (CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5, "
                + " (CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, "
                + " (CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6, "
                + " (CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, "
                + " (CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7, "
                + " (CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7"
                + " FROM SPDD_PDL_NIVEL fnivel"
                + " INNER JOIN SPDD_PDL PDL ON PDL.ID_PLAN_LOCAL = fnivel.ID_PLAN_LOCAL"
                + " INNER JOIN SPDD_PDD PDD ON PDD.ID_PLAN_DESARROLLO = PDL.ID_PLAN_DESARROLLO  "
                + " INNER JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDL_NIVEL = fatri1.ID_PDL_NIVEL "
                + " INNER JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE  "
                + " INNER JOIN SPDD_PDL_NIVEL fnivel2 ON fatri2.ID_PDL_NIVEL = fnivel2.ID_PDL_NIVEL  "
                + " LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE "
                + " LEFT JOIN SPDD_PDL_NIVEL fnivel3 ON fatri3.ID_PDL_NIVEL = fnivel3.ID_PDL_NIVEL "
                + " LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE "
                + " LEFT JOIN SPDD_PDL_NIVEL fnivel4 ON fatri4.ID_PDL_NIVEL = fnivel4.ID_PDL_NIVEL  "
                + " LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDL_NIVEL fnivel5 ON fatri5.ID_PDL_NIVEL = fnivel5.ID_PDL_NIVEL  "
                + " LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDL_NIVEL fnivel6 ON fatri6.ID_PDL_NIVEL = fnivel6.ID_PDL_NIVEL  "
                + " LEFT JOIN SPDD_PDL_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDL_NIVEL fnivel7 ON fatri7.ID_PDL_NIVEL = fnivel7.ID_PDL_NIVEL ) PDL_NIVELES, "
                + " SPDD_PDD pdd "
                + " INNER JOIN SPDD_BP_PROYECTO_INVERSION proyecto_inversion "
                + " ON proyecto_inversion.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO  AND pdd.ID_PLAN_DESARROLLO = "+ pdd
                + " INNER JOIN" +
                "(SELECT CODIGO, CODIGO_ENTIDAD, MAX(VERSION), ID_PLAN_DESARROLLO " +
                "FROM SPDD_BP_PROYECTO_INVERSION " +
                "WHERE ACTUALIZADO = 0 " +
                "GROUP BY CODIGO, CODIGO_ENTIDAD, ID_PLAN_DESARROLLO) MAX_VERSION " +
                "ON MAX_VERSION.CODIGO=PROYECTO_INVERSION.CODIGO AND MAX_VERSION.CODIGO_ENTIDAD = PROYECTO_INVERSION.CODIGO_ENTIDAD " +
                "AND MAX_VERSION.ID_PLAN_DESARROLLO = PROYECTO_INVERSION.ID_PLAN_DESARROLLO" +
                " LEFT JOIN SPDD_BP_PROY_INV_ATRIB_PDL proy_atrib_pdl   "
                + " ON proyecto_inversion.ID_PROY_INVERSION = proy_atrib_pdl.ID_PROY_INVERSION  "
                + " LEFT JOIN SPDD_BP_PROY_INV_ATRIB_PDD proy_atrib_pdd "
                + " ON proyecto_inversion.ID_PROY_INVERSION = proy_atrib_pdd.ID_PROY_INVERSION "
                + " INNER JOIN SPDD_BP_PROY_INV_ESPECIF proyecto_objetivo_especifico "
                + " ON proyecto_objetivo_especifico.ID_PROY_INVERSION = proyecto_inversion.ID_PROY_INVERSION  "
                + " INNER JOIN SPDD_BP_PROY_INV_META_PLAN meta_plan "
                + " ON meta_plan.ID_PROY_OBJ_ESPECIF = proyecto_objetivo_especifico.ID_PROY_OBJ_ESPECIF  "
                + " INNER JOIN SPDD_PDD_META_PRODUCTO meta_producto "
                + " ON meta_producto.ID_META_PRODUCTO = meta_plan.ID_META_PRODUCTO "
                + " WHERE PDD_NIVELES.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO   "
                + " AND PDL_NIVELES.ID_PLAN_DESARROLLO = pdd.ID_PLAN_DESARROLLO "
                + " AND (PDD_NIVELES.ID_SUBNIVEL2 = proy_atrib_pdd.ID_ATRIBUTO  "
                + " OR (proy_atrib_pdl.ID_ATRIBUTO = PDL_NIVELES.ID_SUBNIVEL2 AND PDD_NIVELES.COD_SUBNIVEL2 = PDL_NIVELES.COD_SUBNIVEL2)) "
                + " AND (PDD_NIVELES.COD_SUBNIVEL1 = " + nivel1 + " OR 0 = " + nivel1 + ") "
                + " AND (PDD_NIVELES.COD_SUBNIVEL2 = " + nivel2 + " OR 0 = " + nivel2 + ") "
                + " AND (PDD_NIVELES.COD_SUBNIVEL3 = " + nivel3 + " OR 0 = " + nivel3 + ") "
                + " AND (PDD_NIVELES.COD_SUBNIVEL4 = " + nivel4 + " OR 0 = " + nivel4 + ") "
                + " AND (PDD_NIVELES.COD_SUBNIVEL5 = " + nivel5 + " OR 0 = " + nivel5 + ") "
                + " AND (PDD_NIVELES.COD_SUBNIVEL6 = " + nivel6 + " OR 0 = " + nivel6 + ") "
                + " AND (PDD_NIVELES.COD_SUBNIVEL7 = " + nivel7 + " OR 0 = " + nivel7 + ") "
                + " ORDER BY valor";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUISelectNivel3(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];
        String nivel2 = sp[1];
        String consulta = "";

        consulta = "SELECT DISTINCT 'Nivel 3 - '||NIVEL3 as NIVEL3, SUB_NIVEL3, COD_SUBNIVEL3 "
                + " FROM  "
                + " (SELECT fnivel.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS COD_NIVEL, "
                + " fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1  ,  "
                + " fatri1.NUMERO AS COD_SUBNIVEL1, "
                + " (CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2,  "
                + " (CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2,  "
                + " fatri2.NUMERO AS COD_SUBNIVEL2, "
                + " (CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS NIVEL3,  "
                + " (CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, fatri3.NUMERO AS COD_SUBNIVEL3, "
                + " (CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS NIVEL4,  "
                + " (CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, fatri4.NUMERO AS COD_SUBNIVEL4, "
                + " (CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5,  "
                + " (CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, fatri5.NUMERO AS COD_SUBNIVEL5, "
                + " (CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6,  "
                + " (CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, fatri6.NUMERO AS COD_SUBNIVEL6, "
                + " (CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7,  "
                + " (CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7, fatri7.NUMERO AS COD_SUBNIVEL7 "
                + " FROM SPDD_PDD_NIVEL fnivel "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL  "
                + " WHERE fnivel.ID_PLAN_DESARROLLO = " + pdd + ")"
                + " WHERE (COD_SUBNIVEL2 = " + nivel2 + " OR " + nivel2 + "=0) "
                + " AND COD_SUBNIVEL3 IS NOT NULL"
                + " ORDER BY COD_SUBNIVEL3";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("COD_SUBNIVEL3").toString();
            String nombre = res.get("SUB_NIVEL3").toString() + "_&_" + res.get("NIVEL3").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUISelectNivel4(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];
        String nivel3 = sp[1];
        String consulta = "";

        consulta = "SELECT DISTINCT 'Nivel 4 - '||NIVEL4 as NIVEL4, SUB_NIVEL4, COD_SUBNIVEL4 "
                + " FROM  "
                + " (SELECT fnivel.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS COD_NIVEL, "
                + " fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1  ,  "
                + " fatri1.NUMERO AS COD_SUBNIVEL1, "
                + " (CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2,  "
                + " (CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2,  "
                + " fatri2.NUMERO AS COD_SUBNIVEL2, "
                + " (CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS NIVEL3,  "
                + " (CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, fatri3.NUMERO AS COD_SUBNIVEL3, "
                + " (CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS NIVEL4,  "
                + " (CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, fatri4.NUMERO AS COD_SUBNIVEL4, "
                + " (CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5,  "
                + " (CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, fatri5.NUMERO AS COD_SUBNIVEL5, "
                + " (CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6,  "
                + " (CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, fatri6.NUMERO AS COD_SUBNIVEL6, "
                + " (CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7,  "
                + " (CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7, fatri7.NUMERO AS COD_SUBNIVEL7 "
                + " FROM SPDD_PDD_NIVEL fnivel "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL  "
                + " WHERE fnivel.ID_PLAN_DESARROLLO = " + pdd + ")"
                + " WHERE (COD_SUBNIVEL3 = " + nivel3 + " OR " + nivel3 + "=0) "
                + " AND COD_SUBNIVEL4 IS NOT NULL"
                + " ORDER BY COD_SUBNIVEL4";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("COD_SUBNIVEL4").toString();
            String nombre = res.get("SUB_NIVEL4").toString() + "_&_" + res.get("NIVEL4").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUISelectNivel5(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];
        String nivel4 = sp[1];
        String consulta = "";

        consulta = "SELECT DISTINCT 'Nivel 5 - '||NIVEL5 as NIVEL5, SUB_NIVEL5, COD_SUBNIVEL5 "
                + " FROM  "
                + " (SELECT fnivel.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS COD_NIVEL, "
                + " fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1  ,  "
                + " fatri1.NUMERO AS COD_SUBNIVEL1, "
                + " (CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2,  "
                + " (CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2,  "
                + " fatri2.NUMERO AS COD_SUBNIVEL2, "
                + " (CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS NIVEL3,  "
                + " (CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, fatri3.NUMERO AS COD_SUBNIVEL3, "
                + " (CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS NIVEL4,  "
                + " (CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, fatri4.NUMERO AS COD_SUBNIVEL4, "
                + " (CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5,  "
                + " (CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, fatri5.NUMERO AS COD_SUBNIVEL5, "
                + " (CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6,  "
                + " (CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, fatri6.NUMERO AS COD_SUBNIVEL6, "
                + " (CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7,  "
                + " (CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7, fatri7.NUMERO AS COD_SUBNIVEL7 "
                + " FROM SPDD_PDD_NIVEL fnivel "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL  "
                + " WHERE fnivel.ID_PLAN_DESARROLLO = " + pdd + ")"
                + " WHERE (COD_SUBNIVEL4 = " + nivel4 + " OR " + nivel4 + "=0) "
                + " AND COD_SUBNIVEL5 IS NOT NULL"
                + " ORDER BY COD_SUBNIVEL5";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("COD_SUBNIVEL5").toString();
            String nombre = res.get("SUB_NIVEL5").toString() + "_&_" + res.get("NIVEL5").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUISelectNivel6(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];
        String nivel5 = sp[1];
        String consulta = "";

        consulta = "SELECT DISTINCT 'Nivel 6 - '||NIVEL6 as NIVEL6, SUB_NIVEL6, COD_SUBNIVEL6 "
                + " FROM  "
                + " (SELECT fnivel.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS COD_NIVEL, "
                + " fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1  ,  "
                + " fatri1.NUMERO AS COD_SUBNIVEL1, "
                + " (CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2,  "
                + " (CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2,  "
                + " fatri2.NUMERO AS COD_SUBNIVEL2, "
                + " (CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS NIVEL3,  "
                + " (CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, fatri3.NUMERO AS COD_SUBNIVEL3, "
                + " (CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS NIVEL4,  "
                + " (CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, fatri4.NUMERO AS COD_SUBNIVEL4, "
                + " (CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5,  "
                + " (CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, fatri5.NUMERO AS COD_SUBNIVEL5, "
                + " (CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6,  "
                + " (CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, fatri6.NUMERO AS COD_SUBNIVEL6, "
                + " (CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7,  "
                + " (CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7, fatri7.NUMERO AS COD_SUBNIVEL7 "
                + " FROM SPDD_PDD_NIVEL fnivel "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL  "
                + " WHERE fnivel.ID_PLAN_DESARROLLO = " + pdd + ")"
                + " WHERE (COD_SUBNIVEL5 = " + nivel5 + " OR " + nivel5 + "=0) "
                + " AND COD_SUBNIVEL6 IS NOT NULL"
                + " ORDER BY COD_SUBNIVEL6";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("COD_SUBNIVEL6").toString();
            String nombre = res.get("SUB_NIVEL6").toString() + "_&_" + res.get("NIVEL6").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUISelectNivel7(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[0];
        String nivel6 = sp[1];
        String consulta = "";

        consulta = "SELECT DISTINCT 'Nivel 7 - '||NIVEL7 as NIVEL7, SUB_NIVEL7, COD_SUBNIVEL7"
                + " FROM  "
                + " (SELECT fnivel.ID_PLAN_DESARROLLO, fnivel.DESCRIPCION AS NIVEL1, fnivel.COD_NIVEL AS COD_NIVEL, "
                + " fatri1.NUMERO||' - '||fatri1.DENOMINACION AS SUB_NIVEL1  ,  "
                + " fatri1.NUMERO AS COD_SUBNIVEL1, "
                + " (CASE WHEN fnivel2.DESCRIPCION IS NULL THEN '' ELSE fnivel2.DESCRIPCION END) AS NIVEL2,  "
                + " (CASE WHEN fatri2.DENOMINACION IS NULL THEN '' ELSE fatri2.NUMERO||' - '||fatri2.DENOMINACION END) AS SUB_NIVEL2,  "
                + " fatri2.NUMERO AS COD_SUBNIVEL2, "
                + " (CASE WHEN fnivel3.DESCRIPCION IS NULL THEN '' ELSE fnivel3.DESCRIPCION END) AS NIVEL3,  "
                + " (CASE WHEN fatri3.DENOMINACION IS NULL THEN '' ELSE fatri3.NUMERO||' - '||fatri3.DENOMINACION END) AS SUB_NIVEL3, fatri3.NUMERO AS COD_SUBNIVEL3, "
                + " (CASE WHEN fnivel4.DESCRIPCION IS NULL THEN '' ELSE fnivel4.DESCRIPCION END) AS NIVEL4,  "
                + " (CASE WHEN fatri4.DENOMINACION IS NULL THEN '' ELSE fatri4.NUMERO||' - '||fatri4.DENOMINACION END) AS SUB_NIVEL4, fatri4.NUMERO AS COD_SUBNIVEL4, "
                + " (CASE WHEN fnivel5.DESCRIPCION IS NULL THEN '' ELSE fnivel5.DESCRIPCION END) AS NIVEL5,  "
                + " (CASE WHEN fatri5.DENOMINACION IS NULL THEN '' ELSE fatri5.NUMERO||' - '||fatri5.DENOMINACION END) AS SUB_NIVEL5, fatri5.NUMERO AS COD_SUBNIVEL5, "
                + " (CASE WHEN fnivel6.DESCRIPCION IS NULL THEN '' ELSE fnivel6.DESCRIPCION END) AS NIVEL6,  "
                + " (CASE WHEN fatri6.DENOMINACION IS NULL THEN '' ELSE fatri6.NUMERO||' - '||fatri6.DENOMINACION END) AS SUB_NIVEL6, fatri6.NUMERO AS COD_SUBNIVEL6, "
                + " (CASE WHEN fnivel7.DESCRIPCION IS NULL THEN '' ELSE fnivel7.DESCRIPCION END) AS NIVEL7,  "
                + " (CASE WHEN fatri7.DENOMINACION IS NULL THEN '' ELSE fatri7.NUMERO||' - '||fatri7.DENOMINACION END) AS SUB_NIVEL7, fatri7.NUMERO AS COD_SUBNIVEL7 "
                + " FROM SPDD_PDD_NIVEL fnivel "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri3 ON fatri2.ID_ATRIBUTO = fatri3.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel3 ON fatri3.ID_PDD_NIVEL = fnivel3.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri4 ON fatri3.ID_ATRIBUTO = fatri4.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel4 ON fatri4.ID_PDD_NIVEL = fnivel4.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri5 ON fatri4.ID_ATRIBUTO = fatri5.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel5 ON fatri5.ID_PDD_NIVEL = fnivel5.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri6 ON fatri5.ID_ATRIBUTO = fatri6.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel6 ON fatri6.ID_PDD_NIVEL = fnivel6.ID_PDD_NIVEL  "
                + " LEFT JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri7 ON fatri6.ID_ATRIBUTO = fatri7.ID_ATRIBUTO_PADRE  "
                + " LEFT JOIN SPDD_PDD_NIVEL fnivel7 ON fatri7.ID_PDD_NIVEL = fnivel7.ID_PDD_NIVEL  "
                + " WHERE fnivel.ID_PLAN_DESARROLLO = " + pdd + ")"
                + " WHERE (COD_SUBNIVEL6 = " + nivel6 + " OR " + nivel6 + "=0) "
                + " AND COD_SUBNIVEL7 IS NOT NULL"
                + " ORDER BY COD_SUBNIVEL7";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("COD_SUBNIVEL7").toString();
            String nombre = res.get("SUB_NIVEL7").toString() + "_&_" + res.get("NIVEL7").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }
    //*********************Junior Bonilla - Savne SAS - Reportes PA Componente de gestion*********************

    @Override
    public List<GenericSelectDTO> getPaCgSelectVersion(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String anio = sp[2];
        String consulta = "";

        consulta = "SELECT DISTINCT planificacion.ID_LS_PROCESO AS valor, argumento.RESULTADO AS nombre "
                + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                + "  INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE argumento "
                + "  ON planificacion.ID_LS_PROCESO = argumento.ID_ARGUMENTO "
                + "  WHERE planificacion.ID_LS_PROCESO != (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE "
                + "  LLAVE = 'PA_AFS_PLANIFICACION_POAI') "
                + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ")";
        if (reporte.equals("7") || reporte.equals("8")) {
            consulta = "SELECT DISTINCT planificacion.ID_LS_PROCESO as valor, argumento.RESULTADO as nombre "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + "  INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE argumento "
                    + "  ON planificacion.ID_LS_PROCESO = argumento.ID_ARGUMENTO "
                    + "  WHERE planificacion.ID_LS_PROCESO IN ((SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS "
                    + "  WHERE LLAVE IN ('PA_AFS_PLANIFICACION_ACTUALIZACION','PA_AFS_PLANIFICACION_SEGUIMIENTO'))) "
                    + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ")";
        } else if (reporte.equals("9")) {
            consulta = "SELECT DISTINCT planificacion.ID_LS_PROCESO as valor, argumento.RESULTADO as nombre "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + "  INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE argumento "
                    + "  ON planificacion.ID_LS_PROCESO = argumento.ID_ARGUMENTO "
                    + "  WHERE planificacion.ID_LS_PROCESO IN ((SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS "
                    + "  WHERE LLAVE IN ('PA_AFS_PLANIFICACION_SEGUIMIENTO'))) "
                    + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ")";
        }


        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCgSelectFecha(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String anio = sp[2];
        String version = sp[3];
        String consulta = "";
        String versionSeguimientoReglaNegocio = sp[4];
        String versionActualizacionReglaNegocio = sp[5];

        consulta = " SELECT valor, nombre "
                + " FROM ("
                + "  SELECT DISTINCT planificacion.ID_PLANIFICACION AS valor, TO_CHAR(planificacion.FECHA_REPORTE,'DD/MM/YYYY') ||' '||(CASE WHEN "
                + "  entidad_clasif.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE "
                + "  LLAVE = 'CLASIFICACION_AL') THEN '(Local)' ELSE '(Distrital)' END) AS nombre, "
                + "  planificacion.FECHA_REPORTE "
                + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                + "  INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura "
                + "  ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                + "  ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD "
                + "  INNER JOIN SPDD_ENTIDAD entidad_clasif "
                + "  ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL "
                + "  WHERE planificacion.ID_LS_PROCESO != (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE "
                + "  LLAVE='PA_AFS_PLANIFICACION_POAI') "
                + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ")"
                + "  AND planificacion.ID_LS_PROCESO =  " + version +")"
                + "  ORDER BY FECHA_REPORTE DESC ";

        if (version.equals(versionSeguimientoReglaNegocio)) {
            consulta =  " SELECT valor, nombre "
                    + " FROM (  "
                    + "  SELECT DISTINCT planificacion.ID_PLANIFICACION AS valor, "
                    + "  TO_CHAR(planificacion.FECHA_REPORTE,'DD/MM/YYYY') ||' '||(CASE WHEN entidad_clasif.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE = 'CLASIFICACION_AL') "
                    + "  THEN '(Local)' ELSE '(Distrital)' END) AS nombre, "
                    + "  planificacion.FECHA_REPORTE "
                    + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + "  INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                    + "  ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION  "
                    + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                    + "  ON entidad.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD  "
                    + "  INNER JOIN SPDD_ENTIDAD entidad_clasif "
                    + "  ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL  "
                    + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                    + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + "))"
                    + "  ORDER BY FECHA_REPORTE DESC ";
        }

        if (reporte.equals("7") || reporte.equals("8") || reporte.equals("9")) {
            if (version.equals(versionActualizacionReglaNegocio)) {
                consulta = " SELECT valor, nombre "
                        + " FROM ( "
                        + "  SELECT DISTINCT planificacion.ID_PLANIFICACION as valor, TO_CHAR(planificacion.FECHA_REPORTE,'DD/MM/YYYY') as nombre  "
                        + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion,  "
                        + "  planificacion.FECHA_REPORTE "
                        + "  INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura  "
                        + "  ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION  "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad  "
                        + "  ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD  "
                        + "  INNER JOIN SPDD_ENTIDAD entidad_clasif  "
                        + "  ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL  "
                        + "  WHERE planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE  "
                        + "  LLAVE='PA_AFS_PLANIFICACION_ACTUALIZACION')  "
                        + "  AND entidad_clasif.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS  "
                        + "  WHERE LLAVE LIKE 'CLASIFICACION_AL')  "
                        + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                        + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + "))"
                        + "  ORDER BY FECHA_REPORTE DESC ";
            } else if (version.equals(versionSeguimientoReglaNegocio)) {
                consulta = " SELECT valor, nombre "
                        + " FROM ("
                        + "  SELECT DISTINCT planificacion.ID_PLANIFICACION as valor, "
                        + "  TO_CHAR(planificacion.FECHA_REPORTE,'DD/MM/YYYY') as nombre, "
                        + "  planificacion.FECHA_REPORTE "
                        + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                        + "  INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                        + "  ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                        + "  ON entidad.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD "
                        + "  INNER JOIN SPDD_ENTIDAD entidad_clasif "
                        + "  ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL "
                        + "  WHERE planificacion.ID_PLAN_DESARROLLO = " + pdd
                        + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ")"
                        + "  AND entidad_clasif.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS "
                        + "  WHERE LLAVE = 'CLASIFICACION_AL')) "
                        + "  ORDER BY FECHA_REPORTE DESC ";
            }
        }


        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCgSelectEntidad(String param) {
        String[] sp = param.split("-");
        String versionSeguimientoReglaNegocio = sp[0];
        String reporte = sp[1];
        String pdd = sp[2];
        String anio = sp[3];
        String version = sp[4];
        String consulta = "";
        if (!reporte.equals("6")) {
            if (version.equals(versionSeguimientoReglaNegocio)) {
                String planificacion = sp[5];
                consulta = "SELECT DISTINCT validacion.CODIGO_ENTIDAD as valor, validacion.CODIGO_ENTIDAD||' - '||entidad.NOMBRE AS nombre "
                        + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                        + "  INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad ON entidad.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD "
                        + "  WHERE planificacion.ID_LS_PROCESO != (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE='PA_AFS_PLANIFICACION_POAI') "
                        + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd + " AND (planificacion.VIGENCIA = " + anio + "  or 0 = " + anio + ")"
                        + "  AND planificacion.ID_LS_PROCESO = " + version + " AND planificacion.ID_PLANIFICACION = " + planificacion
                        + "  ORDER BY valor ";
            } else if (version.equals("_1")) {
                consulta = "SELECT DISTINCT vista_entidades.CODIGO_ENTIDAD as valor, "
                        + "  vista_entidades.CODIGO_ENTIDAD||' - '||entidad.NOMBRE AS  nombre"
                        + "  FROM V_PLANIFICACIONES_ENTIDAD vista_entidades  "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad ON entidad.CODIGO_DISTRITAL = vista_entidades.CODIGO_ENTIDAD  "
                        + "  WHERE vista_entidades.FECHA  = (SELECT DISTINCT MAX(vista_entidades2.FECHA) AS FECHA "
                        + "  FROM V_PLANIFICACIONES_ENTIDAD vista_entidades2 "
                        + "  WHERE  vista_entidades2.ID_PLAN_DESARROLLO = " + pdd
                        + "  AND (VISTA_ENTIDADES2.vigencia =" + anio + " or 0 =" + anio + ") " +
                        " AND vista_entidades2.CODIGO_ENTIDAD = vista_entidades.CODIGO_ENTIDAD) "
                        + " ORDER BY vista_entidades.CODIGO_ENTIDAD";
            } else {
                String planificacion = sp[5];
                consulta = "SELECT DISTINCT apertura.CODIGO_ENTIDAD as valor, apertura.CODIGO_ENTIDAD||' - '||entidad.NOMBRE AS nombre "
                        + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion  "
                        + "  INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD "
                        + "  WHERE planificacion.ID_LS_PROCESO != (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE='PA_AFS_PLANIFICACION_POAI') "
                        + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd + " AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ")"
                        + "  AND planificacion.ID_LS_PROCESO = " + version + " AND planificacion.ID_PLANIFICACION = " + planificacion
                        + "  ORDER BY valor ";
            }
        } else {
            if (version.equals(versionSeguimientoReglaNegocio)) {
                String planificacion = sp[5];
                String sector = sp[6];
                consulta = "SELECT DISTINCT entidad.CODIGO_DISTRITAL AS valor, entidad.CODIGO_DISTRITAL ||' - '||entidad.NOMBRE AS nombre"
                        + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                        + "  INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                        + "  ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                        + "  ON entidad.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD "
                        + "  INNER JOIN SPDD_REPORTE_SECTOR sector "
                        + "  ON sector.CODIGO_SECTOR = entidad.CODIGO_SECTOR "
                        + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                        + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ")"
                        + "  AND planificacion.ID_PLANIFICACION = " + planificacion
                        + "  AND (sector.CODIGO_SECTOR = " + sector + " or 0= " + sector + ")"
                        + "  ORDER BY valor ";
            } else if (version.equals("_1")) {
                String sector = sp[5];
                consulta = "SELECT DISTINCT ultima_version.nombre, valor   "
                        + "  FROM ( SELECT DISTINCT vista_entidades.CODIGO_ENTIDAD AS valor, vista_entidades.CODIGO_ENTIDAD||' - '||entidad.NOMBRE AS nombre, "
                        + "  MAX(vista_entidades.FECHA) AS FECHA    "
                        + "  FROM V_PLANIFICACIONES_ENTIDAD vista_entidades    "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad  "
                        + "  ON entidad.CODIGO_DISTRITAL = vista_entidades.CODIGO_ENTIDAD    "
                        + "  WHERE vista_entidades.ID_PLAN_DESARROLLO =" + pdd
                        + "  AND (VISTA_ENTIDADES.vigencia = " + anio + " or 0 =" + anio + ") "
                        + "  GROUP BY vista_entidades.CODIGO_ENTIDAD||' - '||entidad.NOMBRE, CODIGO_ENTIDAD   ) ultima_version   "
                        + "  LEFT JOIN V_PLANIFICACIONES_ENTIDAD vista_entidades "
                        + "  ON vista_entidades.CODIGO_ENTIDAD = ultima_version.valor "
                        + "  AND vista_entidades.FECHA = ultima_version.FECHA "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD reporte_entidad "
                        + "  ON reporte_entidad.CODIGO_DISTRITAL = ultima_version.valor "
                        + "  INNER JOIN SPDD_REPORTE_SECTOR sector "
                        + "  ON sector.CODIGO_SECTOR = reporte_entidad.CODIGO_SECTOR "
                        + "  WHERE (sector.CODIGO_SECTOR = " + sector + " OR 0= " + sector + ")"
                        + "  ORDER BY valor ";
            } else {
                String planificacion = sp[5];
                String sector = sp[6];
                consulta = "SELECT DISTINCT entidad.CODIGO_DISTRITAL AS valor,  entidad.CODIGO_DISTRITAL ||' - '||entidad.NOMBRE AS nombre "
                        + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                        + "  INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura "
                        + "  ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                        + "  ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD "
                        + "  INNER JOIN SPDD_REPORTE_SECTOR sector "
                        + "  ON sector.CODIGO_SECTOR = entidad.CODIGO_SECTOR "
                        + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                        + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ")"
                        + "  AND planificacion.ID_PLANIFICACION = " + planificacion
                        + "  AND (sector.CODIGO_SECTOR = " + sector + " or 0= " + sector + ")"
                        + "  ORDER BY valor ";
            }
        }

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCgSelectNivel1(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];

        String consulta = "SELECT DISTINCT 'Nivel 1 - '||pdd_pilar.DESCRIPCION AS pilar, "
                + " nombre_pilar.NUMERO ||' - '||nombre_pilar.DENOMINACION AS nombre, "
                + " nombre_pilar.NUMERO AS valor "
                + " FROM SPDD_PDD pdd "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_pilar "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_pilar.ID_PLAN_DESARROLLO "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_pilar "
                + " ON pdd_pilar.ID_PDD_NIVEL = nombre_pilar.ID_PDD_NIVEL "
                + " WHERE pdd.ID_PLAN_DESARROLLO = " + pdd
                + " AND pdd_pilar.COD_NIVEL = 1"
                + " ORDER BY valor";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString() + "_&_" + res.get("pilar").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCgSelectNivel2(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];
        String nivel1 = sp[1];
        String consulta = "SELECT DISTINCT 'Nivel 2 - '||pdd_programa.DESCRIPCION AS pilar, "
                + " nombre_programa.NUMERO||' - '||nombre_programa.DENOMINACION AS nombre, "
                + " nombre_programa.NUMERO AS valor "
                + " FROM SPDD_PDD pdd  "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_pilar "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_pilar.ID_PLAN_DESARROLLO "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_pilar "
                + " ON pdd_pilar.ID_PDD_NIVEL = nombre_pilar.ID_PDD_NIVEL "
                + " INNER JOIN SPDD_PDD_NIVEL pdd_programa "
                + " ON pdd.ID_PLAN_DESARROLLO = pdd_programa.ID_PLAN_DESARROLLO  "
                + " INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO nombre_programa "
                + " ON nombre_pilar.ID_ATRIBUTO  = nombre_programa.ID_ATRIBUTO_PADRE  "
                + " WHERE pdd.ID_PLAN_DESARROLLO = " + pdd
                + " AND pdd_pilar.COD_NIVEL = 1 "
                + " AND pdd_programa.COD_NIVEL = 2 "
                + " AND (nombre_pilar.NUMERO = " + nivel1 + " OR " + nivel1 + "=0)  "
                + " order by nombre_programa.NUMERO";

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString() + "_&_" + res.get("pilar").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCgSelectSector(String param) {
        String[] sp = param.split("-");
        String versionSeguimientoReglaNegocio = sp[0];
        String reporte = sp[1];
        String pdd = sp[2];
        String anio = sp[3];
        String version = sp[4];
        String planificacion = "";
        String consulta = "";

        if (reporte.equals("3") || reporte.equals("6")) {
            if (version.equals(versionSeguimientoReglaNegocio)) {
                planificacion = sp[5];
                consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION,sector.CODIGO_SECTOR AS valor, sector.CODIGO_SECTOR ||' - '||sector.DESCRIPCION AS nombre "
                        + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                        + "  INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                        + "  ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                        + "  ON entidad.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD "
                        + "  INNER JOIN SPDD_REPORTE_SECTOR sector "
                        + "  ON sector.CODIGO_SECTOR = entidad.CODIGO_SECTOR "
                        + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                        + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ") "
                        + "  AND planificacion.ID_PLANIFICACION = " + planificacion
                        + "  ORDER BY sector.CODIGO_SECTOR ";
            } else if (version.equals("_1")) {
                consulta = "SELECT DISTINCT sector.CODIGO_SECTOR AS valor , sector.CODIGO_SECTOR ||' - '||sector.DESCRIPCION AS nombre "
                        + "  FROM ( SELECT DISTINCT vista_entidades.CODIGO_ENTIDAD, vista_entidades.CODIGO_ENTIDAD||' - '||entidad.NOMBRE AS nombre_entidad,MAX(vista_entidades.FECHA) AS FECHA "
                        + "  FROM V_PLANIFICACIONES_ENTIDAD vista_entidades "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad ON entidad.CODIGO_DISTRITAL = vista_entidades.CODIGO_ENTIDAD "
                        + "  WHERE vista_entidades.ID_PLAN_DESARROLLO = " + pdd + " AND (VISTA_ENTIDADES.vigencia = " + anio + " or 0 = " + anio + ") "
                        + "  GROUP BY VIGENCIA, ID_PLAN_DESARROLLO, vista_entidades.CODIGO_ENTIDAD||' - '||entidad.NOMBRE, CODIGO_ENTIDAD) ultima_version "
                        + "  LEFT JOIN V_PLANIFICACIONES_ENTIDAD vista_entidades ON vista_entidades.CODIGO_ENTIDAD = ultima_version.CODIGO_ENTIDAD AND vista_entidades.FECHA = ultima_version.FECHA "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD reporte_entidad ON reporte_entidad.CODIGO_DISTRITAL = ultima_version.CODIGO_ENTIDAD "
                        + "  INNER JOIN SPDD_REPORTE_SECTOR sector ON sector.CODIGO_SECTOR = reporte_entidad.CODIGO_SECTOR "
                        + "  ORDER BY sector.CODIGO_SECTOR ";
            } else {
                planificacion = sp[5];
                consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION,sector.CODIGO_SECTOR AS valor, sector.CODIGO_SECTOR ||' - '||sector.DESCRIPCION AS nombre "
                        + "  FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                        + "  INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura "
                        + "  ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION  "
                        + "  INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                        + "  ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD "
                        + "  INNER JOIN SPDD_REPORTE_SECTOR sector "
                        + "  ON sector.CODIGO_SECTOR = entidad.CODIGO_SECTOR "
                        + "  AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                        + "  AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ") "
                        + "  AND planificacion.ID_PLANIFICACION = " + planificacion
                        + "  ORDER BY sector.CODIGO_SECTOR ";
            }
        }

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCgSelectAlcaldia(String param) {
        String[] sp = param.split("-");
        String versionSeguimientoReglaNegocio = sp[0];
        String versionActualizacionReglaNegocio = sp[1];
        String reporte = sp[2];
        String pdd = sp[3];
        String anio = sp[4];
        String version = sp[5];
        String planificacion = "";
        String consulta = "";
        if (reporte.equals("7") || reporte.equals("8") || reporte.equals("9")) {
            if (version.equals(versionSeguimientoReglaNegocio)) {
                planificacion = sp[6];
                consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION,entidad.CODIGO_DISTRITAL as valor, entidad.CODIGO_DISTRITAL ||' - '||entidad.NOMBRE AS nombre "
                        + " FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                        + " INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                        + " ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                        + " INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                        + " ON entidad.CODIGO_DISTRITAL = validacion.CODIGO_ENTIDAD "
                        + " INNER JOIN SPDD_ENTIDAD entidad_clasif "
                        + " ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL "
                        + " WHERE planificacion.ID_PLAN_DESARROLLO = " + pdd
                        + " AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ") "
                        + " AND planificacion.ID_PLANIFICACION = " + planificacion
                        + " AND entidad_clasif.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS "
                        + " WHERE LLAVE LIKE 'CLASIFICACION_AL') ";

            } else if (version.equals(versionActualizacionReglaNegocio)) {
                planificacion = sp[6];
                consulta = "SELECT DISTINCT planificacion.ID_PLANIFICACION, entidad.CODIGO_DISTRITAL as valor, entidad.CODIGO_DISTRITAL ||' - '||entidad.NOMBRE AS nombre "
                        + " FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                        + " INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura "
                        + " ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                        + " INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                        + " ON entidad.CODIGO_DISTRITAL = apertura.CODIGO_ENTIDAD "
                        + " INNER JOIN SPDD_ENTIDAD entidad_clasif "
                        + " ON entidad_clasif.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL "
                        + " WHERE planificacion.ID_LS_PROCESO = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE "
                        + " LLAVE='PA_AFS_PLANIFICACION_ACTUALIZACION') "
                        + " AND entidad_clasif.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS "
                        + " WHERE LLAVE LIKE 'CLASIFICACION_AL') "
                        + " AND planificacion.ID_PLAN_DESARROLLO = " + pdd
                        + " AND (planificacion.VIGENCIA = " + anio + " or 0 = " + anio + ") "
                        + " AND planificacion.ID_PLANIFICACION = " + planificacion;
            } else if (version.equals("_1")) {
                consulta = "SELECT DISTINCT vista_entidades.CODIGO_ENTIDAD as valor, ultima_version.nombre_entidad as nombre "
                        + " FROM ( "
                        + " SELECT DISTINCT vista_entidades.CODIGO_ENTIDAD, vista_entidades.CODIGO_ENTIDAD||' - '||entidad.NOMBRE AS nombre_entidad, "
                        + " MAX(vista_entidades.FECHA) AS FECHA "
                        + " FROM V_PLANIFICACIONES_ENTIDAD vista_entidades "
                        + " INNER JOIN SPDD_REPORTE_ENTIDAD entidad "
                        + " ON entidad.CODIGO_DISTRITAL = vista_entidades.CODIGO_ENTIDAD "
                        + " INNER JOIN SPDD_ENTIDAD se "
                        + " ON se.CODIGO_ENTIDAD = entidad.CODIGO_DISTRITAL "
                        + " WHERE vista_entidades.ID_PLAN_DESARROLLO = " + pdd
                        + " AND (VISTA_ENTIDADES.vigencia = " + anio + " or 0 = " + anio + ")"
                        + " AND se.ID_LS_CLASIFICACION = (SELECT VALOR FROM SPDD_REGLA_NEGOCIO_LS WHERE LLAVE LIKE 'CLASIFICACION_AL') "
                        + " GROUP BY VIGENCIA, ID_PLAN_DESARROLLO, vista_entidades.CODIGO_ENTIDAD||' - '||entidad.NOMBRE, vista_entidades.CODIGO_ENTIDAD) ultima_version "
                        + " LEFT JOIN V_PLANIFICACIONES_ENTIDAD vista_entidades "
                        + " ON vista_entidades.CODIGO_ENTIDAD = ultima_version.CODIGO_ENTIDAD "
                        + " AND vista_entidades.FECHA = ultima_version.FECHA "
                        + " ORDER BY vista_entidades.CODIGO_ENTIDAD";
            }
        }

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCgSelectLineaInversion(String param) {
        String[] sp = param.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String anio = sp[2];
        String version = sp[3];
        String alcaldia = sp[4];
        String planificacion = "";
        String consulta = "";
        if (reporte.equals("7") || reporte.equals("8")) {
            if (version.equals("_1")) {
                consulta = "SELECT DISTINCT sldi.DESCRIPCION AS nombre, spap.ID_PLANIFICACION, sldi.ID_LINEA_INVERSION as valor "
                        + " FROM SPDD_PA_AFS_PLANIFICACION spap "
                        + " INNER JOIN V_PLANIFICACIONES_ENTIDAD vista_entidades "
                        + " ON spap.ID_PLANIFICACION = vista_entidades.ID_PLANIFICACION "
                        + " INNER JOIN SPDD_REPORTE_ENTIDAD sre "
                        + " ON vista_entidades.CODIGO_ENTIDAD = sre.CODIGO_DISTRITAL "
                        + " INNER JOIN SPDD_PDD sp "
                        + " ON spap.ID_PLAN_DESARROLLO = sp.ID_PLAN_DESARROLLO "
                        + " INNER JOIN SPDD_PA_ACT_UBI_SEG_MAG_HIS spausmh "
                        + " ON spap.ID_PLANIFICACION = spausmh.ID_PLANIFICACION "
                        + " INNER JOIN SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS spausmvh "
                        + " ON spausmvh.ID_UBI_SEG = spausmh.ID_UBI_SEG "
                        + " AND spausmvh.VERSION_SEG_MAG = spausmh.VERSION "
                        + " INNER JOIN SPDD_PA_ACT_UBICACION_HIS UBI "
                        + " ON spausmh.ID_PA_UBICACION = UBI.ID_PA_UBICACION "
                        + " AND spausmh.VERSION_UBI = UBI.VERSION  "
                        + " INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA spaa "
                        + " ON UBI.ID_PA_ACTIVIDAD = spaa.ID_PA_ACTIVIDAD "
                        + " INNER JOIN SPDD_BP_PROY_INV_LINEA sbpil "
                        + " ON spaa.ID_PROY_LINEA = sbpil.ID_PROY_LINEA "
                        + " INNER JOIN SPDD_LINEA_DE_INVERSION sldi "
                        + " ON sbpil.ID_LINEA_INVERSION = sldi.ID_LINEA_INVERSION "
                        + " WHERE spap.ID_PLAN_DESARROLLO = " + pdd
                        + " AND (spap.VIGENCIA = " + anio + " or 0 = " + anio + ") "
                        + " AND (vista_entidades.CODIGO_ENTIDAD = " + alcaldia + " OR 0 = " + alcaldia + ")";
            } else {
                planificacion = sp[5];
                consulta = "SELECT DISTINCT sldi.DESCRIPCION AS nombre, spap.ID_PLANIFICACION, sldi.ID_LINEA_INVERSION as valor "
                        + " FROM SPDD_PA_AFS_PLANIFICACION spap "
                        + " INNER JOIN V_PLANIFICACIONES_ENTIDAD vista_entidades "
                        + " ON spap.ID_PLANIFICACION = vista_entidades.ID_PLANIFICACION "
                        + " INNER JOIN SPDD_REPORTE_ENTIDAD sre "
                        + " ON vista_entidades.CODIGO_ENTIDAD = sre.CODIGO_DISTRITAL "
                        + " INNER JOIN SPDD_PDD sp "
                        + " ON spap.ID_PLAN_DESARROLLO = sp.ID_PLAN_DESARROLLO "
                        + " INNER JOIN SPDD_PA_ACT_UBI_SEG_MAG_HIS spausmh "
                        + " ON spap.ID_PLANIFICACION = spausmh.ID_PLANIFICACION "
                        + " INNER JOIN SPDD_PA_ACT_UBI_SEG_MAG_VI_HIS spausmvh "
                        + " ON spausmvh.ID_UBI_SEG = spausmh.ID_UBI_SEG "
                        + " AND spausmvh.VERSION_SEG_MAG = spausmh.VERSION "
                        + " INNER JOIN SPDD_PA_ACT_UBICACION_HIS UBI "
                        + " ON spausmh.ID_PA_UBICACION = UBI.ID_PA_UBICACION "
                        + " AND spausmh.VERSION_UBI = UBI.VERSION  "
                        + " INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA spaa "
                        + " ON UBI.ID_PA_ACTIVIDAD = spaa.ID_PA_ACTIVIDAD "
                        + " INNER JOIN SPDD_BP_PROY_INV_LINEA sbpil "
                        + " ON spaa.ID_PROY_LINEA = sbpil.ID_PROY_LINEA "
                        + " INNER JOIN SPDD_LINEA_DE_INVERSION sldi "
                        + " ON sbpil.ID_LINEA_INVERSION = sldi.ID_LINEA_INVERSION "
                        + " WHERE spap.ID_PLAN_DESARROLLO = " + pdd
                        + " AND (spap.VIGENCIA = " + anio + " or 0 = " + anio + ") "
                        + " AND spap.ID_LS_PROCESO = " + version
                        + " AND spap.ID_PLANIFICACION = " + planificacion
                        + " AND (vista_entidades.CODIGO_ENTIDAD = " + alcaldia + " OR 0 = " + alcaldia + ")";
            }

        }

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectEquipamiento(String param) {
        String[] sp = param.split("-");
        String pdd = sp[0];
        String entidad = sp[1];
        String proyecto = sp[2];
        String consulta = "";

        consulta = "SELECT DISTINCT equipamento.ID_EQUIPAMENTO AS valor, equipamento.ID_EQUIPAMENTO||' - '||equipamento.NOMBRE  AS nombre "
                + " FROM SPDD_BP_PROYECTO_INVERSION proyecto_inversion "
                + " INNER JOIN SPDD_BP_PROY_INV_ESPECIF sbpie "
                + " ON sbpie.ID_PROY_INVERSION = proyecto_inversion.ID_PROY_INVERSION "
                + " INNER JOIN SPDD_BP_PROY_INV_META_PLAN sbpimp "
                + " ON sbpimp.ID_PROY_OBJ_ESPECIF = sbpie.ID_PROY_OBJ_ESPECIF "
                + " INNER JOIN SPDD_PDD_META_PRODUCTO spmp "
                + " ON spmp.ID_META_PRODUCTO = sbpimp.ID_META_PRODUCTO "
                + " INNER JOIN SPDD_PA_ACT_UBICACION_HIS spauh "
                + " ON spauh.ID_META_PLAN = spmp.ID_META_PRODUCTO "
                + " INNER JOIN SPDD_PA_ACT_UBI_EQUIPAMENT_HIS spaueh "
                + " ON spaueh.ID_PA_UBICACION = spauh.ID_PA_UBICACION "
                + " AND spaueh.VERSION_UBI = spauh.VERSION "
                + " INNER JOIN SPDD_EQUIPAMENTO equipamento "
                + " ON spaueh.ID_EQUIPAMENTO= equipamento.ID_EQUIPAMENTO "
                + " WHERE (proyecto_inversion.ID_PROY_INVERSION = " + proyecto + " OR  " + proyecto + " =0) "
                + " AND (proyecto_inversion.CODIGO_ENTIDAD = " + entidad + ") "
                + " AND (proyecto_inversion.ID_PLAN_DESARROLLO = " + pdd + " )";


        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCgSelectValidatePLanificaion(String param) {
        String[] sp = param.split("-");
        String version = sp[0];
        String planificacion = sp[1];
        String entidad = sp[2];
        String versionSeguimientoReglaNegocio = sp[3];
        String consulta = "";
        if (version.equals(versionSeguimientoReglaNegocio)) {
            consulta = "SELECT DISTINCT validacion.VALIDADO as ESTADO"
                    + " FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + " INNER JOIN SPDD_PA_AFS_PLAN_VALIDACION validacion "
                    + " ON validacion.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                    + " WHERE planificacion.ID_PLANIFICACION = " + planificacion
                    + " AND (validacion.CODIGO_ENTIDAD = " + entidad + " OR 0 = " + entidad + ")"
                    + " ORDER BY planificacion.ID_PLANIFICACION";

        } else if (version.equals("_1")) {
            consulta = "SELECT DISTINCT sldi.DESCRIPCION AS nombre, spap.ID_PLANIFICACION, sldi.ID_LINEA_INVERSION as valor "
                    + " FROM SPDD_PA_AFS_PLANIFICACION spap "
                    + " INNER JOIN V_PLANIFICACIONES_ENTIDAD vista_entidades "
                    + " ON spap.ID_PLANIFICACION = vista_entidades.ID_PLANIFICACION "
                    + " INNER JOIN SPDD_REPORTE_ENTIDAD sre "
                    + " ON vista_entidades.CODIGO_ENTIDAD = sre.CODIGO_DISTRITAL ";
        } else {
            consulta = "SELECT DISTINCT apertura.ESTADO "
                    + " FROM SPDD_PA_AFS_PLANIFICACION planificacion "
                    + " INNER JOIN SPDD_PA_AFS_PLAN_APERTURA apertura "
                    + " ON apertura.ID_PLANIFICACION = planificacion.ID_PLANIFICACION "
                    + " WHERE planificacion.ID_PLANIFICACION = " + planificacion
                    + " AND (apertura.CODIGO_ENTIDAD = " + entidad + " OR 0 = " + entidad + ")"
                    + " ORDER BY planificacion.ID_PLANIFICACION";
        }

        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("ESTADO").toString();
            String nombre = res.get("ESTADO").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }
    //*********************Fernando Manjarres Reportes PA Corpodesarrollo*********************

    @Override
    public List<GenericSelectDTO> getPaCiSelectPdd(String reporte) {
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "fpdd.ID_PLAN_DESARROLLO AS valor "
                    + ",fpdd.ID_PLAN_DESARROLLO||' - '||NOMBRE_PLAN AS nombre "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "ORDER BY fpdd.ID_PLAN_DESARROLLO DESC";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCiSelectAnio(String pdd) {
        String consulta = "SELECT fpdd.YEAR_INICIO+0 AS valor, fpdd.YEAR_INICIO+0 AS nombre FROM SPDD.SPDD_PDD fpdd WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " UNION "
                + "SELECT fpdd.YEAR_INICIO+1 AS valor, fpdd.YEAR_INICIO+1 AS nombre FROM SPDD.SPDD_PDD fpdd WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " UNION "
                + "SELECT fpdd.YEAR_INICIO+2 AS valor, fpdd.YEAR_INICIO+2 AS nombre FROM SPDD.SPDD_PDD fpdd WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " UNION "
                + "SELECT fpdd.YEAR_INICIO+3 AS valor, fpdd.YEAR_INICIO+3 AS nombre FROM SPDD.SPDD_PDD fpdd WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCiSelectVersion(String para) {
        String[] sp = para.split("-");
        String reporte = sp[0];
        String pdd = sp[1];
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "freglas.LLAVE AS valor "
                    + ",(CASE "
                    + "	WHEN freglas.LLAVE = 'PA_AFS_PLANIFICACION_PROGRAMACION' THEN 'Programación' "
                    + "	WHEN freglas.LLAVE = 'PA_AFS_PLANIFICACION_REPROGRAMACION' THEN 'Reprogramación' "
                    + "	WHEN freglas.LLAVE = 'PA_AFS_PLANIFICACION_ACTUALIZACION' THEN 'Actualización' "
                    + "	WHEN freglas.LLAVE = 'PA_AFS_PLANIFICACION_SEGUIMIENTO' THEN 'Seguimiento' "
                    + "	ELSE freglas.LLAVE "
                    + "END) AS nombre "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD_REGLA_NEGOCIO_LS freglas ON x1.ID_LS_PROCESO = freglas.VALOR "
                    + "WHERE x1.ID_PLAN_DESARROLLO = " + pdd;
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCiSelectFecha(String para) {
        String[] sp = para.split("-");
        String reporte = sp[0];
        String version = sp[1];
        String pdd = sp[2];
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "x1.ID_PLANIFICACION AS valor "
                    + ",TO_CHAR(x1.FECHA_REPORTE, 'DD/MM/YYYY') AS nombre "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD_REGLA_NEGOCIO_LS freglas ON x1.ID_LS_PROCESO = freglas.VALOR "
                    + "WHERE x1.ID_PLAN_DESARROLLO = " + pdd
                    + " AND x1.ID_LS_PROCESO = (SELECT y2.VALOR FROM SPDD_REGLA_NEGOCIO_LS y2 WHERE y2.LLAVE = '" + version + "')";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCiSelectEntidad(String para) {
        String[] sp = para.split("-");
        String reporte = sp[0];
        String version = sp[1];
        String pdd = sp[2];
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "x0.CODIGO_ENTIDAD AS valor "
                    + ",(SELECT codigo_distrital||' - '||nombre FROM SPDD_REPORTE_ENTIDAD where codigo_distrital = x0.CODIGO_ENTIDAD) AS nombre "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "INNER JOIN SPDD_REGLA_NEGOCIO_LS freglas ON x1.ID_LS_PROCESO = freglas.VALOR "
                    + "WHERE x1.ID_PLAN_DESARROLLO = " + pdd
                    + " AND x1.ID_LS_PROCESO = (SELECT y2.VALOR FROM SPDD_REGLA_NEGOCIO_LS y2 WHERE y2.LLAVE = '" + version + "') "
                    + "ORDER BY nombre";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCiSelectSector(String pdd) {
        String consulta = "SELECT DISTINCT "
                + "(SELECT x2.CODIGO_SECTOR FROM SPDD_REPORTE_ENTIDAD x1 INNER JOIN SPDD_REPORTE_SECTOR x2 ON x1.CODIGO_SECTOR = x2.CODIGO_SECTOR WHERE x1.CODIGO_DISTRITAL = fproy.CODIGO_ENTIDAD) AS valor, "
                + "(SELECT x2.CODIGO_SECTOR||' - '||x2.DESCRIPCION FROM SPDD_REPORTE_ENTIDAD x1 INNER JOIN SPDD_REPORTE_SECTOR x2 ON x1.CODIGO_SECTOR = x2.CODIGO_SECTOR WHERE x1.CODIGO_DISTRITAL = fproy.CODIGO_ENTIDAD) AS nombre "
                + "FROM SPDD_PDD fpdd "
                + "INNER JOIN SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON fatri1.ID_ATRIBUTO = fatri2.ID_ATRIBUTO_PADRE "
                + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD finva ON fatri2.ID_ATRIBUTO = finva.ID_ATRIBUTO "
                + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON fproy.ID_PROY_INVERSION = finva.ID_PROY_INVERSION "
                + "WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " AND fnivel.COD_NIVEL = 1 "
                + "AND fproy.VERSION = (SELECT MAX(VERSION) FROM SPDD_PA_PROY_INV_ASOCIADO WHERE CODIGO = fproy.CODIGO) ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCiSelectNivel1(String pdd) {
        String consulta = "SELECT DISTINCT fatri1.ID_ATRIBUTO AS valor, fatri1.NUMERO||' - '||fatri1.DENOMINACION AS nombre FROM SPDD.SPDD_PDD fpdd "
                + "INNER JOIN SPDD.SPDD_PDD_NIVEL fnivel ON fpdd.ID_PLAN_DESARROLLO = fnivel.ID_PLAN_DESARROLLO "
                + "INNER JOIN SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fnivel.ID_PDD_NIVEL = fatri1.ID_PDD_NIVEL "
                + "WHERE fnivel.COD_NIVEL = 1 AND fpdd.ID_PLAN_DESARROLLO = " + pdd + " ORDER BY valor";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaCiSelectNivel2(String nivel1) {
        String consulta = "SELECT fatri2.ID_ATRIBUTO AS valor, fatri2.NUMERO||' - '||fatri2.DENOMINACION AS nombre FROM SPDD.SPDD_PDD_NIVEL_ATRIBUTO fatri2 WHERE fatri2.ID_ATRIBUTO_PADRE = " + nivel1;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }


    @Override
    public List<PaActUbiSegCondDTO> consultarTodosPaActUbiSegCondPorIdEtGrupo(Long idEtGrupo) {
        return paActUbiSegCondMapper.paActUbiSegCondEntitiesToDTO(paActUbiSegCondRepository.consultarTodosPaActUbiSegCondPorIdEtGrupo(idEtGrupo));
    }


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo UI *********************
    @Override
    public List<GenericSelectDTO> getPaUiSelectTemaT(String pdd) {
        String consulta = "SELECT DISTINCT ftema.ID_TEMA AS valor, ftema.DESCRIPCION AS nombre "
                + "FROM SPDD_PDD fpdd INNER JOIN SPDD_PDD_TEMA_TRANSVERSAL ftema ON fpdd.ID_PLAN_DESARROLLO = ftema.ID_PLAN_DESARROLLO "
                + "WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " ORDER BY valor, nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectPolitica(String pdd) {
        String consulta = "SELECT DISTINCT "
                + "fpolpub.COD_POLITICA AS valor, fpolpub.POLITICA AS nombre "
                + "FROM SPDD_PDD fpdd "
                + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproyinv ON fpdd.ID_PLAN_DESARROLLO = fproyinv.ID_PLAN_DESARROLLO "
                + "INNER JOIN SPDD_BP_PROY_INV_POLITICA fpinvpol ON fproyinv.ID_PROY_INVERSION = fpinvpol.ID_PROY_INVERSION "
                + "INNER JOIN SPDD_PDD_POLITICA_PUBLICA fpolpub ON fpinvpol.ID_POL_PUB = fpolpub.ID_POL_PUB "
                + "WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " ORDER BY fpolpub.COD_POLITICA ASC";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectProyecto(String para) {
        String[] sp = para.split("-");
        String entidad = sp[0];
        String reporte = sp[1];
        String version = sp[2];
        String pdd = sp[3];
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "fproy.CODIGO AS valor "
                    + ",fproy.CODIGO||' - '||fproy.NOMBRE AS nombre "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "WHERE x1.ID_PLAN_DESARROLLO = " + pdd
                    + " AND x1.ID_LS_PROCESO = (SELECT y2.VALOR FROM SPDD_REGLA_NEGOCIO_LS y2 WHERE y2.LLAVE = '" + version + "') "
                    + "AND x0.CODIGO_ENTIDAD = CASE WHEN '" + entidad + "' IS NULL THEN x0.CODIGO_ENTIDAD ELSE '" + entidad + "' END";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }


    @Override
    public List<GenericSelectDTO> getPaUiSelectEtario(String pdd) {
        String consulta = "SELECT DISTINCT "
                + "flista.ID_ARGUMENTO AS valor, flista.RESULTADO AS nombre "
                + "FROM SPDD_BP_PROYECTO_INVERSION fproy "
                + "INNER JOIN SPDD_BP_PROY_INV_POBLACION fproypob ON fproypob.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                + "INNER JOIN SPDD_ARGUMENTO_LISTA_SIMPLE flista ON fproypob.ID_LS_ETARIO = flista.ID_ARGUMENTO "
                + "WHERE fproy.ID_PLAN_DESARROLLO = " + pdd;
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectCondiciones(String pdd) {
        String consulta = "SELECT DISTINCT ftema.ID_TEMA AS valor, ftema.DESCRIPCION AS nombre "
                + "FROM SPDD_PDD fpdd INNER JOIN SPDD_PDD_TEMA_TRANSVERSAL ftema ON fpdd.ID_PLAN_DESARROLLO = ftema.ID_PLAN_DESARROLLO "
                + "WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " ORDER BY valor, nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectLocalizacion(String para) {
        String[] sp = para.split("-");
        String proyecto = sp[0];
        String entidad = sp[1];
        String reporte = sp[2];
        String version = sp[3];
        String pdd = sp[4];
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "fdataubi.NIVEL_GEOGRAFICO AS valor "
                    + ",fdataubi.NIVEL_GEOGRAFICO AS nombre "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "WHERE x1.ID_PLAN_DESARROLLO = " + pdd
                    + " AND x1.ID_LS_PROCESO = (SELECT y2.VALOR FROM SPDD_REGLA_NEGOCIO_LS y2 WHERE y2.LLAVE = '" + version + "') "
                    + "AND x0.CODIGO_ENTIDAD = CASE WHEN '" + entidad + "' IS NULL THEN x0.CODIGO_ENTIDAD ELSE '" + entidad + "' END "
                    + "AND fproy.CODIGO = CASE WHEN " + proyecto + " IS NULL THEN fproy.CODIGO ELSE " + proyecto + " END "
                    + "AND fdataubi.NIVEL_GEOGRAFICO IS NOT NULL "
                    + "AND x0.ESTADO != 1";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String[] sp_valor = valor.split(" ");
            GenericSelectDTO sel = new GenericSelectDTO(sp_valor[0], sp_valor[0]);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectLocalidad(String para) {
        String[] sp = para.split("-");
        String localiza = sp[0];
        String proyecto = sp[1];
        String entidad = sp[2];
        String reporte = sp[3];
        String version = sp[4];
        String pdd = sp[5];
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "fdataubi.LOCALIDAD AS valor "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "WHERE x1.ID_PLAN_DESARROLLO = " + pdd
                    + " AND x1.ID_LS_PROCESO = (SELECT y2.VALOR FROM SPDD_REGLA_NEGOCIO_LS y2 WHERE y2.LLAVE = '" + version + "') "
                    + "AND x0.CODIGO_ENTIDAD = CASE WHEN '" + entidad + "' IS NULL THEN x0.CODIGO_ENTIDAD ELSE '" + entidad + "' END "
                    + "AND fproy.CODIGO = CASE WHEN " + proyecto + " IS NULL THEN fproy.CODIGO ELSE " + proyecto + " END "
                    + "AND x0.ESTADO != 1 "
                    + "AND fdataubi.LOCALIDAD IS NOT NULL "
                    + "AND fdataubi.NIVEL_GEOGRAFICO LIKE '" + localiza + "'";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, valor);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectUPZ(String localidad) {
        String consulta = "SELECT DISTINCT "
                + "x1.ID_ARGUMENTO AS valor, x1.RESULTADO AS nombre "
                + "FROM spdd.SPDD_ARGUMENTO_LISTA_SIMPLE x1 "
                + "WHERE x1.ID_LISTA_SIMPLE = "
                + "(SELECT x2.ID_LISTA_SIMPLE FROM spdd.SPDD_LISTA_SIMPLE x2 WHERE x2.NOMBRE = 'Upz' AND ROWNUM = 1) "
                + " ORDER BY nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectUPR(String localidad) {
        String consulta = "SELECT DISTINCT "
                + "x1.ID_ARGUMENTO AS valor, x1.RESULTADO AS nombre "
                + "FROM spdd.SPDD_ARGUMENTO_LISTA_SIMPLE x1 "
                + "WHERE x1.ID_LISTA_SIMPLE = "
                + "(SELECT x2.ID_LISTA_SIMPLE FROM spdd.SPDD_LISTA_SIMPLE x2 WHERE x2.NOMBRE = 'Upr' AND ROWNUM = 1) "
                + " ORDER BY nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectDepartamento(String para) {
        String[] sp = para.split("-");
        String localiza = sp[0];
        String proyecto = sp[1];
        String entidad = sp[2];
        String reporte = sp[3];
        String version = sp[4];
        String pdd = sp[5];
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "fdataubi.DEP_MUNI AS valor "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "WHERE x1.ID_PLAN_DESARROLLO = " + pdd
                    + " AND x1.ID_LS_PROCESO = (SELECT y2.VALOR FROM SPDD_REGLA_NEGOCIO_LS y2 WHERE y2.LLAVE = '" + version + "') "
                    + "AND x0.CODIGO_ENTIDAD = CASE WHEN '" + entidad + "' IS NULL THEN x0.CODIGO_ENTIDAD ELSE '" + entidad + "' END "
                    + "AND fproy.CODIGO = CASE WHEN " + proyecto + " IS NULL THEN fproy.CODIGO ELSE " + proyecto + " END "
                    + "AND x0.ESTADO != 1 "
                    + "AND fdataubi.DEP_MUNI IS NOT NULL "
                    + "AND fdataubi.NIVEL_GEOGRAFICO LIKE '" + localiza + "%'";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String[] sp_valor = valor.split("/");
            GenericSelectDTO sel = new GenericSelectDTO(sp_valor[0], sp_valor[0]);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectMunicipio(String para) {
        String[] sp = para.split("-");
        String departa = sp[0];
        String localiza = sp[1];
        String proyecto = sp[2];
        String entidad = sp[3];
        String reporte = sp[4];
        String version = sp[5];
        String pdd = sp[6];
        String consulta = "SELECT '1' AS valor, '1' AS nombre FROM DUAL";
        if (reporte.equals("1")) {
            consulta = "SELECT DISTINCT "
                    + "fdataubi.DEP_MUNI AS valor "
                    + "FROM SPDD_PA_AFS_PLAN_APERTURA x0 "
                    + "INNER JOIN SPDD_PA_AFS_PLANIFICACION x1 ON x0.ID_PLANIFICACION = x1.ID_PLANIFICACION "
                    + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA_HIS x2 ON x0.ID_APERTURA = x2.VERSION "
                    + "INNER JOIN SPDD_PA_ACT_UBICACION_HIS x3 ON x2.ID_PA_ACTIVIDAD = x3.ID_PA_ACTIVIDAD AND x3.VERSION_ACT = x2.VERSION "
                    + "INNER JOIN V_DATOS_UBICACION fdataubi ON x3.ID_PA_UBICACION = fdataubi.ID_PA_UBICACION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD finvact ON x2.ID_ACTIVIDAD = finvact.ID_ACTIVIDAD "
                    + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO x7 ON finvact.ID_PRODUCTO = x7.ID_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN x8 ON x7.ID_PROY_META_PLAN = x8.ID_PROY_META_PLAN "
                    + "INNER JOIN SPDD_PDD_META_PRODUCTO fmetap ON x8.ID_META_PRODUCTO = fmetap.ID_META_PRODUCTO "
                    + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF x10 ON x8.ID_PROY_OBJ_ESPECIF = x10.ID_PROY_OBJ_ESPECIF "
                    + "INNER JOIN SPDD_BP_PROYECTO_INVERSION fproy ON x10.ID_PROY_INVERSION = fproy.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_BP_PROY_INV_ATRIB_PDD x12 ON x10.ID_PROY_INVERSION = x12.ID_PROY_INVERSION "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri2 ON x12.ID_ATRIBUTO = fatri2.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel2 ON fatri2.ID_PDD_NIVEL = fnivel2.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD_NIVEL_ATRIBUTO fatri1 ON fatri2.ID_ATRIBUTO_PADRE = fatri1.ID_ATRIBUTO "
                    + "INNER JOIN SPDD_PDD_NIVEL fnivel1 ON fatri1.ID_PDD_NIVEL = fnivel1.ID_PDD_NIVEL "
                    + "INNER JOIN SPDD_PDD fpdd ON fnivel1.ID_PLAN_DESARROLLO = fpdd.ID_PLAN_DESARROLLO "
                    + "WHERE x1.ID_PLAN_DESARROLLO = " + pdd
                    + " AND x1.ID_LS_PROCESO = (SELECT y2.VALOR FROM SPDD_REGLA_NEGOCIO_LS y2 WHERE y2.LLAVE = '" + version + "') "
                    + "AND x0.CODIGO_ENTIDAD = CASE WHEN '" + entidad + "' IS NULL THEN x0.CODIGO_ENTIDAD ELSE '" + entidad + "' END "
                    + "AND fproy.CODIGO = CASE WHEN " + proyecto + " IS NULL THEN fproy.CODIGO ELSE " + proyecto + " END "
                    + "AND x0.ESTADO != 1 "
                    + "AND fdataubi.DEP_MUNI IS NOT NULL "
                    + "AND fdataubi.NIVEL_GEOGRAFICO LIKE '" + localiza + "%' "
                    + "AND fdataubi.DEP_MUNI LIKE '" + departa + "/%'";
        }
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            String valor = res.get("valor").toString();
            String[] sp_valor = valor.split("/");
            GenericSelectDTO sel = new GenericSelectDTO(sp_valor[1], sp_valor[1]);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectNivel(String pdd) {
        String consulta = "SELECT DISTINCT ftema.ID_TEMA AS valor, ftema.DESCRIPCION AS nombre "
                + "FROM SPDD_PDD fpdd INNER JOIN SPDD_PDD_TEMA_TRANSVERSAL ftema ON fpdd.ID_PLAN_DESARROLLO = ftema.ID_PLAN_DESARROLLO "
                + "WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " ORDER BY valor, nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectNivelV(String pdd) {
        String consulta = "SELECT DISTINCT ftema.ID_TEMA AS valor, ftema.DESCRIPCION AS nombre "
                + "FROM SPDD_PDD fpdd INNER JOIN SPDD_PDD_TEMA_TRANSVERSAL ftema ON fpdd.ID_PLAN_DESARROLLO = ftema.ID_PLAN_DESARROLLO "
                + "WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " ORDER BY valor, nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<GenericSelectDTO> getPaUiSelectMetaP(String pdd) {
        String consulta = "SELECT DISTINCT ftema.ID_TEMA AS valor, ftema.DESCRIPCION AS nombre "
                + "FROM SPDD_PDD fpdd INNER JOIN SPDD_PDD_TEMA_TRANSVERSAL ftema ON fpdd.ID_PLAN_DESARROLLO = ftema.ID_PLAN_DESARROLLO "
                + "WHERE fpdd.ID_PLAN_DESARROLLO = " + pdd + " ORDER BY valor, nombre";
        Query query = em.createNativeQuery(consulta, Tuple.class);
        List<Tuple> results = query.getResultList();
        List<GenericSelectDTO> genericos = new ArrayList();
        for (Tuple res : results) {
            Long valor = Long.valueOf(res.get("valor").toString());
            String nombre = res.get("nombre").toString();
            GenericSelectDTO sel = new GenericSelectDTO(valor, nombre);
            genericos.add(sel);
        }
        return genericos;
    }

    @Override
    public List<PaActUbiSegCond> obtenerTodosPorUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long
            idPlanificacion, Long idUbiEtario) {
        return paActUbiSegCondRepository.obtenerTodosPorUbicacionPlanificacionYUbiEtario(idUbicacion, idPlanificacion, idUbiEtario);
    }

    @Override
    public List<PaActUbiSegCond> consultarTodosPaActUbiSegCondPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion) throws
            SpddExceptions {
        return paActUbiSegCondRepository.consultarTodosPaActUbiSegCondPorBpIdEtnico(idEtnico, idProyInversion, idLsPoblacion);
    }
}
