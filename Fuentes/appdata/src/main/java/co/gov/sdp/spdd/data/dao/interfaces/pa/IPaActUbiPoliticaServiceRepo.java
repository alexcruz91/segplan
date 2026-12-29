package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiPolitica;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Politica que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 22/09/2020
 */
public interface IPaActUbiPoliticaServiceRepo extends IOperacionesBasicasFacade<PaActUbiPolitica, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaActUbiPolitica por idUbicacion
     * @param idUbicacion Long que representa el identificador de la ubicación para filtrar la consulta
     * @return una lista de tipo PaActUbiPolitica que contiene la informacion filtrada
     */
    List<PaActUbiPolitica> obtenerTodosPaActUbiPoliticaPorIdUbicacion(Long idUbicacion);

    /**
     * Metodo que permite guardar todos los PaActUbiPolitica enviados por parametro
     * @param lista Lista de tipo PaActUbiPolitica a guardar
     */
    void guardarTodosPaActUbiPolitica(List<PaActUbiPolitica> lista);

    /**
     * Metodo que permite registrar una politica
     * @param idProyPolitica Long que representa el identificador del proyecto
     * @param idPaUbicacion  Long que representa el  identificador de la ubicacion
     * @return un objeto de tipo PaActUbiPolitica que contiene la informacion filtrada
     */
    PaActUbiPolitica obtenerPorIdProyPoliticaYIdPaUbicacion(Long idProyPolitica, Long idPaUbicacion);

    /**
     * Método que permite consultar la politica publica de BP
     * @param idProyPolitica Long que representa el identificador del proyecto
     * @return una lista de tipo PaActUbiPolitica que contiene la informacion filtrada
     */
    List<PaActUbiPolitica> consultarPaActUbiPoliticaPorPolitica(Long idProyPolitica);

    /**
     * Metodo que obtiene todas las politicas asociadas a una actividad
     * @param idPaActividad Long que representa el ID pa actividad a buscar
     * @return una lista de tipo PaActUbiPolitica que contiene la informacion filtrada
     */
    List<PaActUbiPolitica> obtenerPoliticaPorIdPaActividad(Long idPaActividad);
}
