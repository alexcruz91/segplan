package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a un Mp Indicador de un plan de desarrollo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muñoz
 * @version 1.0 26/03/2020
 */
public interface IPddMpIndicadorServiceRepo extends IOperacionesBasicasFacade<PddMpIndicador, Long> {

	/**
	 * Metodo que permite obtener Todos los Mp Indicadores Meta Producto
	 * @param idMetaProducto Long que contiene el id para filtrar la consulta
	 * @param pageable       objeto de tipo Pageable que contiene informacion para filtrar la consulta
	 * @return un objeto tipo PddMpIndicador que contiene los indicadores filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public Page<PddMpIndicador> obtenerMpIndicadorPorMetaProducto(Long idMetaProducto, Pageable pageable)
			throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los mpIndicador por medio de la meta producto que esta relaciondana
	 * @param idMetaProducto Long que representa el identificador el meta producto
	 * @return una List de mpIndicador
	 */
	List<PddMpIndicador> obtenerTodosPorIdMetaProducto(Long idMetaProducto);
	
	/**
	 * Metodo que permite valdiar la meta producto con el indicador
	 * @param idMetaProducto Long que representa el id del meta producto
	 * @param idIndicador    Long que contiene el id del Indicador para filtrar la consulta
	 * @return un objeto tipo PddMpIndicador que contiene los indicadores filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddMpIndicador validarMetaProductoIndicador(Long idMetaProducto, Long idIndicador) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos los PddMpIndicador desbalanceados
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
	 * @return una lista de PddMpIndicador con la informacion correspondientes.
	 */
	public List<PddMpIndicador> obtenerTodosDesbalanceados(Long idPlanDesarrollo);

	/**
	 * Metodo que permite sumar Ponderaciones MpIndicador
	 * @param idMetaProducto Long que representa el id del meta producto
	 * @return Float que contiene la suma de la ponderacion total
	 */
	public Float sumarPonderacionesMpIndicador(Long idMetaProducto);

	/**
	 * Metodo que permite obtener Todos Ordenados ASC
	 * @return lista con los Pdd Mp indicadores ordenados
	 */
	public List<PddMpIndicador> obtenerTodosOrdenadosASC();

    PddMpIndicador obtenerUltimoRegistro();

    /**
	 * Metodo que permite obtener todos los los PddMpIndicador asociados a un meta producto
	 * @param pddMpIndicadorDTO Objeto de tipo PddMpIndicadorDTO que contiene la informacion del paginado
	 * @param inicio            Long que representa el inicio del paginado
	 * @param limite            Integer que representa el final del paginado
	 * @return un objeto de filtroDTO con la informacion filtrada y paginada
	 */
	public FiltroDTO obtenerTodosAsociadosAMetaProductoFiltrado(PddMpIndicadorDTO pddMpIndicadorDTO, Long inicio,
			Integer limite);

	/**
	 * Metodo que permite obtener todos los PddMpIndicador desbalanceados para el Pdl
	 * @param idPlanLocal Long que representa el identificador del plan local
	 * @return una lista de PddMpIndicador con la informacion correspondientes.
	 */
	public List<PddMpIndicador> obtenerTodosDesbalanceadosDePdl(Long idPlanLocal);

	/**
	 * Metodo que permite guardar todos los mpIndicadores enviados como parametro
	 * @param lista lista de objeto de tipo PddMpIndicador con datos a guardar
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void guardarMpIndicadores(List<PddMpIndicador> lista) throws SpddExceptions;

	/**
	 * Metodo que permite obtener todos mpIndicadores relacionados a un pdd por
	 * @param idPdd Long que representa el identificador del plan de desarrollo
	 * @return una lista de PddMpIndicador con la informacion correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<PddMpIndicador> obtenerTodosPddMpIndicadorPorPdd(Long idPdd) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener todos los MpIndicador relacionados al pdd por medio de la estructura
	 * @param idPlanDesarrollo Long que representa el identificador del pdd
	 * @return una lista de PddMpIndicador
	 */
	public List<PddMpIndicador> obtenerTodosPorIPlanDesarrolloParaFuncionBalanceo(Long idPlanDesarrollo);
}
