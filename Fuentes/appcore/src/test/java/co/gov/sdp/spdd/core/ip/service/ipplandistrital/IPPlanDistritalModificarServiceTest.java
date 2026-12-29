package co.gov.sdp.spdd.core.ip.service.ipplandistrital;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddArmonizacionProyDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddEntArmonizacionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de modificacion
 * de IP Plan Test
 *
 * @author Bryan Muños
 * @version 1.0 27/04/2020
 */
@ExtendWith(MockitoExtension.class)
class IPPlanDistritalModificarServiceTest {

    @InjectMocks
    IPPlanDistritalModificarService iPPlanDistritalModificarService;

    @Mock
    SessionFacadeIP sessionFacadeIP;

    @Mock
    SessionFacadeAFS sessionFacadeAFS;

    @Mock
    SPDDLogger spddLogger;

    @Mock
    AuditoriaUtil auditoriaUtil;

    @Mock
    ObjectMapper objectMapper;

    /**
     * Metodo que permite modificar Bloqueo Carga Pdd
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void modificarBloqueoCargaPdd() throws SpddExceptions, JsonProcessingException {
        Long idPdd = 1L;
        PddDTO respuesta = new PddDTO();
        PddDTO res;
        respuesta.setIdPlanDesarrollo(1L);
        respuesta.setBloqueoCarga(0L);
        when(sessionFacadeIP.consultarPddPorID(idPdd)).thenReturn(respuesta);
        when(sessionFacadeIP.modificarPdd(respuesta)).thenReturn(respuesta);
        res = iPPlanDistritalModificarService.modificarBloqueoCargaPdd(idPdd);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);

    }

    /**
     * Metodo que permite Modificar Continuidad Y Justificacion Pdd Armonizacion Proy
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testModificarContinuidadYJustificacionPddArmonizacionProy() throws SpddExceptions {

        PddArmonizacionProyDTO peticion1 = new PddArmonizacionProyDTO();
        PddArmonizacionProyDTO respuesta1 = new PddArmonizacionProyDTO();
        PddDTO pddSaliente4 = new PddDTO();
        pddSaliente4.setIdPlanDesarrollo(35L);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion1.getIdPlanDesarrollo())).thenReturn(pddSaliente4);
        lenient().when(sessionFacadeIP.obtenerPddArmonizacionProyPorId(peticion1.getIdArmonizaProy())).thenReturn(respuesta1);
        PddArmonizacionProyDTO llamado1 = iPPlanDistritalModificarService.modificarContinuidadYJustificacionPddArmonizacionProy(peticion1);
        assertNotNull(llamado1);
        assertThat(llamado1.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_CONTINUIDAD_Y_JUSTIFICACION_PDD_ARMONIZACION_PROY_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null), llamado1.getMsgRespuesta());
        //----------------------------------------------------------------------------------------------------------

        PddArmonizacionProyDTO peticion2 = new PddArmonizacionProyDTO();
        PddArmonizacionProyDTO respuesta2 = new PddArmonizacionProyDTO();
        respuesta2.setIdArmonizaProy(1L);
        peticion2.setContinua(new Short("1"));
        lenient().when(sessionFacadeIP.obtenerPddArmonizacionProyPorId(peticion2.getIdArmonizaProy())).thenReturn(respuesta2);
        PddArmonizacionProyDTO llamado2 = iPPlanDistritalModificarService.modificarContinuidadYJustificacionPddArmonizacionProy(peticion2);
        assertNotNull(llamado2);
        assertThat(llamado2.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        assertThat(llamado2.getSaldo()).isEqualTo("0");
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_CONTINUIDAD_Y_JUSTIFICACION_PDD_ARMONIZACION_PROY_CORRECTO, PaqueteMensajeEnum.MENSAJES, null), llamado2.getMsgRespuesta());

    }

    /**
     * Metodo que permite Modificar Pdd Armonizacion Proy
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testModificarPddArmonizacionProy() throws SpddExceptions {

        PddArmonizacionProyDTO peticion1 = new PddArmonizacionProyDTO();
        PddArmonizacionProyDTO respuesta1 = new PddArmonizacionProyDTO();
        PddDTO PddSaliente1 = new PddDTO();
        PddEntArmonizacionDTO consultaArmonizacionAbiertaEntidadAsociada1 = new PddEntArmonizacionDTO();
        consultaArmonizacionAbiertaEntidadAsociada1.setIdEntArmoniza(1L);
        lenient().when(sessionFacadeIP.obtenerPddArmonizacionProyPorId(peticion1.getIdArmonizaProy())).thenReturn(peticion1);

        PddDTO pddSaliente4 = new PddDTO();
        pddSaliente4.setIdPlanDesarrollo(35L);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion1.getIdPlanDesarrollo())).thenReturn(pddSaliente4);

        lenient().when(sessionFacadeIP.consultarPddVigente()).thenReturn(PddSaliente1);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion1.getIdPlanDesarrollo())).thenReturn(PddSaliente1);
        lenient().when(sessionFacadeIP.obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(peticion1.getCodigoEntidad(), PddSaliente1.getIdPlanDesarrollo())).thenReturn(consultaArmonizacionAbiertaEntidadAsociada1);
        lenient().when(sessionFacadeIP.consultarPddEntArmonizacionPorId(peticion1.getIdEntArmoniza())).thenReturn(consultaArmonizacionAbiertaEntidadAsociada1);

        PddArmonizacionProyDTO llamado1 = iPPlanDistritalModificarService.modificarPddArmonizacionProy(peticion1);
        assertNotNull(llamado1);
        assertThat(llamado1.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_ARMONIZACION_PROY_PDD_VIGENTE_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null), llamado1.getMsgRespuesta());

        //----------------------------------------------------------------------------------------------------------

        PddArmonizacionProyDTO peticion2 = new PddArmonizacionProyDTO();
        PddArmonizacionProyDTO respuesta2 = new PddArmonizacionProyDTO();
        PddDTO PddSaliente2 = new PddDTO();
        PddSaliente2.setIdPlanDesarrollo(1L);
        PddEntArmonizacionDTO consultaArmonizacionAbiertaEntidadAsociada2 = new PddEntArmonizacionDTO();

        lenient().when(sessionFacadeIP.consultarPddPorID(peticion2.getIdPlanDesarrollo())).thenReturn(pddSaliente4);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion2.getIdPlanDesarrollo())).thenReturn(PddSaliente2);

        lenient().when(sessionFacadeIP.consultarPddVigente()).thenReturn(PddSaliente2);
        lenient().when(sessionFacadeIP.obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(peticion2.getCodigoEntidad(), PddSaliente2.getIdPlanDesarrollo())).thenReturn(consultaArmonizacionAbiertaEntidadAsociada2);
        lenient().when(sessionFacadeIP.obtenerPddArmonizacionProyPorId(peticion2.getIdArmonizaProy())).thenReturn(peticion2);
        lenient().when(sessionFacadeIP.consultarPddEntArmonizacionPorId(peticion1.getIdEntArmoniza())).thenReturn(consultaArmonizacionAbiertaEntidadAsociada2);

        PddArmonizacionProyDTO llamado2 = iPPlanDistritalModificarService.modificarPddArmonizacionProy(peticion2);
        assertNotNull(llamado2);
        assertThat(llamado2.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PDD_ARMONIZACION_PROY_ARMONIZACION_ENTIDAD_NO_ENCONTRADA, PaqueteMensajeEnum.MENSAJES, null), llamado2.getMsgRespuesta());

        //----------------------------------------------------------------------------------------------------------

        PddArmonizacionProyDTO peticion3 = new PddArmonizacionProyDTO();
        PddArmonizacionProyDTO respuesta3 = new PddArmonizacionProyDTO();
        PddDTO PddSaliente3 = new PddDTO();
        PddSaliente3.setIdPlanDesarrollo(1L);
        PddEntArmonizacionDTO consultaArmonizacionAbiertaEntidadAsociada3 = new PddEntArmonizacionDTO();
        consultaArmonizacionAbiertaEntidadAsociada3.setIdEntArmoniza(1L);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion3.getIdPlanDesarrollo())).thenReturn(PddSaliente3);

        lenient().when(sessionFacadeIP.consultarPddVigente()).thenReturn(PddSaliente3);
        lenient().when(sessionFacadeIP.obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(peticion3.getCodigoEntidad(), PddSaliente3.getIdPlanDesarrollo())).thenReturn(consultaArmonizacionAbiertaEntidadAsociada3);
        lenient().when(sessionFacadeIP.obtenerPddArmonizacionProyPorId(peticion3.getIdArmonizaProy())).thenReturn(respuesta3);
        lenient().when(sessionFacadeIP.obtenerPddArmonizacionProyPorId(peticion3.getIdArmonizaProy())).thenReturn(peticion3);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion3.getIdPlanDesarrollo())).thenReturn(pddSaliente4);
        lenient().when(sessionFacadeIP.consultarPddEntArmonizacionPorId(peticion1.getIdEntArmoniza())).thenReturn(consultaArmonizacionAbiertaEntidadAsociada3);
        PddArmonizacionProyDTO llamado3 = iPPlanDistritalModificarService.modificarPddArmonizacionProy(peticion3);
        assertNotNull(llamado3);
        assertThat(llamado3.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_ARMONIZACION_PROY_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null), llamado3.getMsgRespuesta());

        //----------------------------------------------------------------------------------------------------------

        PddArmonizacionProyDTO peticion4 = new PddArmonizacionProyDTO();
        PddArmonizacionProyDTO respuesta4 = new PddArmonizacionProyDTO();
        respuesta4.setIdArmonizaProy(1L);
        PddDTO PddSaliente4 = new PddDTO();
        PddSaliente4.setIdPlanDesarrollo(1L);
        PddEntArmonizacionDTO consultaArmonizacionAbiertaEntidadAsociada4 = new PddEntArmonizacionDTO();
        consultaArmonizacionAbiertaEntidadAsociada4.setIdEntArmoniza(1L);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion4.getIdPlanDesarrollo())).thenReturn(PddSaliente4);

        lenient().when(sessionFacadeIP.consultarPddVigente()).thenReturn(PddSaliente4);
        lenient().when(sessionFacadeIP.obtenerPddEntArmonizacionConEstadoAbiertoPorCodigoEntidad(peticion4.getCodigoEntidad(), PddSaliente4.getIdPlanDesarrollo())).thenReturn(consultaArmonizacionAbiertaEntidadAsociada4);
        lenient().when(sessionFacadeIP.obtenerPddArmonizacionProyPorId(peticion4.getIdArmonizaProy())).thenReturn(respuesta4);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion4.getIdPlanDesarrollo())).thenReturn(pddSaliente4);
        lenient().when(sessionFacadeIP.consultarPddEntArmonizacionPorId(peticion1.getIdEntArmoniza())).thenReturn(consultaArmonizacionAbiertaEntidadAsociada4);
        PddArmonizacionProyDTO llamado4 = iPPlanDistritalModificarService.modificarPddArmonizacionProy(peticion4);
        assertNotNull(llamado4);
        assertThat(llamado4.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRAR_PDD_ARMONIZACION_PROY_CORRECTO, PaqueteMensajeEnum.MENSAJES, null), llamado4.getMsgRespuesta());
    }

    /**
     * Metodo que permite Abrir Proceso Armonizacion Entidad
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testAbrirProcesoArmonizacionEntidad() throws SpddExceptions {
        PddEntArmonizacionDTO peticion1 = new PddEntArmonizacionDTO();
        PddEntArmonizacionDTO respuesta1 = new PddEntArmonizacionDTO();
        PddEntArmonizacionDTO armonizacionEntidad1 = new PddEntArmonizacionDTO();
        PddDTO pddSaliente1 = new PddDTO();
        PddDTO pddSaliente4 = new PddDTO();
        pddSaliente1.setIdPlanDesarrollo(35L);
        pddSaliente4.setIdPlanDesarrollo(35L);

        lenient().when(sessionFacadeIP.consultarPddVigente()).thenReturn(pddSaliente1);
        lenient().when(sessionFacadeIP.obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion1.getCodigoEntidad(), pddSaliente1.getIdPlanDesarrollo())).thenReturn(armonizacionEntidad1);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion1.getIdPlanDesarrollo())).thenReturn(pddSaliente4);

        PddEntArmonizacionDTO llamado1 = iPPlanDistritalModificarService.abrirProcesoArmonizacionEntidad(peticion1);
        assertNotNull(llamado1);
        assertThat(llamado1.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ARMONIZACION_ENTIDAD_PDD_SALIENTE_NO_ENCONTRADO, PaqueteMensajeEnum.MENSAJES, null), llamado1.getMsgRespuesta());

        //----------------------------------------------------------------------

        PddEntArmonizacionDTO peticion2 = new PddEntArmonizacionDTO();
        PddEntArmonizacionDTO respuesta2 = new PddEntArmonizacionDTO();
        PddEntArmonizacionDTO armonizacionEntidad2 = new PddEntArmonizacionDTO();
        armonizacionEntidad2.setIdEntArmoniza(1L);
        armonizacionEntidad2.setEstado(new Short("1"));
        PddDTO pddSaliente2 = new PddDTO();
        pddSaliente2.setIdPlanDesarrollo(35L);

        lenient().when(sessionFacadeIP.consultarPddPorID(peticion2.getIdPlanDesarrollo())).thenReturn(pddSaliente2);
        lenient().when(sessionFacadeIP.obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion2.getCodigoEntidad(), pddSaliente2.getIdPlanDesarrollo())).thenReturn(armonizacionEntidad2);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion2.getIdPlanDesarrollo())).thenReturn(pddSaliente4);

        PddEntArmonizacionDTO llamado2 = iPPlanDistritalModificarService.abrirProcesoArmonizacionEntidad(peticion2);
        assertNotNull(llamado2);
        assertThat(llamado2.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ABRIR_ARMONIZACION_PROCESO_ARMONIZACION_CERRADO_INCORRECTO, PaqueteMensajeEnum.MENSAJES, null), llamado2.getMsgRespuesta());

        //----------------------------------------------------------------------

        PddEntArmonizacionDTO peticion3 = new PddEntArmonizacionDTO();
        PddEntArmonizacionDTO respuesta3 = new PddEntArmonizacionDTO();
        PddEntArmonizacionDTO armonizacionEntidad3 = new PddEntArmonizacionDTO();
        armonizacionEntidad3.setIdEntArmoniza(1L);
        armonizacionEntidad3.setEstado(new Short("0"));
        PddDTO pddSaliente3 = new PddDTO();
        pddSaliente3.setIdPlanDesarrollo(35L);

        lenient().when(sessionFacadeIP.consultarPddPorID(peticion3.getIdPlanDesarrollo())).thenReturn(pddSaliente2);
        lenient().when(sessionFacadeIP.obtenerPddEntArmonizacionPorCodigoEntidadYIdPlanDesarrollo(peticion3.getCodigoEntidad(), pddSaliente3.getIdPlanDesarrollo())).thenReturn(armonizacionEntidad3);
        lenient().when(sessionFacadeIP.consultarPddPorID(peticion3.getIdPlanDesarrollo())).thenReturn(pddSaliente4);

        PddEntArmonizacionDTO llamado3 = iPPlanDistritalModificarService.abrirProcesoArmonizacionEntidad(peticion3);
        assertNotNull(llamado3);
        assertThat(llamado3.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ABRIR_ARMONIZACION_ENTIDAD_CORRECTO, PaqueteMensajeEnum.MENSAJES, null), llamado3.getMsgRespuesta());
    }

}
