package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiTransvHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Transv His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiTransvHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiTransvHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaActUbiTransvHis por idSubtema
     * @param idSubtema Long que representa el identificador de la de un registro de subtemaTransversal
     * @return una lista de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    List<PaActUbiTransvHis> obtenerTodosPorIdSubtemaHis(Long idSubtema);

    /**
     * Metodo que permite obtener todos las PaActUbiTransvHis por idubicacion
     * @param idUbicacion Long que representa la identificacion de la ubicacion
     * @return una lista de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    List<PaActUbiTransvHis> obtenerTodosPorIdUbicacionHis(Long idUbicacion);

    /**
     * Metodo que permite obtener un PaActUbiTransvHis por idsubtema y idubicacion
     * @param idSubtema   Long que representa la identificacion del subtema
     * @param idUbicacion Long que representa la identificacion de la ubicacion
     * @return un objeto de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    PaActUbiTransvHis obtenerPorIdSubtemaYIdUbiTransHis(Long idSubtema, Long idUbicacion);

    /**
     * Metodo que permite obtener tema transversal por id de la ubicacion
     * @param idUbiTransv Long que que representa el identificador de la ubicacion transverrsal
     * @return un objeto de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    PaActUbiTransvHis obtenerPorIdHis(Long idUbiTransv);

    /**
     * Metodo que permite filtrar por algun campo en especifico de His
     * @param peticion objeto  tipo PaActUbiTransvDTO que contiene la informacion para filtrar.
     * @param inicio   long que indica la pagina
     * @param limite   Integer que indica la cantidad de elementos a filtrar
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     */
    FiltroDTO filtrarPorCampoHis(PaActUbiTransvDTO peticion, Long inicio, Integer limite);

    /**
     * Metodo que permite obtener los temas transverslaes por actividad
     * @param idPaActividad          Long que representa el id de la actividad
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiTransvHis que contiene la informacion filtrada
     */
    List<PaActUbiTransvHis> obtenerTemasTransversalesActividadHis(Long idPaActividad, Long idPlanAperturaAnterior);
}
