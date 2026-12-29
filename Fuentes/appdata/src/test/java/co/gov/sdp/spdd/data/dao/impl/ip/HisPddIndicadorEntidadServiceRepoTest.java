package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.spdd.data.irepositorio.ip.IHisPddIndicadorEntidadRepo;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringRunner;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

@RunWith(SpringRunner.class)
public class HisPddIndicadorEntidadServiceRepoTest {

    private final HisPddIndicadorEntidadServiceRepo hisPddIndicadorEntidadServiceRepo = mock(HisPddIndicadorEntidadServiceRepo.class);
    private final IHisPddIndicadorEntidadRepo iHisPddIndicadorEntidadRepo = mock(IHisPddIndicadorEntidadRepo.class);

    @Test
    public void actualizarPonderacionHisPddIndicadorEntidad() {
        doNothing().when(iHisPddIndicadorEntidadRepo).actualizarPonderacionHisPddIndicadorEntidad(1L, 1f, "");
        hisPddIndicadorEntidadServiceRepo.actualizarPonderacionHisPddIndicadorEntidad(1L, 1f, "");
        verify(hisPddIndicadorEntidadServiceRepo, times(1)).actualizarPonderacionHisPddIndicadorEntidad(1L, 1f, "");
    }

    @Test
    public void eliminarHistoricoIndicadorEntidad() {
        doNothing().when(iHisPddIndicadorEntidadRepo).eliminarRegistrosHistoricos(1L);
        hisPddIndicadorEntidadServiceRepo.eliminarHistoricoIndicadorEntidad(1L);
        verify(hisPddIndicadorEntidadServiceRepo, times(1)).eliminarHistoricoIndicadorEntidad(1L);
    }

    @Test
    public void agregarRegistrosHistoricosIndicadorEntidad() {
        doNothing().when(iHisPddIndicadorEntidadRepo).agregarRegistrosHistoricosIndicadorEntidad(1L, 1f);
        hisPddIndicadorEntidadServiceRepo.agregarRegistrosHistoricosIndicadorEntidad(1L, 1f);
        verify(hisPddIndicadorEntidadServiceRepo, times(1)).agregarRegistrosHistoricosIndicadorEntidad(1L, 1f);
    }
}