package co.gov.sdp.spdd.core.service.administracion;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ComponenteGestionUsuarioDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.IComponenteGestionUsuarioRegistrar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IComponenteGestionUsuarioServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IComponenteGestionUsuarioRepo;
import co.gov.sdp.spdd.data.mapper.ComponenteGestionUsuarioMapper;
import co.gov.sdp.spdd.data.model.afs.ComponenteGestionUsuario;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Esta clase tiene todos los metodos de registrar de la entidad
 * componenteGestionUsuario
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 *
 */
@Service
public class ComponenteGestionUsuarioRegistrar implements IComponenteGestionUsuarioRegistrar {

	/**
	 * Este objeto maneja los metodos de bases de dato de componenteGestionUsuario
	 */
	@Autowired
	IComponenteGestionUsuarioServiceRepo componenteGestionUsuarioServiceRepo;
	
	/**
	 * 
	 */
	@Autowired
	IComponenteGestionUsuarioRepo repo;

	/**
	 * Este objeto maneja el traslado de dto a entidad y viceversa de
	 * componenteGestionUsuario
	 */
	@Autowired
	ComponenteGestionUsuarioMapper componenteGesionUsuarioMapperImpl;

	/**
	 * 
	 */
	@Autowired
	ISessionFacadeAFS sessionFacadeAFS;

	/**
	 * 
	 */
	@Autowired
	SPDDLogger spddLogger;
	
	/**
	 * Auditoria
	 */
	@Autowired
	AuditoriaUtil auditoria;
	

	@Override
	public ComponenteGestionUsuarioDTO crearGestionComponenteUsuario(ComponenteGestionUsuarioDTO peticion)
			throws SpddExceptions, JsonProcessingException {
        List<ComponenteGestionUsuario> lista=repo.findByUsuario(peticion.getCodigoUsuario());
        ComponenteGestionUsuarioDTO anterior = new ComponenteGestionUsuarioDTO();
		StringBuilder concatenados = new StringBuilder();
        String separador = "";
        if(!lista.isEmpty()) {
        	List<ComponenteGestionUsuarioDTO> listaRespuesta = componenteGesionUsuarioMapperImpl
    				.componenteGestionUsuarioEntitiesToDTO(lista);
        	for (ComponenteGestionUsuarioDTO componenteGestionUsuarioDTO : listaRespuesta) {
        		concatenados = new StringBuilder(concatenados + separador + componenteGestionUsuarioDTO.getIdComponenteGestion());
				separador = ";";
			}
        	anterior.setStringConcatenado(String.valueOf(concatenados));
        	
        repo.deleteAll(lista);
        }
        anterior.setCodigoUsuario(peticion.getCodigoUsuario());
		ComponenteGestionUsuarioDTO respuesta = new ComponenteGestionUsuarioDTO();
		ComponenteGestionUsuarioDTO original = new ComponenteGestionUsuarioDTO();
		String[] split = peticion.getStringConcatenado().split(";");
		for (String s : split) {
			if (!s.equals("")) {
				Long idComponenteGestion = Long.parseLong(s);
				peticion.setIdComponenteGestion(idComponenteGestion);
				respuesta = sessionFacadeAFS.guardarComponenteGestionusuario(peticion);

				respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
				respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
						NHSPDDConstantes.MENSAJE_ASIGNAR_COMPONENTE_GESTION_USUARIO_CORRECTO,
						PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
			}
		}
		//3 Mayo
		auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS, NHSPDDConstantes.EVENTO_ASIGNAR_COMPONENTES_GESTION);
		return respuesta;
	}
}
