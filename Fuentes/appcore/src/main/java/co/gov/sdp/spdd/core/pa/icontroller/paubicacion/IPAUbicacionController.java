package co.gov.sdp.spdd.core.pa.icontroller.paubicacion;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

import java.util.List;

/**
 * Interface del controlador que expone los servicios al cliente de las consultas
 * utilizadas por el componente GEO de plan de acciÃ³n
 *
 * @author Juan Gonzalez
 * @version 1.0 19/08/2021
 */
public interface IPAUbicacionController {

    /**
     * Metodo que permite consultar una actividad asociada al plan de accion para
     * mostrar su información en el visor geografico
     *
     * @param idPaActividad long que contiene un idPa de actividad para filtrar la consulta
     * @return un dto de tipo PaActividadAsociadaGeoDTO que contiene un listai de actividades asociadas filtradas
     */
    PaActividadAsociadaGeoDTO consultarActividadAsociadaPorIdActividad(Long idPaActividad);

    /**
     * Metodo que permite la consulta de todas las tematicas
     *
     * @return un dto que contiene todas las tematicas geograficas
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodasLasTematicasGeo() throws SpddExceptions;


    /**
     * Metodo que permite consultar todas las ubicaciones con sus asociaciones GEO
     * a partir del id de la actividad asociada
     *
     * @param idPaActividad Long que contiene el id para filtrar la consulta
     * @return un dto qiue contiene un listado de todas las ubicaciones con su resoectiva informacion geografica
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarTodasLasUbicacionesConInfoGeoPorIdActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Metodo que permite almacenar un PaActUbicacion
     *
     * @param peticion dto de tipo PaActUbicacion que contiene la informacion a registrar
     * @return un dto de tipo PaActUbicacion que contiene un mensaje de exito o fracaso
     */
    PaActUbicacionDTO registrarUbicacionDeActividad(PaActUbicacionDTO peticion);

    /**
     * Metodo que permite eliminar una ubicacion si no tiene asociaciones
     *
     * @param id Long que contiene el id del registro a eliminar
     * @return un dto que contiene un mensaje de exito o fracaso
     */
    GenericoDTO eliminarUbicacionDeActividad(Long id);

    /**
     * Metodo que permite consultar una ubicacion por su id
     *
     * @param idPaUbicacion Long que contiene el id de la ubicacion para consultar si informacion
     * @return dto de tipo PaActUbicacionDTO que contiene la informacion de la ubicacion filtrada
     */
    PaActUbicacionDTO consultarPaActiUbicacionPorIdPaUbicacion(Long idPaUbicacion);

    /**
     * Metodo que permide actualizar una ubicacion en la BD
     *
     * @param peticion dto que contiene la informacion necesaria para la consulta
     * @return un dto de tipo  PaActUbicacionDTO que contiene un mensaje de exito o fracaso
     */
    PaActUbicacionDTO modificarPaActUbicacion(PaActUbicacionDTO peticion);

    /**
     * Metodo que permite agregar la notificación para el profesional SDP
     * para aprobar la ubicación
     *
     * @param peticion objeto de tipo PaActUbicacionDTO con la información correspondiente
     * @return un objeto PaActUbicacionDTO con la información correspondiente
     */
    PaActUbicacionDTO notificacionAgregarUbicacion(PaActUbicacionDTO peticion);

    /**
     * Metodo que permite agregar la notificación para el usuario que creo la
     * ubicación en la cual fue rechazada
     *
     * @param peticion objeto de tipo PaActUbicacionDTO con la información correspondiente
     * @return un objeto PaActUbicacionDTO con la información correspondiente
     */
    PaActUbicacionDTO notificacionRechazoUbicacion(PaActUbicacionDTO peticion);

    /**
     * Metodo que permite ejecutar un SqlGEO
     *
     * @param peticion dto de tipo GeoQuery que contiene el sql a ejecutar
     * @return un dto que contiene un mensaje de exito o fracaso
     */
    GenericoDTO ejecutarSqlGEO(GeoQueryDTO peticion);

    /**
     * Metodo que permite cargar un meta plan
     *
     * @param peticion dto que contiene la informacion del meta plan
     * @return un dto que contiene un mensaje de exito o fracaso
     */
    RespuestaDTO cargarMetaPlan(PaActUbicacionDTO peticion);

    /**
     * Método que guarda en memoria los datos de un usuario, con patron singleton
     *
     * @param peticion usuario a guardar en memoria
     * @return respuesta de almacenamiento exitoso
     */
    RespuestaDTO guardarUsuarioMemoriaSingleton(PaUbicacionUsuarioDTO peticion);

    /**
     * Método que consulta y elimina de memoria un usuario determinado
     *
     * @param peticion username a consultar
     * @return datos del usuario consultado, en caso de que no exista se retorna codigo NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO
     */
    RespuestaDTO consultarEliminarUsuarioMemoriaSingleton(PaUbicacionUsuarioDTO peticion);

    /**
     * Metodo que permide obtener los datos de SPDD_PA_AVANCE_RECURSO_PROY_PX por IDs enviados
     *
     * @param peticion dto que contiene la informacion necesaria para la consulta en las variables pg, pt, pl
     * @return Lista de resultados obtenidos de la entidad indicada
     */
    List<PaAvanceRecursoProyPx> obtenerAvanceRecursoProyPx(PaActUbicacionDTO peticion);
}
