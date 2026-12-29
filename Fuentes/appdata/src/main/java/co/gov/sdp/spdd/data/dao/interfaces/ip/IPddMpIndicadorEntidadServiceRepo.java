package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicadorEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mp Indicador Entidad de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 12/05/2020
 */
public interface IPddMpIndicadorEntidadServiceRepo extends IOperacionesBasicasFacade<PddMpIndicadorEntidad, Long> {

    /**
     * Metodo que permite obtener Todos los Indicadores Meta Entidad
     * @param idIndProd Long que contiene el id para filtrar la consulta
     * @param pageable  objeto de tipo Pageable que contiene informacion para filtrar la consulta
     * @return un objeto tipo PddMpIndicadorEntidad que contiene los indicadores filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    Page<PddMpIndicadorEntidad> obtenerTodosIndicadoresMetaEntidad(Long idIndProd, Pageable pageable)
            throws SpddExceptions;

    /**
     * Metodo que permite validar Indicador Entidad
     *
     * @param idIndProd     Long que contiene el id para filtrar la consulta
     * @param codigoEntidad string que representa el codigo de la entidad para filtrar la consulta
     * @return objeto de tipo PddMpIndicadorEntidad que contiene la validacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddMpIndicadorEntidad validarIndicadorEntidad(String codigoEntidad, Long idIndProd) throws SpddExceptions;

    /**
     * Metodo que permite sumar Ponderaciones Entidades Meta Producto
     * @param idMetaProdInd Long que contiene el id para filtrar la consulta
     * @return Float que contiene la suma de las ponderaciones
     * @throws SpddExceptions excepcion general de Segplan
     */
    Float sumarPonderacionesEntidadesMetaProducto(Long idMetaProdInd) throws SpddExceptions;

    /**
     * Metodo que permite obtenertodos los PddMpIndicadorEntidad asociados a un MPIndicador
     * @param idMetaProdInd Long que contiene el id para filtrar la consulta
     * @return Lista que contiene todos los asociados amp indicador
     */
    List<PddMpIndicadorEntidad> obtenerTodosAsociadosAMPIndicador(Long idMetaProdInd);

    /**
     * Metodo que permite llamar al proceso almacenado en BD que calcula la ponderacion para todos los MpIndicadorEntidad
     * @param pIdMetaProdIndicador Long que representa el identificador del meta producto indicador al cual estan
     *                              asociados todos los registros
     */
    void calcular_ponderacion_pddmpindicadorentidad(Long pIdMetaProdIndicador);

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad por idMetaProducto
     * @param idMetaProducto Long que contiene el id para filtrar la consulta
     * @return lista que contiene los Pdd Mp Indicadores de Entidad filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMpIndicadorEntidad> obtenerPddMpIndicadorEntidadPorIdMetaProducto(Long idMetaProducto)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad asociados a un pdd por medio de la estructura
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de PddMpIndicadorEntidad
     */
    List<PddMpIndicadorEntidad> obtenerTodosPorIdPlanDesarrolloParaFuncionBalanceo(Long idPlanDesarrollo);

    /**
     * Metodo que permite obtener todos los PddMpIndicadorEntidad filtrados y paginados
     * @param pddMpIndicadorEntidadDTO Objeto de tipo PddMpIndicadorEntidadDTO que contiene la informacion del paginado
     * @param inicio                   Long que representa el inicio del paginado
     * @param limite                   Integer que representa el final del paginado
     * @return un objeto de filtroDTO con la informacion filtrada y paginada
     */
    FiltroDTO obtenerTodosFiltrados(PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO, Long inicio, Integer limite);

    /**
     * Obtiene el indicador entidad por el ID de la meta prod ind y el codigo de entidad
     * @param idMetaProdInd Long que representa el ID del indicador
     * @param codigoEntidad String que representa el Codigo de la entidad
     * @return un Objeto de tipo PddMpIndicadorEntidad con el registro encontrado
     */
    PddMpIndicadorEntidad consultarMpIndicadorEntidadPorMetaProdIndYEntidad(Long idMetaProdInd, String codigoEntidad);

    /**
     * Metodo que permite consultar Mp Indicador Entidad por Meta Prod Ind
     *
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un objeto de tipo PddMpIndicadorEntidadDTO con la informacion requerida
     */
    List<PddMpIndicadorEntidad> consultarMpIndicadorEntidadPorMetaProdInd(Long idMetaProdInd);
}
