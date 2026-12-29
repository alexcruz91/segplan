package co.gov.sdp.spdd.data.dao.interfaces.bp;

import co.gov.sdp.spdd.data.model.bp.BpPregViabilidadDirig;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a BpPreg Viabilidad Dirig que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author nicolas Zuluaga
 * @version 1.0 01/08/2020
 */
public interface IBpPregViabilidadDirigServiceRepo extends IOperacionesBasicasFacade<BpPregViabilidadDirig, Long>, Serializable {

    /**
     * Metodo que permite consultar una pregunta de viabilidad por el texto de la pregunta y el idenficador del dirigido
     *
     * @param pregunta     String que representa la pregunta
     * @param idLsDirigido Long que represnta el identificador de hacia quien va dirigido la pregunta
     * @return un objeto de tipo BpPreguntaViabilidad
     */
    public BpPregViabilidadDirig obtenerPorPreguntaYIdLsDirigido(String pregunta, Long idLsDirigido);

    /**
     * Metodo que permite consultar una pregunta de viabilidad por la llave de unicidad
     *
     * @param idPreguntaViab ID de la pregunta de viabilidad a filtrar
     * @param idLsDirigido   Long que represnta el identificador de hacia quien va dirigido la pregunta
     * @return un objeto de tipo BpPreguntaViabilidad
     */
    public BpPregViabilidadDirig obtenerPoridPreguntaYIdLsDirigido(Long idPreguntaViab, Long idLsDirigido);

    /**
     * Metodo que permite obtener todas las BpPregViabilidadDirig por medio de su identificador de pregunta de viabilidad
     *
     * @param idPreguntaViab Long que represneta el idenficador de la pregunta de viabilidad
     * @return una lista BpPregViabilidadDirig
     */
    public List<BpPregViabilidadDirig> obtenerTodosPoridPregunta(Long idPreguntaViab);

    /**
     * Metodo que permite obtener todas las BpPregViabilidadDirig por medio del identificador de la lista simple dirigido
     *
     * @param idLsDirigido Long que representa el identificador del argumento de lista simple
     * @return una lista BpPregViabilidadDirig
     */
    public List<BpPregViabilidadDirig> obtenerTodosPorIdLsDirigido(Long idLsDirigido);

    /**
     * Metodo que permite eliminar todos los registros por medio del identificador de la pregunta
     *
     * @param idPreguntaViab Long que representa el identificador de la pregunta
     */
    public void eliminarTodosPorIdPregunta(Long idPreguntaViab);

}
