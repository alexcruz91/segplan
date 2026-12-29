package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Transv que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author eleal@sumset.com
 * @version 1.0 27/07/2020
 */
public interface IPaActUbiTransvServiceRepo extends IOperacionesBasicasFacade<PaActUbiTransv, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaActUbiTransv por idSubtema
     * @param idSubtema Long que representa el identificador de la de un registro de subtemaTransversal
     * @return una lista de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    List<PaActUbiTransv> obtenerTodosPorIdSubtema(Long idSubtema);

    /**
     * Metodo que permite obtener todos las PaActUbiTransv por idubicacion
     * @param idUbicacion Long que representa la identificacion de la ubicacion
     * @return una lista de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    List<PaActUbiTransv> obtenerTodosPorIdUbicacion(Long idUbicacion);

    /**
     * Metood qye permite obtener un PaActUbiTransv por idsubtema y idubicacion
     * @param idSubtema   Long que representa la identificacion del subtema
     * @param idUbicacion Long que representa la identificacion de la ubicacion
     * @return un objeto de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    PaActUbiTransv obtenerPorIdSubtemaYIdUbiTrans(Long idSubtema, Long idUbicacion);

    /**
     * Metodo que permite obtener tema transversal por id de la ubicacion
     * @param idUbiTransv Long que que representa el identificador de la ubicacion transverrsal
     * @return un objeto de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    PaActUbiTransv obtenerPorId(Long idUbiTransv);

    /**
     * Metodo que permite guardar todos los PaActUbiTransv enviados por parametro
     * @param lista Lista tipo PaActUbiTransv a guardar
     */
    void guardarTodosPaActUbiPaActUbiTransv(List<PaActUbiTransv> lista);

    /**
     * Metodo que permite filtrar por algun campo en especifico de Pdd
     * @param peticion objeto de tipo PaActUbiTransvDTO que contiene la informacion para filtrar.
     * @param inicio   long que indica la pagina
     * @param limite   Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */

    FiltroDTO filtrarPorCampo(PaActUbiTransvDTO peticion, Long inicio, Integer limite);

    /**
     * Metodo que permite eliminar todos los registros de temas transversales asociados a una ubicación
     * @param lista Lista de PaActUbiTransv a eliminar
     */
    void eliminarTodosPorUbicacion(List<PaActUbiTransv> lista);

    /**
     * Metodo que permite obtener los temas transverslaes por actividad
     * @param idPaActividad Long que representa el id de la actividad
     * @return una lista de tipo PaActUbiTransv que contiene la informacion filtrada
     */
    List<PaActUbiTransv> obtenerTemasTransversalesActividad(Long idPaActividad);
}
