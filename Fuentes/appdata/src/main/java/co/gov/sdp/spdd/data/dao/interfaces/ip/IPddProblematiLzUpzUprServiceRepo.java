package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PddProblematiLzUpzUpr;
import co.gov.sdp.spdd.data.model.ip.PddProblematicaSubLocal;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una ProblematiLz Upz Upr de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 01/02/2021
 */
public interface IPddProblematiLzUpzUprServiceRepo extends IOperacionesBasicasFacade<PddProblematiLzUpzUpr, Long>, Serializable {

    /**
     * Metodo que permite obtener todas las PddProblematiLzUpzUpr por el identificador de la problematica
     * @param idProblematica Long que representa el identificador de la problematica
     * @return una lista de PddProblematiLzUpzUpr
     */
    List<PddProblematiLzUpzUpr> obtenerTodosPorIdProblematica(Long idProblematica);

    /**
     * Metodo que permite eliminar todos los registros pasados en la lista
     * @param listaPddProblematiLzUpzUpr Lista de registros que se desean eliminar
     */
    void eliminarTodos(List<PddProblematiLzUpzUpr> listaPddProblematiLzUpzUpr);

    /**
     * Metodo que permite obtener el registro de PddProblematiLzUpzUpr por el identificador de la llave de unicidad
     * @param idProblematicaSublocal Long que representa el identificador de la problematica Sublocal para filtrar la consulta
     * @param idLsUprUpz             Long que contiene el id ls Upr Upz para filtrar la consulta
     * @return un objeto de tipo PddProblematiLzUpzUpr que contie la informacion filtrada
     */
    PddProblematiLzUpzUpr obtenerPorIdProblematicaSublocalYIdLsUprUpz(Long idProblematicaSublocal, Long idLsUprUpz);

    /**
     * Metodo que permite obtener el registro de PddProblematiLzUpzUpr por el identificador de su foranea
     * @param idProblematicaSubLocal Long que representa el identificador de la problematica Sublocal para filtrar la consulta
     * @return un lista de tipo PddProblematiLzUpzUpr que contiene la informacion filtrada
     */
    List<PddProblematiLzUpzUpr> obtenerTodosPorIdProblematicaSublocal(Long idProblematicaSubLocal);

}
