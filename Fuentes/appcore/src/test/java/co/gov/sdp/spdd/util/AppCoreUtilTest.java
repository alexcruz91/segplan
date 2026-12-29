package co.gov.sdp.spdd.util;

import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

import static org.junit.Assert.assertTrue;

/**
 * Clase que contiene los metodos y servicios para App Core Util Test
 *
 * @author Nicolas Zuluaga
 * @version 1.0 11/11/2020
 */
//@RunWith(SpringRunner.class)
//@SpringBootTest(classes = { AppCoreUtil.class })
@ExtendWith(MockitoExtension.class)
public class AppCoreUtilTest {

    @TestConfiguration
    static class AppCoreUtilTestConfiguration {
        @Bean
        public AppCoreUtilTest AppCoreUtilTest() {
            return new AppCoreUtilTest();
        }
    }

    /**
     * Metodo test de validacion no nulo
     */
    @Test
    public void test() {
        assertTrue(true);
    }
}
