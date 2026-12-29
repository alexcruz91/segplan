package co.gov.sdp.spdd.data.dao.interfaces.afs;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.FuncionarioClaveEntidad;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interfaz de servicio repositorio para manejar las consultas basicas a la base
 * de datos de la entidad Funcionario Clave Entidad
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface IFuncionarioClaveEntidadServiceRepo
		extends IOperacionesBasicasFacade<FuncionarioClaveEntidad, Long>, Serializable {



	/**
	 * Metodo que permite obtener un EstadoServicio filtrado por campo inicio y limite
	 *
	 * @param funcionarioClaveEntidadDTO objeto DTO de tipo filtrarPorCampo que contiene la informacion solicitada.
	 * @param inicio                     long que indica la pagina
	 * @param limite                     Integer que indica la cantidad de elementos a filtrar
	 * @return un objeto de tipo filtrarPorCampo con la informacion filtrada
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FiltroDTO filtrarPorCampo(FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO, Long inicio, Integer limite)
			throws SpddExceptions;


	/**
	 * Metodo que permite obtener funcionario por entidad mediante codigo entidad
	 *
	 * @param codigoEntidad string que indica coigo de la entidad
	 * @return una lista de tipo FuncionarioClaveEntidad con la informacion solicitada
	 */
	public List<FuncionarioClaveEntidad> obtenerFuncionarioPorEntidad(String codigoEntidad);

	/**
	 * Metodo que permite validar funcionario por idfuncion y mediante codigo entidad
	 * @param codigoEntidad string que indica coigo de la entidad
	 * @param idLsFuncion   long de Id de la funcion
	 * @return Funcionario Clave Entidad
	 * @throws SpddExceptions Excepcion general de Segplan
	 */
	public FuncionarioClaveEntidad validarFuncionarioPorIdLsFuncionYEntidad(String codigoEntidad, Long idLsFuncion)
			throws SpddExceptions;

	/**
	 * Metodo que permite validar funcionario por codigo entidad y mediante idLsfuncion
	 * @param codigoEntidad string que indica coigo de la entidad
	 * @param idLsFuncion long de Id de la funcion
	 * @return Funcionario Clave Entidad
	 */
    List<FuncionarioClaveEntidad> validarFuncionariosPorEntidadYFuncion(String codigoEntidad, Long idLsFuncion);
}
