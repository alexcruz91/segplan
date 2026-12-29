package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.spdd.data.irepositorio.ip.IHisPddMetaProductoRepo;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringRunner;

import static org.mockito.Mockito.*;
import static org.mockito.Mockito.times;

@RunWith(SpringRunner.class)
public class HisPddMetaProductoServiceRepoTest {

    private final HisPddMetaProductoServiceRepo hisPddMetaProductoServiceRepo = mock(HisPddMetaProductoServiceRepo.class);
    private final IHisPddMetaProductoRepo iHisPddMetaProductoRepo = mock(IHisPddMetaProductoRepo.class);

    @Test
    public void testActualizarPonderacionHisPddMetaProducto() {
        doNothing().when(iHisPddMetaProductoRepo).actualizarPonderacionHisPddMetaProducto(1L, 1f, "");
        hisPddMetaProductoServiceRepo.actualizarPonderacionHisPddMetaProducto(1L, 1f, "");
        verify(hisPddMetaProductoServiceRepo, times(1)).actualizarPonderacionHisPddMetaProducto(1L, 1f, "");
    }

    @Test
    public void testEliminarRegistrosHistoricos() {
        doNothing().when(iHisPddMetaProductoRepo).eliminarRegistrosHistoricos(1L);
        hisPddMetaProductoServiceRepo.eliminarRegistrosHistoricos(1L);
        verify(hisPddMetaProductoServiceRepo, times(1)).eliminarRegistrosHistoricos(1L);
    }

    @Test
    public void testAgregarRegistrosHistoricosMetaProducto() {
        doNothing().when(iHisPddMetaProductoRepo).agregarRegistrosHistoricosMetaProducto(1L, 1f, 1f);
        hisPddMetaProductoServiceRepo.agregarRegistrosHistoricosMetaProducto(1L, 1f, 1f);
        verify(hisPddMetaProductoServiceRepo, times(1)).agregarRegistrosHistoricosMetaProducto(1L, 1f, 1f);
    }
}