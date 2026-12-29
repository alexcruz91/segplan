package co.gov.sdp.spdd.core.service.administracion;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.ComponenteGestionUsuarioDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.IComponenteGestionUsuarioEliminar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IComponenteGestionUsuarioServiceRepo;
import co.gov.sdp.spdd.data.mapper.ComponenteGestionUsuarioMapper;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Clase que tiene los metodos de eliminar relacionado con componente gestion
 * usuario
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 *
 */
@Service
public class ComponenteGestionUsuarioEliminar implements IComponenteGestionUsuarioEliminar {

    @Autowired
    IComponenteGestionUsuarioServiceRepo componenteGestionUsuarioServiceRepo;

    @Autowired
    ComponenteGestionUsuarioMapper componenteGesionUsuarioMapperImpl;

    @Autowired
	ISessionFacadeAFS sessionFacadeAfs;

    @Autowired
    SPDDLogger spddLogger;
    
    @Autowired
	AuditoriaUtil auditoria;

    @Override
    public ComponenteGestionUsuarioDTO eliminarComponenteUsuario(
            ComponenteGestionUsuarioDTO componenteGestionUsuarioDTO) throws SpddExceptions, JsonProcessingException {

    	sessionFacadeAfs.eliminarComponenteGestionUsuario(componenteGestionUsuarioDTO.getIdComponenteGestion());
        componenteGestionUsuarioDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        componenteGestionUsuarioDTO.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REMOVER_COMPONENTE_GESTION_USUARIO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, componenteGestionUsuarioDTO.getLenguaje()));
        return componenteGestionUsuarioDTO;
    }
}
