package co.gov.sdp.spdd.data.serviciofacade.bp;

//import static org.mockito.Mockito.when;
//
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
//import co.gov.sdp.spdd.data.model.bp.BpProyInvFlujo;
/**
 * Clase que contiene los metodos test de eliminacion
 *
 * @author bryanmunoz
 * @version 1.0 18/05/20
 */
//@RunWith(SpringRunner.class)
//public class SessionEliminarBPTest extends SessionBPTest {
//	
//	@TestConfiguration
//	static class SessionEliminarBPTestContextConfiguration {
//		@Bean
//		public SessionEliminarBP sessionEliminarBP() {
//			return new SessionEliminarBP();
//		}
//	}
//	
//	@Autowired
//	SessionEliminarBP sessionEliminarBP;
//
//	@Test
//	public void testEliminarBpProyInvTiposDeIdProyectoInversion() throws Exception {
//	}
//
//	@Test
//	public void testEliminarGruposEtarios() throws Exception {
//	}
//
//	@Test
//	public void testEliminarUbicaciones() throws Exception {
//	}
//
//	@Test
//	public void testEliminatIniciativaCiudadana() throws Exception {
//	}
//
//	@Test
//	public void testEliminarBpProyInvAporte() throws Exception {
//	}
//
//	@Test
//	public void testEliminarBpAporteCiudadano() throws Exception {
//	}
//
//	@Test
//	public void testEliminarTodosBpProyInvAporteCargadosArchivoPorIdProyecto() throws Exception {
//	}
//
//	@Test
//	public void testEliminarIniciativaCondiciones() throws Exception {
//	}
//
//	@Test
//	public void testEliminarTodosBpProyInvIniciativaPorIdProyInversion() throws Exception {
//	}
//
//	@Test
//	public void testEliminarTodosBpProyInvLocalizaPorIdProyInversion() throws Exception {
//	}
//
//	@Test
//	public void testEliminarBpProyInvPoblacion() throws Exception {
//		bpProyInvPoblacionServiceRepo.eliminar(5l);
//	}
//
//	@Test
//	public void testEliminarBpProyInvComponentePorId() throws Exception {
//		sessionEliminarBP.eliminarBpProyInvComponentePorId(2l);
//	}
/**
 * Metodo test para eliminar todos los bp en proyecto de inversion de fLujo por componente de Inversion
 */
//	@Test
//	public void testEliminarTodosBpProyInvFLujoPorIdComponenteInv() throws Exception {
//		Long idComponenteInv=2l;
//		
//		List<BpProyInvFlujo> listaFlujosAsociados = new ArrayList<BpProyInvFlujo>();
//		listaFlujosAsociados.add(new BpProyInvFlujo());
//
//		when(bpProyInvFlujoServiceRepo.obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv)).thenReturn(listaFlujosAsociados);
//		
//		sessionEliminarBP.eliminarTodosBpProyInvFLujoPorIdComponenteInv(idComponenteInv);
//		
//	}
/**
 * Metodo test para eliminar Bp del proyecto de Inversion posterior
 */
//	@Test
//	public void testEliminarBpProyInvPosteriorPorId() throws Exception {
//		sessionEliminarBP.eliminarBpProyInvPosteriorPorId(25l);
//	}
/**
 * Metodo test para eliminar Bp de Proyecto de Inversion por medio de su Futura
 */
//	@Test
//	public void testEliminarBpProyInvFuturaPorId() throws Exception {
//		sessionEliminarBP.eliminarBpProyInvFuturaPorId(5l);
//	}
//
//}
