package co.gov.sdp.spdd.core.bp.controller.bpiniciativa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaConsultarService;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaEliminarService;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBPIniciativaRegistrarService;
import co.gov.sdp.spdd.core.bp.iservice.bpiniciativa.IBpIniciativaModificarService;

/**
 * Clase que contiene los metodos y servicios para el modulo de Iniciativa BP
 *
 * @author Bryan Muños
 * @version 1.0 14/04/2020
 */
@SpringBootTest(classes = {BPIniciativaController.class})
@RunWith(SpringRunner.class)
class BPIniciativaControllerTest {

    @Autowired
    BPIniciativaController controller;

    @MockBean
    IBPIniciativaConsultarService consultar;

    @MockBean
    IBPIniciativaEliminarService eliminar;

    @MockBean
    IBPIniciativaRegistrarService registrar;

    @MockBean
    IBpIniciativaModificarService modificar;

    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo que permite Consultar Todas Las Ini Ciudadana
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void testConsultarTodasLasIniCiudadana() throws Exception {
        BpIniciativaCiudadanaDTO peticion = new BpIniciativaCiudadanaDTO();
        when(consultar.obtenerTodasLaIniciativasCiudadanas(peticion)).thenReturn(new GenericoDTO());
        assertThat(controller.consultarTodasLasIniCiudadana(peticion)).isNotNull();
        when(consultar.obtenerTodasLaIniciativasCiudadanas(peticion)).thenThrow(SpddExceptions.class);
        assertThat(controller.consultarTodasLasIniCiudadana(peticion)).isNotNull();

    }

    /**
     * Metodo que permite Guardar Iniciativa Ciudadana
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void testGuardarIniciativaCiudadana() throws Exception {
        BpIniciativaCiudadanaDTO peticion = new BpIniciativaCiudadanaDTO();
        peticion.setRadicado(1L);
        peticion.setFechaRad("01/02/2020");
        peticion.setNumeroRad(11L);
        peticion.setNombre("RADICO");
        peticion.setIdLsOrigen(12L);
        peticion.setAplicaLinea(1L);
        peticion.setProblematica("problematica 1");
        peticion.setGruposEtarios("grupos 1");
        assertThat(controller.guardarIniciativaCiudadana(peticion)).isNotNull();
        peticion.setTotalPoblacion(12L);
        peticion.setAlternativaSolucion("alternativa");
        peticion.setNombreProp("sumset");
        peticion.setIdLsEstadoInicia(11L);
        peticion.setCondicionPoblacional("condicion");
        peticion.setCodigoEntidad("0143");
        when(registrar.guardarIniciativaCiudadana(peticion)).thenReturn(new BpIniciativaCiudadanaDTO());
        assertThat(controller.guardarIniciativaCiudadana(peticion)).isNotNull();
        when(registrar.guardarIniciativaCiudadana(peticion)).thenThrow(SpddExceptions.class);
        assertThat(controller.guardarIniciativaCiudadana(peticion)).isNotNull();


    }

    /**
     * metodo que permite Modificar Iniciativa Ciudadana
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void testModificarIniciativaCiudadana() throws Exception {
        BpIniciativaCiudadanaDTO peticion = new BpIniciativaCiudadanaDTO();
        peticion.setRadicado(1L);
        peticion.setFechaRad("01/02/2020");
        peticion.setNumeroRad(11L);
        peticion.setNombre("RADICO");
        peticion.setIdLsOrigen(12L);
        peticion.setAplicaLinea(1L);
        peticion.setProblematica("problematica 1");
        peticion.setGruposEtarios("grupos 1");
        peticion.setIdIniciativa(1L);


        when(modificar.modificarIniciativaCiudadana(peticion)).thenReturn(new BpIniciativaCiudadanaDTO());
        BpIniciativaCiudadanaDTO res = controller.modificarIniciativaCiudadana(peticion);
        assertNotNull(res);

        peticion.setIdIniciativa(null);
        res = controller.modificarIniciativaCiudadana(peticion);
        assertNotNull(res);
        //	assertEquals(res.getCodigoRespuesta(), 400);

        peticion.setIdIniciativa(1L);
        when(modificar.modificarIniciativaCiudadana(peticion)).thenThrow(new SpddExceptions());
        res = controller.modificarIniciativaCiudadana(peticion);
        assertNotNull(res);
        //assertEquals(res.getCodigoRespuesta(), 400);

    }

    /**
     * Metodo que permite Consulta Detallada de Iniciativa Ciudadana
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void testConsultaDetalladaIniciativaCiudadana() throws Exception {
        Long idIniciativa = 1L;

        when(consultar.consultaDetallaIniciativaCiudadana(idIniciativa)).thenReturn(new BpIniciativaCiudadanaDTO());
        BpIniciativaCiudadanaDTO res = controller.consultaDetalladaIniciativaCiudadana(idIniciativa);
        assertNotNull(res);

        when(consultar.consultaDetallaIniciativaCiudadana(idIniciativa)).thenThrow(new SpddExceptions());
        res = controller.consultaDetalladaIniciativaCiudadana(idIniciativa);
        assertNotNull(res);
        //assertEquals(res.getCodigoRespuesta(), 400);
    }

    /**
     * Metodo que permite Eliminar la Iniciativa Ciudadana
     *
     * @throws Exception excepcion general de Segplan
     */
    @Test
    void testEliminarIniciativaCiudadana() throws Exception {
        Long idIniciativa = 1L;

        when(eliminar.eliminarIniciativaCiudadana(idIniciativa)).thenReturn(new BpIniciativaCiudadanaDTO());
        BpIniciativaCiudadanaDTO res = controller.eliminarIniciativaCiudadana(idIniciativa);
        assertNotNull(res);

        when(eliminar.eliminarIniciativaCiudadana(idIniciativa)).thenThrow(new SpddExceptions());
        res = controller.eliminarIniciativaCiudadana(idIniciativa);
        assertNotNull(res);
    }

}
