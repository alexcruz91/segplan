package co.gov.sdp.spdd.util;

import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.AuditoriaDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.UsuariosSeguridadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.core.seguridad.JWTUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Field;
import java.util.Collection;

/**
 * Clase que contiene los metodos y servicios para las utilidades de auditoria
 *
 * @author Juan David
 * @version 1.0 20/03/2020
 */
@Component
public class AuditoriaUtil {

    @Autowired
    HttpServletRequest request;

    @Autowired
    JWTUtil jwtUtil;

    @Autowired
    MetodosRest<RespuestaApiDTO<UsuariosSeguridadDTO>> auditoriaRest;

    @Autowired
    ObjectMapper mapper;

    /**
     * Metodo que permite crear una nueva Auditoria
     *
     * @param peticionOriginal   String que contiene la peticion original
     * @param peticionModificada String que contiene la peticion modificada
     * @param transaccion        String que contiene el identificador de la transaccion
     * @param evento             String que contiene el evento
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    public void crearAuditoria(String peticionOriginal, String peticionModificada, String transaccion, String evento)
            throws JsonProcessingException {
        AuditoriaDTO auditoriaDTO = new AuditoriaDTO();
        auditoriaDTO.setValorOriginal(peticionOriginal);
        auditoriaDTO.setValorModificado(peticionModificada);
        auditoriaDTO.setAplicacion("SPDD");
        auditoriaDTO.setNombreTransaccion(transaccion);
        auditoriaDTO.setNombreEvento(evento);
        String nombreUsuario = "";
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        String sub = token.substring(6);
        auditoriaRest.agregarToken(sub);
        if (request.getHeader(NHSPDDConstantes.USUARIO_SESSION) == null) {
            nombreUsuario = jwtUtil.getNombreUsuarioJWT(sub);
        } else {
            nombreUsuario = request.getHeader(NHSPDDConstantes.USUARIO_SESSION);
        }
        auditoriaDTO.setNombreUsuario(nombreUsuario);
        String parametro = mapper.writeValueAsString(auditoriaDTO);
        auditoriaRest.post(parametro, new ParameterizedTypeReference<RespuestaApiDTO<UsuariosSeguridadDTO>>() {
        }, NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                + NHSPDDConstantes.PATH_SEG_API_REST_AUDITORIA + NHSPDDConstantes.PATH_SEG_API_REST_CREAR_AUDITORIA);

    }

    /**
     * Metodo que permite obtener los campos modificados de un objeto para la auditoria
     *
     * @param original Objeto original
     * @param modificado Objeto modificado
     * @return String con los campos modificados
     */
    public String obtenerDiferencias(Object original, Object modificado) {
        if(original.equals(modificado)) {
            return null;
        }
        boolean algunCambio = false;
        if(original instanceof Collection && modificado instanceof Collection){
            return obtenerDiferenciasCollection((Collection<?>) original, (Collection<?>) modificado);
        }else if(original instanceof Collection || modificado instanceof Collection) {
            return modificado.toString();
        }
        Class<?> clazz = original.getClass();
        Field[] campos = clazz.getDeclaredFields();
        StringBuilder sb = new StringBuilder(clazz.getSimpleName() + "(");
        for (Field campo : campos) {
            campo.setAccessible(true); // Se debe setear para poder acceder a la información del campo
            try {
                Object valorOriginal = campo.get(original);
                Object valorModificado = campo.get(modificado);
                 if (validacionCampoModificado(valorOriginal, valorModificado)) {
                    algunCambio = true;
                    sb.append(campo.getName()).append("=").append(valorModificado).append(", ");
                } else if (valorOriginal != null && valorModificado == null) {
                    algunCambio = true;
                    sb.append(campo.getName()).append("=").append("null").append(", ");
                }
            } catch (IllegalArgumentException | IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        if(!algunCambio){
            return null;
        }
        sb.delete(sb.length() - 2, sb.length());
        sb.append(")");
        return sb.toString();
    }

    private boolean validacionCampoModificado(Object valorOriginal, Object valorModificado){
        return (valorOriginal != null && valorModificado != null && !valorOriginal.equals(valorModificado))
                || (valorOriginal == null && valorModificado != null);
    }

    /**
     * Metodo que permite obtener los campos modificados de una coleccion para la auditoria
     * @param original Coleccion original
     * @param modificado Coleccion modificada
     * @return String con los campos modificados
     */
    private String obtenerDiferenciasCollection(Collection<?> original, Collection<?> modificado) {
        StringBuilder sb = new StringBuilder("[");
        String separador = "";
        Object[] originalArray = original.toArray();
        Object[] modificadoArray = modificado.toArray();
        Object[] mayor;
        Object[] menor;
        if (originalArray.length <= modificadoArray.length) {
            mayor = modificadoArray;
            menor = originalArray;
        } else {
            mayor = originalArray;
            menor = modificadoArray;
        }
        for (int i = 0; i < menor.length; i++) {
            sb.append(separador).append(obtenerDiferencias(originalArray[i], modificadoArray[i]));
            separador = ", ";
        }
        for (int i = menor.length; i < mayor.length; i++) {
            sb.append(separador).append(mayor[i]);
            separador = ", ";
        }
        return sb.append("]").toString();
    }


}
