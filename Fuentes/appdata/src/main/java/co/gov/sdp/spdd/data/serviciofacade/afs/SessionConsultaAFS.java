package co.gov.sdp.spdd.data.serviciofacade.afs;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEtnicoDTO;
import co.gov.sdp.spdd.data.model.afs.*;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.BancoDeProyectoDTO;
import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.dto.ComponenteGestionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.ConfiguracionCargueArchivoDTO;
import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.dto.EstadoServicioDTO;
import co.gov.sdp.nhspdd.common.dto.EstructuraMetaDTO;
import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ListaCompuestaDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectosInversionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPregViabilidadDirigDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.BpPregViabilidadDirig;
import co.gov.sdp.spdd.data.model.bp.BpPreguntasViabilidad;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import co.gov.sdp.spdd.data.model.ip.PddNivelAtributo;
import co.gov.sdp.spdd.data.model.ip.PotProyectoInstrumento;

/**
 * Clase que contiene los servicios de repositorio para el modulo de Session Consulta AFS para ser implementados
 * y por consiguiente ser utilizados en el facade
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Component
public class SessionConsultaAFS extends SessionAFS implements Serializable {

	/**
	 * Atributo de serialización.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Metodo que permite construir un objeto para la inyección del servicio Consultar del módulo AFS
	 */
	public SessionConsultaAFS() {
		super();
	}

	/**
	 * Metodo que permite consultar el archivo procesado por id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ArchivoProcesadoDTO con la informacion procesada
	 */
	public ArchivoProcesadoDTO consultarArchivoProcesadoPorId(Long id) {
		return archivoProcesadoMapper.ArchivoProcesadoEntityToDTO(archivoProcesadoServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar la configuracion de cargue archivo procesado
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ConfiguracionCargueArchivoDTO con la informacion procesada
	 */
	public ConfiguracionCargueArchivoDTO consultarConfigCargueArchivoProcesado(Long id) {
		ConfigCargueArchivo auxiliar = configCargueArchivoServiceRepo.obtenerConfigCarguePorArchivoProcesado(id);
		return configCargueArchivoMapper.configuracionCargueEntityToDTO(auxiliar);

	}

	/**
	 * Metodo que permite consultar el archivo procesado a filtrar por campo
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarArchivoProcesadofiltrarPorCampo(ArchivoProcesadoDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = archivoProcesadoServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<ArchivoProcesado> listaPage = new PageImpl<>((List<ArchivoProcesado>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(archivoProcesadoMapper.ArchivoProcesadoEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar Argumento Lista Simple por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ArgumentoListaSimpleDTO con la informacion procesada
	 */
	public ArgumentoListaSimpleDTO consultarArgumentoListaSimplePorId(Long id) {
		return argumentoListaSimpleMapper.argumentoListaSimpleEntityToDTO(argumentoListaSimpleServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar o buscar los ArgumentosListaSimple que representa las tematicas que estan
	 * relacionadas con un plan de desarrollo
	 * @param idPlan Long que representa el identificador del plan de desarrollo del cual se necesitan las tematicas
	 * @return una lista de ArgumentoListaSimple que representa la lista de tematicas correspondiente al plan de desarrollo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarArgumentoPorIdPdd(Long idPlan) throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ArgumentoListaSimpleDTO> tematicasDTO = argumentoListaSimpleMapper
				.argumentoListaSimpleEntitiesToDTO(argumentoListaSimpleServiceRepo.obtenerArgumentoPorIdPdd(idPlan));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar el Banco de proyectos por ID
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo BancoDeProyectoDTO con la informacion procesada
	 */
	public BancoDeProyectoDTO consultarBancoDeProyectoporId(Long id) {
		return bancoDeProyectoMapper.bancoDeProyectoEntityToDTO(bancoDeProyectoServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Buzon Notificaciones Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo BuzonNotificacionesDTO con la informacion procesada
	 */
	public BuzonNotificacionesDTO consultarBuzonNotificacionesPorId(Long id) {
		return buzonNotificacionesMapper.buzonNotificacionesEntityToDTO(buzonNotificacioneServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Buzon Notificaciones Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarBuzonNotificacionesPorFiltro(BuzonNotificacionesDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = buzonNotificacioneServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<BuzonNotificaciones> listaPage = new PageImpl<>((List<BuzonNotificaciones>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(buzonNotificacionesMapper.buzonNotificacionesEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar el Componente Gasto Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ComponenteGastoDTO con la informacion procesada
	 */
	public ComponenteGastoDTO consultarComponenteGastoPorId(Long id) {
		return componenteGastoMapper.componenteGastoEntityToDTO(componenteGastoServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Componente Gestion Usuario Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ComponenteGestionUsuarioDTO con la informacion procesada
	 */
	public ComponenteGestionUsuarioDTO consultarComponenteGestionUsuarioPorId(Long id) {
		return componenteGestionUsuarioMapper
				.componenteGestionUsuarioEntityToDTO(componenteGestionUsuarioServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Consecutivo Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ConsecutivoDTO con la informacion procesada
	 */
	public ConsecutivoDTO consultarConsecutivoPorId(Long id) {
		return consecutivoMapper.consecutivoEntityToDTO(consecutivoServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Archivo Informacion Presupuestal
	 * @param archivo Long que representa el archivo a filtrar
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 */
	public GenericoDTO consultarArchivoInfoPrespuestal(Long archivo) {
		List<InformacionPresupuestalDTO> list = informacionPresupuestalMapper
				.informacionPresupuestalEntitiesToDTO(informacionPresupuestalServiceRepo.obtenerPorArchivo(archivo));
		GenericoDTO respuesta = new GenericoDTO();
		respuesta.setLstObjectsDTO(new ArrayList<Object>(list));
		return respuesta;
	}

	/**
	 * Metodo que permite consultar el Consecutivo Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarConsecutivoPorFiltro(ConsecutivoDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = consecutivoServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<Consecutivo> listaPage = new PageImpl<>((List<Consecutivo>) filtro.getResultadoConsulta(), pageRequest,
				filtro.getContador());
		respuesta.setLstObjectsDTO(new ArrayList<>(consecutivoMapper.consecutivoEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar la entidad Por Id
	 * @param id String que representa el identificador
	 * @return un objeto de tipo EntidadDTO con la informacion procesada
	 */
	public EntidadDTO consultarEntidad(String id) {
		return entidadMapper.entidadEntityToDTO(entidadServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Equipamiento Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo EntidadDTO con la informacion procesada
	 */
	public EquipamientoDTO consultarEquipamiento(Long id) {
		return equipamientoMapper.equipamientoEntityToDTO(equipamientoServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Estado del Servicio Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo EstadoServicioDTO con la informacion procesada
	 */
	public EstadoServicioDTO consultarEstadoServicio(Long id) {
		return estadoServicioMapper.estadoServicioEntityToDTO(estadoServicioServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar la Estructura Meta Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo EstructuraMetaDTO con la informacion procesada
	 */
	public EstructuraMetaDTO consultarEstructuraMeta(Long id) {
		return estructuraMetaMapper.estructuraMetaEntityToDTO(estructuraMetaServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Funcionario Clave Entidad Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo FuncionarioClaveEntidadDTO con la informacion procesada
	 */
	public FuncionarioClaveEntidadDTO consultarFuncionarioClaveEntidad(Long id) {
		return funcionarioClaveEntidadMapper
				.funcionarioClaveEntidadToDTO(funcionarioClaveEntidadServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar la Configuracion Notificacion Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarConfiguracionNotificacionPorFiltro(ConfiguracionNotificacionDTO peticion)
			throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = configuracionNotificacionServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<ConfiguracionNotificacion> listaPage = new PageImpl<>(
				(List<ConfiguracionNotificacion>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(new ArrayList<>(
				configuracionNotificacionMapper.configuracionNotificacionEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar la Informacion Presupuestal Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo InformacionPresupuestalDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public InformacionPresupuestalDTO consultarInformacionPresupuestalPorId(Long id) throws SpddExceptions {
		return informacionPresupuestalMapper
				.informacionPresupuestalEntityToDTO(informacionPresupuestalServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar la Informacion Presupuestal Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarInformacionPresupuestalPorFiltro(InformacionPresupuestalDTO peticion)
			throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
			peticion.setPagina(0);
			peticion.setTamanioPagina(Integer.MAX_VALUE);
		}
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = informacionPresupuestalServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<InformacionPresupuestal> listaPage = new PageImpl<>(
				(List<InformacionPresupuestal>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(new ArrayList<>(
				informacionPresupuestalMapper.informacionPresupuestalEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;

	}

	/**
	 * Metodo que permite consultar la Linea De Inversion Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo LineaDeInversionDTO con la informacion procesada
	 */
	public LineaDeInversionDTO consultarLineaDeInversion(Long id) {
		return lineaDeInversionMapper.lineaDeInversionEntityToDTO(lineaDeInversionServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar la Linea De Inversion Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarLineaDeInversionPorFiltro(LineaDeInversionDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = lineaDeInversionServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<LineaDeInversion> listaPage = new PageImpl<>((List<LineaDeInversion>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(lineaDeInversionMapper.lineaDeInversionEntitiesTODTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar la Lista Compuesta Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ListaCompuestaDTO con la informacion procesada
	 */
	public ListaCompuestaDTO consultarListaCompuestaPorId(Long id) {
		return listaCompuestaMapper.listaCompuestaEntityToDTO(listaCompuestaServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar la Linea Compuesta Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarListaCompuestaPorFiltro(ListaCompuestaDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = listaCompuestaServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<ListaCompuesta> listaPage = new PageImpl<>((List<ListaCompuesta>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(listaCompuestaMapper.listaCompuestaEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar la Lista Simple Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ListaSimpleDTO con la informacion procesada
	 */
	public ListaSimpleDTO consultarListaSimplePorID(Long id) {
		return listaSimpleMapper.listaSimpleEntityToDTO(listaSimpleServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Parametro General Por Id
	 * @param id String que representa el identificador
	 * @return un objeto de tipo ParametroGeneralDTO con la informacion procesada
	 */
	public ParametroGeneralDTO consultarParametroGeneralPorId(String id) {
		return parametroGeneralMapper.parametroEntityToDTO(parametroGeneralServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Parametro General Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarParametroGeneralPorFiltro(ParametroGeneralDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = parametroGeneralServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<ParametroGeneral> listaPage = new PageImpl<>((List<ParametroGeneral>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(parametroGeneralMapper.parametroGeneralEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar el Pot Proyecto Instrumento Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo PotProyectoInstrumentoDTO con la informacion procesada
	 */
	public PotProyectoInstrumentoDTO consultarPotProyectoInstrumentoPorId(Long id) {
		return potProyectoInstrumentoMapper
				.potProyectoInstrumentoEntityToDTO(potProyectoInstrumentoServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Pot Proyecto Instrumento Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarPotProyectoInstrumentoPorFiltro(PotProyectoInstrumentoDTO peticion)
			throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		if (peticion.getPagina() == null || peticion.getTamanioPagina() == null) {
			peticion.setPagina(0);
			peticion.setTamanioPagina(Integer.MAX_VALUE);
		}
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = potProyectoInstrumentoServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<PotProyectoInstrumento> listaPage = new PageImpl<>(
				(List<PotProyectoInstrumento>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(new ArrayList<>(
				potProyectoInstrumentoMapper.potProyectoInstrumentoEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar el Pot Instrumento
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 */
	public GenericoDTO consultarPotInstrumento() {
		GenericoDTO respuesta = new GenericoDTO();
		List<PotInstrumentoDTO> lista = potInstrumentoMapper
				.potInstrumentoEntitiesToDTO(potInstrumentoServiceRepo.obtenerTodos());
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite consultar el Pot Obra
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 */
	public GenericoDTO consultarPotObra() {
		GenericoDTO respuesta = new GenericoDTO();
		List<PotObraDTO> lista = potObraMapper.potObraEntitiesToDTO(potObraServiceRepo.obtenerTodos());
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite consultar el Pdd
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarPdd() throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<PddDTO> lista = pddMapper.pddEntitiesToDTO(pddServiceRepo.obtenerTodosPdd());
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite consultar el Proyecto Inversion Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo ProyectoInversionDTO con la informacion procesada
	 */
	public ProyectoInversionDTO consultarProyectoInversionPorId(Long id) {
		return proyectoInversionMapper.proyectoInversionEntityToDTO(proyectoInversionServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Proyecto Inversion Por Usuario
	 * @param usuario Long que representa el identificador
	 * @return un lista de tipo ProyectosInversionUsuarioDTO con la informacion procesada
	 */
	public List<ProyectosInversionUsuarioDTO> consultarProyectosInversionUsuarioPorId(String usuario) {
		return proyectosInversionUsuarioMapper.proyectosInversionUsuarioEntitiesToDTO(
				proyectosInversionUsuarioServiceRepo.obtenerPorUsuario(usuario));
	}

	/**
	 * Metodo que permite consultar la Territorializacion Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo TerritorializacionDTO con la informacion procesada
	 */
	public TerritorializacionDTO consultarTerritorializacionPorId(Long id) {
		return territorializacionMapper.territorializacionEntityToDTO(territorializacionServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar la Territorializacion Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTerritorializacionPorFiltro(TerritorializacionDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = territorializacionServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<Territorializacion> listaPage = new PageImpl<>((List<Territorializacion>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(territorializacionMapper.territorializacionEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar el Usuario Entidad Por Id
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo UsuarioEntidadDTO con la informacion procesada
	 */
	public UsuarioEntidadDTO consultarUsuarioEntidadPorId(Long id) {
		return usuarioEntidadMapper.usuarioEntidadEntityToDTO(usuarioEntidadServiceRepo.obtener(id));
	}

	/**
	 * Metodo que permite consultar el Usuario Entidad Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarUsuarioEntidadPorFiltro(UsuarioEntidadDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
			peticion.setPagina(0);
			peticion.setTamanioPagina(Integer.MAX_VALUE);
		}

		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = usuarioEntidadServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<UsuarioEntidad> listaPage = new PageImpl<>((List<UsuarioEntidad>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(usuarioEntidadMapper.usuarioEntidadDTOEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar todos los Archivos Procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarArchivoProcesadoTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ArchivoProcesadoDTO> listaDTO = archivoProcesadoMapper
				.ArchivoProcesadoEntitiesToDTO(archivoProcesadoServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Argumentos Lista Simple
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarArgumentoListaSimpleTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ArgumentoListaSimpleDTO> listaDTO = argumentoListaSimpleMapper
				.argumentoListaSimpleEntitiesToDTO(argumentoListaSimpleServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar los Argumentos Lista Simple Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	@SuppressWarnings("unchecked")
	public GenericoDTO consultarArgumentosPorFiltro(ArgumentoListaSimpleDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina(),
				Sort.by("idArgumento"));
		FiltroDTO filtro = argumentoListaSimpleServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<ArgumentoListaSimple> listaPage = new PageImpl<>(
				(List<ArgumentoListaSimple>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(argumentoListaSimpleMapper.argumentoListaSimpleEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar todos los Bancos De Proyectos
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarBancoDeProyectosTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<BancoDeProyectoDTO> listaDTO = bancoDeProyectoMapper
				.bancoDeProyectoEntitiesToDTO(bancoDeProyectoServiceRepo.obtenerTodosOrdenadoPorIdASC());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Buzon Notificaciones
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarBuzonNotificacionesTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<BuzonNotificacionesDTO> listaDTO = buzonNotificacionesMapper
				.buzonNotificacionesEntitiesToDTO(buzonNotificacioneServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Componente Gasto
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarComponenteGastoTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ComponenteGastoDTO> listaDTO = componenteGastoMapper
				.componenteGastoEntitiesToDTO(componenteGastoServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar el Componente Gasto Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarPorFiltroComponenteGasto(ComponenteGastoDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = componenteGastoServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<ComponenteGasto> listaPage = new PageImpl<>((List<ComponenteGasto>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(componenteGastoMapper.componenteGastoEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;

	}

	/**
	 * Metodo que permite consultar todos los Componente Gestion Usuario
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarComponenteGestionUsuarioTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ComponenteGestionUsuarioDTO> listaDTO = componenteGestionUsuarioMapper
				.componenteGestionUsuarioEntitiesToDTO(componenteGestionUsuarioServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Consecutivo
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarConsecutivoTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ConsecutivoDTO> listaDTO = consecutivoMapper
				.consecutivoEntitiesToDTO(consecutivoServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todas las Entidad
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarEntidadTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> listaDTO = entidadMapper.entidadEntitiesToDTO(entidadServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Equipamiento
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarEquipamientoTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EquipamientoDTO> listaDTO = equipamientoMapper
				.equipamientoEntitiesToDTO(equipamientoServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar el Equipamiento Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarEquipamientoPorFiltro(EquipamientoDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = equipamientoServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<Equipamento> listaPage = new PageImpl<>((List<Equipamento>) filtro.getResultadoConsulta(), pageRequest,
				filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(equipamientoMapper.equipamientoEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar todos los Estado Servicio
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarEstadoServicioTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EstadoServicioDTO> listaDTO = estadoServicioMapper
				.estadoServicioEntitiesToDTO(estadoServicioServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar el Estado Servicio Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarEstadoServicioPorFiltro(EstadoServicioDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = estadoServicioServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<EstadoServicio> listaPage = new PageImpl<>((List<EstadoServicio>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(estadoServicioMapper.estadoServicioEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar todas las Estructura Meta
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarEstructuraMetaTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EstructuraMetaDTO> listaDTO = estructuraMetaMapper
				.estructuraMetaEntitiesToDTO(estructuraMetaServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar la Estructura Meta Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarEstructuraMetaPorFiltro(EstructuraMetaDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = estructuraMetaServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<EstructuraMeta> listaPage = new PageImpl<>((List<EstructuraMeta>) filtro.getResultadoConsulta(),
				pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(
				new ArrayList<>(estructuraMetaMapper.estructuraMetaEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar todos los Funcionario Clave Entidad
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarFuncionarioClaveEntidadTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<FuncionarioClaveEntidadDTO> listaDTO = funcionarioClaveEntidadMapper
				.funcionarioClaveEntidadEntitiesToDTO(funcionarioClaveEntidadServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar el Funcionario Clave Entidad Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarFuncionarioClaveEntidadPorFiltro(FuncionarioClaveEntidadDTO peticion)
			throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = funcionarioClaveEntidadServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<FuncionarioClaveEntidad> listaPage = new PageImpl<>(
				(List<FuncionarioClaveEntidad>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(new ArrayList<>(
				funcionarioClaveEntidadMapper.funcionarioClaveEntidadEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar todas las Informacion Presupuestal
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarInformacionPresupuestalTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<InformacionPresupuestalDTO> listaDTO = informacionPresupuestalMapper
				.informacionPresupuestalEntitiesToDTO(informacionPresupuestalServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todas las Linea De Inversion
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarLineaDeInversionTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<LineaDeInversionDTO> listaDTO = lineaDeInversionMapper
				.lineaDeInversionEntitiesTODTO(lineaDeInversionServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todas las Lista Compuesta
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarListaCompuestaTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ListaCompuestaDTO> listaDTO = listaCompuestaMapper
				.listaCompuestaEntitiesToDTO(listaCompuestaServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todas las Lista Simple
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarListaSimpleTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ListaSimpleDTO> listaDTO = listaSimpleMapper
				.listaSimpleEntitiesToDTO(listaSimpleServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar la Lista Simple Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarListaSimplePorFiltro(ListaSimpleDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();

		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = listaSimpleServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<ListaSimple> listaPage = new PageImpl<>((List<ListaSimple>) filtro.getResultadoConsulta(), pageRequest,
				filtro.getContador());
		respuesta.setLstObjectsDTO(new ArrayList<>(listaSimpleMapper.listaSimpleEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());

		return respuesta;
	}

	/**
	 * Metodo que permite consultar todos los Parametro General
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarParametroGeneralTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ParametroGeneralDTO> listaDTO = parametroGeneralMapper
				.parametroGeneralEntitiesToDTO(parametroGeneralServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Pot Proyecto Instrumento
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarPotProyectoInstrumentoTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<PotProyectoInstrumentoDTO> listaDTO = potProyectoInstrumentoMapper
				.potProyectoInstrumentoEntitiesToDTO(potProyectoInstrumentoServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Proyecto Inversion
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarProyectoInversionTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ProyectoInversionDTO> listaDTO = proyectoInversionMapper
				.proyectoInversionEntitiesToDTO(proyectoInversionServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Proyecto Inversion Usuario
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarProyectoInversionUsuarioTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ProyectosInversionUsuarioDTO> listaDTO = proyectosInversionUsuarioMapper
				.proyectosInversionUsuarioEntitiesToDTO(proyectosInversionUsuarioServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Territorializacion
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTerritorializacionTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<TerritorializacionDTO> listaDTO = territorializacionMapper
				.territorializacionEntitiesToDTO(territorializacionServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todos los Usuario Entidad
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarUsuarioEntidadTodos() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<UsuarioEntidadDTO> listaDTO = usuarioEntidadMapper
				.usuarioEntidadDTOEntitiesToDTO(usuarioEntidadServiceRepo.obtenerTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar los Usuarios Clave Por Filtro
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarUsuariosClavePorFiltro(FuncionarioClaveEntidadDTO peticion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = funcionarioClaveEntidadServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<FuncionarioClaveEntidad> listaPage = new PageImpl<>(
				(List<FuncionarioClaveEntidad>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());
		respuesta.setLstObjectsDTO(new ArrayList<>(
				funcionarioClaveEntidadMapper.funcionarioClaveEntidadEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/* Consultas personalizadas */

	/**
	 * Metodo que retorna el número de notificaciones no leidas por usuario.
	 * @param buzonNotificacionesDTO Objeto DTO con los datos para modificar los archivos procesados
	 * @return un Long con el numero de notificaciones
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public Long notificacionesPorUsuario(BuzonNotificacionesDTO buzonNotificacionesDTO) throws SpddExceptions {
		return buzonNotificacioneServiceRepo.notificacionesPorUsuario(buzonNotificacionesDTO.getCodigoUsuarioDestino(),
				buzonNotificacionesDTO.getEstado());
	}

	/**
	 * Metodo que permite obtener el Argumento Por Lista
	 * @param id Long que representa el identificador
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerArgumentoPorLista(Long id) throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ArgumentoListaSimpleDTO> listaDTO = argumentoListaSimpleMapper
				.argumentoListaSimpleEntitiesToDTO(argumentoListaSimpleServiceRepo.obtenerArgumentoPorLista(id));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite obtener el Argumento Por Nombre
	 * @param nombre String que representa el nombre
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerArgumentoPorNombre(String nombre) throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ArgumentoListaSimpleDTO> listaDTO = argumentoListaSimpleMapper
				.argumentoListaSimpleEntitiesToDTO(argumentoListaSimpleServiceRepo.obtenerArgumentoPorNombre(nombre));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que permite obtener el Argumento Sin Poai
	 * @param nombre String que representa el nombre
	 * @param llave  String que representa la llave
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerArgumentoSinPoai(String nombre, String llave) throws SpddExceptions{
		GenericoDTO genericoDTO = new GenericoDTO();
		List<ArgumentoListaSimpleDTO> listaDTO = argumentoListaSimpleMapper
				.argumentoListaSimpleEntitiesToDTO(argumentoListaSimpleServiceRepo.obtenerArgumentoSinPoai(nombre, llave));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaDTO));
		return genericoDTO;
	}

	/**
	 * Metodo que retorna las notificaciones por usuario
	 * @param usuario String que representa el usuario a identificar
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerBuzonPorUsuario(String usuario) throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<BuzonNotificaciones> entidad = buzonNotificacioneServiceRepo.obtenerBuzonPorUsuario(usuario);
		List<BuzonNotificacionesDTO> listaRespuesta = buzonNotificacionesMapper
				.buzonNotificacionesEntitiesToDTO(entidad);
		genericoDTO.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
		return genericoDTO;
	}

	/**
	 * Metodo que permite obtener Funcionario Por Entidad
	 * @param codigoEntidad String que representa el codigo de la entidad
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerFuncionarioPorEntidad(String codigoEntidad) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<FuncionarioClaveEntidadDTO> lista = funcionarioClaveEntidadMapper.funcionarioClaveEntidadEntitiesToDTO(
				funcionarioClaveEntidadServiceRepo.obtenerFuncionarioPorEntidad(codigoEntidad));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener pdd Nivel Atributo libres
	 * @param idPlanDesarrollo Long que representa el identificadore del plan de desarrollo
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 */
	public GenericoDTO pddNivelAtributoObtenerLibres(Long idPlanDesarrollo) {
		GenericoDTO respuesta = new GenericoDTO();
		List<PddNivelAtributo> lista = pddNivelAtributoServiceRepo.pddNivelAtributoObtenerLibres(idPlanDesarrollo);
		List<PddNivelAtributoDTO> listaRespuesta = pddNivelAtributoMapper.nivelAtributoEntitiesToDTO(lista);
		respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener el proyecto de inversion disponibles
	 * @return una Lista de tipo ProyectoInversion con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<ProyectoInversion> proyectoInversionObtenerDisponibles() throws SpddExceptions {
		List<ProyectoInversion> lista = proyectoInversionServiceRepo.proyectoInversionObtenerDisponibles();
		return lista;
	}

	/**
	 * Metodo que permite buscar Por Ls Barrio Y Ls Upz Y Ls Localidad
	 * @param territorializacionDTO Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo TerritorializacionDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public TerritorializacionDTO buscarPorLsBarrioYLsUpzYLsLocalidad(TerritorializacionDTO territorializacionDTO)
			throws SpddExceptions {

		Territorializacion territorializacion = territorializacionServiceRepo.buscarPorLsBarrioYLsUpzYLsLocalidad(
				territorializacionDTO.getIdLsBarrio(), territorializacionDTO.getIdLsUpz(),
				territorializacionDTO.getIdLsLocalidad());
		if (territorializacion != null) {
			return territorializacionMapper.territorializacionEntityToDTO(territorializacion);
		}
		return new TerritorializacionDTO();

	}

	/**
	 * Metodo que permite buscar Por Ls Pot Obra Y Id Ls Pot Instrumento
	 * @param potProyectoInstrumentoDTO Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo PotProyectoInstrumentoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PotProyectoInstrumentoDTO buscarPorIdLsPotObraYIdLsPotInstrumento(
			PotProyectoInstrumentoDTO potProyectoInstrumentoDTO) throws SpddExceptions {
		PotProyectoInstrumento potProyectoInstrumento = potProyectoInstrumentoServiceRepo
				.buscarPorIdLsPotObraAndIdLsPotInstrumento(potProyectoInstrumentoDTO.getIdPotInstrumento(),
						potProyectoInstrumentoDTO.getIdPotProyecto());
		if (potProyectoInstrumento != null) {
			return potProyectoInstrumentoMapper.potProyectoInstrumentoEntityToDTO(potProyectoInstrumento);
		}
		return new PotProyectoInstrumentoDTO();

	}

	/**
	 * Metodo que permite buscar Por Ls Vereda Y Ls Upr
	 * @param territorializacionDTO Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo TerritorializacionDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public TerritorializacionDTO buscarPorLsVeredaYLsUpr(TerritorializacionDTO territorializacionDTO)
			throws SpddExceptions {

		Territorializacion territorializacion = territorializacionServiceRepo.buscarPorLsVeredaYLsUpr(
				territorializacionDTO.getIdLsVereda(), territorializacionDTO.getIdLsUpr(),
				territorializacionDTO.getIdLsLocalidad());
		if (territorializacion != null) {
			return territorializacionMapper.territorializacionEntityToDTO(territorializacion);
		}
		return new TerritorializacionDTO();
	}

	/**
	 * Metodo que permite buscar Por Sector Y Categoria
	 * @param sector    Long que representa el sector por el cual se quiere filtrar
	 * @param categoria Long que representa la categoria
	 * @return un objeto de tipo EquipamientoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public EquipamientoDTO buscarSectorYCategoria(Long sector, Long categoria) throws SpddExceptions {
		Equipamento equip = equipamientoServiceRepo.validarSectorYCategoria(sector, categoria);
		if (equip != null) {
			return equipamientoMapper.equipamientoEntityToDTO(equip);
		}
		return new EquipamientoDTO();
	}

	/**
	 * Metodo que permite buscar Linea Inversion Por Concepto Y Sector
	 * @param concepto String que representa concepto
	 * @param sector   Long que representa el sector por el cual se quiere filtrar
	 * @return un objeto de tipo LineaDeInversionDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public LineaDeInversionDTO buscarLineaInversionPorConceptoYSector(String concepto, Long sector)
			throws SpddExceptions {
		LineaDeInversion lineaDeInversion = lineaDeInversionServiceRepo.buscarConceptoYSector(concepto, sector);
		if (lineaDeInversion != null) {
			return lineaDeInversionMapper.lineaDeInversionEntityToDTO(lineaDeInversion);
		}
		return new LineaDeInversionDTO();
	}

	/**
	 * Metodo que permite buscar por Codigo Y Nombre
	 * @param codigo Long con codigo de usuario
	 * @param nombre String que contiene el nombre de usuario
	 * @return un objeto de tipo ComponenteGastoDTO con la informacion correspondiente
	 */
	public ComponenteGastoDTO buscarPorCodigoYNombre(Long codigo, String nombre) {
		ComponenteGasto componente = componenteGastoServiceRepo.buscarPorCodigoYNombre(codigo, nombre);
		if (componente != null) {
			return componenteGastoMapper.componenteGastoEntityToDTO(componente);
		}
		return new ComponenteGastoDTO();
	}

	/**
	 * Metodo que permite buscar por Id Ls Modulo Y Id Ls Tema
	 * @param configuracionCargueArchivoDTO Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo ConfiguracionCargueArchivoDTO con la informacion correspondiente
	 */
	public ConfiguracionCargueArchivoDTO buscarIdLsModuloYIdLsTema(
			ConfiguracionCargueArchivoDTO configuracionCargueArchivoDTO) {
		ConfiguracionCargueArchivoDTO cargueArchivoDTO = new ConfiguracionCargueArchivoDTO();

		ConfigCargueArchivo configCargueArchivo = configCargueArchivoServiceRepo.buscarPorIdLsModuloYIdLsTema(
				configuracionCargueArchivoDTO.getIdLsModulo(), configuracionCargueArchivoDTO.getIdLsTema());

		if (configCargueArchivo != null) {
			cargueArchivoDTO = configCargueArchivoMapper.configuracionCargueEntityToDTO(configCargueArchivo);
		}
		return cargueArchivoDTO;
	}

	/**
	 * Metodo que permite buscar por Id Lista Simple Argumento
	 * @param peticion Objeto DTO con los datos para modificar los archivos procesados
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ArgumentoListaSimpleDTO buscarIdListaSimpleArgumento(ArgumentoListaSimpleDTO peticion)
			throws SpddExceptions {
		ArgumentoListaSimple argumentoListaSimple = argumentoListaSimpleServiceRepo
				.buscarIdListaSimple(peticion.getIdListaSimple(), peticion.getArgumento());
		if (argumentoListaSimple != null) {
			return argumentoListaSimpleMapper.argumentoListaSimpleEntityToDTO(argumentoListaSimple);
		}
		return new ArgumentoListaSimpleDTO();
	}

	/**
	 * Metodo que permite buscar por Unidad Medida Y Verbo de una estructura
	 * @param unidadMedida long que indica sector linea de inversion
	 * @param verbo        long que indica vategoria linea de inversion
	 * @return un objeto de tipo EstructuraMetaDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public EstructuraMetaDTO buscarUnidadMedidaYVerbo(Long unidadMedida, Long verbo) throws SpddExceptions {
		EstructuraMeta estructuraMeta = estructuraMetaServiceRepo.validarUnidadMedidaYVerbo(unidadMedida, verbo);
		if (estructuraMeta != null) {
			return estructuraMetaMapper.estructuraMetaEntityToDTO(estructuraMeta);
		}
		return new EstructuraMetaDTO();
	}

	/**
	 * Metodo que permite buscar sql para almacenada
	 * @param strQuery String query que se desea almacenar
	 * @return un int con el numero de elementos dentro de la lista
	 * @throws SpddExceptions      excepcion general de Segplan
	 * @throws DataAccessException excepcion acceso a datos
	 */
	public int buscarSql(String strQuery) throws SpddExceptions, DataAccessException {
		return configCargueArchivoServiceRepo.buscarSql(strQuery);
	}

	/**
	 * Metodo que permite buscar por sector
	 * @param sector String que representa el sector por el cual se quiere filtrar
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO buscarPorSector(String sector) throws SpddExceptions {

		GenericoDTO respuesta = new GenericoDTO();
		respuesta.setLstObjectsDTO(new ArrayList<>(lineaDeInversionMapper
				.lineaDeInversionEntitiesTODTO(lineaDeInversionServiceRepo.buscarPorSector(sector))));
		return respuesta;
	}

	/**
	 * Metodo que permite buscar Territorializacion por localidad
	 * @return un objeto de tipo GenericoDTO con la informacion procesada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO buscarTerrPorLocalida() throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		// List<TerritorializacionDTO> listaTerritorializacionDTOs =
		// territorializacionMapper.territorializacionEntitiesToDTO(territorializacionServiceRepo.buscarPorLocalidad(localidad));
		List<TerritorializacionDTO> listaTerritorializacionDTOs = territorializacionMapper
				.territorializacionEntitiesToDTO(territorializacionServiceRepo.obtenerTodos());

		TerritorializacionDTO flagUpz = new TerritorializacionDTO();
		TerritorializacionDTO flagUpr = new TerritorializacionDTO();
		flagUpz.setNombreUpz("Todas las Upz");
		flagUpz.setIdLsUpz(-2L);
		flagUpz.setIdLsUpr(-1L);
		flagUpr.setNombreUpr("Todas las Upr");
		flagUpr.setIdLsUpr(-2L);
		flagUpr.setIdLsUpz(-1L);
		listaTerritorializacionDTOs.add(flagUpz);
		listaTerritorializacionDTOs.add(flagUpr);
		respuesta.setLstObjectsDTO(new ArrayList<>(listaTerritorializacionDTOs));
		return respuesta;
	}

	/**
	 * Metodo que sirve para obtener el argumento de lista simple por el campo de resultado
	 * @param resultado string que corresponde al valor por el cual se piensa buscar
	 * @return un objeto de tipo ArgumentoistaSimple con la informacion correspondiente
	 */
//	public ArgumentoListaSimpleDTO consultarArgumentoListaSimplePorResultadoYNombreListaSimple(String resultado, String nombreListaSimple)
//			throws SpddExceptions {
//		ArgumentoListaSimple argumentoListaSimple = argumentoListaSimpleServiceRepo.obtenerPorResultadoYNombreListaSimple(resultado,
//				nombreListaSimple);
//		return argumentoListaSimple != null
//				? argumentoListaSimpleMapper.argumentoListaSimpleEntityToDTO(argumentoListaSimple)
//				: new ArgumentoListaSimpleDTO();
//	}

	/**
	 * Metodo que sirve para obtener el argumento de lista simple por el campo argumento y el identificador de lista simple
	 * @param argumento         string que corresponde al valor por el cual se piensa buscar
	 * @param nombreListaSimple String que representa el nombre de la lista simple
	 * @return un objeto de tipo ArgumentoistaSimple con la informacion correspondiente
	 */
//	public ArgumentoListaSimpleDTO consultarArgumentoListaSimplePorArgumentoYNombreListaSimple(String argumento,
//			String nombreListaSimple) throws SpddExceptions {
//		ArgumentoListaSimple argumentoListaSimple = argumentoListaSimpleServiceRepo
//				.obtenerPorArgumentoYNombreListaSimple(argumento, nombreListaSimple);
//		return argumentoListaSimple != null
//				? argumentoListaSimpleMapper.argumentoListaSimpleEntityToDTO(argumentoListaSimple)
//				: new ArgumentoListaSimpleDTO();
//	}

	/**
	 * Metodo que permite validar Funcionario por Entidad y Funcion
	 * @param codigoEntidad String que indica el codigo de la entidad
	 * @param idLsFuncion   Long del Identificador de la funcion
	 * @return un objeto de tipo FuncionarioClaveEntidadDTO con la informacion correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public FuncionarioClaveEntidadDTO validarFuncionarioPorEntidadYFuncion(String codigoEntidad, Long idLsFuncion)
			throws SpddExceptions {
		return funcionarioClaveEntidadMapper.funcionarioClaveEntidadToDTO(funcionarioClaveEntidadServiceRepo
				.validarFuncionarioPorIdLsFuncionYEntidad(codigoEntidad, idLsFuncion));
	}

	/**
	 * Metodo que permite consultar los informativos
	 * @param idNotificacion Long que sirve para filtrar la consulta
	 * @return un objeto de tipo BuzonNotificacionesDTO que contiene la informacion de los informativos filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public BuzonNotificacionesDTO leerInformativos(Long idNotificacion) throws SpddExceptions {
		return buzonNotificacionesMapper
				.buzonNotificacionesEntityToDTO(buzonNotificacioneServiceRepo.leerInformativos(idNotificacion));
	}

	/**
	 * Metodo que permite obtener Consecutivos por Plan y Entidad
	 * @param idPlan  Long que contiene el id del plan de desarrollo para filtrar la consulta
	 * @param entidad String que representa la entidad para validar
	 * @param nombre  String que representa el nombre del parametro general
	 * @return un objeto de tipo ConsecutivoDTO que contiene la informacion de los informativos filtrados
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ConsecutivoDTO obtenerConsecutivosPorPlanYEntidad(Long idPlan, String entidad, String nombre)
			throws SpddExceptions {
		return consecutivoMapper
				.consecutivoEntityToDTO(consecutivoServiceRepo.obtenerConsecutivos(idPlan, entidad, nombre));
	}

	/**
	 * Metodo que permite obtener Territorios Por Id Localidad
	 * @param idLocalidad String que contiene el id de la localidad para filtrar la informacion
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTerritoriosPorIdLocalidad(Long idLocalidad) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		// List<TerritorializacionDTO> listaTerritorializacionDTOs =
		// territorializacionMapper.territorializacionEntitiesToDTO(territorializacionServiceRepo.buscarPorLocalidad(localidad));
		List<TerritorializacionDTO> listaTerritorializacionDTOs = territorializacionMapper
				.territorializacionEntitiesToDTO(territorializacionServiceRepo.obtenerPorIdLocalidad(idLocalidad));

		TerritorializacionDTO flagUpz = new TerritorializacionDTO();
		TerritorializacionDTO flagUpr = new TerritorializacionDTO();
		flagUpz.setNombreUpz("Todas las Upz");
		flagUpz.setIdLsUpz(-2L);
		flagUpz.setIdLsUpr(-1L);
		flagUpr.setNombreUpr("Todas las Upr");
		flagUpr.setIdLsUpr(-2L);
		flagUpr.setIdLsUpz(-1L);
		listaTerritorializacionDTOs.add(flagUpz);
		listaTerritorializacionDTOs.add(flagUpr);
		respuesta.setLstObjectsDTO(new ArrayList<>(listaTerritorializacionDTOs));
		return respuesta;
	}
	
	/**
	 * Metodo que permite consultar todos los registros de territorializacion por medio del identificador de la localidad
	 * Nota: este metodo es diferente que el anterior ya que este no tiene las opciones de todos UPZ y todos UPR
	 * @param idLocalidad Long que representa el identificador de la localidad.
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTodosTerritorializacionPorIdLocalidad(Long idLocalidad) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<TerritorializacionDTO> listaTerritorializacionDTOs = territorializacionMapper
				.territorializacionEntitiesToDTO(territorializacionServiceRepo.obtenerPorIdLocalidad(idLocalidad));
		respuesta.setLstObjectsDTO(new ArrayList<>(listaTerritorializacionDTOs));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener Lineas de Inversion
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerLineasDeInversion() throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<LineaDeInversionDTO> lineas = lineaDeInversionMapper
				.lineaDeInversionEntitiesTODTO(lineaDeInversionServiceRepo.obtenerTodos());
		respuesta.setLstObjectsDTO(new ArrayList<>(lineas));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener un ParametroGeneral por el nombre
	 * @param nombre String que represneta el nombre del parametro general
	 * @return un objeto de tipo ParametroGeneralDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ParametroGeneralDTO consultarParametroGeneralPorNombre(String nombre) throws SpddExceptions {
		ParametroGeneral parametroGeneral = parametroGeneralServiceRepo.obtenerPorNombre(nombre);

		return parametroGeneral != null ? parametroGeneralMapper.parametroEntityToDTO(parametroGeneral)
				: new ParametroGeneralDTO();
	}

	/**
	 * Metodo que permite consultar Equipamiento por Nombre
	 * @param nombre String que represneta el nombre del parametro general
	 * @return un objeto de tipo EquipamientoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public EquipamientoDTO consultarEquipamentoPorNombre(String nombre) throws SpddExceptions {
		Equipamento equipamento = equipamientoServiceRepo.validarNombre(nombre);
		return equipamento != null ? equipamientoMapper.equipamientoEntityToDTO(equipamento) : new EquipamientoDTO();
	}

	/**
	 * Metodo que permite obtener los resultados de la ejecucion de una query de consulta
	 * @param strQuery String que representa la Query de consulta
	 * @return retorna un lista de maps donde la KEY es el nombre del campo y el VALUE el valor que tiene ese campo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<Map<String, Object>> ejecutarBuscarSql(String strQuery) throws SpddExceptions {
		List<Map<String, Object>> resultados = configCargueArchivoServiceRepo.ejecutarBuscarSql(strQuery);

		return resultados != null ? resultados : new ArrayList<Map<String, Object>>();
	}

	/**
	 * Metodo que permite consultar un BpPreguntaViablidad por filtros
	 * @param peticion objeto de tipo BpPreguntasViabilidadDTO con la informacion a filtrar
	 * @return un objeto de tipo GenericoDTO con la informacion obtenida
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarBpPreguntasViabilidadPorFiltro(BpPreguntasViabilidadDTO peticion)
			throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		if (peticion.getTamanioPagina() == null || peticion.getPagina() == null) {
			peticion.setPagina(0);
			peticion.setTamanioPagina(Integer.MAX_VALUE);
		}
		Pageable pageRequest = PageRequest.of(peticion.getPagina(), peticion.getTamanioPagina());
		FiltroDTO filtro = bpPreguntasViabilidadServiceRepo.filtrarPorCampo(peticion, pageRequest.getOffset(),
				pageRequest.getPageSize());
		Page<BpPreguntasViabilidad> listaPage = new PageImpl<>(
				(List<BpPreguntasViabilidad>) filtro.getResultadoConsulta(), pageRequest, filtro.getContador());

		List<BpPreguntasViabilidad> listaPreguntasOrdenadas = bpPreguntasViabilidadServiceRepo
				.obtenerTodosDisponiblesOrdenadosASC();
		if (listaPreguntasOrdenadas != null && !listaPreguntasOrdenadas.isEmpty()) {
			Long numeroConsecutivoSiguiente = listaPreguntasOrdenadas.get(listaPreguntasOrdenadas.size() - 1)
					.getIdPreguntaViab() + 1L;
			respuesta.setNumeroConsecutivo(numeroConsecutivoSiguiente);
		} else {
			respuesta.setNumeroConsecutivo(1L);
		}

		respuesta.setLstObjectsDTO(new ArrayList<>(
				bpPreguntasViabilidadMapper.bpPreguntasViabilidadEntitiesToDTO(listaPage.getContent())));
		respuesta.setTotal(listaPage.getTotalElements());
		return respuesta;
	}

	/**
	 * Metodo que permite consultar una pregunta de viabilidad por su llave de unicidad
	 * @param pregunta     String que representa la pregunta
	 * @return un objeto de tipo BpPreguntaViabilidad que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public BpPreguntasViabilidadDTO consultarBpPreguntasViabilidadPorPregunta(String pregunta) throws SpddExceptions {
		BpPreguntasViabilidad bpPreguntasViabilidad = bpPreguntasViabilidadServiceRepo.obtenerPorPregunta(pregunta);
		return bpPreguntasViabilidad != null
				? bpPreguntasViabilidadMapper.bpPreguntasViabilidadEntityToDTO(bpPreguntasViabilidad)
				: new BpPreguntasViabilidadDTO();
	}

	/**
	 * Metodo que permite consultar una pregunta de viabilidad por su identificador principal
	 * @param idPreguntaViab Long que representa el identificador principal de la pregunta de viabilidad
	 * @return un objeto de tipo BpPreguntaViabilidad que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public BpPreguntasViabilidadDTO consultarBpPreguntasViabilidadPorId(Long idPreguntaViab) throws SpddExceptions {
		BpPreguntasViabilidad bpPreguntasViabilidad = bpPreguntasViabilidadServiceRepo.obtener(idPreguntaViab);
		return bpPreguntasViabilidad != null
				? bpPreguntasViabilidadMapper.bpPreguntasViabilidadEntityToDTO(bpPreguntasViabilidad)
				: new BpPreguntasViabilidadDTO();
	}

	/**
	 * Metodo que perimte obtenet todas la entidades de BD
	 * @return un objeto GenericoDTO con todas las entidades
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTodasEntidades() throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<EntidadDTO> lista = entidadMapper.entidadEntitiesToDTO(entidadServiceRepo.obtenerTodos());
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener la información presupuestas asociada a un BpProyectoInversion
	 * @param codigoProyecto Long que representa el codigo del proyecto al cual esta relacionado la informacion presupuestal
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTodosInformacionPresupuestalPorCodigoBpProyectoInversion(Long codigoProyecto)
			throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<InformacionPresupuestalDTO> lista = informacionPresupuestalMapper
				.informacionPresupuestalEntitiesToDTO(informacionPresupuestalServiceRepo
						.obtenerTodosInformacionPresupuestasPorCodigoBpProyectoInversion(codigoProyecto));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que me permite consultar un Pdd por su identificador
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
	 * @return La informacion en caso de existir o el DTO con informacion vacia en caso contrario
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public PddDTO consultarPddPorId(Long idPlanDesarrollo) throws SpddExceptions {
		Pdd respuesta = pddServiceRepo.obtener(idPlanDesarrollo);
		return respuesta != null ? pddMapper.pddEntityToDTO(respuesta) : new PddDTO();
	}

	/**
	 * Metodo que permite consultar una configuracionNotificacion por merdio de la operacion origen y el modulo
	 * @param operacionOrigen String que representa la operacion origen
	 * @param moduloOrigen    String que representa el modulo origen
	 * @return un objeto de tipo ConfiguracionNotificacionDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ConfiguracionNotificacionDTO consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
			String operacionOrigen, String moduloOrigen) throws SpddExceptions {
		ConfiguracionNotificacion configuracionNotificacion = configuracionNotificacionServiceRepo
				.obtenerPorOperacionOrigenYModulo(operacionOrigen, moduloOrigen);

		return configuracionNotificacion != null
				? configuracionNotificacionMapper.configuracionNotificacionEntityToDTO(configuracionNotificacion)
				: new ConfiguracionNotificacionDTO();
	}

	/**
	 * Metodo que permite obtener Proyectos Inversion Usuario Por Usuario Y Entidad
	 * @param codigoUsuario String que representa al usuario para buscar en la base de datos
	 * @param codigoEntidad String que representa el codigo de la entidad con la cual filtrar
	 * @return una lista de tipo ProyectosInversionUsuarioDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<ProyectosInversionUsuarioDTO> obtenerProyectosInversionUsuarioPorUsuarioYEntidad(String codigoUsuario,
			String codigoEntidad) throws SpddExceptions {
		return proyectosInversionUsuarioMapper.proyectosInversionUsuarioEntitiesToDTO(
				proyectosInversionUsuarioServiceRepo.obtenerPorUsuarioYEntidad(codigoUsuario, codigoEntidad));
	}

	/**
	 * Metodo que permite obtener los consecutivo para los PDL
	 * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo del cual se quiere obtener los consecutivos
	 * @param nombre           String que representa el nombre de quien requiere el consecutivo, en este caso PDL
	 * @return un objeto de tipo ConsecutivoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ConsecutivoDTO consultarConsecutivoParaPDL(Long idPlanDesarrollo, String nombre) throws SpddExceptions {
		Consecutivo consecutivo = consecutivoServiceRepo.obtenerConsecutivoParaPDL(idPlanDesarrollo, nombre);

		return consecutivo != null ? consecutivoMapper.consecutivoEntityToDTO(consecutivo) : new ConsecutivoDTO();
	}

	/**
	 * Metodo que permite obtener una ReglaNegocioLs por medio de llave
	 * @param llave String que representa la llave por la cual se desea buscar
	 * @return un objeto de tipo ReglaNegocioLsDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ReglaNegocioLsDTO consultarReglaNegocioLsPorLlave(String llave) throws SpddExceptions {
		ReglaNegocioLs reglaNegocioLs = reglaNegocioLsServiceRepo.obtenerPorLlave(llave);

		return reglaNegocioLs != null ? reglaNegocioLsMapper.reglaNegocioLsEntityToDTO(reglaNegocioLs)
				: new ReglaNegocioLsDTO();
	}

	/**
	 * Metodo que permite obtener una ReglaNegocioLs por medio del valor o identificador del argumento de lista simple
	 * @param valor Long que representa el valor o identificador del argumento de lista simple
	 * @return un objeto de tipo ReglaNegocioLsDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ReglaNegocioLsDTO consultarReglaNegocioLsPorValor(Long valor) throws SpddExceptions {
		ReglaNegocioLs reglaNegocioLs = reglaNegocioLsServiceRepo.obtenerPorValor(valor);

		return reglaNegocioLs != null ? reglaNegocioLsMapper.reglaNegocioLsEntityToDTO(reglaNegocioLs)
				: new ReglaNegocioLsDTO();
	}

	/**
	 * Metodo que permite obtener los consecutivos de proyectos de inversión
	 * @param nombre String que representa el nombre del consecutivo
	 * @return un objeto de tipo consecutivoDTO con la información del consecutivo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public ConsecutivoDTO obtenerConsecutivoParaBp(String nombre) throws SpddExceptions {
		return consecutivoMapper.consecutivoEntityToDTO(consecutivoServiceRepo.obtenerConsecutivoParaBp(nombre));
	}

	/**
	 * Metodo que permite consultar todas las entidades con clasificación de alcadías Locales
	 * @param idArgumento Long que representa el idArgumento de la clasificación de alcadías locales
	 * @return un objeto de Tipo GenericoDTO con la lista de alcadía locales
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarAlcaldiasLocales(Long idArgumento) throws SpddExceptions {
		List<EntidadDTO> listaEntidadDTOs = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.consultarAlcaldiasLocales(idArgumento));
		GenericoDTO respuesta = new GenericoDTO();
		respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidadDTOs));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener todos los Componentes de Gestion de usuario por medio del identificador del componente (PddNivelAtributo)
	 * @param idComponente Long que representa el componente de gestion (PddNivelAtributo)
	 * @return un objeto de Tipo GenericoDTO con la información del consecutivo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTodosComponenteGestionUsuarioPorIdComponenteGestion(Long idComponente)
			throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<ComponenteGestionUsuarioDTO> lista = componenteGestionUsuarioMapper.componenteGestionUsuarioEntitiesToDTO(
				componenteGestionUsuarioServiceRepo.obtenerTodosPorIdComponenteGestion(idComponente));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener un equipamento por Id
	 * @param idEquipamento Long que representa el identificador del equipamento
	 * @return un objeto de Tipo EquipamientoDTO con la información del consecutivo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public EquipamientoDTO obtenerEquipamentoPorId(Long idEquipamento) throws SpddExceptions {
		return equipamientoMapper.equipamientoEntityToDTO(equipamientoServiceRepo.obtener(idEquipamento));
	}

	/**
	 * Metodo que permite obtener una lista de Equipamentos por sector y categoria
	 * @param categoria Long que representa la operacion validarSectorYCategoria
	 * @param sector    Long que representa que representa la operacion validarSectorYCategoria
	 * @return un objeto de Tipo GenericoDTO con la información del consecutivo
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerEquipamentosPorSectorYCategoria(Long categoria, Long sector) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<EquipamientoDTO> lista = equipamientoMapper.equipamientoEntitiesToDTO(
				equipamientoServiceRepo.obtenerEquipamentosPorSectorYCategoria(categoria, sector));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener Equipamiento Plan Desarrollo
	 * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerEquipamientoPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions{
		GenericoDTO respuesta = new GenericoDTO();
		List<EquipamientoDTO> lista = equipamientoMapper.equipamientoEntitiesToDTO(
				equipamientoServiceRepo.obtenerEquipamientoPlanDesarrollo(idPlanDesarrollo));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener una lista de entidades por equipamiento y planificacion
	 * @param idEquipamento   List Lista de equipamientos por id
	 * @param idPlanificacion Long que representa el id de la planificacion
	 * @return Una lista de entidades con todos los registros correspondientes
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerEntidadEquipamientoPlanificacion(List<Long> idEquipamento, Long idPlanificacion) throws SpddExceptions{
		GenericoDTO respuesta = new GenericoDTO();
		List<EntidadDTO> lista = entidadMapper.entidadEntitiesToDTO(
				equipamientoServiceRepo.obtenerEntidadEquipamientoPlanificacion(idEquipamento, idPlanificacion));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener una lista de entidades por equipamiento
	 * @param idEquipamento List Lista de equipamientos por id
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerEntidadPorIdEquipamiento(List<Long> idEquipamento) throws SpddExceptions{
		GenericoDTO respuesta = new GenericoDTO();
		List<EntidadDTO> lista = entidadMapper.entidadEntitiesToDTO(
				equipamientoServiceRepo.obtenerEntidadPorIdEquipamiento(idEquipamento));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener todos los registros en donde el "InformacionPresupuestal.codigoProyecto" no sea null,
	 * y filtrado por InformacionPresupuestal.codigoDistrital y InformacionPresupuestal.idPlanDesarrollo
	 * @param codigoEntidad    String que contiene el codigo de Entidad  para realizar la consulta
	 * @param idPlanDesarrollo Long que contiene el id del pdd para filtrar la consulta
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTodosInformacionPresupuestalPorCodigoDistritalIdPlanDesarrolloYCodigoProyectoNoNull(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<InformacionPresupuestalDTO> lista = informacionPresupuestalMapper.informacionPresupuestalEntitiesToDTO(
				informacionPresupuestalServiceRepo.obtenerTodosPorCodigoDistritalIdPlanDesarrolloYCodigoProyectoNoNull(codigoEntidad, idPlanDesarrollo));
				respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite consultar la BpPregViabilidadDirig por el identificador
	 * @param idPregDirig Long que represnta el identificador de la pregunta viabilidad dirigido
	 * @return un objeto de tipo BpPregViabilidadDirigDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public BpPregViabilidadDirigDTO consultarBpPregViabilidadDirigPorId(Long idPregDirig) throws SpddExceptions {
		BpPregViabilidadDirig bpPregViabilidadDirig = bpPregViabilidadDirigServiceRepo.obtener(idPregDirig);

		return bpPregViabilidadDirig != null
				? bpPregViabilidadDirigMapper.bpPregViabilidadDirigEntityToDTO(bpPregViabilidadDirig)
				: new BpPregViabilidadDirigDTO();
	}

	/**
	 * Metodo que permite consultar una pregunta de viabilidad por el texto de la pregunta y el idenficador del dirigido
	 * @param pregunta     String que representa la pregunta
	 * @param idLsDirigido Long que represnta el identificador de hacia quien va dirigido la pregunta
	 * @return un objeto de tipo BpPregViabilidadDirigDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public BpPregViabilidadDirigDTO consultarBpPregViabilidadDirigPorPreguntaYIdLsDirigido(String pregunta,
			Long idLsDirigido) throws SpddExceptions {
		BpPregViabilidadDirig bpPregViabilidadDirig = bpPregViabilidadDirigServiceRepo
				.obtenerPorPreguntaYIdLsDirigido(pregunta, idLsDirigido);

		return bpPregViabilidadDirig != null
				? bpPregViabilidadDirigMapper.bpPregViabilidadDirigEntityToDTO(bpPregViabilidadDirig)
				: new BpPregViabilidadDirigDTO();
	}

	/**
	 * Metodo que permite consultar una pregunta de viabilidad por la llave de unicidad
	 * @param idPreguntaViab Long que represneta el idenficador de la pregunta de viabilidad
	 * @param idLsDirigido   Long que represnta el identificador de hacia quien va dirigido la pregunta
	 * @return un objeto de tipo BpPregViabilidadDirigDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public BpPregViabilidadDirigDTO consultarBpPregViabilidadDirigPoridPreguntaYIdLsDirigido(Long idPreguntaViab,
			Long idLsDirigido) throws SpddExceptions {
		BpPregViabilidadDirig bpPregViabilidadDirig = bpPregViabilidadDirigServiceRepo
				.obtenerPoridPreguntaYIdLsDirigido(idPreguntaViab, idLsDirigido);

		return bpPregViabilidadDirig != null
				? bpPregViabilidadDirigMapper.bpPregViabilidadDirigEntityToDTO(bpPregViabilidadDirig)
				: new BpPregViabilidadDirigDTO();

	}

	/**
	 * Metodo que permite obtener todas las BpPregViabilidadDirig por medio de su identificador de pregunta de viabilidad
	 * @param idPreguntaViab Long que represneta el idenficador de la pregunta de viabilidad
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTodosBpPregViabilidadDirigPoridPregunta(Long idPreguntaViab) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<BpPregViabilidadDirigDTO> lista = bpPregViabilidadDirigMapper.bpPregViabilidadDirigEntitiesToDTO(
				bpPregViabilidadDirigServiceRepo.obtenerTodosPoridPregunta(idPreguntaViab));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}
	
	/**
	 * Metodo que permite obtener todas las BpPregViabilidadDirig por medio del identificador de la lista simple dirigido
	 * Nota: Este metodo devuelve un generico DTO con una lista de BpPregViabilidadDirigDTO. Existe otro
	 * metodo que devuelve un generico DTO con una lista de BpPreguntasViabilidadDTO. Este metodo se utiliza
	 * despues de 11/26/2020. se realiza el cambio por un control de cambios solititado (incidencia 18479)
	 * @param idLsDirigido Long que representa el identificador del argumento de lista simple
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTodosBpPregViabilidadDirigPorIdLsDirigido(Long idLsDirigido) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<BpPregViabilidadDirigDTO> lista = bpPregViabilidadDirigMapper.bpPregViabilidadDirigEntitiesToDTO(
				bpPregViabilidadDirigServiceRepo.obtenerTodosPorIdLsDirigido(idLsDirigido));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}
	

	/**
	 * Metodo que permite consultar las preguntas de viabilidad por el identificador del argumetno de lista simple
	 * Nota: Este metodo devuelve un generico DTO con una lista de BpPreguntasViabilidadDTO. Existe otro
	 * metodo que devuelve un generico DTO con una lista de BpPregViabilidadDirigDTO. Este metodo se utilizaba
	 * antes de 11/26/2020. se realiza el cambio por un control de cambios solititado (incidencia 18479)
	 * @param idLsDirigido Long que representa el identificador del argurmento de lista simple
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTodosBpPreguntasViabilidadPorIdLsDirigido(Long idLsDirigido) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<BpPreguntasViabilidadDTO> lista = bpPreguntasViabilidadMapper.bpPreguntasViabilidadEntitiesToDTO(
				bpPreguntasViabilidadServiceRepo.obtenerTodosPorIdLsDirigido(idLsDirigido));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}
	
	/**
	 * Metodo que permite obtener toda la info presupuestal por id pdd
	 * @param idPlanDesarrollo Long que contiene le id del plan de desarrollo para filtrar la consulta
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTodosInformacionPresupuestalPorIdPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<InformacionPresupuestalDTO> lista = informacionPresupuestalMapper.informacionPresupuestalEntitiesToDTO(
				informacionPresupuestalServiceRepo.obtenerInformacionPresupuestalPorPlanDesarrollo(idPlanDesarrollo));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}

	/**
	 * Metodo que permite obtener todas las entidadaes
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO consultarTodosEntidad() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.consultarTodos());
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		return genericoDTO;
	}
	
	/**
	 * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTodasEntidadDiferentesAIdLsClasificacion(Long idLsClasificacion) throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerTodasDiferentesAIdLsClasificacion(idLsClasificacion));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		genericoDTO.setTotal(new Long(tematicasDTO.size()));
		return genericoDTO;
	}

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades Distritales filtrada
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @param temaTransversal   List Lista de temas transversales
	 * @param idPdd             Long que representa el id del PDD
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerEntidadesDistritalesTemaTransversal(Long idLsClasificacion, List<Long> temaTransversal, Long idPdd) throws SpddExceptions{
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerEntidadesDistritalesTemaTransversal(idLsClasificacion, temaTransversal, idPdd));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		genericoDTO.setTotal(new Long(tematicasDTO.size()));
		return genericoDTO;
	}

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades Alcaldias filtrada
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @param temaTransversal   List Lista de temas transversales
	 * @param idPdd             Long que representa el id del PDD
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerEntidadesAlcaldiasTemaTransversal(Long idLsClasificacion, List<Long> temaTransversal, Long idPdd) throws SpddExceptions{
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerEntidadesAlcaldiasTemaTransversal(idLsClasificacion, temaTransversal, idPdd));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		genericoDTO.setTotal(new Long(tematicasDTO.size()));
		return genericoDTO;
	}

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades filtrada
	 * @param temaTransversal   List Lista de temas transversales
	 * @param idPdd             Long que representa el id del PDD
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTodasEntidadesTemaTransversal(List<Long> temaTransversal, Long idPdd) throws SpddExceptions{
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerTodasEntidadesTemaTransversal(temaTransversal, idPdd));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		genericoDTO.setTotal(new Long(tematicasDTO.size()));
		return genericoDTO;
	}

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades filtrada por Sector
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @param sector            String que representa el sector por el cual se quiere filtrar
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerEntidadesPorClasificacionSector(Long idLsClasificacion, String sector) throws SpddExceptions{
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerEntidadesPorClasificacionSector(idLsClasificacion, sector));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		genericoDTO.setTotal(new Long(tematicasDTO.size()));
		return genericoDTO;
	}

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades Distritales filtrada por Sector
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @param sector            String que representa el sector por el cual se quiere filtrar
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerEntidadesDistritalesPorClasificacionSector(Long idLsClasificacion, String sector) throws SpddExceptions{
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerEntidadesDistritalesPorClasificacionSector(idLsClasificacion, sector));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		genericoDTO.setTotal(new Long(tematicasDTO.size()));
		return genericoDTO;
	}

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades filtrada por Politica publica
	 * @param politicaPublica  List Lista de elementos de politica publica
	 * @param idPdd            Long que representa el id del PDD
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTodasEntidadesPorPoliticaPulicaIdPdd(List<Long> politicaPublica, Long idPdd) throws SpddExceptions{
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> policasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerTodasEntidadesPorPoliticaPulicaIdPdd(politicaPublica, idPdd));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(policasDTO));
		genericoDTO.setTotal(new Long(policasDTO.size()));
		return genericoDTO;
	}

	/**
	 * Metodo que se encarga de obtener todos los registros de las entidades iguales al idLsClasificacion
	 * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se quiere filtrar
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 */
	public GenericoDTO obtenerTodasEntidadIgualesAIdLsClasificacion(Long idLsClasificacion) {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerTodasEntidadIgualesAIdLsClasificacion(idLsClasificacion));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		genericoDTO.setTotal(new Long(tematicasDTO.size()));
		return genericoDTO;
	}
	
	/**
	 * Metodo que permite obtener todas las entidades relacionadas a las PotObra de ultimo nivel del Pot en estado pasado como parametro
	 * @param estado String que representa el estado del pot
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTodasEntidadRelacionadasAPotObraDeUltimoNivelDePotEnEstado(String estado) throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> tematicasDTO = entidadMapper
				.entidadEntitiesToDTO(entidadServiceRepo.obtenerTodasRelacionadasAPotObraDeUltimoNivelDePotEnEstado(estado));
		genericoDTO.setLstObjectsDTO(new ArrayList<>(tematicasDTO));
		genericoDTO.setTotal(new Long(tematicasDTO.size()));
		return genericoDTO;
	}
	
	/**
	 * Metodo que permite obtener todas las entidades que no tengan null los campos idLsClasificacion, idLsAsociacion, y idBancoProyecto
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTodosEntidadesNoNullIdBancoProyectoIdLsClasificacionIdLsAsociacion() throws SpddExceptions {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> consulta = entidadMapper.entidadEntitiesToDTO(
				entidadServiceRepo.obtenerTodosNoNullIdBancoProyectoIdLsClasificacionIdLsAsociacion()
				);
		genericoDTO.setLstObjectsDTO(new ArrayList<>(consulta));
		genericoDTO.setTotal(new Long(consulta.size()));
		return genericoDTO;
	}

	/**
	 * Metodo que permite consultar todas las entidades y las ordena de forma descendente
	 * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
	 */
	public GenericoDTO listarTodasLasEntidadesDesc() {
		GenericoDTO genericoDTO = new GenericoDTO();
		List<EntidadDTO> consulta = entidadMapper.entidadEntitiesToDTO(
				entidadServiceRepo.listarTodasLasEntidadesDesc()
				);
		genericoDTO.setLstObjectsDTO(new ArrayList<>(consulta));
		genericoDTO.setTotal(new Long(consulta.size()));
		return genericoDTO;
	}
	
	/**
	 * Metodo que permite obtener todos los identificadores de las UPR relacionadas a la localidad
	 * @param idLocalidad Long que representa el identificador de la localidad
	 * @return una lista de Longs que representa los identificadores de las UPR
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<Long> obtenerTodosIdLsUprPorIdLocalidad(Long idLocalidad) throws SpddExceptions {
		return territorializacionServiceRepo.obtenerTodosIdLsUprPorIdLocalidad(idLocalidad);
	}
	
	/**
	 * Metodo que permite obtener todos los identificadores de las UPZ relacionadas a la localidad
	 * @param idLocalidad Long que representa el identificador de la localidad
	 * @return una lista de Longs que representa los identificadores de las UPZ
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<Long> obtenerTodosIdLsUpzPorIdLocalidad(Long idLocalidad) throws SpddExceptions {
		return territorializacionServiceRepo.obtenerTodosIdLsUpzPorIdLocalidad(idLocalidad);
	}

	/**
	 * Metodo que consulta todas las planificaciones de alerta registradas
	 * @param idPlanDesarrollo Long contiene el identificador del pdd para filtrar la consulta
	 * @return una lista de tipo PaAfsPlanificacion que contiene la informacion filtrada
	 */
	public List<PaAfsPlanificacion> consultarTodasPlanificaciones(Long idPlanDesarrollo) {
		return iPaAfsPlanificacionServiceRepo.consultarTodosPlanificacionPorIdPlanDesarrollo(idPlanDesarrollo);
	}

	/**
	 * Metodo que permite validar funcionario por codigo entidad y mediante idLsfuncion
	 * @param codigoEntidad String que indica coigo de la entidad
	 * @param idLsFuncion   Long de Id de la funcion
	 * @return una lista de tipo FuncionarioClaveEntidadDTO que contiene la informacion filtrada
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public List<FuncionarioClaveEntidadDTO> validarFuncionariosPorEntidadYFuncion(String codigoEntidad, Long idLsFuncion) throws SpddExceptions {
		return funcionarioClaveEntidadMapper.funcionarioClaveEntidadEntitiesToDTO(funcionarioClaveEntidadServiceRepo
				.validarFuncionariosPorEntidadYFuncion(codigoEntidad, idLsFuncion));
	}

	/**
	 * Metodo que permite obtener todas las diferentes Id ls Clasificacion
	 * @param idClasificacion Long que representa el id de la clasificacion
	 * @param equipamientos	  List Lista que representa los equipamientos
	 * @param idPdd           Long que representa el id del PDD
	 * @return Una lista de Id ls Clasificacion con todos los registros correspondientes
	 */
	public GenericoDTO obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(Long idClasificacion, List<Long> equipamientos, Long idPdd){
		GenericoDTO respuestaDto = new GenericoDTO();
		List<EntidadDTO> lstEntidadDTOS = entidadMapper.entidadEntitiesToDTO(
				entidadServiceRepo.obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(idClasificacion,equipamientos,idPdd));
		respuestaDto.setLstObjectsDTO(new ArrayList<>(lstEntidadDTOS));
		respuestaDto.setTotal(new Long(lstEntidadDTOS.size()));

		return respuestaDto;
	}

	/**
	 * Metodo que permite obtener todas las iguales Id ls Clasificacion
	 * @param idClasificacion Long que representa el id de la clasificacion
	 * @param equipamientos	  List Lista que representa los equipamientos
	 * @param idPdd           Long que representa el id del PDD
	 * @return una lista de Id ls Clasificacion con todos los registros correspondientes
	 */
	public GenericoDTO obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(Long idClasificacion, List<Long> equipamientos, Long idPdd){
		GenericoDTO  respuestaDTO = new GenericoDTO();
		List<EntidadDTO> entidadList = entidadMapper.entidadEntitiesToDTO(
				entidadServiceRepo.obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(idClasificacion,equipamientos,idPdd));
		respuestaDTO.setLstObjectsDTO(new ArrayList<>(entidadList));
		respuestaDTO.setTotal(new Long(entidadList.size()));
		return respuestaDTO;
	}


	/**
	 * Método que consulta la configuración de notificación por su ID
	 *
	 * @param idConfigNotificacion ID configuracion de notificacion a filtrar
	 * @return resultado obtenido
	 * @throws SpddExceptions excepcion general
	 */
	public ConfiguracionNotificacionDTO consultarConfiguracionNotificacionPorId(Long idConfigNotificacion) throws SpddExceptions{
		return configuracionNotificacionMapper.configuracionNotificacionEntityToDTO(
				configuracionNotificacionServiceRepo.obtener(idConfigNotificacion));
	}



	/**
	 * Metodo que permite obtener el ID_LS_ETNICO de condicion poblacional por id poblacion
	 *
	 * @param idPoblacion     Long que representa el identificador del proyecto de inversion poblacion asociado
	 * @param idProyInversion lista de tipo Long que representa el identificador del proyecto inversion
	 * @return un objeto de tipo GenericoDTO con la información correspondiente
	 * @throws SpddExceptions excepcion general de Segplan
	 */
	public GenericoDTO obtenerTodosArgumentoCondicionPoblacionalPorIdLsEtarioYProyectos(List<Long> idPoblacion, List<Long> idProyInversion) throws SpddExceptions {
		GenericoDTO respuesta = new GenericoDTO();
		List<ArgumentoListaSimpleDTO> lista = argumentoListaSimpleMapper.argumentoListaSimpleEntitiesToDTO(
				argumentoListaSimpleServiceRepo.obtenerTodosArgumentoCondicionPoblacionalPorIdLsEtarioYProyectos(idPoblacion, idProyInversion));
		respuesta.setLstObjectsDTO(new ArrayList<>(lista));
		return respuesta;
	}
}
