/**
 * 
 */
package co.gov.sdp.spdd.data.serviciofacade.ip;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyFloat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.junit.Assert.assertNotNull;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddRangoPonderacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotObraEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ArchivoProcesado;
import co.gov.sdp.spdd.data.model.ip.CompromisoEstrategico;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.PddCompetenciaAsociada;
import co.gov.sdp.spdd.data.model.ip.PddCompromiso;
import co.gov.sdp.spdd.data.model.ip.PddCompromisoEspecifico;
import co.gov.sdp.spdd.data.model.ip.PddIndicador;
import co.gov.sdp.spdd.data.model.ip.PddMeta;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import co.gov.sdp.spdd.data.model.ip.PddMpAnualizar;
import co.gov.sdp.spdd.data.model.ip.PddMpIndicador;
import co.gov.sdp.spdd.data.model.ip.PddNivel;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import co.gov.sdp.spdd.data.model.ip.PddObraConcreta;
import co.gov.sdp.spdd.data.model.ip.PddPrbIndicador;
import co.gov.sdp.spdd.data.model.ip.PddPrbPoblacion;
import co.gov.sdp.spdd.data.model.ip.PddPrbValoracion;
import co.gov.sdp.spdd.data.model.ip.PddProblematica;
import co.gov.sdp.spdd.data.model.ip.PddRangoPonderacion;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import co.gov.sdp.spdd.data.model.ip.PdlNivel;
import co.gov.sdp.spdd.data.model.ip.PdlNivelAtributo;
import co.gov.sdp.spdd.data.model.ip.Pot;
import co.gov.sdp.spdd.data.model.ip.PotInstrumento;
import co.gov.sdp.spdd.data.model.ip.PotNivel;
import co.gov.sdp.spdd.data.model.ip.PotObra;
import co.gov.sdp.spdd.data.model.ip.PotObraEntidad;

/**
 * Clase que contiene los metodos de consulta validadndo variables de session
 *
 * @author bryanmunoz
 * @version 1.0 21/04/20
 */
@ExtendWith(MockitoExtension.class)
class SessionConsultaIPTest extends SessionIPTest {

	@InjectMocks
	SessionConsultaIP sessionConsultaIP;

	@BeforeEach
	void setUp() throws Exception {
	}

	/**
	 * Metodo test para consultar compromiso por filtro
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarCompromisoPorFiltro(co.gov.sdp.nhspdd.common.dto.ip.HisVPddCompromisoDTO)}.
	 *@throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarCompromisoPorFiltro() throws SpddExceptions {
		HisVPddCompromisoDTO peticion = new HisVPddCompromisoDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		FiltroDTO filtro = new FiltroDTO();
		List<HisVPddCompromisoDTO> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		filtro.setContador(100L);
		when(hisVPddCompromisoServiceRepo.filtrarPorCampo(any(HisVPddCompromisoDTO.class), anyLong(), anyInt()))
				.thenReturn(filtro);
		GenericoDTO res = sessionConsultaIP.consultarCompromisoPorFiltro(peticion);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para consultar Pdd Meta mostrando resultado por proyecto
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddMetaResultadoPorProyecto(co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddMetaResultadoPorProyecto() throws SpddExceptions {
		PddMetaResultadoDTO peticion = new PddMetaResultadoDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		peticion.setIdProyEstrategico(1L);
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<ArchivoProcesado> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		List<PddMetaResultado> listaPddMetaResultado = new ArrayList<PddMetaResultado>();
		BigDecimal ponderacionTotal = new BigDecimal(0);
		when(pddMetaResultadoServiceRepo.consultarPorProyectoEstrategico(any(PddMetaResultadoDTO.class), anyLong(),
				anyInt())).thenReturn(filtro);
		when(pddMetaResultadoServiceRepo.obtenerTodosOrdenadosASC()).thenReturn(listaPddMetaResultado);
		when(pddMetaResultadoServiceRepo.sumarPonderacionesMetaResultado(anyLong())).thenReturn(ponderacionTotal);
		when(appDataUtil.formatearDecimalesBigDecimal(any(), anyInt())).thenReturn(ponderacionTotal);
		GenericoDTO res = sessionConsultaIP.consultarPddMetaResultadoPorProyecto(peticion);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para consultar compromiso estrategico por filtro
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarCompromisoEstrategicoPorFiltro(co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarCompromisoEstrategicoPorFiltro() throws SpddExceptions {
		CompromisoEstrategicoDTO peticion = new CompromisoEstrategicoDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<CompromisoEstrategico> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		when(compromisoEstrategicoServiceRepo.filtrarPorCampo(any(CompromisoEstrategicoDTO.class), anyLong(), anyInt()))
				.thenReturn(filtro);
		GenericoDTO res = sessionConsultaIP.consultarCompromisoEstrategicoPorFiltro(peticion);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para consultar compromiso estrategico
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarCompromisoEstrategicoPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarCompromisoEstrategicoPorId() throws SpddExceptions {
		when(compromisoEstrategicoServiceRepo.obtener(anyLong())).thenReturn(new CompromisoEstrategico());
		when(compromisoEstrategicoMapper.compromisoEstrategicoEntityToDTO(new CompromisoEstrategico()))
				.thenReturn(new CompromisoEstrategicoDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarCompromisoEstrategicoPorId(1L));
	}

	/**
	 * Metodo test para consultar compromiso estrategico de tematica
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico() throws SpddExceptions {
		when(compromisoEstrategicoServiceRepo.buscarPorIdTematicaYIdCompromisoEstrategico(anyLong(), anyLong()))
				.thenReturn(new CompromisoEstrategico());
		when(compromisoEstrategicoMapper.compromisoEstrategicoEntityToDTO(new CompromisoEstrategico()))
				.thenReturn(new CompromisoEstrategicoDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarCompromisoEstrategicoPorIdTematicaYIdCompromisoEstrategico(1L, 1L));
	}

	/**
	 * Metodo test para consultar metas tanto como su compromiso estrategico
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarMetasCompromisoEstrategico(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarMetasCompromisoEstrategico() throws SpddExceptions {
		when(pddMetaServiceRepo.consultarMetasCompromistoEstrategico(anyLong())).thenReturn(new ArrayList<PddMeta>());
		when(pddMetaMapper.pddMetaEntitiesToDTO(new ArrayList<PddMeta>())).thenReturn(new ArrayList<PddMetaDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarMetasCompromisoEstrategico(1L));
	}

	/**
	 * Metodo test para consultar obras concretas por metas
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarObrasConcretasPorMetas(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarObrasConcretasPorMetas() throws SpddExceptions {
		when(pddObraConcretaServiceRepo.buscarPorMeta(anyLong())).thenReturn(new ArrayList<PddObraConcreta>());
		when(pddObraConcretamapper.pddObraConcretaEntitiesToDTO(new ArrayList<PddObraConcreta>()))
				.thenReturn(new ArrayList<PddObraConcretaDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarObrasConcretasPorMetas(1L));
	}

	/**
	 * Metodo test para consultar pdd por filtro
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddPorFiltro(co.gov.sdp.nhspdd.common.dto.PddDTO)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddPorFiltro() throws SpddExceptions {
		PddDTO peticion = new PddDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<Pdd> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		when(pddServiceRepo.filtrarPorCampo(any(PddDTO.class), anyLong(), anyInt())).thenReturn(filtro);
		GenericoDTO res = sessionConsultaIP.consultarPddPorFiltro(peticion);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para Consultar Pdd
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddPorId() throws SpddExceptions {
		Pdd esperado = new Pdd();
		esperado.setVersion("1");
		esperado.setEstadoPg(1L);
		esperado.setIdPlanDesarrollo(1L);
		when(pddServiceRepo.obtenerPorId(anyLong())).thenReturn(esperado);
		when(pddMapper.pddEntityToDTO(any(Pdd.class))).thenReturn(new PddDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddPorId(1L));
	}

	/**
	 * metodo test para consultar Pdds por estado
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddsPorEstado(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddsPorEstado() throws SpddExceptions {
		when(pddServiceRepo.obtenerPddsPorEstado(anyLong())).thenReturn(new ArrayList<Pdd>());
		when(pddMapper.pddEntitiesToDTO(new ArrayList<Pdd>())).thenReturn(new ArrayList<PddDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddsPorEstado(1L));
	}

	/**
	 * Metodo test para consultar Pdd por nivel
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddNivelPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddNivelPorId() throws SpddExceptions {
		when(pddNivelServiceRepo.obtener(anyLong())).thenReturn(new PddNivel());
		when(pddNivelMapper.pddNivelEntityToDTO(new PddNivel())).thenReturn(new PddNivelDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddNivelPorId(1L));
	}

	/**
	 * Metodo test para consultar Pdd de niveles en el plan de desarrollo
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddNivelesPorIdPlanDesarrollo(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddNivelesPorIdPlanDesarrollo() throws SpddExceptions {
		when(pddNivelServiceRepo.obtenerPorIdPlanDesarrollo(anyLong())).thenReturn(new ArrayList<PddNivel>());
		when(pddNivelMapper.pddNivelEntitiesToDTO(new ArrayList<PddNivel>())).thenReturn(new ArrayList<PddNivelDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddNivelesPorIdPlanDesarrollo(1L));
	}

	/**
	 * Metodo test para Consultar Pdd del nivel por nivel junto con su Plan de desarrollo
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddNivelPorNivelYIdPlanDesarrollo(java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddNivelPorNivelYIdPlanDesarrollo() throws SpddExceptions {
		when(pddNivelServiceRepo.obtenerPorNivelYIdPlanDesarrollo(anyLong(), anyLong())).thenReturn(new PddNivel());
		when(pddNivelMapper.pddNivelEntityToDTO(new PddNivel())).thenReturn(new PddNivelDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddNivelPorNivelYIdPlanDesarrollo(1L, 1L));
	}

	/**
	 * Metodo test  para Consultar Pdd en Competencia Asociada
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompetenciaAsociadaPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompetenciaAsociadaPorId() throws SpddExceptions {
		when(pddCompetenciaAsociadaServiceRepo.obtener(anyLong())).thenReturn(new PddCompetenciaAsociada());
		when(pddCompetenciaAsociadaMapper.pddCompetenciaAsociadaEntityToDTO(new PddCompetenciaAsociada()))
				.thenReturn(new PddCompetenciaAsociadaDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddCompetenciaAsociadaPorId(1L));
	}

	/**
	 * Metodo test para consultar Pdd de competencia asociada por sector
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompetenciaAsociadaPorIdSector(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompetenciaAsociadaPorIdSector() throws SpddExceptions {
		when(pddCompetenciaAsociadaServiceRepo.obtenerPorIdSector(anyLong()))
				.thenReturn(new ArrayList<PddCompetenciaAsociada>());
		when(pddCompetenciaAsociadaMapper
				.pddCompetenciasAsociadasEntitiesToDTO(new ArrayList<PddCompetenciaAsociada>()))
						.thenReturn(new ArrayList<PddCompetenciaAsociadaDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddCompetenciaAsociadaPorIdSector(1L));
	}

	/**
	 * Metodo test para Consultar Pdd en Competencia Asociada Por Sector Y Competencia
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia() throws SpddExceptions {
		when(pddCompetenciaAsociadaServiceRepo.obtenerPorIdSectorYIdCompetencia(anyLong(), anyLong()))
				.thenReturn(new PddCompetenciaAsociada());
		when(pddCompetenciaAsociadaMapper.pddCompetenciaAsociadaEntityToDTO(new PddCompetenciaAsociada()))
				.thenReturn(new PddCompetenciaAsociadaDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddCompetenciaAsociadaPorIdSectorYIdCompetencia(1L, 1L));
	}

	/**
	 * Metodo test para Consultar Pdd de Compromiso Especifico
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompromisoEspecificoPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompromisoEspecificoPorId() throws SpddExceptions {
		when(pddCompromisoEspecificoServiceRepo.obtener(anyLong())).thenReturn(new PddCompromisoEspecifico());
		when(pddCompromisoEspecifocMapper.pddCompromisoEspecificoEntityToDTO(new PddCompromisoEspecifico()))
				.thenReturn(new PddCompromisoEspecificoDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddCompromisoEspecificoPorId(1L));
	}

	/**
	 * Metodo test para Consultar Pdd Compromiso Especifico Por identificador y Descripcion
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(java.lang.Long, java.lang.String)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompromisoEspecificoPorIdCompromisoYDescripcion() throws SpddExceptions {
		when(pddCompromisoEspecificoServiceRepo.obtenerPorIdCompromiso(anyLong()))
				.thenReturn(new ArrayList<PddCompromisoEspecifico>());
		when(pddCompromisoEspecifocMapper
				.pddCompromisoEspecificoEntitiesToDTO(new ArrayList<PddCompromisoEspecifico>()))
						.thenReturn(new ArrayList<PddCompromisoEspecificoDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddCompromisosEspecificosPorIdCompromiso(1L));
	}

	/**
	 * Metodo test para Consultar Pdd de Compromisos Especificos por identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompromisosEspecificosPorIdCompromiso(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompromisosEspecificosPorIdCompromiso() throws SpddExceptions {
		when(pddCompromisoEspecificoServiceRepo.obtenerPorIdCompromisoYDescripcion(anyLong(), anyString()))
				.thenReturn(new PddCompromisoEspecifico());
		when(pddCompromisoEspecifocMapper.pddCompromisoEspecificoEntityToDTO(new PddCompromisoEspecifico()))
				.thenReturn(new PddCompromisoEspecificoDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddCompromisoEspecificoPorIdCompromisoYDescripcion(1L, "d"));
	}

	/**
	 * Metodo test para Consultar Pdl por Filtro
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPdlPorFiltro(co.gov.sdp.nhspdd.common.dto.ip.PdlDTO)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPdlPorFiltro() throws SpddExceptions {
		PdlDTO peticion = new PdlDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<Pdl> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		when(pdlServiceRepo.filtrarPorCampo(any(PdlDTO.class), anyLong(), anyInt())).thenReturn(filtro);
		GenericoDTO res = sessionConsultaIP.consultarPdlPorFiltro(peticion);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para Consultar todos los Planes de Desarrollo Local
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarTodosPlanDesarrolloLocal()}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarTodosPlanDesarrolloLocal() throws SpddExceptions {
		Pdl resultado = new Pdl();
		List<Pdl> lstResultado = new ArrayList<>();
		lstResultado.add(resultado);
		when(pdlServiceRepo.obtenerTodos()).thenReturn(lstResultado);
		when(pdlMapper.pdlEntitiesToDTO(lstResultado)).thenReturn(new ArrayList<PdlDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarTodosPlanDesarrolloLocal());
	}

	/**
	 * Metodo test para Consultar el Plan de Desarrollo Local por identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPlanDesarrolloLocalPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPlanDesarrolloLocalPorId() throws SpddExceptions {
		Pdl resultado = new Pdl();
		resultado.setIdPlanLocal(1L);
		when(pdlServiceRepo.obtener(anyLong())).thenReturn(resultado);
		when(pdlMapper.pdlEntityToDTO(resultado)).thenReturn(new PdlDTO());
		PdlDTO res = sessionConsultaIP.consultarPlanDesarrolloLocalPorId(1L);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para Consultar Pdls por Estado
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPdlsPorEstado(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPdlsPorEstado() throws SpddExceptions {
		Pdl resultado = new Pdl();
		List<Pdl> lstResultado = new ArrayList<>();
		lstResultado.add(resultado);
		when(pdlServiceRepo.obtenerPdlsPorEstado(anyLong())).thenReturn(lstResultado);
		when(pdlMapper.pdlEntitiesToDTO(lstResultado)).thenReturn(new ArrayList<PdlDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPdlsPorEstado(1L));
	}

	/**
	 * Metodo test para Consultar Pdl Nivel con su identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPdlNivelPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPdlNivelPorId() throws SpddExceptions {
		PdlNivel resultado = new PdlNivel();
		when(pdlNivelServiceRepo.obtener(anyLong())).thenReturn(resultado);
		when(pdlNivelMapper.pdlNivelEntityToDTO(resultado)).thenReturn(new PdlNivelDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPdlNivelPorId(1L));
	}

	/**
	 * Metodo test para Consultar Pdl Niveles por su identificador en Plan Local
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPdlNivelesPorIdPlanLocal(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPdlNivelesPorIdPlanLocal() throws SpddExceptions {
		PdlNivel resultado = new PdlNivel();
		List<PdlNivel> lstResultado = new ArrayList<>();
		lstResultado.add(resultado);
		when(pdlNivelServiceRepo.obtenerPdlNivelPorIdPlanLocal(anyLong())).thenReturn(lstResultado);
		when(pdlNivelMapper.pdlNivelEntitiesToDTO(lstResultado)).thenReturn(new ArrayList<PdlNivelDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPdlNivelesPorIdPlanLocal(1L));
	}

	/**
	 * Metodo test para Consultar Pdl Nivel por Nivel Y con el identificador del Plan Local
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPdlNivelPorNivelYIdPlanLocal(java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPdlNivelPorNivelYIdPlanLocal() throws SpddExceptions {
		PdlNivel resultado = new PdlNivel();
		when(pdlNivelServiceRepo.obtenerPdlNivelPorNivelYIdPlanLocal(anyLong(), anyLong())).thenReturn(resultado);
		when(pdlNivelMapper.pdlNivelEntityToDTO(resultado)).thenReturn(new PdlNivelDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPdlNivelPorNivelYIdPlanLocal(1L, 1L));
	}

	/**
	 * Metodo test para Consultar Pdl Por identificador del estado del Plan  y su Codigo de Entidad
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPdlPorIdLsEstadoPlanYCodigoEntidad(java.lang.Long, java.lang.String)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPdlPorIdLsEstadoPlanYCodigoEntidad() throws SpddExceptions {
		PddCompromisoDTO peticion = new PddCompromisoDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<PddCompromiso> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		when(pddCompromisoServiceRepo.filtrarPorCampo(any(PddCompromisoDTO.class))).thenReturn(filtro);
		when(pddCompromisoMapper.pddCompromisosEntitiesToDTO(new ArrayList<PddCompromiso>()))
				.thenReturn(new ArrayList<PddCompromisoDTO>());
		GenericoDTO res = sessionConsultaIP.consultarPddCompromisosPorFiltro(peticion);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para Consultar el Pdl por Argumento Ls usando el Estado delPlan y el Codigo de Entidad
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPdlPorArgumentoLsEstadoPlanYCodigoEntidad(java.lang.String, java.lang.String)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPdlPorArgumentoLsEstadoPlanYCodigoEntidad() throws SpddExceptions {
		Pdl resultado = new Pdl();
		List<Pdl> lstResultado = new ArrayList<>();
		lstResultado.add(resultado);
		GenericoDTO respuesta = new GenericoDTO();
		when(pdlServiceRepo.obtenerPorArgumentoLsEstadoPlanYCodigoEntidad(anyString(), anyString()))
				.thenReturn(lstResultado);
		when(pdlMapper.pdlEntitiesToDTO(lstResultado)).thenReturn(new ArrayList<PdlDTO>());
		respuesta = sessionConsultaIP.consultarPdlPorArgumentoLsEstadoPlanYCodigoEntidad("ARG", "COD");
		Assertions.assertNotNull(respuesta);
	}

	/**
	 * metodo test para Consultar Pdd de  Compromisos por Filtro
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompromisosPorFiltro(co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompromisosPorFiltro() throws SpddExceptions {
		PddCompromisoDTO peticion = new PddCompromisoDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<PddCompromiso> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		when(pddCompromisoServiceRepo.filtrarPorCampo(any(PddCompromisoDTO.class))).thenReturn(filtro);
		when(pddCompromisoMapper.pddCompromisosEntitiesToDTO(new ArrayList<PddCompromiso>()))
				.thenReturn(new ArrayList<PddCompromisoDTO>());
		GenericoDTO res = sessionConsultaIP.consultarPddCompromisosPorFiltro(peticion);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para Consultar Pdd de Compromiso Por identificador del Plan de Desarrollo
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompromisoPorIdPlanDesarrollo(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompromisoPorIdPlanDesarrollo() throws SpddExceptions {
		when(pddCompromisoServiceRepo.obtenerTodosPorIdPlanDesarrollo(anyLong()))
				.thenReturn(new ArrayList<PddCompromiso>());
		when(pddCompromisoMapper.pddCompromisosEntitiesToDTO(new ArrayList<PddCompromiso>()))
				.thenReturn(new ArrayList<PddCompromisoDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddCompromisoPorIdPlanDesarrollo(1L));
	}

	/**
	 * Metodo para Consultar el Pdd del Compromiso por el identifiacador Estrategico y identifiaador del Plan de Desarrollo
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo() throws SpddExceptions {
		when(pddCompromisoServiceRepo.obtenerPorIdEstrategicoYIdPlanDesarrollo(anyLong(), anyLong()))
				.thenReturn(new PddCompromiso());
		when(pddCompromisoMapper.pddCompromisoEntityToDTO(new PddCompromiso())).thenReturn(new PddCompromisoDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddCompromisoPorIdEstrategicoYIdPlanDesarrollo(1L, 1L));
	}

	/**
	 * Metodo test para Consultar Pdd usando el identificador de indicador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddIndicadorPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddIndicadorPorId() throws SpddExceptions {
		when(pddIndicadorServiceRepo.obtener(anyLong())).thenReturn(new PddIndicador());
		when(pddIndicadorMapper.pddIndicadorEntityToDTO(new PddIndicador())).thenReturn(new PddIndicadorDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddIndicadorPorId(1L));
	}

	/**
	 * Metodo test para Consultar Pdd del Prb de Valoracion usando su identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddPrbValoracionPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddPrbValoracionPorId() throws SpddExceptions {
		when(pddPrbValoracionServiceRepo.obtener(anyLong())).thenReturn(new PddPrbValoracion());
		when(pddPrbValoracionMapper.pddPrbValoracionEntityToDTO(new PddPrbValoracion()))
				.thenReturn(new PddPrbValoracionDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddPrbValoracionPorId(1L));
	}

	/**
	 * Metodo test para Consultar el Pdd de Prb Valoracion Por el identificador de la Problematica y Momento
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddPrbValoracionPorIdProblematicaYMomento(java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddPrbValoracionPorIdProblematicaYMomento() throws SpddExceptions {
		when(pddPrbValoracionServiceRepo.obtenerPorIdProblematicaYMomento(anyLong(), anyLong()))
				.thenReturn(new PddPrbValoracion());
		when(pddPrbValoracionMapper.pddPrbValoracionEntityToDTO(new PddPrbValoracion()))
				.thenReturn(new PddPrbValoracionDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddPrbValoracionPorIdProblematicaYMomento(1L, 1L));
	}

	/**
	 * Metodo test para Consultar Pdd de la Problematica usando el identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddProblematicaPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddProblematicaPorId() throws SpddExceptions {
		when(pddProblematicaServiceRepo.obtener(anyLong())).thenReturn(new PddProblematica());
		when(pddProblematicaMapper.pddProblematicaEntityToDTO(any(PddProblematica.class)))
				.thenReturn(new PddProblematicaDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddProblematicaPorId(1L));
	}

	/**
	 * Metodo test para Consultar el Pdd Meta usando su identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddMetaPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddMetaPorId() throws SpddExceptions {
		when(pddMetaServiceRepo.obtener(anyLong())).thenReturn(new PddMeta());
		when(pddMetaMapper.pddMetaEntityToDTO(any(PddMeta.class))).thenReturn(new PddMetaDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddMetaPorId(1L));
	}

	/**
	 * Metodo  test para Consultar Pdd Meta Resultado  usando su identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddMetaResultadoPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddMetaResultadoPorId() throws SpddExceptions {
		PddMetaResultado resultado = new PddMetaResultado();
		when(pddMetaResultadoServiceRepo.obtener(anyLong())).thenReturn(resultado);
		when(pddMetaResultadoMapper.pddMetaResultadoEntityToDTO(any(PddMetaResultado.class)))
				.thenReturn(new PddMetaResultadoDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddMetaResultadoPorId(1L));
	}

	/**
	 * Metodo test para Consultar Obra Concreta por identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarObraConcretaPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarObraConcretaPorId() throws SpddExceptions {
		when(pddObraConcretaServiceRepo.obtener(anyLong())).thenReturn(new PddObraConcreta());
		when(pddObraConcretamapper.pddObraConcretaEntityToDTO(new PddObraConcreta()))
				.thenReturn(new PddObraConcretaDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarObraConcretaPorId(1L));
	}

	/**
	 * Metodo test para Consultar Prb de Polacion por identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPrbPolacionPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPrbPolacionPorId() throws SpddExceptions {
		when(poblacionServiceRepo.obtener(anyLong())).thenReturn(new PddPrbPoblacion());
		when(poblacionMapper.poblacionEntityToDTO(new PddPrbPoblacion())).thenReturn(new PddPrbPoblacionDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPrbPolacionPorId(1L));
	}

	/**
	 * Metodo test para Consultar Pdd y Prb del Indicador por Problematica
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddPrbIndicadorPorProblematica(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddPrbIndicadorPorProblematica() throws SpddExceptions {
		when(pddPrbIndicadorServiceRepo.obtenerPrbIndicadorPorProblematica(anyLong()))
				.thenReturn(new ArrayList<PddPrbIndicador>());
		when(pddPrbIndicadorMapper.prbIndicadorEntititesToDTO(new ArrayList<PddPrbIndicador>()))
				.thenReturn(new ArrayList<PddPrbIndicadorDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddPrbIndicadorPorProblematica(1L));
	}

	/**
	 * Metodo test para Consultar Pdd y Prb de Indicador por medio del identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddPrbIndicadorPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddPrbIndicadorPorId() throws SpddExceptions {
		when(pddPrbIndicadorServiceRepo.obtener(anyLong())).thenReturn(new PddPrbIndicador());
		when(pddPrbIndicadorMapper.prbIndicadorEntityToDTO(new PddPrbIndicador())).thenReturn(new PddPrbIndicadorDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddPrbIndicadorPorId(1L));
	}

	/**
	 * Metodo test para Consultar Todos los Pdd del Indicador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarTodosPddIndicador()}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarTodosPddIndicador() throws SpddExceptions {
		when(pddIndicadorServiceRepo.obtenerTodos()).thenReturn(new ArrayList<PddIndicador>());
		when(pddIndicadorMapper.pddIndicadorEntitiesToDTO(new ArrayList<PddIndicador>()))
				.thenReturn(new ArrayList<PddIndicadorDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarTodosPddIndicador());
	}

	/**
	 * Metodo test para Consultar Pdd de Problematica por Compromiso
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddProblematicaPorCompromiso(co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddProblematicaPorCompromiso() throws SpddExceptions {
		PddProblematicaDTO peticion = new PddProblematicaDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<PddProblematica> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		when(pddProblematicaServiceRepo.filtrarPorCampo(any(PddProblematicaDTO.class))).thenReturn(filtro);
		when(pddProblematicaMapper.pddProblematicasEntitiesToDTO(new ArrayList<PddProblematica>()))
				.thenReturn(new ArrayList<PddProblematicaDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddProblematicaPorCompromiso(peticion));
	}

	/**
	 * Metodo test para Validar Meta
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#validarMeta(java.lang.String, java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testValidarMeta() throws SpddExceptions {
		when(pddMetaServiceRepo.validarMetaTipoYEspecifico(anyString(), anyLong(), anyLong()))
				.thenReturn(new PddMeta());
		when(pddMetaMapper.pddMetaEntityToDTO(new PddMeta())).thenReturn(new PddMetaDTO());
		Assertions.assertNotNull(sessionConsultaIP.validarMeta("m", 1L, 1L));
	}

	/**
	 * Metodo test para Validar Obra
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#validarObra(java.lang.Long, java.lang.String)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testValidarObra() throws SpddExceptions {
		when(pddObraConcretaServiceRepo.validarCampos(anyLong(), anyString())).thenReturn(new PddObraConcreta());
		when(pddObraConcretamapper.pddObraConcretaEntityToDTO(new PddObraConcreta()))
				.thenReturn(new PddObraConcretaDTO());
		Assertions.assertNotNull(sessionConsultaIP.validarObra(1L, "o"));
	}

	/**
	 * Metodo test para Validar Prb por Poblacion
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#validarPrbPoblacion(java.lang.String, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testValidarPrbPoblacion() throws SpddExceptions {
		when(poblacionServiceRepo.validarReglasPoblacion(anyString(), anyLong())).thenReturn(new PddPrbPoblacion());
		when(poblacionMapper.poblacionEntityToDTO(new PddPrbPoblacion())).thenReturn(new PddPrbPoblacionDTO());
		Assertions.assertNotNull(sessionConsultaIP.validarPrbPoblacion("d", 1L));
	}

	/**
	 * Metodo test para Consultar Pdd del Meta Resultado Por identificador del la Problematica del Indicador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddMetaResultadoPorIDProblematicaIndicador(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddMetaResultadoPorIDProblematicaIndicador() throws SpddExceptions {
		when(pddMetaResultadoServiceRepo.consultarPorIDProblematicaIndicador(anyLong()))
				.thenReturn(new ArrayList<PddMetaResultado>());
		when(pddMetaResultadoMapper.pddMetaResultadoEntitiesToDTO(new ArrayList<PddMetaResultado>()))
				.thenReturn(new ArrayList<PddMetaResultadoDTO>());
		Assertions.assertNotNull(sessionConsultaIP.consultarPddMetaResultadoPorIDProblematicaIndicador(1L));
	}

	/**
	 * Metodo test para Validar Prb del Indicador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#validarPrbIndicador(java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testValidarPrbIndicador() throws SpddExceptions {
		when(pddPrbIndicadorServiceRepo.consultarPorIndicidicadorYProblematica(anyLong(), anyLong()))
				.thenReturn(new PddPrbIndicador());
		when(pddPrbIndicadorMapper.prbIndicadorEntityToDTO(new PddPrbIndicador())).thenReturn(new PddPrbIndicadorDTO());
		Assertions.assertNotNull(sessionConsultaIP.validarPrbIndicador(1L, 1L));
	}

	/**
	 * Metodo test para Consultar Compromiso por identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarCompromisoPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarCompromisoPorId() throws SpddExceptions {
		when(pddCompromisoServiceRepo.obtener(anyLong())).thenReturn(new PddCompromiso());
		when(pddCompromisoMapper.pddCompromisoEntityToDTO(new PddCompromiso())).thenReturn(new PddCompromisoDTO());
		Assertions.assertNotNull(sessionConsultaIP.consultarCompromisoPorId(1L));
	}

	/**
	 * Metodo test para Validar Problematica Por Llave de Negocio
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#validarProblematicaPorLlaveDeNegocio(co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testValidarProblematicaPorLlaveDeNegocio() throws SpddExceptions {
		PddProblematicaDTO peticion = new PddProblematicaDTO();
		peticion.setIdCompromiso(1L);
		peticion.setProblematica("pro");
		when(pddProblematicaServiceRepo.validarLlaveDeNegocio(anyLong(), anyString()))
				.thenReturn(new PddProblematica());
		when(pddProblematicaMapper.pddProblematicaEntityToDTO(new PddProblematica())).thenReturn(peticion);
		Assertions.assertNotNull(sessionConsultaIP.validarProblematicaPorLlaveDeNegocio(peticion));
	}

	/**
	 * Metodo test para Consultar Pot por Filtro
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPotPorFiltro(co.gov.sdp.nhspdd.common.dto.ip.PotDTO)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPotPorFiltro() throws SpddExceptions {
		PotDTO peticion = new PotDTO();
		peticion.setTamanioPagina(5);
		peticion.setPagina(0);
		FiltroDTO filtro = new FiltroDTO();
		filtro.setContador(100L);
		List<Pot> lista = new ArrayList<>();
		filtro.setResultadoConsulta(lista);
		when(potServiceRepo.filtrarPorCampo(any(PotDTO.class), anyLong(), anyInt())).thenReturn(filtro);
		Assertions.assertNotNull(sessionConsultaIP.consultarPotPorFiltro(peticion));
	}

	/**
	 * Metodo test para Obtener por Codigo
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#obtenerPorCodigo(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testObtenerPorCodigo() throws SpddExceptions {
		when(potServiceRepo.obtenerPorCodigo(anyLong())).thenReturn(new Pot());
		when(potMapper.potEntityToDTO(any(Pot.class))).thenReturn(new PotDTO());
		PotDTO res = sessionConsultaIP.obtenerPorCodigo(1L);
		Assertions.assertNotNull(res);
	}

	/**
	 * Metodo test para Obtener Todos Ordenados por Codigo Pot
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#obtenerTodosOrdenadosPorCodigoPot()}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testObtenerTodosOrdenadosPorCodigoPot() throws SpddExceptions {
		List<Pot> lista = new ArrayList<Pot>();
		List<PotDTO> listaDTO = new ArrayList<PotDTO>();
		when(potServiceRepo.obtenerTodosOrdenadosPorCodigoPot()).thenReturn(lista);
		when(potMapper.potEntitiesToDTO(lista)).thenReturn(listaDTO);
		GenericoDTO respuesta = sessionConsultaIP.obtenerTodosOrdenadosPorCodigoPot();
		Assertions.assertNotNull(respuesta);
	}

	/**
	 * Metodo test para Obtener Pot Nivel por medio del identificador
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#obtenerPotNivelPorId(java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testObtenerPotNivelPorId() throws SpddExceptions {
		when(potNivelServiceRepo.obtener(anyLong())).thenReturn(new PotNivel());
		when(potNivelMapper.PotNivelEntityToDTO(any(PotNivel.class))).thenReturn(new PotNivelDTO());
		PotNivelDTO respuesta = sessionConsultaIP.obtenerPotNivelPorId(1L);
		Assertions.assertNotNull(respuesta);
	}

	/**
	 * Metodo test para Consultar Pdd Nivel Atributo Por Numero Y identificador del PddNivel
	 * {@link co.gov.sdp.spdd.data.serviciofacade.ip.SessionConsultaIP#consultarPddNivelAtributoPorNumeroYIdPddNivel(java.lang.Long, java.lang.Long, java.lang.Long)}.
	 * @throws SpddExceptions excepcion general Segplan
	 */
	@Test
	final void testConsultarPddNivelAtributoPorNumeroYIdPddNivel() throws SpddExceptions {
		when(pddNivelAtributoServiceRepo.obtenerPorNumeroYIdPddNivel(anyLong(), anyLong(), anyLong()))
				.thenReturn(new PddNivelAtributo());
		when(pddNivelAtributoMapper.pddNivelAtributoEntityToDTO(any(PddNivelAtributo.class)))
				.thenReturn(new PddNivelAtributoDTO());
		PddNivelAtributoDTO respuesta = sessionConsultaIP.consultarPddNivelAtributoPorNumeroYIdPddNivel(1L, 1L, 1L);
		Assertions.assertNotNull(respuesta);
	}

}
