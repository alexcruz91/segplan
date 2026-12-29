package co.gov.sdp.spdd.data.serviciofacade.afs;

import java.io.Serializable;
import java.util.List;

import org.springframework.stereotype.Component;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpPregViabilidadDirig;

/**
 * Clase que contiene los servicios de repositorio para el modulo de Session Eliminar AFS para ser implementados
 * y por consiguiente ser utilizados en el facade
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Component
public class SessionEliminarAFS extends SessionAFS implements Serializable {
	
	/**
	 * Atributo de serialización.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 *  Metodo que permite construir un objeto para la inyección del servicio Consultar del módulo AFS
	 */
	public SessionEliminarAFS() {
		super();
	}
	
	/**
	 * Metodo que permite eliminar Componente Gestion Usuario
	 * @param id Long que representa el identificador
	 */
	public void eliminarComponenteGestionUsuario(Long id) {
		componenteGestionUsuarioServiceRepo.eliminar(id);
	}
	
	/**
	 * Metodo que permite eliminar Informacion Presupuestal
	 * @param id Long que representa el identificador
	 */
	public void eliminarInformacionPresupuestal(Long id) {
		informacionPresupuestalServiceRepo.eliminar(id);
	}
	
	/**
	 * Metodo que permite eliminar Proyecto Inversion Usuario
	 * @param id Long que representa el identificador
	 */
	public void eliminarProyectoInversionUsuario(Long id) {
		proyectosInversionUsuarioServiceRepo.eliminar(id);
	}
	
	/**
	 * Metodo que permite eliminar un archivo procesado por su identificador
	 * @param idArchivo Long que presenta el identificador del archivo procesado
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarArchivoProcesado(Long idArchivo) throws SpddExceptions {
		archivoProcesadoServiceRepo.eliminar(idArchivo);
	}
	
	/**
	 * Metodo que permite eliminar todos los registros por medio del identificador de la pregunta
	 * @param idPreguntaViab Long que representa el identificador de la pregunta
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarTodosBpPregViabilidadDirigPorIdPregunta(Long idPreguntaViab) throws SpddExceptions {
		bpPregViabilidadDirigServiceRepo.eliminarTodosPorIdPregunta(idPreguntaViab);
	}
	
	/**
	 * Metodo que permite eliminar un PotProyectoInstrumento por el identificador
	 * @param idProyectoInstrumento Long que representa el identificador del PotProyectoInstrumento
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public void eliminarPotProyectoInstrumentoPorId(Long idProyectoInstrumento) throws SpddExceptions {
		potProyectoInstrumentoServiceRepo.eliminar(idProyectoInstrumento);
	}
	
	
}
