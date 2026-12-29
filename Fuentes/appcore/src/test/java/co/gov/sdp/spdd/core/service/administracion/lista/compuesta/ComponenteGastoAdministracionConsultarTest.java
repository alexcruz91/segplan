package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;


import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IComponenteGastoAdministracionConsultar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de consulta en el
 * componente Gasto Administracion
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, IComponenteGastoAdministracionConsultar.class, ComponenteGastoAdministracionConsultar.class})
class ComponenteGastoAdministracionConsultarTest {

    @Autowired
    IComponenteGastoAdministracionConsultar consultar;

    @MockBean
    ISessionFacadeAFS sessionFacadeAfs;

    @MockBean
    SPDDLogger spddLogger;

    /**
     * Metodo que permite Obtener Todos los Componente de Gasto
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testObtenerComponenteGastoTodos() throws SpddExceptions {
        ComponenteGastoDTO generico = new ComponenteGastoDTO();
        GenericoDTO generico2 = new GenericoDTO();

        GenericoDTO res;

        when(sessionFacadeAfs.consultarComponenteGastoPorFiltro(generico)).thenReturn(generico2);

        res = consultar.obtenerComponenteGastoTodos(generico);

        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

    }

}
