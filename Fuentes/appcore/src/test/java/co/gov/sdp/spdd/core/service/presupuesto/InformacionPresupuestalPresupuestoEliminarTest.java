package co.gov.sdp.spdd.core.service.presupuesto;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import com.fasterxml.jackson.core.JsonProcessingException;

import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoEliminar;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Clase que contiene los metodos y servicios para la eliminacion
 * en el modulo de Informacion Presupuestal del Presupuesto
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {SessionFacadeAFS.class, InformacionPresupuestalPresupuestoEliminar.class, IInformacionPresupuestalPresupuestoEliminar.class})
class InformacionPresupuestalPresupuestoEliminarTest {

    @Autowired
    IInformacionPresupuestalPresupuestoEliminar eliminar;
    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @MockBean
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Logger
     */
    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    AuditoriaUtil auditoria;

    /**
     * Metodo que permite Eliminar Informacion Presupuestal
     *
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testEliminarInformacionPresupuestal() throws SpddExceptions, JsonProcessingException {
        Long id = 1L;
        InformacionPresupuestalDTO res;
        InformacionPresupuestalDTO info = new InformacionPresupuestalDTO();
        info.setIdInfoPresupuestal(1L);

        when(sessionFacadeAFS.consultarInformacionPresupuestalPorId(id)).thenReturn(info);
        res = eliminar.eliminarInformacionPresupuestal(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

        when(sessionFacadeAFS.consultarInformacionPresupuestalPorId(id)).thenReturn(null);
        res = eliminar.eliminarInformacionPresupuestal(id);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
    }

}
