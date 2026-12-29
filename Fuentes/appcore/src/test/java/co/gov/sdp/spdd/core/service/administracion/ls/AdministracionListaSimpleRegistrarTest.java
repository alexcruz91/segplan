package co.gov.sdp.spdd.core.service.administracion.ls;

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

import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IAdministracionListaSimpleRegistrar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IListaSimpleServiceRepo;
import co.gov.sdp.spdd.data.mapper.ListaSimpleMapper;
import co.gov.sdp.spdd.data.model.afs.ListaSimple;
import co.gov.sdp.spdd.util.AuditoriaUtil;

/**
 * Clase que contiene los metodos y servicios para control de registro en el
 * modulo de Administracion Lista Simple
 *
 * @author Bryan Muños
 * @version 1.0 09/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = { IAdministracionListaSimpleRegistrar.class, AdministracionListaSimpleRegistrar.class})
 class AdministracionListaSimpleRegistrarTest {
	
	@Autowired
	IAdministracionListaSimpleRegistrar registrar;
	
	@MockBean
	ListaSimpleMapper listaSimpleMapper;

	@MockBean
	IListaSimpleServiceRepo listaSimpleServiceRepo;

	@MockBean
	SPDDLogger spddLogger;
	
	@MockBean
	AuditoriaUtil auditoria;

	/** Metodo que permite Guardar Lista Simple
	 *
	 * @throws SpddExceptions excepcion general de Segplan
	 * @throws JsonProcessingException  excepción al momento de que se invalide el JSON enviado
	 */
	@Test
	 void testGuardarListaSimple() throws SpddExceptions, JsonProcessingException {
		Long id=1L;	
		ListaSimple lista=new ListaSimple();
        lista.setIdListaSimple(1L);
        ListaSimpleDTO peticion = new ListaSimpleDTO();
        peticion.setIdListaSimple(id);
        ListaSimpleDTO res;
        
        when(listaSimpleMapper.listaSimpleDTOToEntity(peticion)).thenReturn(lista);
        when(listaSimpleServiceRepo.guardar(lista)).thenReturn(lista);
		when(listaSimpleMapper.listaSimpleEntityToDTO(lista)).thenReturn(new ListaSimpleDTO());
		res = registrar.guardarListaSimple(peticion);
		assertNotNull(res);
		assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);
	}

}
