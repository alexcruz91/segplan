package co.gov.sdp.spdd.data.serviciofacade.bp;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.junit4.SpringRunner;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpAporteCiudadanoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvComponenteDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFinanciaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFlujoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFuturaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvObraPotDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEtnicoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPosteriorDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvTipoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpAporteCiudadano;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAnualiza;
import co.gov.sdp.spdd.data.model.bp.BpProyInvComponente;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFinancia;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFlujo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFutura;
import co.gov.sdp.spdd.data.model.bp.BpProyInvObraPot;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEtnico;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPosterior;
import co.gov.sdp.spdd.data.model.bp.BpProyInvTipo;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.view.VistaBpProyectoInversion;
/**
 * Clase que contiene los metodos test sobre consultas
 *
 * @author bryanmunoz
 * @version 1.0 14/04/20
 */
@RunWith(SpringRunner.class)
public class SessionConsultaBPTest extends SessionBPTest {

	@TestConfiguration
	static class SessionConsultaBPTestContextConfiguration {
		@Bean
		public SessionConsultaBP sessionConsultaBP() {
			return new SessionConsultaBP();
		}
	}

	@Autowired
	SessionConsultaBP sessionConsultaBP;

	/**
	 * Metodo test de consulta Bp proyecto de inversion por medio del filtro
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	public void testConsultarBpProyectoInversionPorFiltro() throws SpddExceptions {
		BpProyectoInversionDTO peticion = new BpProyectoInversionDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		
		FiltroDTO filtro = new FiltroDTO();
		List<BpProyectoInversion> lista = new ArrayList<BpProyectoInversion>();
		filtro.setResultadoConsulta(lista);
		filtro.setContador(100L);
		
		when(bpProyectoInversionServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(), pageRequest.getPageSize())).thenReturn(filtro);
		GenericoDTO res = sessionConsultaBP.consultarBpProyectoInversionPorFiltro(peticion);
		assertNotNull(res);
	}

	/**
	 * Metodo test Consultar Bp Proyecto de iversion con tipo por Proyecto de inversion
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	public void testConsultarBpProyInvTipoPorIdProyectoInversion() throws SpddExceptions {
		Long id = 1L;
		
		List<BpProyInvTipo> listaBpProyInvTipo = new ArrayList<>();
		
		BpProyInvTipoDTO bpProyInvTipoDTO = new BpProyInvTipoDTO();
		bpProyInvTipoDTO.setIdTipo(id);
		List<BpProyInvTipoDTO> listaBpProyInvTipoDTO = new ArrayList<>();
		listaBpProyInvTipoDTO.add(bpProyInvTipoDTO);
		
		GenericoDTO res;
		
		when(bpProyInvTipoServiceRepo.obtenerPorIdProyectoInversion(id)).thenReturn(listaBpProyInvTipo);
		when(bpProyInvTipoMapper.bpProyInvTiposEntitiesToDTO(listaBpProyInvTipo)).thenReturn(listaBpProyInvTipoDTO);
		res = sessionConsultaBP.consultarBpProyInvTipoPorIdProyectoInversion(id);
		assertNotNull(res);
		assertThat(res.getLstObjectsDTO()).isNotEmpty();
	}

	/**
	 * Metodo test de condilta con filtro de iniciativa ciudadana
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	public void testFiltroInciativaCiudadana() throws SpddExceptions {
		Integer pagina = 5;
		Integer tamanioPagina = 10;
		BpIniciativaCiudadanaDTO peticion = new BpIniciativaCiudadanaDTO();
		peticion.setPagina(pagina);
		peticion.setTamanioPagina(tamanioPagina);
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<BpIniciativaCiudadanaDTO> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		when(iniciativaCiudadanaServiceRepo.obtenerTodosIniciativaPorFiltro(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize())).thenReturn(filtro);
		assertThat(sessionConsultaBP.filtroInciativaCiudadana(peticion)).isNotNull();
	}

	/**
	 * Metodo test Consultar Bp Proyecto  de inversion con su Tipo
	 * de igualmanera con tipo ls del  Proyecto de Inversion
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	public void testConsultarBpProyInvTipoPorIdLsTipoYIdProyInv() throws SpddExceptions
	{
		Long idLsTipo = 1L;
		Long idProyInversion = 2L;
		
		BpProyInvTipo bpProyInvTipo = new BpProyInvTipo();
		
		BpProyInvTipoDTO bpProyInvTipoDTO = new BpProyInvTipoDTO();
		bpProyInvTipoDTO.setIdTipo(5L);
		
		BpProyInvTipoDTO res;
		
		when(bpProyInvTipoServiceRepo.obtenerPorIdLsTipoYIdProyInversion(idLsTipo, idProyInversion)).thenReturn(bpProyInvTipo);
		when(bpProyInvTipoMapper.bpProyInvTipoEntityToDTO(bpProyInvTipo)).thenReturn(bpProyInvTipoDTO);
		res =  sessionConsultaBP.consultarBpProyInvTipoPorIdLsTipoYIdProyInv(idLsTipo, idProyInversion);
		assertNotNull(res);
		assertNotNull(res.getIdTipo());
		
		when(bpProyInvTipoServiceRepo.obtenerPorIdLsTipoYIdProyInversion(idLsTipo, idProyInversion)).thenReturn(null);
		res =  sessionConsultaBP.consultarBpProyInvTipoPorIdLsTipoYIdProyInv(idLsTipo, idProyInversion);
		assertNotNull(res);
		assertNull(res.getIdTipo());
	}

	/**
	 * Metodo test consultar todo el aporte ciudadano
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	public void testconsultarBpAporteCiudadanoTodos() throws SpddExceptions
	{
		List<BpAporteCiudadano> lista = new ArrayList<>();
		List<BpAporteCiudadanoDTO> listaDTO = new ArrayList<>();
		when(bpAporteCiudadanoServiceRepo.obtenerTodos()).thenReturn(lista);
		when(bpAporteCiudadanoMapper.bpAportesCiudadanoEntitiesToDTO(lista)).thenReturn(listaDTO);
		GenericoDTO res = sessionConsultaBP.consultarBpAporteCiudadanoTodos();
		assertNotNull(res);
	}

	/**
	 *  Metodo test consultar Bp proyecto  de inversion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyectoInversionTodos() throws Exception {
		Long idProyecto = 1L;
		List<VistaBpProyectoInversion> listaProyectosInversion = new ArrayList<>();
		
		BpProyectoInversionDTO bpProyectoInversionDTO = new BpProyectoInversionDTO();
		bpProyectoInversionDTO.setIdProyInversion(idProyecto);
		List<BpProyectoInversionDTO> listaProyectosInversionDTO =  new ArrayList<>();
		listaProyectosInversionDTO.add(bpProyectoInversionDTO);
		
		GenericoDTO res;
		
		when(vistaBpProyectoInversionServiceRepo.obtenerTodos()).thenReturn(listaProyectosInversion);
		when(vistaBpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(listaProyectosInversion)).thenReturn(listaProyectosInversionDTO);
		res = sessionConsultaBP.consultarBpProyectoInversionTodos();
		assertNotNull(res);
		assertThat(res.getLstObjectsDTO()).isEmpty();
	}

	/**
	 * Metodo test consultar todos los Bp aporte de los ciudadano sin relacion con el proyecto de inversion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion() throws Exception {
		Long idProyecto = 1L;
		List<BpAporteCiudadano> lista = new ArrayList<>();
		List<BpAporteCiudadanoDTO> listaDTO = new ArrayList<>();
		when(bpAporteCiudadanoServiceRepo.obtenerTodosSinRelacionConProyectoInversion(idProyecto)).thenReturn(lista);
		when(bpAporteCiudadanoMapper.bpAportesCiudadanoEntitiesToDTO(lista)).thenReturn(listaDTO);
		GenericoDTO res = sessionConsultaBP.consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto);
		assertNotNull(res);
	}

	/**
	 * Metodo test Consultar proyecto de inversion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarProyInvPorId() throws Exception {
		Long idProyecto = 1L;
		
		BpProyectoInversion bpProyectoInversion = new BpProyectoInversion();
		when(bpProyectoInversionServiceRepo.obtener(idProyecto)).thenReturn(bpProyectoInversion);
		when(bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(bpProyectoInversion)).thenReturn(new BpProyectoInversionDTO());
		BpProyectoInversionDTO res = sessionConsultaBP.consultarProyInvPorId(idProyecto);
		assertNotNull(res);
	}

	/**
	 * Metodo test Consultar Bp del Aporte del Ciudadano
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpAporteCiudadanoPorId() throws Exception {
		Long idAporte = 1L;
		BpAporteCiudadano bpAporteCiudadano = new BpAporteCiudadano();
		when(bpAporteCiudadanoServiceRepo.obtener(idAporte)).thenReturn(bpAporteCiudadano);
		when(bpAporteCiudadanoMapper.bpAporteCiudadanoEntityToDTO(bpAporteCiudadano)).thenReturn(new BpAporteCiudadanoDTO());
		BpAporteCiudadanoDTO res = sessionConsultaBP.consultarBpAporteCiudadanoPorId(idAporte);
		assertNotNull(res);
	}

	/**
	 * Metodo test consultar de todos los proyectos de Inversion anualizado por fuente de paginado
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarTodosProyInvAnualizaPorIdFuentePaginado() throws Exception {
		
		BpProyInvAnualizaDTO bpProyInvAnualizaDTO = new BpProyInvAnualizaDTO();
		bpProyInvAnualizaDTO.setTamanioPagina(5);
		bpProyInvAnualizaDTO.setPagina(0);
		bpProyInvAnualizaDTO.setIdFuente(2L);
		
		Pageable pageRequest = PageRequest.of(bpProyInvAnualizaDTO.getPagina(), bpProyInvAnualizaDTO.getTamanioPagina(),Sort.by("vigencia").ascending());
		
		
		List<BpProyInvAnualiza> listaBpProyInvAnualiza = new ArrayList<>();
		List<BpProyInvAnualizaDTO> listaBpProyInvAnualizaDTO = new ArrayList<>();
		
		when(bpProyInvAnualizaServiceRepo.obtenerPorIdTodosProyInvAnualiza(bpProyInvAnualizaDTO.getIdFuente(),pageRequest)).thenReturn(new PageImpl<>(listaBpProyInvAnualiza));
		when(bpProyInvAnualizaMapper.bpProyInvAnualizaEntitiesToDTO(new PageImpl<>(listaBpProyInvAnualiza).getContent())).thenReturn(listaBpProyInvAnualizaDTO);
		
		GenericoDTO res = sessionConsultaBP.consultarTodosProyInvAnualizaPorIdFuentePaginado(bpProyInvAnualizaDTO);
		
		assertNotNull(res);
		
		
		
		
	}

	/**
	 * Metodo test para consultar todos los proyectos de Inversion fianciado por el proyecto de inversion paginado
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarTodosProyInvFianciaPorIdProyInversionPaginado() throws Exception {
		
		BpProyInvFinanciaDTO bpProyInvFinanciaDTO = new BpProyInvFinanciaDTO();
		bpProyInvFinanciaDTO.setIdProyInversion(1L);
		bpProyInvFinanciaDTO.setTamanioPagina(5);
		bpProyInvFinanciaDTO.setPagina(0);
		
		Pageable pageRequest = PageRequest.of(bpProyInvFinanciaDTO.getPagina(), bpProyInvFinanciaDTO.getTamanioPagina());
		
		List<BpProyInvFinancia> BpProyInvFinancia = new ArrayList<>();
		List<BpProyInvFinanciaDTO> listaBpProyInvFinanciaDTO = new ArrayList<>();
		
		when(bpProyInvFinanciaServiceRepo.obtenerPorIdTodosProyInvFiancia(bpProyInvFinanciaDTO.getIdProyInversion(), pageRequest)).thenReturn(new PageImpl<>(BpProyInvFinancia));
		when(bpProyInvFinanciaMapper.bpProyInvFinanciaEntitiesToDTO(new PageImpl<>(BpProyInvFinancia).getContent())).thenReturn(listaBpProyInvFinanciaDTO);
		
		GenericoDTO res = sessionConsultaBP.consultarTodosProyInvFianciaPorIdProyInversionPaginado(bpProyInvFinanciaDTO);
		
		assertNotNull(res);
		
	}

	/**
	 * Metodo test consultar grupos de Etarios
	 * @throws Exception excepcion general
	 */
	@Test
	public void consultarGruposEtarios() throws Exception {
		
		BpProyInvPoblacionDTO peticion1 = new BpProyInvPoblacionDTO();
		peticion1.setTamanioPagina(5);
		peticion1.setPagina(Integer.MAX_VALUE);
		peticion1.setIdProyInversion(5l);
		
		Pageable pageRequest1 = PageRequest.of(peticion1.getPagina(), peticion1.getTamanioPagina());
		
		List<BpProyInvPoblacion> listaInicializacionPageList = new ArrayList<>();
		listaInicializacionPageList.add(new BpProyInvPoblacion());
		Page<BpProyInvPoblacion> return1 = new PageImpl<>(listaInicializacionPageList);
		when(bpProyInvPoblacionServiceRepo.obtenerTodosGruposEtarios(peticion1.getIdProyInversion(), pageRequest1)).thenReturn(return1);
		List<BpProyInvPoblacionDTO> listaDTO = new ArrayList<>();
		when(bpProyInvPoblacionMapper.bpProyInvPoblacionEntitiesToDTO(return1.getContent())).thenReturn(listaDTO);
		GenericoDTO res1 = sessionConsultaBP.consultarGruposEtarios(peticion1);
		assertNotNull(res1);
		assertThat(res1.getTotal()).isEqualTo(1);
		assertThat(res1.getLstObjectsDTO()).isEqualTo(new ArrayList<>(listaDTO));

	}

	/**
	 * Metodo test para consultar todos los proyectos de inversion Etnico asociados a este
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarTodosProyInvEtnicoAsociadosAProyectoInversion() throws Exception {
		BpProyInvEtnicoDTO peticion1 = new BpProyInvEtnicoDTO();
		peticion1.setTamanioPagina(5);
		peticion1.setPagina(Integer.MAX_VALUE);
		peticion1.setIdPoblacion(5l);
		
		Pageable pageRequest1 = PageRequest.of(peticion1.getPagina(), peticion1.getTamanioPagina());
		
		List<BpProyInvEtnico> listaInicializacionPageList = new ArrayList<>();
		listaInicializacionPageList.add(new BpProyInvEtnico());
		Page<BpProyInvEtnico> return1 = new PageImpl<>(listaInicializacionPageList);
		when(bpProyInvEtnicoServiceRepo.obtenerTodosProyInvEtnicoAsociadosAProyectoInversion(peticion1.getIdPoblacion(), pageRequest1)).thenReturn(return1);
		List<BpProyInvEtnicoDTO> listaDTO = new ArrayList<>();
		when(bpProyInvEtnicoMapper.bpProyInvEtnicoEntitiesToDTO(return1.getContent())).thenReturn(listaDTO);
		GenericoDTO res1 = sessionConsultaBP.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(peticion1);
		assertNotNull(res1);
		assertThat(res1.getTotal()).isEqualTo(1);
		assertThat(res1.getLstObjectsDTO()).isEqualTo(new ArrayList<>(listaDTO));
	}

	/**
	 * Metodo test para consultar Bp proyecto de inversion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyectoInversion() throws Exception {
		BpProyectoInversion return1 = new BpProyectoInversion();
		BpProyectoInversionDTO aux1 = new BpProyectoInversionDTO();
		aux1.setIdProyInversion(5l);
		when(bpProyectoInversionServiceRepo.obtener(5l)).thenReturn(return1);
		when(bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(return1)).thenReturn(aux1);
		BpProyectoInversionDTO res = sessionConsultaBP.consultarBpProyectoInversion(5l);
		assertNotNull(res);
		assertEquals(new Long(5l), res.getIdProyInversion());
		
		BpProyectoInversionDTO aux2 = new BpProyectoInversionDTO();
		aux2.setIdProyInversion(5l);
		when(bpProyectoInversionServiceRepo.obtener(5l)).thenReturn(null);
		BpProyectoInversionDTO res1 = sessionConsultaBP.consultarBpProyectoInversion(5l);
		assertNotNull(res1);
		assertEquals(null, res1.getIdProyInversion());
	}

	/**
	 * Metodo test para consultar Bp proyecto de Inversion junto con su poblacion asimismo con el Ls etario
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyInvPoblacionPorIdLsEtarioYIdProyInv() throws Exception {
		
		Long idProyInv = 5l;
		Long idLsEtario = 5l;
		BpProyInvPoblacion returnServiceRepo = new BpProyInvPoblacion();
		BpProyInvPoblacionDTO returnGeneral = new BpProyInvPoblacionDTO();
		returnGeneral.setIdPoblacion(5l);
		when(bpProyInvPoblacionServiceRepo.obtenerPorIdLsEtarioYIdProyInv(idLsEtario,idProyInv)).thenReturn(returnServiceRepo);
		when(bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(returnServiceRepo)).thenReturn(returnGeneral);
		BpProyInvPoblacionDTO respuesta = sessionConsultaBP.consultarBpProyInvPoblacionPorIdLsEtarioYIdProyInv(
				idLsEtario,idProyInv);
		assertNotNull(respuesta);
		assertEquals(new Long(5l), respuesta.getIdPoblacion());
		//----
		Long idProyInv1 = 5l;
		Long idLsEtario1 = 5l;
		BpProyInvPoblacionDTO returnGeneral1 = new BpProyInvPoblacionDTO();
		returnGeneral1.setIdPoblacion(5l);
		when(bpProyInvPoblacionServiceRepo.obtenerPorIdLsEtarioYIdProyInv(idLsEtario1,idProyInv1)).thenReturn(null);
		BpProyInvPoblacionDTO respuesta1 = sessionConsultaBP.consultarBpProyInvPoblacionPorIdLsEtarioYIdProyInv(
				idLsEtario1,idProyInv1);
		assertNotNull(respuesta1);
		assertEquals(null, respuesta1.getIdPoblacion());
		
	}

	/**
	 * Metodo test para consultar Bp Proyecto de inversion junto con su poblacion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyInvPoblacionPorIdPoblacion() throws Exception {
		Long idPoblacion = 5l;
		BpProyInvPoblacion return1 = new BpProyInvPoblacion();
		return1.setIdPoblacion(idPoblacion);
		BpProyInvPoblacionDTO aux1 = new BpProyInvPoblacionDTO();
		aux1.setIdPoblacion(idPoblacion);
		when(bpProyInvPoblacionServiceRepo.obtener(idPoblacion)).thenReturn(return1);
		when(bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(return1)).thenReturn(aux1);
		BpProyInvPoblacionDTO llamado1 = sessionConsultaBP.consultarBpProyInvPoblacionPorIdPoblacion(idPoblacion);
		assertNotNull(llamado1);
		assertEquals(new Long(5l), llamado1.getIdPoblacion());
		
		when(bpProyInvPoblacionServiceRepo.obtener(6l)).thenReturn(null);
		BpProyInvPoblacionDTO llamado2 = sessionConsultaBP.consultarBpProyInvPoblacionPorIdPoblacion(6l);
		assertNotNull(llamado2);
		assertEquals(null, llamado2.getIdPoblacion());
	}

	/**
	 * Metodo test para consultar Bp del proyecto de inversion Etnico junto con su Ls Etnico y Poblacion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyInvEtnicoPorIdLsEtnicoYIdPoblacion() throws Exception {
		Long idPoblacion = 5l;
		Long idLsEtnico = 5l;
		BpProyInvEtnico returnServiceRepo = new BpProyInvEtnico();
		BpProyInvEtnicoDTO returnGeneral = new BpProyInvEtnicoDTO();
		returnGeneral.setIdPoblacion(5l);
		when(bpProyInvEtnicoServiceRepo.obtenerPorIdLsEtnicoYIdPoblacion(idLsEtnico,idPoblacion)).thenReturn(returnServiceRepo);
		when(bpProyInvEtnicoMapper.bpProyInvEtnicoEntityToDTO(returnServiceRepo)).thenReturn(returnGeneral);
		BpProyInvEtnicoDTO respuesta = sessionConsultaBP.consultarBpProyInvEtnicoPorIdLsEtnicoYIdPoblacion(
				idLsEtnico,idPoblacion);
		assertNotNull(respuesta);
		assertEquals(new Long(5l), respuesta.getIdPoblacion());
		//----------------------------------------------------------------------------
		Long idPoblacion1 = 5l;
		Long idLsEtnico1 = 5l;
		BpProyInvEtnicoDTO returnGeneral1 = new BpProyInvEtnicoDTO();
		returnGeneral1.setIdEtnico(null);
		when(bpProyInvEtnicoServiceRepo.obtenerPorIdLsEtnicoYIdPoblacion(idLsEtnico1,idPoblacion1)).thenReturn(null);
		BpProyInvEtnicoDTO respuesta1 = sessionConsultaBP.consultarBpProyInvEtnicoPorIdLsEtnicoYIdPoblacion(
				idLsEtnico1,idPoblacion1);
		assertNotNull(respuesta1);
		assertEquals(null, respuesta1.getIdEtnico());
	}

	/**
	 * Metodo test para consultar Bp de proyecto de inversion Etnico
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyInvEtnicoPorId() throws Exception {
		Long idEtnico = 5l;
		BpProyInvEtnico return1 = new BpProyInvEtnico();
		return1.setIdEtnico(idEtnico);
		BpProyInvEtnicoDTO aux1 = new BpProyInvEtnicoDTO();
		aux1.setIdEtnico(idEtnico);
		when(bpProyInvEtnicoServiceRepo.obtener(idEtnico)).thenReturn(return1);
		when(bpProyInvEtnicoMapper.bpProyInvEtnicoEntityToDTO(return1)).thenReturn(aux1);
		BpProyInvEtnicoDTO llamado1 = sessionConsultaBP.consultarBpProyInvEtnicoPorId(idEtnico);
		assertNotNull(llamado1);
		assertEquals(new Long(5l), llamado1.getIdEtnico());
		
		when(bpProyInvEtnicoServiceRepo.obtener(6l)).thenReturn(null);
		BpProyInvEtnicoDTO llamado2 = sessionConsultaBP.consultarBpProyInvEtnicoPorId(6l);
		assertNotNull(llamado2);
		assertEquals(null, llamado2.getIdEtnico());
	}

	/**
	 * Metodo test para obtener proyecto de inversion Y argumento Ls
	 * @throws Exception excepcion general
	 */
	@Test
	public void testObtenerPorIdProyInversionYArgumentoLs() throws Exception {
		
		String argumento="hello";
		Long idProyInversion=1l;
		
		when(bpProyInvTipoServiceRepo.obtenerPorIdProyInversionYArgumentoLs(argumento, idProyInversion)).thenReturn(new BpProyInvTipo());
		when(bpProyInvTipoMapper.bpProyInvTipoEntityToDTO(new BpProyInvTipo())).thenReturn(new BpProyInvTipoDTO());
		
		BpProyInvTipoDTO respuesta = sessionConsultaBP.obtenerPorIdProyInversionYArgumentoLs(argumento, idProyInversion);
		assertNotNull(respuesta);
	
	}

	/**
	 * Metodo test para Consultar Bp de Proyecto junto con su Inverdion de componente
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyInvComponentePorId() throws Exception {
		
		Long idComponenteInv=1l;
		
		when(bpProyInvComponenteServiceRepo.obtener(idComponenteInv)).thenReturn(new BpProyInvComponente());
		when(bpProyInvComponenteMapper.bpProyInvComponenteEntityToDTO(new BpProyInvComponente())).thenReturn(new BpProyInvComponenteDTO());

		BpProyInvComponenteDTO respuesta = sessionConsultaBP.consultarBpProyInvComponentePorId(idComponenteInv);
		assertNotNull(respuesta);
		
	}

	/**
	 * Metodo test para obtener todos bp de proyecto de inversion junto con su flujo de asociados
	 * asi como su componente del proyecto de inversion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testObtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente() throws Exception {
		
		
		Long idComponenteInv= 1l;
		
		when(bpProyInvFlujoServiceRepo.obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv)).thenReturn(new ArrayList<BpProyInvFlujo>());
		when(bpProyInvFlujoMapper.bpProyInvFlujoEntitiesToDTO(new ArrayList<BpProyInvFlujo>())).thenReturn(new ArrayList<BpProyInvFlujoDTO>());
		
		List<BpProyInvFlujoDTO> respuesta = sessionConsultaBP.obtenerTodosBpProyInvFlujoAsociadosABpProyInvComponente(idComponenteInv);
		assertNotNull(respuesta);
		
	}

	/**
	 * Metodo test para consultar Bp del proyecto junto con su inversion posterior
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyInvPosteriorPorId() throws Exception {
		
		Long idPosterior=2l;
		
		when(bpProyInvPosteriorServiceRepo.obtener(idPosterior)).thenReturn(new BpProyInvPosterior());
		when(bpProyInvPosteriorMapper.bpProyInvPosteriorEntityToDTO(new BpProyInvPosterior())).thenReturn(new BpProyInvPosteriorDTO());
		
		BpProyInvPosteriorDTO respuesta = sessionConsultaBP.consultarBpProyInvPosteriorPorId(idPosterior);
		assertNotNull(respuesta);
	}

	/**
	 * Metodo test para consultar Bp de proyecto de inversion con futura
	 * @throws Exception excepcion general
	 */
	@Test
	public void testConsultarBpProyInvFuturaPorId() throws Exception {
		
		Long idFuturas=2l;
		
		when(bpProyInvFuturaServiceRepo.obtener(idFuturas)).thenReturn(new BpProyInvFutura());
		when(bpProyInvFuturaMapper.bpProyInvFuturaEntityToDTO(new BpProyInvFutura())).thenReturn(new BpProyInvFuturaDTO());

		BpProyInvFuturaDTO respuesta = sessionConsultaBP.consultarBpProyInvFuturaPorId(idFuturas);
		assertNotNull(respuesta);
	}

	/**
	 * Metodo test para obtener todos los Bp de proyecto de inversion para la obra
	 * junto con su Pot asignables por el proyecto de inversion
	 * @throws Exception excepcion general
	 */
	@Test
	public void testObtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion() throws Exception {
		Long idProyectoInversion = 1L;
		
		BpProyInvObraPot auxEntitie= new BpProyInvObraPot();
		auxEntitie.setIdPiObraPot(1L);
		BpProyInvObraPotDTO auxDTO= new BpProyInvObraPotDTO();
		auxDTO.setIdPiObraPot(1L);
		ArrayList<BpProyInvObraPot> auxListEntities = new ArrayList<BpProyInvObraPot>();
		ArrayList<BpProyInvObraPotDTO> auxListDTO = new ArrayList<BpProyInvObraPotDTO>();
		auxListEntities.add(auxEntitie);
		auxListDTO.add(auxDTO);
		
		when(bpProyInvObraPotServiceRepo.obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idProyectoInversion)).thenReturn(auxListEntities);
		when(bpProyInvObraPotMapper.bpProyInvObraPotEntitiesToDTO(new ArrayList<>())).thenReturn(auxListDTO);
		GenericoDTO respuesta = sessionConsultaBP.obtenerTodosBpProyInvObraPotAsignablesPorIdProyInversion(idProyectoInversion);
		assertNotNull(respuesta);
	}

}
