package co.gov.sdp.spdd.core.service.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IAdministracionListaSimpleModificar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IListaSimpleServiceRepo;
import co.gov.sdp.spdd.data.mapper.ListaSimpleMapper;
import co.gov.sdp.spdd.data.model.afs.ListaSimple;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.hibernate.exception.GenericJDBCException;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para control de modificacion en el
 * modulo de Administracion Lista Simple
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {IAdministracionListaSimpleModificar.class, AdministracionListaSimpleModificar.class})
class AdministracionListaSimpleModificarTest {

    @Autowired
    IAdministracionListaSimpleModificar modificar;

    @MockBean
    ListaSimpleMapper listaSimpleMapper;

    @MockBean
    IListaSimpleServiceRepo listaSimpleServiceRepo;

    @MockBean
    SPDDLogger spddLogger;

    @MockBean
    AuditoriaUtil auditoria;


    /** Metodo que permite Modificar Lista Simple
     *
     * @throws SpddExceptions excepcion general de Segplan
     * @throws GenericJDBCException excepcion que indica problemas de comunicación con la base de datos
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    @Test
    void testModificarListaSimple() throws SpddExceptions, GenericJDBCException, JsonProcessingException {
        Long id = 1L;
        ListaSimple lista = new ListaSimple();
        lista.setIdListaSimple(1L);
        ListaSimpleDTO peticion = new ListaSimpleDTO();
        peticion.setIdListaSimple(id);
        ListaSimpleDTO res;

        // Prueba del if
        when(listaSimpleServiceRepo.obtener(id)).thenReturn(lista);
        when(listaSimpleMapper.listaSimpleDTOToEntity(peticion)).thenReturn(lista);
        when(listaSimpleServiceRepo.guardar(lista)).thenReturn(lista);
        when(listaSimpleMapper.listaSimpleEntityToDTO(lista)).thenReturn(new ListaSimpleDTO());
        res = modificar.modificarListaSimple(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

        //prueba del else
        when(listaSimpleServiceRepo.obtener(id)).thenReturn(null);
        res = modificar.modificarListaSimple(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_TIEMPO_EXCEDIDO);


    }

}
