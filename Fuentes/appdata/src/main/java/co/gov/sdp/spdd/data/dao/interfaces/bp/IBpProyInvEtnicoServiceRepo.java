package co.gov.sdp.spdd.data.dao.interfaces.bp;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a BpProyInvEtnico que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author eleal@sumset.com
 * @version 1.0 06/06/2020
 */
public interface IBpProyInvEtnicoServiceRepo extends IOperacionesBasicasFacade<BpProyInvEtnico, Long>, Serializable {

    /**
     * Metodo que se encarga de obtener todos los registros que hay en BD de la tabla BpProyInvEtnico. Estos registros
     * ya tienene una relación con el proyecto de inversión.
     *
     * @param idPoblacion Long que representa el identificador de BpProyPoblacion para restringir la consultar
     * @param paginador   Objeto de tipo pageable que contiene la informacion para paginar
     * @return Una lista de BpProyInvEtnico con todos los registros correspondientes
     * @throws SpddExceptions Excepcion general de Segplan
     */
    public Page<BpProyInvEtnico> obtenerTodosProyInvEtnicoAsociadosAProyectoInversion(
            Long idPoblacion, Pageable paginador) throws SpddExceptions;

    /**
     * Metodo que permite validar unicidad con las llaves ingresadas como parametro
     *
     * @param idLsEtnico  Long que representa el identificador de Ls Etnico
     * @param idPoblacion Long que representa el identificador del proyecto de inversion poblacion asociado
     * @return un objeto de tipo BpProyInvEtnico con la informacion guardada
     */
    public BpProyInvEtnico obtenerPorIdLsEtnicoYIdPoblacion(Long idLsEtnico, Long idPoblacion);

    /**
     * Metodo que permite obtener todos los BpProyInvEtnico por idPoblacion
     *
     * @param idPoblacion Long que representa el identificador del proyecto de inversion poblacion asociado
     * @return una lista de BpProyInvEtnico con la informacion correspondiente
     * @throws SpddExceptions Excepcion general de Segplan
     */
    public List<BpProyInvEtnico> obtenerTodosBpProyInvEtnicoPorIdPoblacion(Long idPoblacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los grupos etnicos asociados a los proyectos de inversión
     *
     * @param idProyInv Long que representa el identificador del proyecto de inversión
     * @return una lista BpProyInvEtnico con la información correspondiente
     * @throws SpddExceptions Excepcion general de Segplan
     */
    public List<BpProyInvEtnico> obtenerTodosBpProInvEtnicoPorIdProyInv(Long idProyInv) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los BpProyInvEtnico por idPoblacion condicionado
     *
     * @param idPoblacion     Long que representa el identificador del proyecto de inversion poblacion asociado
     * @param idProyInversion lista de tipo Long que representa el identificador del proyecto inversion
     * @return un objeto de tipo GenericoDTO con la información correspondiente
     */
    List<BpProyInvEtnico> obtenerTodosCondicionPoblacionalPorIdLsEtarioYProyectos(List<Long> idPoblacion, List<Long> idProyInversion);
}
