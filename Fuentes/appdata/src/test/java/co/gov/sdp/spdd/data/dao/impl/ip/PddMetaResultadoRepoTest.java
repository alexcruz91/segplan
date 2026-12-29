package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.spdd.data.irepositorio.ip.IPddMetaResultadoRepo;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

@RunWith(SpringRunner.class)
public class PddMetaResultadoRepoTest {

    @MockBean
    private IPddMetaResultadoRepo pddMetaResultadoRepository;

    /**
     * Evalua la obtención de MR creadas por PDL
     */
    @Test
    public void consultarMRCreadasPDLTest() {
        List<PddMetaResultado> esperado = new ArrayList<>();
        Long idPlanLocal = 31L;
        when(pddMetaResultadoRepository.consultarMRCreadasPDL(idPlanLocal)).thenReturn(esperado);
        assertNotNull(pddMetaResultadoRepository.consultarMRCreadasPDL(idPlanLocal));
    }
}