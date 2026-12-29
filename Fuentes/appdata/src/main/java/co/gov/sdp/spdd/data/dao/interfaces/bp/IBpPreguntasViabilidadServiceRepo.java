package co.gov.sdp.spdd.data.dao.interfaces.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpPreguntasViabilidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a BpPreguntas Viabilidad que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author nicolas Zuluaga
 * @version 1.0 01/08/2020
 */
public interface IBpPreguntasViabilidadServiceRepo extends IOperacionesBasicasFacade<BpPreguntasViabilidad, Long>, Serializable {

	/**
	 * Metodo que permite filtrar por algun campo en especifico y paginar los registros de PreguntasViabilidadDTO
	 * @param peticion objeto DTO de tipo BpPreguntasViabilidadDTO que contiene la informacion para filtrar y paginar
	 * @param inicio   long que indica la pagina
	 * @param limite   Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo FiltroDTO con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(BpPreguntasViabilidadDTO peticion,Long inicio,Integer limite) throws SpddExceptions;
	
	/**
	 * Metodo que permite obtener todas la preguntas viables disponibles en orden ascendente
	 * @return una lista de preguntas viables
	 */
	public List<BpPreguntasViabilidad> obtenerTodosDisponiblesOrdenadosASC();
	
	/**
	 * Metodo que permite consultar una pregunta de viabilidad por su llave de unicidad
	 * @param pregunta String que representa la pregunta
	 * @return un objeto de tipo BpPreguntaViabilidad
	 */
	public BpPreguntasViabilidad obtenerPorPregunta(String pregunta);
	
	/**
	 * Metodo que permite consultar las preguntas de viabilidad por el identificador del argumetno de lista simple
	 * @param idLsDirigido Long que representa el identificador del argurmento de lista simple
	 * @return una lista de BpPreguntasViabilidad
	 */
	public List<BpPreguntasViabilidad> obtenerTodosPorIdLsDirigido(Long idLsDirigido);
}
