package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.bp.BpProyInvPreguntaVia;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpProyInvPreguntaVia que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author nicolas Zuluaga
 * @version 1.0 03/08/2020
 */
public interface IBpProyInvPreguntaViaServiceRepo extends IOperacionesBasicasFacade<BpProyInvPreguntaVia, Long>, Serializable {

    /**
     * Metodo que permite obtener todas las pregunta de viabilidad relacionadas a un proyecto de inversion
     * @param idProyInversion Long que represnte el identificador del proyecto de inversion
     * @return una lista de BpProyInvPreguntaVia
     */
    List<BpProyInvPreguntaVia> obtenerTodosPorIdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener todas las pregunta de viabilidad por llave de unicidad
     * @param idPregDirig     Long que represnta el identificador de la pregunta viabilidad dirigido
     * @param idProyInversion Long que represnte el identificador del proyecto de inversion
     * @return un objeto de BpProyInvPreguntaVia
     */
    BpProyInvPreguntaVia obtenerPorIdPregDirigYIdProyInversion(Long idPregDirig, Long idProyInversion);

    /**
     * Metodo que permite eliminar todos los objetos que esten incluidos en la lista
     * @param lista lista de objeto de tipo BpProyInvPreguntaVia que se desean eliminar
     */
    void elminarTodos(List<BpProyInvPreguntaVia> lista);

    /**
     * Metodo que permite obtener todas las preguntas de viabilidad asociadas a un PI y a un Ls dirigido
     * @param idProyInversion Long que represnte el identificador del proyecto de inversion
     * @param idLsDirigido    Long que represnta el identificador de hacia quien va dirigido la pregunta
     * @return una lista de tipo BpProyInvPreguntaVia con los resultados obtenidos
     */
    List<BpProyInvPreguntaVia> obtenerTodosPorIdProyInversionYIdLsDirigido(Long idProyInversion, Long idLsDirigido);

    /**
     * Obtiene las preguntas de viabilidad de BP asociadas a un dirigido de viabilidad
     *
     * @param idPregDirig ID dirigido a filtrar
     * @return resultados obtenidos
     */
    List<BpProyInvPreguntaVia> obtenerPreguntasViabilidadPorIdPregDirig(Long idPregDirig);
}
