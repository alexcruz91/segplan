package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;

import co.gov.sdp.nhspdd.common.dto.EstructuraMetaDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.EstructuraMeta;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Estructuta Meta
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IEstructuraMetaServiceRepo extends IOperacionesBasicasFacade<EstructuraMeta, Long>, Serializable  {

	/**
	 * Metodo que permite obtener un EstadoServicio filtrado por campo inicio y limite
	 *
	 * @param peticion    objeto DTO de tipo filtrarPorCampo que contiene la informacion solicitada.
	 * @param inicio      long que indica la pagina
	 * @param limite      Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(EstructuraMetaDTO peticion, Long inicio, Integer limite) throws SpddExceptions;

	/**
	 * Metodo que permite validar UnidadMedida Y Verbo de una estructura
	 *
	 * @param unidadMedida long que indica sector linea de inversion
	 * @param verbo        long que indica vategoria linea de inversion
	 * @return un objeto de tipo validarUnidadMedidaYVerbo
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public EstructuraMeta validarUnidadMedidaYVerbo(Long unidadMedida, Long verbo) throws SpddExceptions;
}
