package co.gov.sdp.spdd.data.serviciofacade.bp;

//import static org.junit.Assert.assertNotNull;
//import static org.mockito.Mockito.when;
//
//import org.junit.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.TestConfiguration;
//import org.springframework.context.annotation.Bean;
//import org.springframework.test.context.junit4.SpringRunner;
//
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAnualizaDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAporteDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvComponenteDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEtnicoDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFinanciaDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFlujoDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFuturaDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvLocalizaDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPosteriorDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvTipoDTO;
//import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
//import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvAnualiza;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvAporte;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvComponente;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvFinancia;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvFlujo;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvFutura;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvLocaliza;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvPosterior;
//import co.gov.sdp.spdd.data.model.bp.BpProyInvTipo;
//import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
/**
 * Clase que contiene los metodos test de validacion asi como listado
 * para Obtener todos sin Relacion con el proyecto de inversion
 *
 * @author bryanmunoz
 * @version 1.0 15/04/20
 */
//@RunWith(SpringRunner.class)
//public class SessionRegistroBPTest extends SessionBPTest {
//	
//	@TestConfiguration
//	static class SessionRegistroBPTestContextConfiguration {
//		@Bean
//		public SessionRegistroBP sessionRegistroBP() {
//			return new SessionRegistroBP();
//		}
//	}
//
//	@Autowired
//	SessionRegistroBP sessionRegistroBP;
/**
 * Metodo test para guardar proyecto de inversion junto con su indentificacion de proyecto
 */
//	@Test
//	public void testGuardarProyectoInversionTABIndentificacionProyecto() throws SpddExceptions {
//		
//		BpProyectoInversionDTO bpProyectoInversionDTO = new BpProyectoInversionDTO();
//		
//		BpProyectoInversion bpProyectoInversion = new BpProyectoInversion();
//		
//		BpProyectoInversionDTO res;
//		
//		when(bpProyectoInversionMapper.bpProyectoInversionDTOToEntity(bpProyectoInversionDTO)).thenReturn(bpProyectoInversion);
//		when(bpProyectoInversionServiceRepo.guardar(bpProyectoInversion)).thenReturn(bpProyectoInversion);
//		when(bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(bpProyectoInversion)).thenReturn(bpProyectoInversionDTO);
//		res = sessionRegistroBP.guardarProyectoInversionTABIndentificacionProyecto(bpProyectoInversionDTO);
//		assertNotNull(res);
//	}
/**
 * Metodo test guardar tipo de proyecto de inversion
 */
//	@Test
//	public void testGuardarProyInvTipo() throws SpddExceptions {
//		
//		BpProyInvTipoDTO bpProyInvTipoDTO = new BpProyInvTipoDTO();
//		
//		BpProyInvTipo bpProyInvTipo = new BpProyInvTipo();
//		
//		BpProyInvTipoDTO res;
//		
//		when(bpProyInvTipoMapper.bpProyInvTipoDTOToEntity(bpProyInvTipoDTO)).thenReturn(bpProyInvTipo);
//		when(bpProyInvTipoServiceRepo.guardar(bpProyInvTipo)).thenReturn(bpProyInvTipo);
//		when(bpProyInvTipoMapper.bpProyInvTipoEntityToDTO(bpProyInvTipo)).thenReturn(bpProyInvTipoDTO);
//		res = sessionRegistroBP.guardarProyInvTipo(bpProyInvTipoDTO);
//		assertNotNull(res);
//	}
/**
 * Metodo test guardar Bp de proyecto de inversion al que aporta
 */
//	@Test
//	public void testGuardarBpProyInvAporte() throws SpddExceptions
//	{
//		BpProyInvAporteDTO bpProyInvAporteDTO = new BpProyInvAporteDTO();
//		
//		BpProyInvAporte bpProyInvAporte = new BpProyInvAporte();
//		
//		when(bpProyInvAporteMapper.bpProyInvAporteDTOToEntity(bpProyInvAporteDTO)).thenReturn(bpProyInvAporte);
//		when(bpProyInvAporteServiceRepo.guardar(bpProyInvAporte)).thenReturn(bpProyInvAporte);
//		when(bpProyInvAporteMapper.bpProyInvAporteEntityToDTO(bpProyInvAporte)).thenReturn(bpProyInvAporteDTO);
//		BpProyInvAporteDTO res = sessionRegistroBP.guardarBpProyInvAporte(bpProyInvAporteDTO);
//		assertNotNull(res);
//	}
//
/**
 * Metodo test Guardar BP de Proyecto junto con su Inversion que Localiza
 */
//	@Test
//	public void testGuardarBPProyectoInvLocaliza() throws SpddExceptions {
//		BpProyInvLocalizaDTO bPProyInvLocalizaDTO = new BpProyInvLocalizaDTO();
//		BpProyInvLocaliza bpProyInvLocaliza = new BpProyInvLocaliza();
//		when(bpProyInvLocalizaMapper.BpProyInvLocalizaDTOToEntity(bPProyInvLocalizaDTO)).thenReturn(bpProyInvLocaliza);
//		when(bpProyInvLocalizaServiceRepo.guardar(bpProyInvLocaliza)).thenReturn(bpProyInvLocaliza);
//		when(bpProyInvLocalizaMapper.BpProyInvLocalizaEntityToDTO(bpProyInvLocaliza)).thenReturn(bPProyInvLocalizaDTO);
//		BpProyInvLocalizaDTO res = sessionRegistroBP.guardarBPProyectoInvLocaliza(bPProyInvLocalizaDTO);
//		assertNotNull(res);
//	}
//
//	@Test
//	public void testGuardarGrupoEtario() throws Exception {
//	}
//
//	@Test
//	public void testGuardarUbicacion() throws Exception {
//	}
//
//	@Test
//	public void testGuardarCondicionIniciativa() throws Exception {
//	}
//
//	@Test
//	public void testGuardarIniciativaCiudadana() throws Exception {
//	}
//
//	@Test
//	public void testGuardarBPAporteCiudadano() throws Exception {
//	}
//
//	@Test
//	public void testGuardarBpProyInvIniciativa() throws Exception {
//	}
//
//	@Test
//	public void testGuardarBpProyInvEspecif() throws Exception {
//	}
//
//	@Test
//	public void testGuardarBpProyInvMetaPlan() throws Exception {
//	}
//
//	@Test
//	public void testGuardarBpProyInvProducto() throws Exception {
//	}
//
//	@Test
//	public void testGuardarBpProyInvActividad() throws Exception {
//	}
/**
 * Metodo test para registrar un Bp de proyecto de inversion que financia
 */
//	@Test
//	public void testRegistrarBpProyInvFinancia() throws Exception {
//		
//		BpProyInvFinanciaDTO peticion = new BpProyInvFinanciaDTO();
//		BpProyInvFinancia obj = new BpProyInvFinancia();
//		
//		when(bpProyInvFinanciaMapper.bpProyInvFinanciaEntityToDTO(obj)).thenReturn(peticion);
//		when(bpProyInvFinanciaServiceRepo.guardar(obj)).thenReturn(obj);
//		when(bpProyInvFinanciaMapper.bpProyInvFinanciaDTOToEntity(peticion)).thenReturn(obj);
//		BpProyInvFinanciaDTO res = sessionRegistroBP.registrarBpProyInvFinancia(peticion);
//		assertNotNull(res);
//		
//	}
/**
 * Metodo test Registrar un Bp de Proyecto de inversion que Anualiza
 */
//	@Test
//	public void testRegistrarBpProyInvAnualiza() throws Exception {
//		BpProyInvAnualizaDTO peticion = new BpProyInvAnualizaDTO();
//		BpProyInvAnualiza obj = new BpProyInvAnualiza();
//		
//		when(bpProyInvAnualizaMapper.bpProyInvAnualizEntityToDTO(obj)).thenReturn(peticion);
//		when(bpProyInvAnualizaServiceRepo.guardar(obj)).thenReturn(obj);
//		when(bpProyInvAnualizaMapper.bpProyInvAnualizaDTOToEntity(peticion)).thenReturn(obj);
//		BpProyInvAnualizaDTO res = sessionRegistroBP.registrarBpProyInvAnualiza(peticion);
//		assertNotNull(res);
//		
//		
//	}
/**
 * Metodo test guardar de Bp sobre el proyecto de inversion en la poblacion
 */
//	@Test
//	public void testGuardarBpProyInvPoblacion() throws Exception {
//		BpProyInvPoblacionDTO peticion = new BpProyInvPoblacionDTO();
//		BpProyInvPoblacion aux1 = new BpProyInvPoblacion();
//		BpProyInvPoblacion aux2 = new BpProyInvPoblacion();
//		when(bpProyInvPoblacionMapper.bpProyInvPoblacionDTOToEntity(peticion)).thenReturn(aux1);
//		when(bpProyInvPoblacionServiceRepo.guardar(aux1)).thenReturn(aux2);
//		when(bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(aux2)).thenReturn(new BpProyInvPoblacionDTO());
//		BpProyInvPoblacionDTO respuesta = sessionRegistroBP.guardarBpProyInvPoblacion(peticion);
//		
//		assertNotNull(respuesta);
//	}
/**
 * Metodo test guardar en Bp el proyecto de inversion Etnico
 */
//	@Test
//	public void testGuardarBpProyInvEtnico() throws Exception {
//		BpProyInvEtnicoDTO peticion = new BpProyInvEtnicoDTO();
//		BpProyInvEtnico aux1 = new BpProyInvEtnico();
//		BpProyInvEtnico aux2 = new BpProyInvEtnico();
//		when(bpProyInvEtnicoMapper.bpProyInvEtnicoDTOToEntity(peticion)).thenReturn(aux1);
//		when(bpProyInvEtnicoServiceRepo.guardar(aux1)).thenReturn(aux2);
//		when(bpProyInvEtnicoMapper.bpProyInvEtnicoEntityToDTO(aux2)).thenReturn(new BpProyInvEtnicoDTO());
//		BpProyInvEtnicoDTO respuesta = sessionRegistroBP.guardarBpProyInvEtnico(peticion);
//		
//		assertNotNull(respuesta);
//	}
/**
 * Metodo test guardar en Bp el proyecto de inversion con su Componente
 */
//	@Test
//	public void testGuardarBpProyInvComponente() throws Exception {
//		BpProyInvComponenteDTO peticion = new BpProyInvComponenteDTO();
//		BpProyInvComponente auxComponente = new BpProyInvComponente();
//		
//		when(bpProyInvComponenteMapper.bpProyInvPoblacionDTOToEntity(peticion)).thenReturn(auxComponente);
//		when(bpProyInvComponenteServiceRepo.guardar(auxComponente)).thenReturn(auxComponente);
//		when(bpProyInvComponenteMapper.bpProyInvComponenteEntityToDTO(auxComponente)).thenReturn(new BpProyInvComponenteDTO());
//		BpProyInvComponenteDTO respuesta = sessionRegistroBP.guardarBpProyInvComponente(peticion);
//		
//		assertNotNull(respuesta);
//	}
/**
 * Metodo test guardar en Bp el proyecto de inversion de flujo
 */
//	@Test
//	public void testGuardarBpProyInvFlujo() throws Exception {
//		
//		BpProyInvFlujoDTO bpProyInvFlujoDTO = new BpProyInvFlujoDTO();
//		BpProyInvFlujo auxFlujo= new BpProyInvFlujo();
//		
//		when(bpProyInvFlujoMapper.bpProyInvPoblacionDTOToEntity(bpProyInvFlujoDTO)).thenReturn(auxFlujo);
//		when(bpProyInvFlujoServiceRepo.guardar(auxFlujo)).thenReturn(auxFlujo);
//		when(bpProyInvFlujoMapper.bpProyInvFlujoEntityToDTO(auxFlujo)).thenReturn(bpProyInvFlujoDTO);
//		
//		BpProyInvFlujoDTO respuesta= sessionRegistroBP.guardarBpProyInvFlujo(bpProyInvFlujoDTO);
//		assertNotNull(respuesta);
//	}
/**
 * Metodo test guardar en Bp el proyecto de inversion posterior
 */
//	@Test
//	public void testGuardarBpProyInvPosterior() throws Exception {
//
//		BpProyInvPosteriorDTO bpProyInvPosteriorDTO = new BpProyInvPosteriorDTO();
//		BpProyInvPosterior auxPosterior = new BpProyInvPosterior();
//
//		when(bpProyInvPosteriorMapper.bpProyInvPosteriorDTOToEntity(bpProyInvPosteriorDTO)).thenReturn(auxPosterior);
//		when(bpProyInvPosteriorServiceRepo.guardar(auxPosterior)).thenReturn(auxPosterior);
//		when(bpProyInvPosteriorMapper.bpProyInvPosteriorEntityToDTO(auxPosterior)).thenReturn(bpProyInvPosteriorDTO);
//		BpProyInvPosteriorDTO respuesta= sessionRegistroBP.guardarBpProyInvPosterior( bpProyInvPosteriorDTO);
//		assertNotNull(respuesta);
//		
//		
//	}
/**
 * Metodo test guardar en Bp el proyecto de inversion futura
 */
//	@Test
//	public void testGuardarBpProyInvFutura() throws Exception {
//		
//		BpProyInvFuturaDTO bpProyInvFuturaDTO= new BpProyInvFuturaDTO();
//		BpProyInvFutura auxfutura= new BpProyInvFutura();
//		
//		when(bpProyInvFuturaMapper.bpProyInvFuturaDTOToEntity(bpProyInvFuturaDTO)).thenReturn(auxfutura);
//		when(bpProyInvFuturaServiceRepo.guardar(auxfutura)).thenReturn(auxfutura);
//		when(bpProyInvFuturaMapper.bpProyInvFuturaEntityToDTO(auxfutura)).thenReturn(bpProyInvFuturaDTO);
//		
//		BpProyInvFuturaDTO respuesta = sessionRegistroBP.guardarBpProyInvFutura( bpProyInvFuturaDTO);
//		assertNotNull(respuesta);
//	}
//
//}
