package co.gov.sdp.spdd.core.bp.controller.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.icontroller.bpproyinv.IBPProyInvController;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvConsultarService;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvEliminarService;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvModificarService;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvRegistrarService;
import co.gov.sdp.spdd.data.model.bp.BpProyInvUpl;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.math.BigInteger;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para el modulo de Proecto inversion BP
 *
 * @author Bryan Muños
 * @version 1.0 15/04/2020
 */
@SpringBootTest(classes = {BPProyInvController.class})
@RunWith(SpringRunner.class)
class BPProyInvControllerTest {

    @Autowired
    IBPProyInvController bPProyInvController;

    @MockBean
    IBPProyInvRegistrarService bPProyInvRegistrarService;

    @MockBean
    IBPProyInvConsultarService bPProyInvConsultarService;

    @MockBean
    IBPProyInvModificarService bPProyInvModificarService;

    @MockBean
    IBPProyInvEliminarService bPProyInvEliminarService;

    @MockBean
    SPDDLogger spddLogger;

//	@Test
//	 void testConsultarBpProyectoInversionPorFiltro() throws SpddExceptions {
//
//		BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
//
//		GenericoDTO res;
//
//		when(bPProyInvConsultarService.consultarBpProyectoInversionPorFiltro(peticion)).thenReturn(new GenericoDTO());
//		res = bPProyInvController.consultarBpProyectoInversionPorFiltro(peticion);
//		assertNotNull(res);
//
//		when(bPProyInvConsultarService.consultarBpProyectoInversionPorFiltro(peticion)).thenThrow(new SpddExceptions());
//		res = bPProyInvController.consultarBpProyectoInversionPorFiltro(peticion);
//		assertNotNull(res);
//		assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
//
//	}

    /**
     * Metodo que permite Consultar Proyecto Inversion Todos
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarProyectoInversionTodos() throws SpddExceptions {
        BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();

        when(bPProyInvConsultarService.consultarProyectoInversionTodos(peticion)).thenReturn(new GenericoDTO());
        GenericoDTO res = bPProyInvController.consultarProyectoInversionTodos(peticion);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarProyectoInversionTodos(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarProyectoInversionTodos(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite Consultar Todos Bp Aporte Ciudadano Sin Relacion Con Proyecto Inversion
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion() throws SpddExceptions {
        Long idProyecto = 1L;

        when(bPProyInvConsultarService.consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = bPProyInvController
                .consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /************************************** ARREGLAR ******************************************/

//	@Test
//	 void testRegistrarProyectoInversionTABIndentificacionProyecto()
//			throws SpddExceptions, JsonProcessingException {
//
//		BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
//		peticion.setCodigoProyecto(123L);
//		peticion.setNombreProyecto("proyectoprueba");
//		peticion.setCodigoBpin("1001");
//		peticion.setNombreBpin("pruebabpin");
//		peticion.setIdLsEtapa(1L);
//		peticion.setIdLsEstado(2L);
//		peticion.setBloqueo(1L);
//		peticion.setCodigoEntidad("101");
//		peticion.setIdsTipoProy("1,2");
//
//		BpProyectoInversionDTO res;
//
//		when(bPProyInvRegistrarService.registrarProyectoInversionIndentificacionProyecto(peticion))
//				.thenReturn(new BpProyectoInversionDTO());
//		res = bPProyInvController.registrarProyectoInversionTABIndentificacionProyecto(peticion);
//		assertNotNull(res);
//
//		when(bPProyInvRegistrarService.registrarProyectoInversionIndentificacionProyecto(peticion))
//				.thenThrow(new SpddExceptions());
//		res = bPProyInvController.registrarProyectoInversionTABIndentificacionProyecto(peticion);
//		assertNotNull(res);
//		assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
//		assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
//				PaqueteMensajeEnum.ERRORES, null), res.getMsgRespuesta());
//
//		peticion.setCodigoProyecto(null);
//		res = bPProyInvController.registrarProyectoInversionTABIndentificacionProyecto(peticion);
//		assertNotNull(res);
//		assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
//		assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
//				PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()), res.getMsgRespuesta());
//	}

    /**
     * Metodo que permite Registrar Varios Bp Aportes Ciudadanos Cargados Por Archivo Con Bp Proyecto Inversion
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testRegistrarVariosBpAportesCiudadanosCargadosPorArchivoConBpProyectoInversion()
            throws JsonProcessingException, SpddExceptions {
        BpProyInvAporteDTO peticion = new BpProyInvAporteDTO();
        peticion.setIdProyInversion(1L);
        ;
        peticion.setIdsAportes("1");

        when(bPProyInvRegistrarService.registrarBpProyInvAporte(peticion)).thenReturn(new BpProyInvAporteDTO());
        BpProyInvAporteDTO res = bPProyInvController
                .registrarVariosBpAportesCiudadanosCargadosPorArchivoConBpProyectoInversion(peticion);
        assertNotNull(res);

        when(bPProyInvRegistrarService.registrarBpProyInvAporte(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.registrarVariosBpAportesCiudadanosCargadosPorArchivoConBpProyectoInversion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), res.getMsgRespuesta());

        peticion.setIdProyInversion(null);
        res = bPProyInvController.registrarVariosBpAportesCiudadanosCargadosPorArchivoConBpProyectoInversion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()), res.getMsgRespuesta());
    }


    /**
     * Metodo que permite Modificar Bp Proyecto Inversion
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarBpProyectoInversion() throws SpddExceptions, JsonProcessingException {
        BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
        peticion.setCodigoProyecto(123L);
        peticion.setNombreProyecto("proyectoprueba");
        peticion.setCodigoBpin("1001");
        peticion.setNombreBpin("pruebabpin");
        peticion.setIdLsEtapa(1L);
        peticion.setIdLsEstado(2L);
        peticion.setBloqueo(1L);
        peticion.setCodigoEntidad("101");
        peticion.setIdsTipoProy("1,2");

        BpProyectoInversionDTO res;

        when(bPProyInvModificarService.modificarProyectoInversion(peticion)).thenReturn(new BpProyectoInversionDTO());
        res = bPProyInvController.modificarBpProyectoInversion(peticion);
        assertNotNull(res);

        when(bPProyInvModificarService.modificarProyectoInversion(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.modificarBpProyectoInversion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Consultar Bp Proyecto Inversion Por Id
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarBpProyectoInversionPorId() throws Exception {
        Long idProyecto = 1L;

        when(bPProyInvConsultarService.consultarBpProyectoInversionPorId(idProyecto))
                .thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO res = bPProyInvController.consultarBpProyectoInversionPorId(idProyecto);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarBpProyectoInversionPorId(idProyecto)).thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarBpProyectoInversionPorId(idProyecto);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Registrar Bp Aporte Ciudadano
     *
     * @throws Exception Exception general
     */
    @Test
    void testRegistrarBpAporteCiudadano() throws Exception {
        BpAporteCiudadanoDTO peticion = new BpAporteCiudadanoDTO();
        peticion.setConsecutivo(1L);
        peticion.setFuente("fuente");
        peticion.setAccion("accion");
        peticion.setIdArchivo(null);

        when(bPProyInvRegistrarService.registrarBPAporteCiudadano(peticion)).thenReturn(new BpAporteCiudadanoDTO());
        BpAporteCiudadanoDTO res = bPProyInvController.registrarBpAporteCiudadano(peticion);
        assertNotNull(res);

        peticion.setConsecutivo(null);
        when(bPProyInvRegistrarService.registrarBPAporteCiudadano(peticion)).thenReturn(new BpAporteCiudadanoDTO());
        res = bPProyInvController.registrarBpAporteCiudadano(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()), res.getMsgRespuesta());

        peticion.setConsecutivo(1L);
        when(bPProyInvRegistrarService.registrarBPAporteCiudadano(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.registrarBpAporteCiudadano(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Consultar Todos Bp Proy Inv Aporte Por Id Proy Inversion Paginado
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarTodosBpProyInvAportePorIdProyInversionPaginado() throws Exception {
        BpProyInvAporteDTO peticion = new BpProyInvAporteDTO();

        when(bPProyInvConsultarService.consultarTodosBpProyInvAportePorIdProyInversionPaginado(peticion))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = bPProyInvController.consultarTodosBpProyInvAportePorIdProyInversionPaginado(peticion);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarTodosBpProyInvAportePorIdProyInversionPaginado(peticion))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarTodosBpProyInvAportePorIdProyInversionPaginado(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite Consultar Bp Aporte Ciudadano Por Id
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarBpAporteCiudadanoPorId() throws Exception {
        Long idAporte = 1L;

        when(bPProyInvConsultarService.consultarBpAporteCiudadanoPorId(idAporte))
                .thenReturn(new BpAporteCiudadanoDTO());
        BpAporteCiudadanoDTO res = bPProyInvController.consultarBpAporteCiudadanoPorId(idAporte);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarBpAporteCiudadanoPorId(idAporte)).thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarBpAporteCiudadanoPorId(idAporte);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Eliminar Bp Proy Inv Aporte
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarBpProyInvAporte() throws Exception {
        Long idProyAporte = 1L;

        when(bPProyInvEliminarService.eliminarBpProyInvAporte(idProyAporte)).thenReturn(new BpProyInvAporteDTO());
        BpProyInvAporteDTO res = bPProyInvController.eliminarBpProyInvAporte(idProyAporte);
        assertNotNull(res);

        when(bPProyInvEliminarService.eliminarBpProyInvAporte(idProyAporte)).thenThrow(new SpddExceptions());
        res = bPProyInvController.eliminarBpProyInvAporte(idProyAporte);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Modificar Bp Aporte Ciudadano
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarBpAporteCiudadano() throws Exception {
        BpAporteCiudadanoDTO peticion = new BpAporteCiudadanoDTO();
        peticion.setConsecutivo(1L);
        peticion.setFuente("fuente");
        peticion.setAccion("accion");
        peticion.setIdArchivo(null);
        peticion.setIdAporte(1L);

        when(bPProyInvModificarService.modificarBpAporteCiudadano(peticion)).thenReturn(new BpAporteCiudadanoDTO());
        BpAporteCiudadanoDTO res = bPProyInvController.modificarBpAporteCiudadano(peticion);
        assertNotNull(res);

        peticion.setIdAporte(null);
        when(bPProyInvModificarService.modificarBpAporteCiudadano(peticion)).thenReturn(new BpAporteCiudadanoDTO());
        res = bPProyInvController.modificarBpAporteCiudadano(peticion);
        assertNotNull(res);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()), res.getMsgRespuesta());

        when(bPProyInvModificarService.modificarBpAporteCiudadano(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.modificarBpAporteCiudadano(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Colsultar Todos Bp Aporte Ciudadano Cargados Por Archivos
     * Con Relacion Con Proyecto Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testColsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion()
            throws Exception {
        Long idProyecto = 1L;

        when(bPProyInvConsultarService
                .colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = bPProyInvController
                .colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto);
        assertNotNull(res);

        when(bPProyInvConsultarService
                .colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController
                .colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite Consultar Todos Bp Aportes Ciudadanos Cargados Por Archivos
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarTodosBpAportesCiudadanosCargadosPorArchivos() throws Exception {
        Long idProyecto = 1L;
        when(bPProyInvConsultarService.consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(idProyecto))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = bPProyInvController.consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(idProyecto);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(idProyecto))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(idProyecto);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Consultar Todos Bp Iniciativa Ciudadana Viables Filtradas
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarTodosBpIniciativaCiudadanaViablesFiltradas() throws Exception {
        BpIniciativaCiudadanaDTO peticion = new BpIniciativaCiudadanaDTO();

        when(bPProyInvConsultarService.consultarTodosBpIniciativaCiudadanaViablesFiltradas(peticion))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = bPProyInvController.consultarTodosBpIniciativaCiudadanaViablesFiltradas(peticion);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarTodosBpIniciativaCiudadanaViablesFiltradas(peticion))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarTodosBpIniciativaCiudadanaViablesFiltradas(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Consultar Todos Bp Iniciativa Ciudadana Relacionadas Con Proyecto Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion() throws Exception {
        Long idProyecto = 1L;

        when(bPProyInvConsultarService.consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyecto))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = bPProyInvController
                .consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyecto);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyecto))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyecto);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Registrar Varias Bp Iniciativas Ciudadanas Viables Con Bp Proyecto Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testRegistrarVariasBpIniciativasCiudadanasViablesConBpProyectoInversion() throws Exception {
        BpProyInvIniciativaDTO peticion = new BpProyInvIniciativaDTO();
        peticion.setIdProyInversion(1L);

        when(bPProyInvRegistrarService.registrarBpProyInvIniciativa(peticion)).thenReturn(new BpProyInvIniciativaDTO());
        BpProyInvIniciativaDTO res = bPProyInvController
                .registrarVariasBpIniciativasCiudadanasViablesConBpProyectoInversion(peticion);
        assertNotNull(res);

        peticion.setIdProyInversion(null);
        res = bPProyInvController.registrarVariasBpIniciativasCiudadanasViablesConBpProyectoInversion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        peticion.setIdProyInversion(1L);
        when(bPProyInvRegistrarService.registrarBpProyInvIniciativa(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.registrarVariasBpIniciativasCiudadanasViablesConBpProyectoInversion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Eliminar Bp Proyecto Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarBpProyectoInversion() throws Exception {
        Long idProyectoInversion = 1L;

        when(bPProyInvEliminarService.eliminarBpProyectoInversion(idProyectoInversion))
                .thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO res = bPProyInvController.eliminarBpProyectoInversion(idProyectoInversion);
        assertNotNull(res);

        when(bPProyInvEliminarService.eliminarBpProyectoInversion(idProyectoInversion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.eliminarBpProyectoInversion(idProyectoInversion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Registrar Bp Proyecto Inversion Localiza
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testRegistrarBpProyectoInversionLocaliza() throws SpddExceptions, JsonProcessingException {
        when(bPProyInvRegistrarService.registrarBPProyectoInvLocaliza(new BpProyInvLocalizaYTerritorizacionDTO()))
                .thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO res = bPProyInvController
                .registrarBpProyectoInversionLocaliza(new BpProyInvLocalizaYTerritorizacionDTO());
        assertNotNull(res);
    }

    /**
     * Metodo que permite Consultar Todos Proy Inv Fiancia Por Id Proy Inversion Paginado
     *
     * @throws Exception Exception general Exception general
     */
    @Test
    void testConsultarTodosProyInvFianciaPorIdProyInversionPaginado() throws Exception {

        BpProyInvFinanciaDTO peticion = new BpProyInvFinanciaDTO();

        when(bPProyInvConsultarService.consultarTodosProyInvFianciaPorIdProyInversionPaginado(peticion))
                .thenReturn(new GenericoDTO());
        GenericoDTO res = bPProyInvController.consultarTodosProyInvFianciaPorIdProyInversionPaginado(peticion);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarTodosProyInvFianciaPorIdProyInversionPaginado(peticion))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarTodosProyInvFianciaPorIdProyInversionPaginado(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite Registrar Bp Proy Inv Financia
     *
     * @throws Exception Exception general
     */
    @Test
    void testRegistrarBpProyInvFinancia() throws Exception {
        BpProyInvFinanciaDTO peticion = new BpProyInvFinanciaDTO();

        when(bPProyInvRegistrarService.registrarBpProyInvFinancia(peticion)).thenReturn(new BpProyInvFinanciaDTO());
        BpProyInvFinanciaDTO res = bPProyInvController.registrarBpProyInvFinancia(peticion);
        assertNotNull(res);

        when(bPProyInvRegistrarService.registrarBpProyInvFinancia(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.registrarBpProyInvFinancia(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite consultar Grupos Etarios
     *
     * @throws Exception Exception general
     */
    @Test
    void consultarGruposEtarios() throws Exception {

        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();

        GenericoDTO res;

        when(bPProyInvConsultarService.consultarGruposEtarios(peticion)).thenReturn(new GenericoDTO());
        res = bPProyInvController.consultarGruposEtarios(peticion);
        assertThat(res.getCodigoRespuesta()).isNull();
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarGruposEtarios(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarGruposEtarios(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(400);
    }

    /**
     * Metodo que permite Consultar Todos Proy Inv Etnico Asociados A Proyecto Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarTodosProyInvEtnicoAsociadosAProyectoInversion() throws Exception {

        BpProyInvEtnicoDTO peticion = new BpProyInvEtnicoDTO();

        GenericoDTO res;

        when(bPProyInvConsultarService.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(peticion))
                .thenReturn(new GenericoDTO());
        res = bPProyInvController.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(peticion);
        assertNotNull(res);

        when(bPProyInvConsultarService.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(peticion))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite Registrar Bp Proy Inv Poblacion Asociado A Proy Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testRegistrarBpProyInvPoblacionAsociadoAProyInversion() throws Exception {

        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        peticion.setNumero(new BigInteger("200"));
        peticion.setDescripcion("desc");
        peticion.setIdProyInversion(5l);
        peticion.setIdLsEtario(5l);
        when(bPProyInvRegistrarService.registrarBpProyInvPoblacionAsociadoaProyInv(peticion))
                .thenReturn(new BpProyInvPoblacionDTO());
        BpProyInvPoblacionDTO res;
        res = bPProyInvController.registrarBpProyInvPoblacionAsociadoAProyInversion(peticion);
        assertNotNull(res);

        when(bPProyInvRegistrarService.registrarBpProyInvPoblacionAsociadoaProyInv(peticion))
                .thenThrow(new SpddExceptions());
        res = bPProyInvController.registrarBpProyInvPoblacionAsociadoAProyInversion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

    /**
     * Metodo que permite Registrar Bp Proy Inv Etnico
     *
     * @throws Exception Exception general
     */
    @Test
    void testRegistrarBpProyInvEtnico() throws Exception {
        BpProyInvEtnicoDTO peticion = new BpProyInvEtnicoDTO();
        peticion.setNumero((long) NHSPDDConstantes.RESPUESTA_EXITOSA);
        peticion.setDescripcion("desc");
        peticion.setIdPoblacion(5l);
        peticion.setIdLsEtnico(5l);
        when(bPProyInvRegistrarService.registrarBpProyInvEtnico(peticion)).thenReturn(new BpProyInvEtnicoDTO());
        BpProyInvEtnicoDTO res;
        res = bPProyInvController.registrarBpProyInvEtnico(peticion);
        assertNotNull(res);

        when(bPProyInvRegistrarService.registrarBpProyInvEtnico(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.registrarBpProyInvEtnico(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Eliminar Proy Inv Financia Por Id
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarProyInvFinanciaPorId() throws Exception {

        BpProyInvFinanciaDTO peticion = new BpProyInvFinanciaDTO();
        peticion.setIdFuente(2l);

        when(bPProyInvEliminarService.eliminarProyInvFinanciaPorId(peticion.getIdFuente()))
                .thenReturn(new BpProyInvFinanciaDTO());
        BpProyInvFinanciaDTO res = bPProyInvController.eliminarProyInvFinanciaPorId(peticion);
        assertNotNull(res);

    }

    /**
     * Metodo que permite Modificar Fuente Financiacion
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarFuenteFinanciacion() throws Exception {

        BpProyInvFinanciaDTO peticion = new BpProyInvFinanciaDTO();

        when(bPProyInvModificarService.modificarFuenteFinanciacion(peticion)).thenReturn(new BpProyInvFinanciaDTO());
        BpProyInvFinanciaDTO res = bPProyInvController.modificarFuenteFinanciacion(peticion);
        assertNotNull(res);

        when(bPProyInvModificarService.modificarFuenteFinanciacion(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.modificarFuenteFinanciacion(peticion);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Modificar Responsable Del Proyecto
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarResponsableDelProyecto() throws Exception {

        BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
        peticion.setNombreGerente("kakkaka");
        peticion.setTelefono("33333330");
        peticion.setCargo("bhbsdjhdkhcbkds");
        peticion.setArea("hhahhaha");
        peticion.setCorreo("sjdkbjkdbjlcd");
        BpProyectoInversionDTO auxBpProyectoInversionDTO = new BpProyectoInversionDTO();
        auxBpProyectoInversionDTO.setCodigoRespuesta(200);

        when(bPProyInvModificarService.modificarResponsableDelProyecto(peticion)).thenReturn(auxBpProyectoInversionDTO);
        BpProyectoInversionDTO res = bPProyInvController.modificarResponsableDelProyecto(peticion);
        assertThat(res.getCodigoRespuesta()).isEqualTo(200);
        assertNotNull(res);

        peticion = new BpProyectoInversionDTO();
        res = bPProyInvController.modificarResponsableDelProyecto(peticion);
        assertThat(res.getCodigoRespuesta()).isEqualTo(400);
        assertNotNull(res);

    }

    /**
     * Metodo que permite Eliminar Bp Proy Inv Poblacion
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarBpProyInvPoblacion() throws Exception {
        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        peticion.setIdPoblacion(5l);
        BpProyInvPoblacionDTO respuesta = new BpProyInvPoblacionDTO();
        when(bPProyInvEliminarService.eliminarBpProyInvPoblacion(peticion)).thenReturn(respuesta);
        BpProyInvPoblacionDTO llamado = bPProyInvController.eliminarBpProyInvPoblacion(peticion);
        assertNotNull(llamado);

        BpProyInvPoblacionDTO peticion1 = new BpProyInvPoblacionDTO();
        peticion1.setIdPoblacion(null);
        BpProyInvPoblacionDTO respuesta1 = new BpProyInvPoblacionDTO();
        when(bPProyInvEliminarService.eliminarBpProyInvPoblacion(peticion1)).thenReturn(respuesta1);
        BpProyInvPoblacionDTO llamado1 = bPProyInvController.eliminarBpProyInvPoblacion(peticion1);
        assertNotNull(llamado1);
        assertThat(llamado1.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, peticion1.getLenguaje()), llamado1.getMsgRespuesta());

        BpProyInvPoblacionDTO peticion2 = new BpProyInvPoblacionDTO();
        peticion2.setIdPoblacion(5l);
        when(bPProyInvEliminarService.eliminarBpProyInvPoblacion(peticion2)).thenThrow(new SpddExceptions());
        BpProyInvPoblacionDTO llamado2 = bPProyInvController.eliminarBpProyInvPoblacion(peticion2);
        assertNotNull(llamado2);
        assertThat(llamado2.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, peticion2.getLenguaje()), llamado2.getMsgRespuesta());
    }

    /**
     * Metodo que permite Modificar Bp Proy Inv Poblacion
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarBpProyInvPoblacion() throws Exception {
        BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
        peticion.setNumero(new BigInteger("200"));
        peticion.setDescripcion("desc");
        peticion.setIdProyInversion(5l);
        peticion.setIdLsEtario(5l);
        when(bPProyInvModificarService.modificarBpProyInvPoblacion(peticion)).thenReturn(new BpProyInvPoblacionDTO());
        BpProyInvPoblacionDTO res;
        res = bPProyInvController.modificarBpProyInvPoblacion(peticion);
        assertNotNull(res);

        when(bPProyInvModificarService.modificarBpProyInvPoblacion(peticion)).thenThrow(new SpddExceptions());
        res = bPProyInvController.modificarBpProyInvPoblacion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Eliminar Bp Proy Inv Etnico
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarBpProyInvEtnico() throws Exception {
        BpProyInvEtnicoDTO peticion = new BpProyInvEtnicoDTO();
        peticion.setIdEtnico(5l);
        BpProyInvEtnicoDTO respuesta = new BpProyInvEtnicoDTO();
        when(bPProyInvEliminarService.eliminarBpProyInvEtnico(peticion)).thenReturn(respuesta);
        BpProyInvEtnicoDTO llamado = bPProyInvController.eliminarBpProyInvEtnico(peticion);
        assertNotNull(llamado);

        BpProyInvEtnicoDTO peticion1 = new BpProyInvEtnicoDTO();
        peticion1.setIdEtnico(null);
        BpProyInvEtnicoDTO respuesta1 = new BpProyInvEtnicoDTO();
        when(bPProyInvEliminarService.eliminarBpProyInvEtnico(peticion1)).thenReturn(respuesta1);
        BpProyInvEtnicoDTO llamado1 = bPProyInvController.eliminarBpProyInvEtnico(peticion1);
        assertNotNull(llamado1);
        assertThat(llamado1.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, peticion1.getLenguaje()), llamado1.getMsgRespuesta());

        BpProyInvEtnicoDTO peticion2 = new BpProyInvEtnicoDTO();
        peticion2.setIdEtnico(5l);
        when(bPProyInvEliminarService.eliminarBpProyInvEtnico(peticion2)).thenThrow(new SpddExceptions());
        BpProyInvEtnicoDTO llamado2 = bPProyInvController.eliminarBpProyInvEtnico(peticion2);
        assertNotNull(llamado2);
        assertThat(llamado2.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, peticion2.getLenguaje()), llamado2.getMsgRespuesta());
    }

    /**
     * Metodo que permite Modificar Bp Proy Inv Etnico
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarBpProyInvEtnico() throws Exception {
        BpProyInvEtnicoDTO peticion = new BpProyInvEtnicoDTO();
        peticion.setNumero((long) NHSPDDConstantes.RESPUESTA_EXITOSA);
        peticion.setIdEtnico(5l);
        when(bPProyInvModificarService.modificarBpProyInvEtnico(peticion)).thenReturn(new BpProyInvEtnicoDTO());
        BpProyInvEtnicoDTO res;
        res = bPProyInvController.modificarBpProyInvEtnico(peticion);
        assertNotNull(res);

        BpProyInvEtnicoDTO peticion1 = new BpProyInvEtnicoDTO();
        when(bPProyInvModificarService.modificarBpProyInvEtnico(peticion1)).thenReturn(new BpProyInvEtnicoDTO());
        BpProyInvEtnicoDTO res1;
        res1 = bPProyInvController.modificarBpProyInvEtnico(peticion1);
        assertNotNull(res1);
        assertThat(res1.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, null), res1.getMsgRespuesta());

        BpProyInvEtnicoDTO peticion2 = new BpProyInvEtnicoDTO();
        peticion2.setNumero((long) NHSPDDConstantes.RESPUESTA_EXITOSA);
        peticion2.setIdEtnico(5l);
        when(bPProyInvModificarService.modificarBpProyInvEtnico(peticion2)).thenThrow(new SpddExceptions());
        BpProyInvEtnicoDTO res2;
        res2 = bPProyInvController.modificarBpProyInvEtnico(peticion2);
        assertNotNull(res2);
        assertThat(res2.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), res2.getMsgRespuesta());
    }

    /**
     * Metodo que permite Modificar Enfoque Genero Bp Proyecto Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarEnfoqueGeneroBpProyectoInversion() throws Exception {
        BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
        peticion.setIdProyInversion(5l);
        peticion.setEnfoqueGenero("enfoque");
        when(bPProyInvModificarService.modificarEnfoqueGeneroBpProyectoInversion(peticion))
                .thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO llamado1;
        llamado1 = bPProyInvController.modificarEnfoqueGeneroBpProyectoInversion(peticion);
        assertNotNull(llamado1);
        // ---------------------------------------------------------------------------
        BpProyectoInversionDTO peticion1 = new BpProyectoInversionDTO();
        when(bPProyInvModificarService.modificarEnfoqueGeneroBpProyectoInversion(peticion1))
                .thenReturn(new BpProyectoInversionDTO());
        BpProyectoInversionDTO llamado2;
        llamado2 = bPProyInvController.modificarEnfoqueGeneroBpProyectoInversion(peticion1);
        assertNotNull(llamado2);
        assertThat(llamado2.getCodigoRespuesta()).isEqualTo(400);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.MENSAJES, null), llamado2.getMsgRespuesta());
        // ---------------------------------------------------------------------------
        BpProyectoInversionDTO peticion2 = new BpProyectoInversionDTO();
        peticion2.setIdProyInversion(5l);
        peticion2.setEnfoqueGenero("enfoque");
        when(bPProyInvModificarService.modificarEnfoqueGeneroBpProyectoInversion(peticion2))
                .thenThrow(new SpddExceptions());
        BpProyectoInversionDTO llamado3;
        llamado3 = bPProyInvController.modificarEnfoqueGeneroBpProyectoInversion(peticion2);
        assertNotNull(llamado3);
        assertThat(llamado3.getCodigoRespuesta()).isEqualTo(400);
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), llamado3.getMsgRespuesta());
    }

    /**
     * Metodo que permite Registrar Bp Proy Inv Componente Asociados A Proyecto Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testRegistrarBpProyInvComponenteAsociadosAProyectoInversion() throws Exception {
        BpProyInvComponenteDTO peticion = new BpProyInvComponenteDTO();
        peticion.setIdProyInversion(1l);

        // TIPO APP
        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(new BpProyInvTipoDTO());
        BpProyInvComponenteDTO respuesta = bPProyInvController
                .registrarBpProyInvComponenteAsociadosAProyectoInversion(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals("Existen campos obligatorios que no se han registrado", respuesta.getMsgRespuesta());

        peticion.setIdProyInversion(1l);
        BpProyInvComponenteDTO guardar = new BpProyInvComponenteDTO();
        guardar.setCodigoRespuesta(200);
        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(new BpProyInvTipoDTO());
        when(bPProyInvRegistrarService.registrarBpProyInvComponente(peticion)).thenReturn(guardar);
        respuesta = bPProyInvController.registrarBpProyInvComponenteAsociadosAProyectoInversion(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());

        // NO APP
        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(null);
        respuesta = bPProyInvController.registrarBpProyInvComponenteAsociadosAProyectoInversion(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals("Existen campos obligatorios que no se han registrado", respuesta.getMsgRespuesta());

        peticion.setIdProducto(1l);
        peticion.setIdActividad(1l);
        peticion.setIdLsInsumo(1l);
        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(null);
        when(bPProyInvRegistrarService.registrarBpProyInvComponente(peticion)).thenReturn(guardar);
        respuesta = bPProyInvController.registrarBpProyInvComponenteAsociadosAProyectoInversion(peticion);
        assertNotNull(respuesta);
        //assertEquals(200, respuesta.getCodigoRespuesta());

        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(null);
        when(bPProyInvRegistrarService.registrarBpProyInvComponente(peticion)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.registrarBpProyInvComponenteAsociadosAProyectoInversion(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());

    }

    /**
     * Metodo que permite Consultar Todos Producto Por Id Proy Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarTodosProductoPorIdProyInversion() throws Exception {
        long idProyInversion = 12;

        GenericoDTO respuesta = new GenericoDTO();

        GenericoDTO retorno = new GenericoDTO();
        retorno.setCodigoRespuesta(200);

        when(bPProyInvConsultarService.consultarTodosProductoPorIdProyInversion(idProyInversion)).thenReturn(retorno);
        respuesta = bPProyInvController.consultarTodosProductoPorIdProyInversion(idProyInversion);
        assertNotNull(respuesta);
        //	assertEquals(200, respuesta.getCodigoRespuesta());

        when(bPProyInvConsultarService.consultarTodosProductoPorIdProyInversion(idProyInversion))
                .thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.consultarTodosProductoPorIdProyInversion(idProyInversion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());

    }

    /**
     * Metodo que permite Guardar Bp Proy Inv osterior
     *
     * @throws Exception Exception general
     */
    @Test
    void testGuardarBpProyInvPosterior() throws Exception {
        BpProyInvPosteriorDTO peticion = new BpProyInvPosteriorDTO();

        peticion.setIdProyInversion(1l);

        peticion = bPProyInvController.guardarBpProyInvPosterior(peticion);
        assertNotNull(peticion);
        //assertEquals(400, peticion.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, null), peticion.getMsgRespuesta());

        Long anio = 2020L;
        peticion.setYear(anio);
        peticion.setValor("2020.3");
        peticion.setCodigoRespuesta(200);

        when(bPProyInvRegistrarService.guardarBpProyInvPosterior(peticion)).thenReturn(peticion);
        peticion = bPProyInvController.guardarBpProyInvPosterior(peticion);
        assertNotNull(peticion);
        //assertEquals(200, peticion.getCodigoRespuesta());

        when(bPProyInvRegistrarService.guardarBpProyInvPosterior(peticion)).thenThrow(new SpddExceptions());
        peticion = bPProyInvController.guardarBpProyInvPosterior(peticion);
        assertNotNull(peticion);
        //assertEquals(400, peticion.getCodigoRespuesta());

    }

    /**
     * Metodo que permite Guardar Bp Proy Inv Futura
     *
     * @throws Exception Exception general
     */
    @Test
    void testGuardarBpProyInvFutura() throws Exception {
        BpProyInvFuturaDTO peticion = new BpProyInvFuturaDTO();
        BpProyInvFuturaDTO respuesta = new BpProyInvFuturaDTO();

        respuesta = bPProyInvController.guardarBpProyInvFutura(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

        peticion.setActoAdministrativo("saludar");
        peticion.setNumero(256l);
        peticion.setFecha("2-25-2020");
        peticion.setIdProyInversion(1l);
        BpProyInvFuturaDTO retorno = new BpProyInvFuturaDTO();
        retorno.setCodigoRespuesta(200);
        when(bPProyInvRegistrarService.guardarBpProyInvFutura(peticion)).thenReturn(retorno);
        respuesta = bPProyInvController.guardarBpProyInvFutura(peticion);
        assertNotNull(respuesta);
        //	assertEquals(200, respuesta.getCodigoRespuesta());

        peticion.setActoAdministrativo("saludar");
        peticion.setNumero(256l);
        peticion.setFecha("2-25-2020");
        peticion.setIdProyInversion(1l);
        when(bPProyInvRegistrarService.guardarBpProyInvFutura(peticion)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.guardarBpProyInvFutura(peticion);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

    }

    /**
     * Metodo que permite Modificar Tiene Vigencias Futuras El Proyecto Inv
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarTieneVigenciasFuturasElProyectoInv() throws Exception {

        BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();

        respuesta = bPProyInvController.modificarTieneVigenciasFuturasElProyectoInv(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_MODIFICAR_NULL_VIGENCIAS_FUTURAS_PROY_INV,
                        PaqueteMensajeEnum.MENSAJES, null),
                respuesta.getMsgRespuesta());

        peticion.setVigenciasFuturas(2000);
        peticion.setIdProyInversion(1l);

        respuesta.setCodigoRespuesta(200);
        when(bPProyInvModificarService.modificarTieneVigenciasFuturasElProyectoInv(peticion)).thenReturn(respuesta);
        respuesta = bPProyInvController.modificarTieneVigenciasFuturasElProyectoInv(peticion);
        assertNotNull(respuesta);
        //assertEquals(200, respuesta.getCodigoRespuesta());

        when(bPProyInvModificarService.modificarTieneVigenciasFuturasElProyectoInv(peticion))
                .thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.modificarTieneVigenciasFuturasElProyectoInv(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

    }

    /**
     * Metodo que permite Eliminar Bp Proy Inv Componente Por Id
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarBpProyInvComponentePorId() throws Exception {

        long idComponenteInv = 2l;
        BpProyInvComponenteDTO respuesta = new BpProyInvComponenteDTO();
        respuesta.setCodigoRespuesta(200);

        when(bPProyInvEliminarService.eliminarBpProyInvComponentePorId(idComponenteInv)).thenReturn(respuesta);
        respuesta = bPProyInvController.eliminarBpProyInvComponentePorId(idComponenteInv);
        assertNotNull(respuesta);
        //	assertEquals(200, respuesta.getCodigoRespuesta());

        when(bPProyInvEliminarService.eliminarBpProyInvComponentePorId(idComponenteInv))
                .thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.eliminarBpProyInvComponentePorId(idComponenteInv);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

    }

    /**
     * Metodo que permite Modificar Bp Proy Inv Componente
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarBpProyInvComponente() throws Exception {

        BpProyInvComponenteDTO peticion = new BpProyInvComponenteDTO();
        peticion.setIdProyInversion(1l);
        BpProyInvComponenteDTO respuesta = new BpProyInvComponenteDTO();


        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(new BpProyInvTipoDTO());
        respuesta = bPProyInvController.modificarBpProyInvComponente(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

        //TIPO APP

        BpProyInvComponenteDTO devolucion = new BpProyInvComponenteDTO();
        devolucion.setCodigoRespuesta(200);

        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(new BpProyInvTipoDTO());
        when(bPProyInvModificarService.modificarBpProyInvComponente(peticion)).thenReturn(devolucion);
        respuesta = bPProyInvController.modificarBpProyInvComponente(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());


        //NO APP
        peticion.setIdLsInsumo(2l);
        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(null);
        when(bPProyInvModificarService.modificarBpProyInvComponente(peticion)).thenReturn(devolucion);
        respuesta = bPProyInvController.modificarBpProyInvComponente(peticion);
        assertNotNull(respuesta);
        //assertEquals(200, respuesta.getCodigoRespuesta());

        //Exepcion 
        peticion.setIdLsInsumo(2l);
        when(bPProyInvConsultarService.obtenerPorIdProyInversionYArgumentoLs(NHSPDDConstantes.TIPO_PROYECTO_APP,
                peticion.getIdProyInversion())).thenReturn(null);
        when(bPProyInvModificarService.modificarBpProyInvComponente(peticion)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.modificarBpProyInvComponente(peticion);
        assertNotNull(respuesta);
        //	assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

    }

    /**
     * Metodo que permite Eliminar Bp Proy Inv Posterior Por Id
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarBpProyInvPosteriorPorId() throws Exception {

        BpProyInvPosteriorDTO respuesta = new BpProyInvPosteriorDTO();
        respuesta.setCodigoRespuesta(200);

        long idPosterior = 25l;
        when(bPProyInvEliminarService.eliminarBpProyInvPosteriorPorId(idPosterior)).thenReturn(respuesta);
        respuesta = bPProyInvController.eliminarBpProyInvPosteriorPorId(idPosterior);
        assertNotNull(respuesta);
        //assertEquals(200, respuesta.getCodigoRespuesta());

        when(bPProyInvEliminarService.eliminarBpProyInvPosteriorPorId(idPosterior)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.eliminarBpProyInvPosteriorPorId(idPosterior);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());
    }

    /**
     * Metodo que permite Eliminar Bp Proy Inv Futura Por Id
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarBpProyInvFuturaPorId() throws Exception {
        long idFutura = 1l;
        BpProyInvFuturaDTO respuesta = new BpProyInvFuturaDTO();
        respuesta.setCodigoRespuesta(200);
        when(bPProyInvEliminarService.eliminarBpProyInvFuturaPorId(idFutura)).thenReturn(respuesta);
        respuesta = bPProyInvController.eliminarBpProyInvFuturaPorId(idFutura);
        assertNotNull(respuesta);
        //	assertEquals(200, respuesta.getCodigoRespuesta());

        when(bPProyInvEliminarService.eliminarBpProyInvFuturaPorId(idFutura)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.eliminarBpProyInvFuturaPorId(idFutura);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());
    }

    /**
     * Metodo que permite Modificar Bp Proy Inv Posterior
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarBpProyInvPosterior() throws Exception {

        BpProyInvPosteriorDTO peticion = new BpProyInvPosteriorDTO();
        BpProyInvPosteriorDTO respuesta = new BpProyInvPosteriorDTO();

        respuesta = bPProyInvController.modificarBpProyInvPosterior(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

        Long year = 2020L;
        peticion.setYear(year);
        peticion.setValor("222.33");
        peticion.setIdProyInversion(1l);
        respuesta.setCodigoRespuesta(200);
        when(bPProyInvModificarService.modificarBpProyInvPosterior(peticion)).thenReturn(respuesta);
        respuesta = bPProyInvController.modificarBpProyInvPosterior(peticion);
        assertNotNull(respuesta);
        //	assertEquals(200, respuesta.getCodigoRespuesta());

        when(bPProyInvModificarService.modificarBpProyInvPosterior(peticion)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.modificarBpProyInvPosterior(peticion);
        assertNotNull(respuesta);
        //	assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());
    }

    /**
     * Metodo que permite Modificar Bp Proy Inv Futura
     *
     * @throws Exception Exception general
     */
    @Test
    void testModificarBpProyInvFutura() throws Exception {

        BpProyInvFuturaDTO peticion = new BpProyInvFuturaDTO();
        BpProyInvFuturaDTO respuesta = new BpProyInvFuturaDTO();

        respuesta = bPProyInvController.modificarBpProyInvFutura(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

        peticion.setActoAdministrativo("Saludar");
        peticion.setFecha("00-00-2020");
        peticion.setNumero(22l);
        peticion.setIdProyInversion(4l);
        respuesta.setCodigoRespuesta(200);
        when(bPProyInvModificarService.modificarBpProyInvFutura(peticion)).thenReturn(respuesta);
        respuesta = bPProyInvController.modificarBpProyInvFutura(peticion);
        assertNotNull(respuesta);
        //assertEquals(200, respuesta.getCodigoRespuesta());

        when(bPProyInvModificarService.modificarBpProyInvFutura(peticion)).thenThrow(new SpddExceptions());
        assertNotNull(respuesta);
        respuesta = bPProyInvController.modificarBpProyInvFutura(peticion);
        //assertEquals(400, respuesta.getCodigoRespuesta());
        assertEquals(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION,
                PaqueteMensajeEnum.ERRORES, null), respuesta.getMsgRespuesta());

    }

    /**
     * Metodo que permite  Registrar Bp Proy Inv Comp App
     *
     * @throws Exception Exception general
     */
    @Test
    void testRegistrarBpProyInvCompApp() throws Exception {

        BpProyInvCompAppDTO peticion = new BpProyInvCompAppDTO();
        peticion.setCapex("85955");
        peticion.setOpex("85796");
        peticion.setPlazoInicial(25);

        when(bPProyInvRegistrarService.registrarBpProyInvCompApp(peticion)).thenReturn(new BpProyInvCompAppDTO());
        BpProyInvCompAppDTO respuesta = bPProyInvController.registrarBpProyInvCompApp(peticion);
        assertNotNull(respuesta);

        peticion.setCapex(null);
        when(bPProyInvRegistrarService.registrarBpProyInvCompApp(peticion)).thenReturn(new BpProyInvCompAppDTO());
        respuesta = bPProyInvController.registrarBpProyInvCompApp(peticion);
        assertNotNull(respuesta);
        //	assertEquals(400, respuesta.getCodigoRespuesta());

        when(bPProyInvRegistrarService.registrarBpProyInvCompApp(peticion)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.registrarBpProyInvCompApp(peticion);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());
    }

    /**
     * Metodo que permite Consultar Todos Bp Proy Inv Comp App Por Id Proyecto Inversion
     *
     * @throws Exception Exception general
     */
    @Test
    void testConsultarTodosBpProyInvCompAppPorIdProyectoInversion() throws Exception {

        Long idProyectoInversion = 1l;
        GenericoDTO respuesta = new GenericoDTO();

        when(bPProyInvConsultarService.consultarTodosBpProyInvCompAppPorIdProyectoInversion(idProyectoInversion)).thenReturn(new GenericoDTO());
        respuesta = bPProyInvController.consultarTodosBpProyInvCompAppPorIdProyectoInversion(idProyectoInversion);
        assertNotNull(respuesta);

        when(bPProyInvConsultarService.consultarTodosBpProyInvCompAppPorIdProyectoInversion(idProyectoInversion)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.consultarTodosBpProyInvCompAppPorIdProyectoInversion(idProyectoInversion);
        assertNotNull(respuesta);
        //	assertEquals(400, respuesta.getCodigoRespuesta());

    }

    /**
     * Metodo que permite Eliminar Bp Proy Inv Comp App
     *
     * @throws Exception Exception general
     */
    @Test
    void testEliminarBpProyInvCompApp() throws Exception {

        Long idCompApp = 1l;
        BpProyInvCompAppDTO respuesta = new BpProyInvCompAppDTO();

        when(bPProyInvEliminarService.eliminarBpProyInvCompApp(idCompApp)).thenReturn(new BpProyInvCompAppDTO());
        respuesta = bPProyInvController.eliminarBpProyInvCompApp(idCompApp);
        assertNotNull(respuesta);


        when(bPProyInvEliminarService.eliminarBpProyInvCompApp(idCompApp)).thenThrow(new SpddExceptions());
        respuesta = bPProyInvController.eliminarBpProyInvCompApp(idCompApp);
        assertNotNull(respuesta);
        //assertEquals(400, respuesta.getCodigoRespuesta());

    }

    /**
     * Metodo que permite consultar las Upl por Id Proy Inv
     */
    @Test
    void consultarBpProyInvUplPorIdProyInvTest() throws SpddExceptions {
        Long idProyInv = 1L;
        GenericoDTO expected = new GenericoDTO();

        when(bPProyInvConsultarService.consultarBpProyInvUplPorIdProyInv(idProyInv)).thenReturn(new GenericoDTO());
        GenericoDTO result = bPProyInvController.consultarBpProyInvUplPorIdProyInv(idProyInv);
        assertNotNull(result);
        assertEquals(expected, result);

        expected = new GenericoDTO();
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));

        when(bPProyInvConsultarService.consultarBpProyInvUplPorIdProyInv(idProyInv)).thenThrow(new SpddExceptions());
        result = bPProyInvController.consultarBpProyInvUplPorIdProyInv(idProyInv);

        assertNotNull(result);

        assertEquals(expected, result);
    }

    /**
     * Test para eliminar BpProyInvEspecif por idEspecif
     * @throws SpddExceptions excepcion generica
     */
    @Test
    void eliminarBpProyInvEspecifPorIdEspecifTest() throws SpddExceptions, JsonProcessingException {
        Long idEspecif = 1L;
        BpProyInvEspecifDTO expected = new BpProyInvEspecifDTO();
        expected.setIdProyObjEspecif(1L);

        when(bPProyInvEliminarService.eliminarBpProyInvEspecifPorIdEspecif(idEspecif)).thenReturn(expected);
        BpProyInvEspecifDTO result = bPProyInvController.eliminarBpProyInvEspecifPorIdEspecif(idEspecif);
        assertNotNull(result);
        assertEquals(expected, result);

        expected = new BpProyInvEspecifDTO();
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));

        when(bPProyInvEliminarService.eliminarBpProyInvEspecifPorIdEspecif(idEspecif)).thenThrow(new SpddExceptions());
        result = bPProyInvController.eliminarBpProyInvEspecifPorIdEspecif(idEspecif);

        assertNotNull(result);

        assertEquals(expected, result);
    }

    /**
     * Test para modificar BpProyInvProducto
     * @throws SpddExceptions excepcion generica
     * @throws JsonProcessingException excepcion json
     */
    @Test
    void modificarBpProyInvProductoTest() throws SpddExceptions, JsonProcessingException {
        BpProyInvProductoDTO peticion = new BpProyInvProductoDTO();
        peticion.setIdProyInversion(1L);
        peticion.setIdProducto(1L);
        peticion.setMagnitud(1L);
        BpProyInvProductoDTO expected = new BpProyInvProductoDTO();
        expected.setIdProyInversion(1L);
        expected.setIdProducto(1L);
        expected.setMagnitud(1L);
        when(bPProyInvModificarService.modificarBpProyInvProducto(peticion)).thenReturn(expected);
        BpProyInvProductoDTO result = bPProyInvController.modificarBpProyInvProducto(peticion);
        assertNotNull(result);
        assertEquals(expected, result);

        expected = new BpProyInvProductoDTO();
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));

        when(bPProyInvModificarService.modificarBpProyInvProducto(peticion)).thenThrow(new SpddExceptions());
        result = bPProyInvController.modificarBpProyInvProducto(peticion);

        assertNotNull(result);

        assertEquals(expected, result);
    }

    /**
     * Test para eliminar BpProyInvMetaPlan por idMetaPlan
     * @throws SpddExceptions excepcion generica
     * @throws JsonProcessingException excepcion json
     */
    @Test
    void eliminarBpProyInvMetaPlanPorIdTest() throws SpddExceptions, JsonProcessingException {
        Long idProyMetaPlan = 1L;
        BpProyInvMetaPlanDTO expected = new BpProyInvMetaPlanDTO();
        expected.setIdProyMetaPlan(1L);
        when(bPProyInvEliminarService.eliminarBpProyInvMetaPlanPorId(idProyMetaPlan)).thenReturn(expected);
        BpProyInvMetaPlanDTO result = bPProyInvController.eliminarBpProyInvMetaPlanPorId(idProyMetaPlan);
        assertNotNull(result);
        assertEquals(expected, result);

        expected = new BpProyInvMetaPlanDTO();
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));

        when(bPProyInvEliminarService.eliminarBpProyInvMetaPlanPorId(idProyMetaPlan)).thenThrow(new SpddExceptions());
        result = bPProyInvController.eliminarBpProyInvMetaPlanPorId(idProyMetaPlan);

        assertNotNull(result);

        assertEquals(expected, result);
    }

    /**
     * Test para eliminar BpProyInvProducto por idProducto
     * @throws SpddExceptions excepcion generica
     * @throws JsonProcessingException excepcion json
     */
    @Test
    void eliminarBpProyInvProductoPorIdTest() throws SpddExceptions, JsonProcessingException {
        Long idProducto = 1L;
        BpProyInvProductoDTO expected = new BpProyInvProductoDTO();
        expected.setIdProducto(1L);
        when(bPProyInvEliminarService.eliminarBpProyInvProductoPorId(idProducto)).thenReturn(expected);
        BpProyInvProductoDTO result = bPProyInvController.eliminarBpProyInvProductoPorId(idProducto);
        assertNotNull(result);
        assertEquals(expected, result);

        expected = new BpProyInvProductoDTO();
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
        when(bPProyInvEliminarService.eliminarBpProyInvProductoPorId(idProducto)).thenThrow(new SpddExceptions());
        result = bPProyInvController.eliminarBpProyInvProductoPorId(idProducto);
        assertNotNull(result);
        assertEquals(expected, result);
    }

    @Test
    void modificarBpProyInvMetaPlanTest() throws SpddExceptions, JsonProcessingException {
        BpProyInvMetaPlanDTO peticion = new BpProyInvMetaPlanDTO();
        peticion.setIdProyMetaPlan(1L);
        peticion.setIdMetaProducto(1L);
        peticion.setIdProyObjEspecif(1L);
        BpProyInvMetaPlanDTO expected = new BpProyInvMetaPlanDTO();
        expected.setIdProyMetaPlan(1L);
        expected.setIdMetaProducto(1L);
        expected.setIdProyObjEspecif(1L);
        when(bPProyInvModificarService.modificarBpProyInvMetaPlan(peticion)).thenReturn(expected);
        BpProyInvMetaPlanDTO result = bPProyInvController.modificarBpProyInvMetaPlan(peticion);
        assertNotNull(result);
        assertEquals(expected, result);

        expected = new BpProyInvMetaPlanDTO();
        expected.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        expected.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, null));
        when(bPProyInvModificarService.modificarBpProyInvMetaPlan(peticion)).thenThrow(new SpddExceptions());
        result = bPProyInvController.modificarBpProyInvMetaPlan(peticion);
        assertNotNull(result);
        assertEquals(expected, result);
    }
}
