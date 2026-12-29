package co.gov.sdp.spdd.core.pa.service.papoai;

import java.math.BigDecimal;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.spdd.util.MetodosRest;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.pa.iservice.papoai.IPaPOAIModificarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;

/**
 * Clase que contiene los metodos y servicios para la modificacion de Pa POAI
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/2020
 */
@Service

public class PaPOAIModificarService extends TipoReferenciaConversion implements IPaPOAIModificarService {

	/**
	 * Inyeccion del SessionFacade del modulo PA
	 */

	@Autowired
	ISessionFacadePA sessionFacadePA;

	/**
	 * Inyección del SessionFacade del modulo AFS
	 */
	@Autowired
	ISessionFacadeAFS sessionFacadeAFS;

	/**
	 * Inyecciones utiles
	 */

	@Autowired
	SPDDLogger spddLogger;

	@Autowired
	ObjectMapper objectMapper;

	@Autowired
	AuditoriaUtil auditoria;

	@Autowired
	AppCoreUtil appCoreUtil;

	@Autowired
	MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

	@Override
	public PaAfsPOAIGlobalDTO modificarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion)
			throws SpddExceptions, JsonProcessingException {
		PaAfsPOAIGlobalDTO respuesta = new PaAfsPOAIGlobalDTO();
		ReglaNegocioLsDTO reglaNegocioEstadoPoaiGlobalCerrado = sessionFacadeAFS
				.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PA_AFS_POAI_GLOBAL_ABIERTO);
		PaAfsPOAIGlobalDTO aux = sessionFacadePA.obtenerPaAfsPOAIGlobalPorIdPOAIGlobal(peticion.getIdPOAIGlobal());
		PaAfsPOAIGlobalDTO original = SerializationUtils.clone(aux);
		ReglaNegocioLsDTO reglaNegocioClasificacionEIC = sessionFacadeAFS
				.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_CLASIFICACION_EIC);
		EntidadDTO entidadDTO = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());
		ParametroGeneralDTO parametroMilesEIC = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_VALIDACION_EIC_POAI);
		ParametroGeneralDTO parametroMilesOtras = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_VALIDACION_OTRAS_CLS_POAI);
		if ((entidadDTO.getIdLsClasificacion().equals(reglaNegocioClasificacionEIC.getValor()) && parametroMilesEIC.getArgumento().trim().equalsIgnoreCase(NHSPDDConstantes.VALOR_VALIDACION_EIC_POAI_ACTIVO)
				|| !entidadDTO.getIdLsClasificacion().equals(reglaNegocioClasificacionEIC.getValor()) && parametroMilesOtras.getArgumento().trim().equalsIgnoreCase(NHSPDDConstantes.VALOR_VALIDACION_EIC_POAI_ACTIVO))
				&& !peticion.getCuotaPOAI().remainder(new BigDecimal("1000")).equals(new BigDecimal("0.00"))
				&& !peticion.getCuotaPOAI().remainder(new BigDecimal("1000")).equals(new BigDecimal("0"))){
			respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
			respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CUOTA_POAI_INCORRECTO_MILES,
					PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
			return respuesta;
		}
		if (aux.getIdPOAIGlobal() != null) {

			if (!aux.getCodigoEntidad().equals(peticion.getCodigoEntidad())) {
				PaAfsPOAIGlobalDTO validadorUnicidad = sessionFacadePA
						.obtenerPaAfsPOAIGlobalPorIdPlanDesarrolloVigenciaYCodigoEntidad(peticion.getIdPlanDesarrollo(),
								peticion.getVigencia(), peticion.getCodigoEntidad());

				if (validadorUnicidad.getIdPOAIGlobal() == null) {

					GenericoDTO paAfsPoaiDTO = sessionFacadePA.obtenerTodosPaAfsPOAIPorIdPddYVigencia(
							peticion.getIdPlanDesarrollo(), peticion.getVigencia());
					if (!paAfsPoaiDTO.getLstObjectsDTO().isEmpty()) {

						List<PaAfsPOAIDTO> listaPaAfsPOAIGlobal = objectMapper
								.convertValue(paAfsPoaiDTO.getLstObjectsDTO(), typeReferenceListPaAfsPOAIDTO);
						if (listaPaAfsPOAIGlobal.get(0).getIdLsEstadoPOAI()
								.equals(reglaNegocioEstadoPoaiGlobalCerrado.getValor())) {
							peticion.setIdPaPOAI(aux.getIdPaPOAI());
							respuesta = sessionFacadePA.guardarPaAfsPOAIGlobal(peticion);
							peticion.setEstadoCuotaGlobal(respuesta.getEstadoCuotaGlobal());
							RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
									NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
											+ aux.getCodigoEntidad(),
									new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
									});
							RespuestaApiDTO<EntidadSeguridadDTO> entidades2 = entidad.get(
									NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
											+ peticion.getCodigoEntidad(),
									new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
									});

							aux.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
							peticion.setNombreEntidad(entidades2.getObjetos().get(0).getNombre());

							PddDTO planDesarrollo = sessionFacadeAFS.consultarPddPorId(peticion.getIdPlanDesarrollo());
							peticion.setNombrePlanDesarrollo(planDesarrollo.getNombrePlan());

							respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
							respuesta.setMsgRespuesta(
									NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO,
											PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

							PaAfsPOAIGlobalDTO modificado = sessionFacadePA.obtenerPaAfsPOAIGlobalPorIdPOAIGlobal(peticion.getIdPOAIGlobal());
							//2 Mayo
							auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original,modificado),
									NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
									NHSPDDConstantes.EVENTO_PA_MODIFICAR_AFS_POAI);
						} else {
							respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
							respuesta.setMsgRespuesta(
									NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CUOTA_POAI_GLOBAL_NO_ABIERTA,
											PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
						}
					}

				} else {
					respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
					respuesta.setMsgRespuesta(
							NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
									PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
				}
			} else {

				GenericoDTO paAfsPoaiDTO = sessionFacadePA
						.obtenerTodosPaAfsPOAIPorIdPddYVigencia(peticion.getIdPlanDesarrollo(), peticion.getVigencia());
				if (!paAfsPoaiDTO.getLstObjectsDTO().isEmpty()) {

					List<PaAfsPOAIDTO> listaPaAfsPOAIGlobal = objectMapper.convertValue(paAfsPoaiDTO.getLstObjectsDTO(),
							typeReferenceListPaAfsPOAIDTO);
					if (listaPaAfsPOAIGlobal.get(0).getIdLsEstadoPOAI()
							.equals(reglaNegocioEstadoPoaiGlobalCerrado.getValor())) {
						peticion.setIdPaPOAI(aux.getIdPaPOAI());
						respuesta = sessionFacadePA.guardarPaAfsPOAIGlobal(peticion);
						respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
						respuesta.setMsgRespuesta(
								NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EDITAR_PA_AFS_POAI_CORRECTO,
										PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

						RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
								NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
										+ aux.getCodigoEntidad(),
								new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
								});
						RespuestaApiDTO<EntidadSeguridadDTO> entidades2 = entidad.get(
								NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
										+ peticion.getCodigoEntidad(),
								new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
								});

						aux.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
						peticion.setNombreEntidad(entidades2.getObjetos().get(0).getNombre());
						peticion.setEstadoCuotaGlobal(respuesta.getEstadoCuotaGlobal());

						PddDTO planDesarrollo = sessionFacadeAFS.consultarPddPorId(peticion.getIdPlanDesarrollo());
						peticion.setNombrePlanDesarrollo(planDesarrollo.getNombrePlan());

						PaAfsPOAIGlobalDTO modificado = sessionFacadePA.obtenerPaAfsPOAIGlobalPorIdPOAIGlobal(peticion.getIdPOAIGlobal());

						//2 Mayo
						auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original,modificado),
								NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
								NHSPDDConstantes.EVENTO_PA_MODIFICAR_AFS_POAI);
					} else {
						respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
						respuesta.setMsgRespuesta(
								NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CUOTA_POAI_GLOBAL_NO_ABIERTA,
										PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
					}
				}
			}
		} else {
			respuesta = new PaAfsPOAIGlobalDTO();
			respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
			respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
					PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
		}

		return respuesta;
	}
}
