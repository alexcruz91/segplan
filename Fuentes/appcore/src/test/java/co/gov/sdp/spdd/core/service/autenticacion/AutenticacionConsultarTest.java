package co.gov.sdp.spdd.core.service.autenticacion;

import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.core.iservice.autenticacion.IAutenticacionConsultar;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;

/**
 * Clase que contiene los metodos y servicios para la consulta
 * en el modulo de Autenticacion
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {IAutenticacionConsultar.class, AutenticacionConsultar.class})
class AutenticacionConsultarTest {

    @Autowired
    IAutenticacionConsultar consultar;

    /**
     * Metodo que permite Iniciar Sesion
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testIniciarSesion() throws SpddExceptions {
        UsuariosDTO peticion = new UsuariosDTO();

        UsuariosDTO res = consultar.iniciarSesion(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
    }

    /**
     * Metodo que permite Verificar Correo
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testVerificarCorreo() throws SpddExceptions {
        UsuariosDTO res = consultar.verificarCorreo(new UsuariosDTO());
        assertThat(res).isNull();
    }

}
