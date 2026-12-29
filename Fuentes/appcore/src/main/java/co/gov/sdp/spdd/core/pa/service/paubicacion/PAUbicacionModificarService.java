package co.gov.sdp.spdd.core.pa.service.paubicacion;

import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.paubicacion.IPAUbicacionEliminarService;
import co.gov.sdp.spdd.core.pa.iservice.paubicacion.IPAUbicacionModificarService;
import co.gov.sdp.spdd.core.pa.iservice.paubicacion.IPAUbicacionRegistrarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de Ubicacion. Permite que el controlador pueda utilizar los
 * servicios de Modificar
 *
 * @author Juan Sebastian Gonzalez
 * @version 1.0 09/11/2020
 */
@Service
public class PAUbicacionModificarService implements IPAUbicacionModificarService {

	/**
	 * Inyeccion del SessionFacade del modulo PA
	 */
	@Autowired
	ISessionFacadePA sessionFacadePA;

	@Autowired
	AppCoreUtil appCoreUtil;

	@Autowired
	IPAUbicacionEliminarService pAUbicacionEliminarService;

	@Autowired
	IPAUbicacionRegistrarService pAUbicacionRegistrarService;

	@Autowired
	AuditoriaUtil auditoria;

	@Override
	public PaActUbicacionDTO modificarPaActUbicacion(PaActUbicacionDTO peticion)
			throws SpddExceptions, JsonProcessingException {

		PaActUbicacionDTO aux = new PaActUbicacionDTO();

		PaActUbicacionDTO respuesta = sessionFacadePA.consultarPaActUbicacionPorIdPaUbicacion(peticion.getIdPaUbicacion());

		if (respuesta != null && respuesta.getIdPaActividad() != null) {
			aux = SerializationUtils.clone(respuesta);
			respuesta = sessionFacadePA.obtenerAsociacionGEOUbicacion(respuesta);
			peticion.setCodLimit(respuesta.getCodLimit());
			respuesta = pAUbicacionRegistrarService.registrarUbicacionDeActividad(peticion);
			//3 Mayo
			auditoria.crearAuditoria(aux.toString(), auditoria.obtenerDiferencias(aux, respuesta), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
					NHSPDDConstantes.EVENTO_PA_MODIFICAR_PA_ACT_UBICACION);
		} else {
			assert respuesta != null;
			appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
					NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
					respuesta.getLenguaje(), null);
		}
		return respuesta;
	}

}
