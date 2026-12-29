package co.gov.sdp.spdd.core.controller.carga;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.icontroller.carga.IArchivoProcesadoCargaController;
import co.gov.sdp.spdd.core.iservice.carga.*;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.text.ParseException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control
 * del componente de carga de Archivo Procesado
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@SpringBootTest(classes = {ArchivoProcesadoCargaController.class})
@RunWith(SpringRunner.class)
class ArchivoProcesadoCargaControllerTest {

    @Autowired
    IArchivoProcesadoCargaController archivoPlano;

    // Servicio de consulta para archivo procesado
    @MockBean
    IArchivoProcesadoCargaConsultar consultar;

    // Servicio de eliminacion para archivo procesado
    @MockBean
    IArchivoProcesadoCargaEliminar eliminar;

    // Servicio de modificacion para archivo procesado
    @MockBean
    IArchivoProcesadoCargaModificar modificar;

    // Servicio de registro para archivo procesado
    @MockBean
    IArchivoProcesadoCargaRegistrar registrar;

    /**
     *
     */
    @MockBean
    IConfiguracionCargueArchivoConsultar consultarConfiguracionCargue;

    /**
     * Logger
     */
    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    MultipartFile archivo;

    /**
     * Metodo que permite Crear el Archivo Procesado
     *
     * @throws SpddExceptions      excepcion general de Segplan
     * @throws DataAccessException excepcion acceso a datos
     * @throws IOException         excepción al intentar leer o escribir en un archivo
     * @throws ParseException      excepcion al convertir un tipo de dato fecha o numerico
     */
    @Test
    void testCrearArchivoProcesado() throws SpddExceptions, DataAccessException, IOException, ParseException {
        Long tema = 1L;
        String usuario = "usuario";
        Long modulo = 2L;

        CargaAchivoDTO peticion = new CargaAchivoDTO();
        peticion.setUsuario(usuario);
        peticion.setTema(tema);
        peticion.setModulo(modulo);
        peticion.setNombreArchivo(archivo.getOriginalFilename());

        CarguePlanoDTO respuesta = new CarguePlanoDTO();
        respuesta.setCodigo(123);

        CarguePlanoDTO res;

        when(registrar.cargarArchivoProcesado(archivo.getInputStream(), peticion)).thenReturn(respuesta);
        res = archivoPlano.crearArchivoProcesado(archivo, tema, usuario, modulo, null);
        assertNotNull(res);


        when(registrar.cargarArchivoProcesado(archivo.getInputStream(), peticion)).thenThrow(new SpddExceptions());
        res = archivoPlano.crearArchivoProcesado(archivo, tema, usuario, modulo, null);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Obtener Todos los Archivo Procesado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerArchivoProcesadoTodos() throws SpddExceptions {

        ArchivoProcesadoDTO peticion = new ArchivoProcesadoDTO();

        GenericoDTO res;

        when(consultar.obtenerPaginado(peticion)).thenReturn(new GenericoDTO());
        res = archivoPlano.obtenerArchivoProcesadoTodos(peticion);
        assertNotNull(res);

        when(consultar.obtenerPaginado(peticion)).thenThrow(new SpddExceptions());
        res = archivoPlano.obtenerArchivoProcesadoTodos(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

    /**
     * Metodo que permite Consultar Config Cargue Archivo Procesado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testConsultarConfigCargueArchivoProcesado() throws SpddExceptions {

        Long id = 1L;

        ConfiguracionCargueArchivoDTO res;

        when(consultarConfiguracionCargue.consultarConfigCargueArchivoProcesado(id)).thenReturn(new ConfiguracionCargueArchivoDTO());
        res = archivoPlano.consultarConfigCargueArchivoProcesado(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

        when(consultarConfiguracionCargue.consultarConfigCargueArchivoProcesado(id)).thenThrow(new SpddExceptions());
        res = archivoPlano.consultarConfigCargueArchivoProcesado(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

    }

}
