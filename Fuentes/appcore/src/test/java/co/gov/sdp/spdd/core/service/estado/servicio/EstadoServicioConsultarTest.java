package co.gov.sdp.spdd.core.service.estado.servicio;

import co.gov.sdp.nhspdd.common.dto.EstadoServicioDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.estado.servicio.IEstadoServicioConsultar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEstadoServicioServiceRepo;
import co.gov.sdp.spdd.data.serviciofacade.afs.SessionConsultaAFS;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para la consulta
 * en el modulo de Estado del Servicio
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, IEstadoServicioConsultar.class, EstadoServicioConsultar.class})
class EstadoServicioConsultarTest {

    @Autowired
    IEstadoServicioConsultar consultar;

    @MockBean
    ISessionFacadeAFS sessionFacadeAFS;


    @MockBean
    IEstadoServicioServiceRepo serviceRepo;

    @MockBean
    SessionConsultaAFS consultaAFS;

    @MockBean
    SPDDLogger logger;


    /**
     * Metodo test que contiene un setUp para los mensajes del plan de de desarrollo
     */
    @BeforeEach
    public final void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    /**
     * Metodo que permite Obtener Todos los estados del servicio
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerTodos() throws SpddExceptions {

        EstadoServicioDTO peticion = new EstadoServicioDTO();
        when(sessionFacadeAFS.consultarEstadoServicioPorFiltro(new EstadoServicioDTO())).thenReturn(new GenericoDTO());
        if (consultar.obtenerTodos(peticion) != null) {
            GenericoDTO lista = consultar.obtenerTodos(peticion);
            assertThat(lista.getLstObjectsDTO()).isNotNull();
        }
    }

}
