/**
 * 
 */
package co.gov.sdp.spdd.core.pa.controller.pacarguemasivo;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import co.gov.sdp.nhspdd.common.dto.CargaAchivoDTO;
import co.gov.sdp.nhspdd.common.dto.CarguePlanoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.controller.carga.ArchivoProcesadoCargaController;
import co.gov.sdp.spdd.core.iservice.carga.IArchivoProcesadoCargaConsultar;
import co.gov.sdp.spdd.core.pa.icontroller.pacarguemasivo.IPaCargueMasivoController;
import co.gov.sdp.spdd.core.pa.iservice.pacarguemasivo.IPaCargueMasivoRegistrarService;

/**
 * Clase que contiene los metodos y servicios para el cargue masivo pa
 * @author Jose Alvaro Rodriguez Botero
 * @version 1.0 17/02/2021
 */
@RestController
public class PaCargueMasivoController implements IPaCargueMasivoController {
	
	// Servicio de consulta para archivo procesado
		@Autowired
		IArchivoProcesadoCargaConsultar consultar;

		// Servicio de registro para archivo procesado
		@Autowired
		IPaCargueMasivoRegistrarService registrar;

		/**
		 * Logger
		 */
		@Autowired
		SPDDLogger spddLogger;

	@PostMapping(NHSPDDConstantes.CORE_CONTROLLER_PACARGUE_MASIVO_CARGAR_PLANO)
	@Override
	public CarguePlanoDTO crearArchivoProcesado(@RequestParam("file2") MultipartFile archivo,
			@RequestParam("tema") Long tema, @RequestParam("usuario") String usuario,
			@RequestParam("modulo") Long modulo)
			throws SpddExceptions {
		CarguePlanoDTO respuesta = new CarguePlanoDTO();
		CargaAchivoDTO peticion = new CargaAchivoDTO();
		peticion.setUsuario(usuario);
		peticion.setTema(tema);
		peticion.setModulo(modulo);
		peticion.setNombreArchivo(archivo.getOriginalFilename());
		
		try {
			respuesta = registrar.cargarArchivoProcesado(archivo.getInputStream(), peticion);
		} catch (IOException e) {
			respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
			respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
					PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));

			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_IO_FILE,
							PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ArchivoProcesadoCargaController.class);
		} catch (DataAccessException E) {
			respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
			respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
					PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));

			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL,
							PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, ArchivoProcesadoCargaController.class);
		} catch (SpddExceptions E) {
			respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
			respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
					PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));

			spddLogger.mensajeLogger(
					NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, respuesta.getLenguaje()),
					NHSPDDConstantes.SEVERIDAD_FATAL, PaCargueMasivoController.class);
		}
		return respuesta;
	}
	
}
