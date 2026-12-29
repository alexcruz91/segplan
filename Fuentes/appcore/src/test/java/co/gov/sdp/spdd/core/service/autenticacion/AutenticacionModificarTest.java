package co.gov.sdp.spdd.core.service.autenticacion;

import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.autenticacion.IAutenticacionModificar;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.ValidacionMensajesError;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para la modificacion
 * en el modulo de Autenticacion
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {IAutenticacionModificar.class, AutenticacionModificar.class})
class AutenticacionModificarTest {

    @Autowired
    IAutenticacionModificar modificar;

    @MockBean
    MetodosRest<RespuestaApiDTO<UsuariosDTO>> metodosRest;

    @MockBean
    ValidacionMensajesError<UsuariosDTO> validacionMensajesError;

    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    ObjectMapper mapper;

    /**
     * Metodo que permite Cambiar Clave
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testCambiarClave() throws JsonProcessingException, SpddExceptions {

        UsuariosDTO peticion = new UsuariosDTO();
        UsuariosDTO respuesta = new UsuariosDTO();
        String parametro = "parametro";
        RespuestaApiDTO<UsuariosDTO> respuestaApi = new RespuestaApiDTO<>();
        respuestaApi.setExito(true);


        UsuariosDTO res;

        when(mapper.writeValueAsString(peticion)).thenReturn(parametro);
        when(metodosRest.post(parametro,
                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosDTO>>() {
                },
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                        + NHSPDDConstantes.PATH_SEG_API_REST_AUT
                        + NHSPDDConstantes.PATH_SEG_API_REST_AUT_CAMBIAR_CONTRASENIA)).thenReturn(respuestaApi);
        res = modificar.cambiarClave(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuestaApi.setExito(false);
        respuestaApi.setCodigo(400);
        respuestaApi.setMensaje("Error");
        respuesta.setCodigo(respuestaApi.getCodigo());
        when(validacionMensajesError.validarMensajesError(respuesta)).thenReturn(respuesta);
        doNothing().when(spddLogger).mensajeLogger(anyString(), anyString(), any());
        res = modificar.cambiarClave(peticion);
        assertNotNull(res);
        assertThat(res.getMsgRespuesta()).isEqualTo("Error");


    }

    /**
     * Metodo que permite Reestablecer Contraseña
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testReestablecerContrasenia() throws JsonProcessingException, SpddExceptions {
        UsuariosDTO peticion = new UsuariosDTO();
        UsuariosDTO respuesta = new UsuariosDTO();
        String parametro = "parametro";
        RespuestaApiDTO<UsuariosDTO> respuestaApi = new RespuestaApiDTO<>();
        respuestaApi.setExito(true);
        UsuariosDTO res;

        when(mapper.writeValueAsString(peticion)).thenReturn(parametro);
        when(metodosRest.post(parametro,
                new ParameterizedTypeReference<RespuestaApiDTO<UsuariosDTO>>() {
                },
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.PATH_SEG_API
                        + NHSPDDConstantes.PATH_SEG_API_REST_AUT
                        + NHSPDDConstantes.PATH_SEG_API_REST_AUT_RECORDAR_CONTRASENIA)).thenReturn(respuestaApi);
        res = modificar.reestablecerContrasenia(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

        respuestaApi.setExito(false);
        respuestaApi.setCodigo(400);
        respuestaApi.setMensaje("Error");
        respuesta.setCodigo(respuestaApi.getCodigo());
        when(validacionMensajesError.validarMensajesError(respuesta)).thenReturn(respuesta);
        doNothing().when(spddLogger).mensajeLogger(anyString(), anyString(), any());
        res = modificar.reestablecerContrasenia(peticion);
        assertNotNull(res);
    }

}
