package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.spdd.data.irepositorio.ip.IHisPddIndicadorRepo;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringRunner;

import static org.mockito.Mockito.*;

@RunWith(SpringRunner.class)
public class HisPddIndicadorServiceRepoTest {

    private final HisPddIndicadorServiceRepo hisPddIndicadorServiceRepo = mock(HisPddIndicadorServiceRepo.class);
    private final IHisPddIndicadorRepo iHisPddIndicadorRepo = mock(IHisPddIndicadorRepo.class);

    @Test
    public void actualizarPonderacionHisPddIndicador() {
        doNothing().when(iHisPddIndicadorRepo).actualizarPonderacionHisPddIndicador(1L, 1f, "");
        hisPddIndicadorServiceRepo.actualizarPonderacionHisPddIndicador(1L, 1f, "");
        verify(hisPddIndicadorServiceRepo, times(1)).actualizarPonderacionHisPddIndicador(1L, 1f, "");
    }

    @Test
    public void eliminarRegistrosHistoricos() {
        doNothing().when(iHisPddIndicadorRepo).eliminarRegistrosHistoricos(1L);
        hisPddIndicadorServiceRepo.eliminarRegistrosHistoricos(1L);
        verify(hisPddIndicadorServiceRepo, times(1)).eliminarRegistrosHistoricos(1L);
    }

    @Test
    public void agregarRegistrosHistoricosIndicadorMetaProducto() {
        doNothing().when(iHisPddIndicadorRepo).agregarRegistrosHistoricosIndicadorMetaProducto(1L, 1f);
        hisPddIndicadorServiceRepo.agregarRegistrosHistoricosIndicadorMetaProducto(1L, 1f);
        verify(hisPddIndicadorServiceRepo, times(1)).agregarRegistrosHistoricosIndicadorMetaProducto(1L, 1f);
    }
}