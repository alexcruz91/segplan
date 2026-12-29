package co.gov.sdp.spdd.core.pa.service.paubicacion;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaUbicacionUsuarioDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.paubicacion.IPAUbicacionSingletonService;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import java.util.HashMap;

/**
 * Clase que era de la interfaz IPAUbicacionSingletonService
 *
 * @author Freddy Sabogal
 * @version 1.0 19/08/2021
 */
@Service
@Scope("singleton")
public class PAUbicacionSingletonService implements IPAUbicacionSingletonService {

    private final HashMap<String, PaUbicacionUsuarioDTO> listaUsuariosMap = new HashMap<>();

    @Override
    public RespuestaDTO guardarDatosUsuario(PaUbicacionUsuarioDTO paUbicacionUsuarioDTO) {
        listaUsuariosMap.put(paUbicacionUsuarioDTO.getUsuario(), paUbicacionUsuarioDTO);
        RespuestaDTO respuestaDTO = new RespuestaDTO();
        respuestaDTO.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_USUARIO_GUARDADO_SINGLETON, PaqueteMensajeEnum.MENSAJES, null));
        respuestaDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        return respuestaDTO;
    }

    @Override
    public PaUbicacionUsuarioDTO obtenerDatosUsuario(String usuario) {
        PaUbicacionUsuarioDTO paUbicacionUsuarioDTO;
        if(listaUsuariosMap.containsKey(usuario)){
            paUbicacionUsuarioDTO = listaUsuariosMap.get(usuario);
            paUbicacionUsuarioDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            paUbicacionUsuarioDTO.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_USUARIO_ENCONTRADO_SINGLETON, PaqueteMensajeEnum.MENSAJES, null));
            listaUsuariosMap.remove(usuario);
        }else{
            paUbicacionUsuarioDTO = new PaUbicacionUsuarioDTO();
            paUbicacionUsuarioDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            paUbicacionUsuarioDTO.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_USUARIO_NO_ENCONTRADO_SINGLETON, PaqueteMensajeEnum.MENSAJES, null));
        }
        return paUbicacionUsuarioDTO;
    }
}
