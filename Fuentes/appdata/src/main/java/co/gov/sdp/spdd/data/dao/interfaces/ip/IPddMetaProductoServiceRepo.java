package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMeta;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a una Meta Producto de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 26/03/2020
 */
public interface IPddMetaProductoServiceRepo extends IOperacionesBasicasFacade<PddMetaProducto, Long> {

    /**
     * Metodo que permite obtener meta producto
     * @param idMetaResultado Long que contiene el id para filtrar la consutla
     * @return Lista que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProducto> obtenerPorMetaResultado(Long idMetaResultado) throws SpddExceptions;


    /**
     * Metodo que permite cargar Meta Plan
     * @param id_pa_actividad Long que contiene el cid pa actividad para realizar el cargue
     * @param id_pa_ubicacion Long que contiene el cid pa ubicacion para realizar el cargue
     * @return String que contiene un mensaje de exito o fracaso
     * @throws SpddExceptions excepcion general de Segplan
     */
    String cargarMetaPlan(Long id_pa_actividad, Long id_pa_ubicacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Meta Productos
     * @param pddMetaProductoDTO objeto tipo PddMetaProductoDTO que contiene la informacion a registrar
     * @param inicio             Long que representa el inicio de la paginacion
     * @param limite             Integer que representa el final de la paginacion
     * @return un objeto de tipo FiltroDTO con la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO obtenerTodosMetaProductos(PddMetaProductoDTO pddMetaProductoDTO, Long inicio, Integer limite)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PddMetaProducto que estan desbalanceados
     * @param idPlanDesarrollo Long que representa el ID del plan de desarrollo para filtrar la consulta
     * @return una lista de tipo PddMetaProducto con la informacion correspondientes.
     */
    List<PddMetaProducto> obtenerTodosDesbalanceados(Long idPlanDesarrollo);

    /**
     * Metodo que permite sumar Ponderaciones Meta Producto
     * @param idMetaResultado Long que contiene el id para filtrar la consutla
     * @return Float que contiene la suma de la ponderacion total
     * @throws SpddExceptions excepcion general de Segplan
     */
    Float sumarPonderacionesMetaProducto(Long idMetaResultado) throws SpddExceptions;

    /**
     * Metodo que permite sumar Ponderaciones Meta Producto Relacionadas A Pdl
     * @param idPddMrPdl long que contiene el id del PddMrPdl para filtrar la consulta
     * @return Float que contiene la suma de la ponderacion total
     * @throws SpddExceptions excepcion general de Segplan
     */
    Float sumarPonderacionesMetaProductoRelacionadasAPdl(Long idPddMrPdl) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todos Por Id Meta Resultado
     * @param idMetaResultado Long que contiene el id para filtrar la consutla
     * @return Lista que contiene la informacion filtrada
     */
    List<PddMetaProducto> obtenerTodosPorIdMetaResultado(Long idMetaResultado);

    /**
     * Metodo que permite obtener Todos los Ordenados ASC
     * @return Lista que contiene la informacion filtrada
     */
    List<PddMetaProducto> obtenerTodosOrdenadosASC();

    PddMetaProducto obtenerUltimoRegistro();

    /**
     * Metodo que permite obtener todos los meta productos asociados a un metaresultado
     * @param metaProdDTO objeto de tipo PddMetaProductoDTO que contiene la informacion necesaria para filtrar la consulta
     * @param inicio      Long que representa el inicio de la paginacion
     * @param limite      Integer que representa el final de la paginacion
     * @return Lista que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    FiltroDTO obtenerTodosMetaProductosAsociadosAMetaRFiltrado(PddMetaProductoDTO metaProdDTO, Long inicio,
                                                               Integer limite) throws SpddExceptions;

    /**
     * Método que permite obtener todos los meta productos asociados a una meta de resultado para consumir por front
     * @param idMetaResultado Long que representa el identificador de la meta de resultado
     * @return Lista que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdMetaResultado(Long idMetaResultado)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los metaResultado de un pdd
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return Lista que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPdd(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite consultar todos los PddMetaProducto que estan desbalanceados para el plan de desarrollo local
     * @param idPlanLocal Long que representa el identificador del plan de desarrollo local por el que se desea buscar
     * @return una lista de tipo PddMetaProducto con la informacion correspondientes.
     */
    List<PddMetaProducto> obtenerTodosDesbalanceadosDePdl(Long idPlanLocal);

    /**
     * Metodo que trae todos los metaProductos por ambas rutas
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return Lista que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProducto> obtenerTodosMetaProductoPorDosRutas(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que trae todos los metaProductos por ambas rutas
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return Lista que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProducto> obtenerTodosMetaProductoPorIdPddRutaProblematica(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite guardar todos los metaProductos enviados como parametro
     * @param lista lista de meta productos a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    void guardarMetaProductos(List<PddMetaProducto> lista) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los metaProducto por Pdd, por la ruta nivel
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return Lista que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPddRutaNivel(Long idPlanDesarrollo)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener las meta productos de una meta resultado de un pdd
     * Nota: Metodo construido para la funcion de balanceo
     * @param idMetaResultado long que contiene el id del PddMrPdl para filtrar la consulta
     * @return Lista que contiene la informacion filtrada
     */
    List<PddMetaProducto> obtenerTodosPorIdMetaResultadoParaFuncionBalanceo(Long idMetaResultado);

    /**
     * Metodo que permite obtener Todos Por Id Pdd Mr Pdl Para Funcion Balanceo
     * @param idPddMrPdl long que contiene el id del PddMrPdl para filtrar la consulta
     * @return Lista que contiene la informacion filtrada
     */
    List<PddMetaProducto> obtenerTodosPorIdPddMrPdlParaFuncionBalanceo(Long idPddMrPdl);

    /**
     * Metodo que permite obtener todos los meta productos relacionados a un pdd
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return una lista de PddMetaProducto
     */
    List<PddMetaProducto> obtenerTodosPddMetaProductoPorIdPddParaFuncionBalanceo(Long idPlanDesarrollo);

    /**
     * Obtiene las metas resultado por el nivel atributo de Proposito
     * @param idAtributo Log que representa el ID atributo a consultar
     * @return una lista de metas producto encontradas
     */
    List<PddMetaProducto> obtenerTodosMetaProductoPorProposito(Long idAtributo);

    /**
     * Metodo que permite obtener Todos Meta Producto Por Proposito Dos Niveles
     * @param idAtributo long que contiene el id del atributo para filtrar la consulta
     * @return Lista que contiene la informacion filtrada
     */
    List<PddMetaProducto> obtenerTodosMetaProductoPorPropositoDosNiveles(Long idAtributo);
}
