package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PddProblematicaSubLocal;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una Problematica Sublocal de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/2021
 */
public interface IPddProblematicaSubLocalServiceRepo extends IOperacionesBasicasFacade<PddProblematicaSubLocal, Long>, Serializable {

    /**
     * Metodo que permite consultar todos los registros de PddProblematicaSubLocal correspondientes a un identificador de una problematica
     * @param idProblematica Long que representa el identificador de la problematica
     * @return una lista de PddProblematicaSubLocal
     */
    List<PddProblematicaSubLocal> obtenerTodosPorIdProblematica(Long idProblematica);

    /**
     * Metodo que permite eliminar de la BD todos los registros pasados en la lista
     * @param listaPddProblematicaSubLocal Lista de registros que se quiere eliminar
     */
    void eliminarTodos(List<PddProblematicaSubLocal> listaPddProblematicaSubLocal);

    /**
     * Metodo que permite consultar el registro de PddProblematicaSubLocal correspondientes a un identificador de una
     * problematica y el identificador del argumento de lista simple de sublocalizacion
     * @param idProblematica      Long que representa el identificador de la problematica
     * @param idLsSublocalizacion Long que representa el identificador del argumetno de lista simple
     * @return un objeto de tipo PddProblematicaSubLocal que contiene la informacion correspondiente
     */
    PddProblematicaSubLocal obtenerPorIdProblematicaYidLsSublocalizacion(Long idProblematica, Long idLsSublocalizacion);
}
