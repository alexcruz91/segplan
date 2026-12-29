package co.gov.sdp.spdd.util;
import co.gov.sdp.nhspdd.common.dto.ConfiguracionCargueArchivoDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Clase que contiene las utilidades de auditoria
 */
@ExtendWith(MockitoExtension.class)
class AuditoriaUtilTest {

    @InjectMocks
    AuditoriaUtil auditoriaUtil;

    /**
     * Metodo que permite validar el metodo getDiferences cuando se envian dos objetos
     * con algunos campos diferentes
     */
    @Test
    void getDiferencesTest1() {
        ConfiguracionCargueArchivoDTO original = new ConfiguracionCargueArchivoDTO();
        original.setIdConfigCargue(1);
        original.setConfiguracion("Configuracion inicial");
        original.setIdLsTema(1L);
        original.setIdLsModulo(1L);
        original.setNombreTema("Tema 1");
        ConfiguracionCargueArchivoDTO modified = new ConfiguracionCargueArchivoDTO();
        modified.setIdConfigCargue(1);
        modified.setConfiguracion("Configuracion modificada");
        modified.setIdLsTema(2L);
        modified.setIdLsModulo(1L);
        modified.setNombreTema("Tema 2");
        String result = auditoriaUtil.obtenerDiferencias(original, modified);
        assertEquals("ConfiguracionCargueArchivoDTO(configuracion=Configuracion modificada, idLsTema=2, nombreTema=Tema 2)", result);
    }

    /**
     * Metodo que permite validar el metodo getDiferences cuando se envian dos objetos
     * con todos los campos diferentes
     */
    @Test
    void getDiferencesTest2() {
        ConfiguracionCargueArchivoDTO original = new ConfiguracionCargueArchivoDTO();
        original.setIdConfigCargue(1);
        original.setConfiguracion("Configuracion inicial");
        original.setIdLsTema(1L);
        original.setIdLsModulo(1L);
        original.setNombreTema("Tema 1");
        ConfiguracionCargueArchivoDTO modified = new ConfiguracionCargueArchivoDTO();
        modified.setIdConfigCargue(2);
        modified.setConfiguracion("Configuracion modificada");
        modified.setIdLsTema(2L);
        modified.setIdLsModulo(2L);
        modified.setNombreTema("Tema 2");
        String result = auditoriaUtil.obtenerDiferencias(original, modified);
        assertEquals(modified.toString(), result);
    }

    /**
     * Metodo que permite validar el metodo getDiferences cuando se envian dos objetos
     * con todos los campos iguales
     */
    @Test
    void getDiferencesTest3() {
        ConfiguracionCargueArchivoDTO original = new ConfiguracionCargueArchivoDTO();
        original.setIdConfigCargue(1);
        original.setConfiguracion("Configuracion inicial");
        original.setIdLsTema(1L);
        original.setIdLsModulo(1L);
        original.setNombreTema("Tema 1");
        ConfiguracionCargueArchivoDTO modified = new ConfiguracionCargueArchivoDTO();
        modified.setIdConfigCargue(1);
        modified.setConfiguracion("Configuracion inicial");
        modified.setIdLsTema(1L);
        modified.setIdLsModulo(1L);
        modified.setNombreTema("Tema 1");
        String result = auditoriaUtil.obtenerDiferencias(original, modified);
        assertNull(result);
    }

    /**
     * Metodo que permite validar el metodo getDiferences cuando se envian dos listas
     * con algunos objetos diferentes
     */
    @Test
    void getDiferencesTest4(){
        ConfiguracionCargueArchivoDTO original1 = new ConfiguracionCargueArchivoDTO();
        original1.setIdConfigCargue(1);
        original1.setConfiguracion("Configuracion inicial");
        original1.setIdLsTema(1L);
        original1.setIdLsModulo(1L);
        original1.setNombreTema("Tema 1");
        ConfiguracionCargueArchivoDTO original2 = new ConfiguracionCargueArchivoDTO();
        original2.setIdConfigCargue(2);
        original2.setConfiguracion("Configuracion inicial");
        original2.setIdLsTema(2L);
        original2.setIdLsModulo(2L);
        original2.setNombreTema("Tema 2");
        List<ConfiguracionCargueArchivoDTO> original = Arrays.asList(original1, original2);
        ConfiguracionCargueArchivoDTO modified1 = new ConfiguracionCargueArchivoDTO();
        modified1.setIdConfigCargue(1);
        modified1.setConfiguracion("Configuracion modificada");
        modified1.setIdLsTema(2L);
        modified1.setIdLsModulo(2L);
        modified1.setNombreTema("Tema 2");
        ConfiguracionCargueArchivoDTO modified2 = new ConfiguracionCargueArchivoDTO();
        modified2.setIdConfigCargue(2);
        modified2.setConfiguracion("Configuracion inicial");
        modified2.setIdLsTema(2L);
        modified2.setIdLsModulo(2L);
        modified2.setNombreTema("Tema 2");
        List<ConfiguracionCargueArchivoDTO> modified = Arrays.asList(modified1, modified2);
        String result = auditoriaUtil.obtenerDiferencias(original, modified);
        assertEquals("[ConfiguracionCargueArchivoDTO(configuracion=Configuracion modificada, idLsTema=2, idLsModulo=2, nombreTema=Tema 2), null]", result);
    }
}
