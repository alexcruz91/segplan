package co.gov.sdp.spdd.core.service.administracion;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;

@RunWith(SpringRunner.class)
public class EntidadAdministracionConsultarTest {

    /**
     * Valida que los consecutivos para AL contenga la creación de consecutivos para nuevas Metas Resultado
     */
    @Test
    public void obtenerConsecutivosMRPDL() {
        List<String> nombresConsecutivosAL = NHSPDDConstantes.NOMBRES_PARA_COSECUTIVOS_PARA_AL;
        String esperado = NHSPDDConstantes.CORE_CONSECUTIVO_TABLA_MR_PDL;
        assertTrue(nombresConsecutivosAL.contains(esperado));
    }
}