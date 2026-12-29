package co.gov.sdp.spdd.data.serviciofacade.bp;

//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.Assert.assertNotNull;
//import static org.mockito.Mockito.when;
//
//import java.math.BigDecimal;
//import java.util.ArrayList;
//import java.util.List;
//
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.TestConfiguration;
//import org.springframework.context.annotation.Bean;
//import org.springframework.test.context.junit4.SpringRunner;
//
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFinanciaDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvAnualiza;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
//import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
//
/**
 * Clase que contiene los metodos test validacion asi como listado
 * para Obtener todos sin Relacio con proyecto de inversion
 *
 * @author eleal@sumset.com
 * @version 1.0 16/06/20
 */
//@RunWith(SpringRunner.class)
//public class SessionModificarBPTest extends SessionBPTest  {
//
//	
//	@TestConfiguration
//	static class SessionModificarBPTestContextConfiguration {
//		@Bean
//		public SessionModificarBP sessionConsultaBP() {
//			return new SessionModificarBP();
//		}
//	}
//	
//	@Autowired
//	SessionModificarBP sessionModificarBP;
/**
 * Metodo test para modificar todos proyectos inv de anualiza del proyecto inversion de financia
 */
//	@Test
//	public void testModificarTodosProyInvAnualizaDelProyInvFinancia() throws Exception {
//		
//		BpProyInvFinanciaDTO peticion = new BpProyInvFinanciaDTO();
//		peticion.setIdFuente(2l);
//		List<BpProyInvAnualiza> listAnualiza = new ArrayList<BpProyInvAnualiza>();
//		
//		BpProyInvAnualiza auxanu= new BpProyInvAnualiza();
//		auxanu.setVigencia(2020l);
//		auxanu.setMonto(new BigDecimal("255584.33"));
//		
//		peticion.setVigencia1(2020l);
//		peticion.setMontoAnio1("2255.33");
//		
//		listAnualiza.add(auxanu);
//		
//		when(bpProyInvAnualizaServiceRepo.obtenerPorIdTodosProyInvAnualizacion(peticion.getIdFuente())).thenReturn(listAnualiza);
//		when (bpProyInvAnualizaServiceRepo.guardar(new BpProyInvAnualiza())).thenReturn(null);
//		
//		BpProyInvFinanciaDTO res = sessionModificarBP.modificarTodosProyInvAnualizaDelProyInvFinancia(peticion);
//		assertNotNull(res);
//		assertThat(res.getCodigoRespuesta()).isEqualTo(200);
//		
//		
//	}
/**
 * Metodo test para modificar el Responsable del proyecto
 */
//	@Test
//	public void testModificarResponsableDelProyecto() throws Exception {
//		
//		
//		BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
//		
//		when(bpProyectoInversionMapper.bpProyectoInversionDTOToEntity(peticion)).thenReturn(new BpProyectoInversion());
//		when(bpProyectoInversionServiceRepo.guardar(new BpProyectoInversion())).thenReturn(new BpProyectoInversion());
//		when(bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(new BpProyectoInversion())).thenReturn(new BpProyectoInversionDTO());
//		
//		BpProyectoInversionDTO respuesta= sessionModificarBP.modificarResponsableDelProyecto(peticion);
//		assertNotNull(respuesta);
//		
//	}
/**
 * Metodo test para modificar en Bp el proyecto de inversion junto con su poblacion
 */
//	@Test
//	public void testModificarBpProyInvPoblacion() throws Exception {
//		BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
//		BpProyInvPoblacion aux1 = new BpProyInvPoblacion();
//		BpProyInvPoblacion aux2 = new BpProyInvPoblacion();
//		when(bpProyInvPoblacionMapper.bpProyInvPoblacionDTOToEntity(peticion)).thenReturn(aux1);
//		when(bpProyInvPoblacionServiceRepo.guardar(aux1)).thenReturn(aux2);
//		when(bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(aux2)).thenReturn(new BpProyInvPoblacionDTO());
//		BpProyInvPoblacionDTO respuesta = sessionModificarBP.modificarBpProyInvPoblacion(peticion);
//		
//		assertNotNull(respuesta);
//	}
/**
 * Metodo test para modificar el enfoque asi como su genero Bp en el proyecto de inversion
 */
//	@Test
//	public void testModificarEnfoqueGeneroBpProyectoInversion() throws Exception {
//		BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
//		BpProyectoInversion aux1 = new BpProyectoInversion();
//		BpProyectoInversion aux2 = new BpProyectoInversion();
//		when(bpProyectoInversionMapper.bpProyectoInversionDTOToEntity(peticion)).thenReturn(aux1);
//		when(bpProyectoInversionServiceRepo.guardar(aux1)).thenReturn(aux2);
//		when(bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(aux2)).thenReturn(new BpProyectoInversionDTO());
//		BpProyectoInversionDTO llamado = sessionModificarBP.modificarEnfoqueGeneroBpProyectoInversion(peticion);
//		assertNotNull(llamado);
//	}
/**
 * Metodo test para modificar quien tiene vigencias futuras en el proyecto de Inversion
 */
//	@Test
//	public void testModificarTieneVigenciasFuturasElProyectoInv() throws Exception {
//		
//		BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
//		
//		when(bpProyectoInversionMapper.bpProyectoInversionDTOToEntity(peticion)).thenReturn(new BpProyectoInversion());
//		when(bpProyectoInversionServiceRepo.guardar(new BpProyectoInversion())).thenReturn(new BpProyectoInversion());
//		when(bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(new BpProyectoInversion())).thenReturn(new BpProyectoInversionDTO());
//		
//		
//		BpProyectoInversionDTO respuesta = sessionModificarBP.modificarTieneVigenciasFuturasElProyectoInv(peticion);
//		assertNotNull(respuesta);
//	}
//
//	
//	
//	
//	
//	
//}
