package co.gov.sdp.spdd.core.pa.iservice.paubicacion;


import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.GeoQueryDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaGeoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAvanceRecursoProyPx;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

import java.util.List;

/**
 * Iterface que contiene la declaracion de metodos de consultar del servicio de IPA ubicacion consultar
 *
 * @author Jose Alvaro Rodriguez
 * @version 1.0 14/04/2021
 */
public interface IPAUbicacionConsultarService {

    /**
     * Metodo que permite consultar una actividad asociada a partir de su id
     *
     * @param idPaActividad identificador de la actividad asociada
     * @return objeto con la actividad encontradas
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActividadAsociadaGeoDTO consultarActividadAsociadaPorIdActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Método que permite la consulta de todas las temáticas
     *
     * @return un dto que contiene un listado con todas las tematicas geograficas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodasLasTematicasGeo() throws SpddExceptions;

    /**
     * Método que permite consultar todas las ubicaciones con sus asociaciones GEO
     * a partir del id de la actividad asociada
     *
     * @param idPaActividad Long que contiene el idPa de la actividad para filtrar la consulta
     * @return un dto que contiene un listado con todas ubicaciones con su correspondiente informacion geografica filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodasLasUbicacionesConInfoGeoPorIdActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Método que permite consultar una ubicación específica por su Id
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
     * @return un objeto de tipo PaActUbicacionDTO que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbicacionDTO consultarUbicacionPorIdPaUbicacion(Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que ejecutar un SqlGEO
     *
     * @param peticion un objeto de tipo GeoQueryDTO que contiene el sql a ejecutar
     * @return un dto que contiene una respuesta de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO ejecutarSqlGEO(GeoQueryDTO peticion) throws SpddExceptions;

    /**
     * Metodo para cargar un meta plan
     *
     * @param idPaActividad id pa de la actividad para ejecutar la consulta
     * @param idPaUbicacion id pa de la ubicacion para ejecutar la consulta
     * @return im dto que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaDTO cargarMetaPlan(Long idPaActividad, Long idPaUbicacion) throws SpddExceptions;

    /**
     * Metodo que permide obtener los datos de SPDD_PA_AVANCE_RECURSO_PROY_PX por IDs enviados
     *
     * @param peticion dto que contiene la informacion necesaria para la consulta en las variables pg, pt, pl
     * @return Lista de resultados obtenidos de la entidad indicada
     */
    List<PaAvanceRecursoProyPx> obtenerAvanceRecursoProyPx(PaActUbicacionDTO peticion);
}
