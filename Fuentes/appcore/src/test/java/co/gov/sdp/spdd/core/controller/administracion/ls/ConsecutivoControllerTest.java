package co.gov.sdp.spdd.core.controller.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.icontroller.administracion.ls.IConsecutivoController;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IConsecutivoConsultar;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IConsecutivoModificar;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.io.IOException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control del consecutivo
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {ConsecutivoController.class})
class ConsecutivoControllerTest {

    @Autowired
    IConsecutivoController consecutivo;

    @MockBean
    IConsecutivoConsultar consultar;


    @MockBean
    IConsecutivoModificar modificar;

    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo que permite Editar Consecutivo
     *
     * @throws SpddExceptions excepcion general de Segplan
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     */
    @Test
    void testEditatConsecutivo() throws SpddExceptions, IOException {
        ConsecutivoDTO peticion = new ConsecutivoDTO();
        peticion.setIdPlanDesarrollo(1L);
        peticion.setNombre("sumset");
        peticion.setDescripcion("descripcion");
        peticion.setSecuencia(1L);
        peticion.setVigencia("vigencia");
        peticion.setCodigoEntidad("1");
        peticion.setIdConsecutivo(1L);
        ConsecutivoDTO res;

        when(modificar.modificarConsecutivo(peticion)).thenReturn(peticion);
        res = consecutivo.editatConsecutivo(peticion);
        assertNotNull(res);

        peticion.setIdPlanDesarrollo(null);
        peticion.setIdConsecutivo(null);
        when(modificar.modificarConsecutivo(peticion)).thenReturn(peticion);
        res = consecutivo.editatConsecutivo(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);


        peticion.setIdPlanDesarrollo(1L);
        peticion.setIdConsecutivo(1L);
        when(modificar.modificarConsecutivo(peticion)).thenThrow(new SpddExceptions());
        res = consecutivo.editatConsecutivo(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Obtener Todos los consecutivos
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerTodos() throws SpddExceptions {
        ConsecutivoDTO peticion = new ConsecutivoDTO();
        GenericoDTO res;
        when(consultar.obtenerPaginado(peticion)).thenReturn(new GenericoDTO());
        res = consecutivo.obtenerTodos(peticion);
        assertNotNull(res);

        when(consultar.obtenerPaginado(peticion)).thenThrow(new SpddExceptions());
        res = consecutivo.obtenerTodos(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

}
