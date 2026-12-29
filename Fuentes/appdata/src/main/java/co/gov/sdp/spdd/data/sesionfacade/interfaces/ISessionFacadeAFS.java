package co.gov.sdp.spdd.data.sesionfacade.interfaces;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpPregViabilidadDirigDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.ProyectoInversion;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanificacion;
import co.gov.sdp.spdd.data.utils.CampoSP;
import org.springframework.dao.DataAccessException;

import java.util.List;
import java.util.Map;

/**
 * Interface del SessionFacade del modulo AFS que permite la comunicacion entre appdata y appcore
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
public interface ISessionFacadeAFS {

    /* CONSULTAS */

    /**
     * Metodo que permite buscar por Identificador Ls Pot Obra y Identificador Ls Pot Instrumento
     *
     * @param potProyectoInstrumentoDTO objeto de tipo PotProyectoInstrumentoDTO que contiene la informacion para
     *                                  filtrar.
     * @return un objeto de tipo PotProyectoInstrumentoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotProyectoInstrumentoDTO buscarPorIdLsPotObraYIdLsPotInstrumento(
            PotProyectoInstrumentoDTO potProyectoInstrumentoDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Archivo Info Presupuestal
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO obtenerArchivoInfoPresupuestal(Long id);

    /**
     * Metodo que permite buscar Identificador Lista Simple Argumento
     *
     * @param peticion Objeto de tipo ArgumentoListaSimpleDTO que contiene la informacion a filtrar
     * @return un objeto de tipo ArgumentoListaSimpleDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ArgumentoListaSimpleDTO buscarIdListaSimpleArgumento(ArgumentoListaSimpleDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite buscar Identificador Ls Modulo y Identificador Ls Tema
     *
     * @param configuracionCargueArchivoDTO Objeto de tipo ConfiguracionCargueArchivoDTO que contiene la informacion a
     *                                      filtrar
     * @return un objeto de tipo ConfiguracionCargueArchivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ConfiguracionCargueArchivoDTO buscarIdLsModuloYIdLsTema(
            ConfiguracionCargueArchivoDTO configuracionCargueArchivoDTO) throws SpddExceptions;

    /**
     * Metodo que permite buscar por Ls Vereda y Ls Upr
     *
     * @param territorializacionDTO Objeto de tipo TerritorializacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo ConfiguracionCargueArchivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public TerritorializacionDTO buscarPorLsVeredaYLsUpr(TerritorializacionDTO territorializacionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite buscar por Ls Barrio y Ls Upz y Ls Localidad
     *
     * @param territorializacionDTO Objeto de tipo TerritorializacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo TerritorializacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public TerritorializacionDTO buscarPorLsBarrioYLsUpzYLsLocalidad(TerritorializacionDTO territorializacionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite buscar Sector y Categoria
     *
     * @param sector    Long que representa el sector por el cual se quiere filtrar
     * @param categoria Long que representa la categoria
     * @return un objeto de tipo EquipamientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EquipamientoDTO buscarSectorYCategoria(Long sector, Long categoria) throws SpddExceptions;

    /**
     * Metodo que permite buscar Linea Inversion por Concepto y Sector
     *
     * @param concepto String que representa el concepto
     * @param sector   Long que representa el sector por el cual se quiere filtrar
     * @return un objeto de tipo LineaDeInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public LineaDeInversionDTO buscarLineaInversionPorConceptoYSector(String concepto, Long sector)
            throws SpddExceptions;

    /**
     * Metodo que permite buscar Unidad Medida y Verbo
     *
     * @param unidadMedida Long que representa unidad de medida
     * @param verbo        Long que representa el idLsVerbo
     * @return un objeto de tipo EstructuraMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EstructuraMetaDTO buscarUnidadMedidaYVerbo(Long unidadMedida, Long verbo) throws SpddExceptions;

    /**
     * Metodo que permite buscar Codigo y Nombre
     *
     * @param codigo long que contiene el codigo del proyecto
     * @param nombre String que representa el nombre
     * @return un objeto de tipo ComponenteGastoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ComponenteGastoDTO buscarCodigoYNombre(Long codigo, String nombre) throws SpddExceptions;

    /**
     * Metodo que permite consultar Archivo Procesado por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ArchivoProcesadoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ArchivoProcesadoDTO consultarArchivoProcesadoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Archivo Procesado por Filtro
     *
     * @param archivoProcesadoDTO objeto de tipo ArchivoProcesadoDTO que contiene el archivo procesado
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions      excepcion general de Segplan
     * @throws DataAccessException excepcion acceso a datos
     */
    public GenericoDTO consultarArchivoProcesadoPorFiltro(ArchivoProcesadoDTO archivoProcesadoDTO)
            throws SpddExceptions, DataAccessException;

    /**
     * Metodo que permite consultar Config Cargue Archivo Procesado
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ConfiguracionCargueArchivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ConfiguracionCargueArchivoDTO consultarConfigCargueArchivoProcesado(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Argumento Lista Simple por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ArgumentoListaSimpleDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ArgumentoListaSimpleDTO consultarArgumentoListaSimplePorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para consultar o buscar los ArgumentosListaSimple que
     * representa las tematicas que estan relacionadas con un plan de desarrollo
     *
     * @param idPlan Long que representa el identificador del plan de desarrollo del cual se necesitan las tematicas
     * @return una lista de ArgumentoListaSimple que representa la lista de tematicas correspondiente al plan de
     * desarrollo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarArgumentoPorIdPdd(Long idPlan) throws SpddExceptions;

    /**
     * Metodo que permite consultar Banco de Proyecto por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo BancoDeProyectoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BancoDeProyectoDTO consultarBancoDeProyectoporId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Buzon Notificaciones por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo BuzonNotificacionesDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BuzonNotificacionesDTO consultarBuzonNotificacionesPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Buzon Notificaciones por Filtro
     *
     * @param peticion objeto de tipo BuzonNotificacionesDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBuzonNotificacionesPorFiltro(BuzonNotificacionesDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Componente Gasto por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ComponenteGastoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ComponenteGastoDTO consultarComponenteGastoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Componente Gestion Usuario por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ComponenteGestionUsuarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ComponenteGestionUsuarioDTO consultarComponenteGestionUsuarioPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Consecutivo por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ConsecutivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ConsecutivoDTO consultarConsecutivoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Consecutivo por Filtro
     *
     * @param peticion Objeto de tipo ConsecutivoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarConsecutivoPorFiltro(ConsecutivoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Entidad
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo EntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EntidadDTO consultarEntidad(String id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Equipamiento
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo EquipamientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EquipamientoDTO consultarEquipamiento(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Equipamiento por Filtro
     *
     * @param equipamientoDTO objeto de tipo EquipamientoDTO que contiene el archivo procesado
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarEquipamientoPorFiltro(EquipamientoDTO equipamientoDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Estado Servicio
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo EstadoServicioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EstadoServicioDTO consultarEstadoServicio(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Estado Servicio por Filtro
     *
     * @param peticion Objeto de tipo EstadoServicioDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarEstadoServicioPorFiltro(EstadoServicioDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Estructura Meta
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo EstructuraMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EstructuraMetaDTO consultarEstructuraMeta(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Estructura Meta por Filtro
     *
     * @param estructuraMetaDTO objeto de tipo EstructuraMetaDTO que contiene el archivo procesado
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarEstructuraMetaPorFiltro(EstructuraMetaDTO estructuraMetaDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Funcionario Clave Entidad
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo FuncionarioClaveEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public FuncionarioClaveEntidadDTO consultarFuncionarioClaveEntidad(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Funcionario Clave ENtidad por Filtro
     *
     * @param peticion objeto de tipo FuncionarioClaveEntidadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarFuncionarioClaveEntidadPorFiltro(FuncionarioClaveEntidadDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Informacion Presupuestal por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo InformacionPresupuestalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public InformacionPresupuestalDTO consultarInformacionPresupuestalPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Informacion Presupuestal por Filtro
     *
     * @param peticion objeto de tipo InformacionPresupuestalDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarInformacionPresupuestalPorFiltro(InformacionPresupuestalDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Linea de Inversion por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo LineaDeInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public LineaDeInversionDTO consultarLineaDeInversionPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Linea de Inversion por Filtro
     *
     * @param peticion objeto de tipo LineaDeInversionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarLineaDeInversionPorFiltro(LineaDeInversionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Lista Compuesta por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ListaCompuestaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ListaCompuestaDTO consultarListaCompuestaPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Lista Compuesta por Filtro
     *
     * @param peticion objeto de tipo ListaCompuestaDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarListaCompuestaPorFiltro(ListaCompuestaDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Lista Simple por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ListaSimpleDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ListaSimpleDTO consultarListaSimplePorID(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Parametro General por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo ParametroGeneralDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ParametroGeneralDTO consultarParametroGeneralPorId(String id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pot Proyecto Instrumento por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo PotProyectoInstrumentoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotProyectoInstrumentoDTO consultarPotProyectoInstrumentoPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pot Proyecto Instumento por Filtro
     *
     * @param peticion Objeto de tipo PotProyectoInstrumentoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPotProyectoInstrumentoPorFiltro(PotProyectoInstrumentoDTO peticion)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Pot Instumento
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPotInstrumento() throws SpddExceptions;

    /**
     * Metodo que permite consultar Pot Obra
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPotObra() throws SpddExceptions;

    /**
     * Metodo que permite consultar Pdd
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPdd() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appData y appCore para obtener un proyecto de inversion por medio de
     * su identificador
     *
     * @param id Long que representa el identificador del proyecto de inversion
     * @return un objeto de tipo ProyectoInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ProyectoInversionDTO consultarProyectoInversionPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Proyectos Inversion Usuario por Identificador
     *
     * @param usuario String que contiene informacion del usuario
     * @return una lista de tipo ProyectosInversionUsuarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<ProyectosInversionUsuarioDTO> consultarProyectosInversionUsuarioPorId(String usuario)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar Territorializacion por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo TerritorializacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public TerritorializacionDTO consultarTerritorializacionPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Territorializacion por Ls Vereda y Ls Upr
     *
     * @param territorializacionDTO objeto DTO de tipo TerritorializacionDTO que contiene la informacion para filtrar
     * @return un objeto de tipo TerritorializacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public TerritorializacionDTO consultarTerritorializacionPorLsVeredaYLsUpr(
            TerritorializacionDTO territorializacionDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Territorializacion por Ls Barrio y Ls Upz y Ls Localidad
     *
     * @param territorializacionDTO objeto DTO de tipo TerritorializacionDTO que contiene la informacion para filtrar
     * @return un objeto de tipo erritorializacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public TerritorializacionDTO consultarTerritorializacionPorLsBarrioYLsUpzYLsLocalidad(
            TerritorializacionDTO territorializacionDTO) throws SpddExceptions;

    /**
     * Metodo que permite consultar Usuario Entidad por Identificador
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo UsuarioEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public UsuarioEntidadDTO consultarUsuarioEntidadPorId(Long id) throws SpddExceptions;

    /**
     * Metodo que permite consultar Archivo Procesado Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarArchivoProcesadoTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Argumento Lista Simple Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarArgumentoListaSimpleTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Argumento Lista Simple por Filtro
     *
     * @param peticion Objeto de tipo ArgumentoListaSimpleDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarArgumentoListaSimplePorFiltro(ArgumentoListaSimpleDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Bancho de proyectos Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBancoDeProyectosTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Buzon Notificaciones Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBuzonNotificacionesTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Componente Gasto Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarComponenteGastoTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Componente Gasto por Filtro
     *
     * @param peticion Objeto de tipo ComponenteGastoDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarComponenteGastoPorFiltro(ComponenteGastoDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Componente Gestion Usuario Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarComponenteGestionUsuarioTodos() throws SpddExceptions;

    /**
     * Metodo que permite cosnultar Consecutivo Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarConsecutivoTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Entidad Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarEntidadTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Equipamiento Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarEquipamientoTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Estado Servicio Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarEstadoServicioTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Estructura Meta Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarEstructuraMetaTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Funcionario Clave Entidad Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarFuncionarioClaveEntidadTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar informacion Presupuestal Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarInformacionPresupuestalTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Linea De Inversion Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarLineaDeInversionTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Lista Compuesta Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarListaCompuestaTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Listas Simple Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarListaSimpleTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Listas Simple por Filtro
     *
     * @param peticion DTO con los filtros a realizar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarListaSimplePorFiltro(ListaSimpleDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Parametro General Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarParametroGeneralTodos() throws SpddExceptions;

    /**
     * Metodo que permite Consultar Parametro General por Filtro
     *
     * @param peticion Objeto de tipo ParametroGeneralDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarParametroGeneralPorFiltro(ParametroGeneralDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Pot Proyecto Instrumento Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarPotProyectoInstrumentoTodos() throws SpddExceptions;

    /**
     * Metodo que perminte Consultar Proyecto Inversion Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarProyectoInversionTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Proyecto Inversion Usuario Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarProyectoInversionUsuarioTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Territorializacion Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTerritorializacionTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Territorializacion por Filtro
     *
     * @param peticion Objeto de tipo TerritorializacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTerritorializacionPorFiltro(TerritorializacionDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Usuario Entidad Todos
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarUsuarioEntidadTodos() throws SpddExceptions;

    /**
     * Metodo que permite consultar Usuario Entidad por Filtro
     *
     * @param peticion Objeto de tipo UsuarioEntidadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarUsuarioEntidadPorFiltro(UsuarioEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Usuarios Clave por Filtro
     *
     * @param peticion Objeto de tipo FuncionarioClaveEntidadDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarUsuariosClavePorFiltro(FuncionarioClaveEntidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar Configuracion Notificacion por Filtro
     *
     * @param peticion Objeto de tipo ConfiguracionNotificacionDTO que contiene la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarConfiguracionNotificacionPorFiltro(ConfiguracionNotificacionDTO peticion)
            throws SpddExceptions;

    /* Consultas personalizadas */

    /**
     * Metodo que permite notificaciones por Usuario
     *
     * @param buzonNotificacionesDTO Objeto de tipo BuzonNotificacionesDTO que contiene la informacion a filtrar
     * @return un objeto de tipo Long con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public Long notificacionesPorUsuario(BuzonNotificacionesDTO buzonNotificacionesDTO) throws SpddExceptions;

    /**
     * Metodo que permite obener Argumento por Lista
     *
     * @param id Long que representa el identificador
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerArgumentoPorLista(Long id) throws SpddExceptions;

    /**
     * Metodo que permite obtener Argumento por Nombre
     *
     * @param nombre String que representa el argumento por nombre
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerArgumentoPorNombre(String nombre) throws SpddExceptions;

    /**
     * Metodo que permite obtener Argumento Sin Poai
     *
     * @param nombre String que representa el argumento por nombre
     * @param llave  String que representa el argumento por llave
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerArgumentoSinPoai(String nombre, String llave) throws SpddExceptions;

    /**
     * Metodo que permite obtener Funcionario por Entidad
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerFuncionarioPorEntidad(String codigoEntidad) throws SpddExceptions;

    /* CONSULTAS PERSONALIZADAS */

    /**
     * Metodo que permite obtener Buzon por Usuario
     *
     * @param usuario String que contiene informacion del usuario
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerBuzonPorUsuario(String usuario) throws SpddExceptions;

    /**
     * Metodo que permite proyecto Inversion Obtener Disponibles
     *
     * @return una lista de tipo ProyectoInversion con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<ProyectoInversion> proyectoInversionObtenerDisponibles() throws SpddExceptions;

    /**
     * Metodo que permite Pdd Nivel Atributo Obtener Libres
     * @return
     * @throws SpddExceptions
     * @param idPlanDesarrollo
     */
    /**
     * Metodo que permite Pdd Nivel Atributo Obtener Libres
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO pddNivelAtributoObtenerLibres(Long idPlanDesarrollo) throws SpddExceptions;

    /* REGISTRO */

    /**
     * Metodo que permite guardar Archivo Procesado
     *
     * @param archivoProcesadoDTO objeto de tipo ArchivoProcesadoDTO que contiene el archivo procesado
     * @return un objeto de tipo ArchivoProcesadoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ArchivoProcesadoDTO guardarArchivoProcesado(ArchivoProcesadoDTO archivoProcesadoDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Argumento Lista Simple
     *
     * @param argumentoListaSimpleDTO objeto el cual se convertira en entidad para guardar
     * @return un objeto de tipo ArgumentoListaSimpleDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ArgumentoListaSimpleDTO guardarArgumentoListaSimple(ArgumentoListaSimpleDTO argumentoListaSimpleDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar Bancho de Proyecto
     *
     * @param bancoDeProyectoDTO objeto de tipo BancoDeProyectoDTO que contiene el archivo procesado
     * @return un objeto de tipo BancoDeProyectoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BancoDeProyectoDTO guardarBancoDeProyecto(BancoDeProyectoDTO bancoDeProyectoDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Buzon Notificaciones
     *
     * @param buzonNotificacionesDTO objeto de tipo BuzonNotificacionesDTO que contiene el archivo procesado
     * @return un objeto de tipo BuzonNotificacionesDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BuzonNotificacionesDTO guardarBuzonNotificaciones(BuzonNotificacionesDTO buzonNotificacionesDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar Componente Gasto
     *
     * @param componenteGastoDTO objeto de tipo ComponenteGastoDTO que contiene el archivo procesado
     * @return un objeto de tipo ComponenteGastoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ComponenteGastoDTO guardarComponenteGasto(ComponenteGastoDTO componenteGastoDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Componente Gestion Usuario
     *
     * @param componenteGestionUsuarioDTO objeto de tipo ComponenteGestionUsuarioDTO que contiene el archivo procesado
     * @return un objeto de tipo ComponenteGestionUsuarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ComponenteGestionUsuarioDTO guardarComponenteGestionusuario(
            ComponenteGestionUsuarioDTO componenteGestionUsuarioDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Consecutivo
     *
     * @param consecutivoDTO objeto de tipo ConsecutivoDTO que contiene el archivo procesado
     * @return un objeto de tipo ConsecutivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ConsecutivoDTO guardarConsecutivo(ConsecutivoDTO consecutivoDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Entidad
     *
     * @param entidadDTO objeto de tipo EntidadDTO que contiene el archivo procesado
     * @return un objeto de tipo EntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EntidadDTO guardarEntidad(EntidadDTO entidadDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Equipamiento
     *
     * @param equipamientoDTO objeto de tipo EquipamientoDTO que contiene el archivo procesado
     * @return un objeto de tipo EquipamientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EquipamientoDTO guardarEquipamiento(EquipamientoDTO equipamientoDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Estado Servicio
     *
     * @param estadoServicioDTO objeto de tipo EstadoServicioDTO que contiene el archivo procesado
     * @return un objeto de tipo EstadoServicioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EstadoServicioDTO guardarEstadoServicio(EstadoServicioDTO estadoServicioDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Estructura Meta
     *
     * @param estructuraMetaDTO objeto de tipo EstructuraMetaDTO que contiene el archivo procesado
     * @return un objeto de tipo EstructuraMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EstructuraMetaDTO guardarEstructuraMeta(EstructuraMetaDTO estructuraMetaDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Funcionario Clave Entidad
     *
     * @param funcionarioClaveEntidadDTO objeto de tipo FuncionarioClaveEntidadDTO que contiene la informacion
     *                                   solicitada
     * @return un objeto de tipo FuncionarioClaveEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public FuncionarioClaveEntidadDTO guardarFuncionarioClaveEntidad(
            FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Informacion Presupuestal
     *
     * @param informacionPresupuestalDTO objeto de tipo InformacionPresupuestalDTO que contiene el archivo procesado
     * @return un objeto de tipo InformacionPresupuestalDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public InformacionPresupuestalDTO guardarInformacionPresupuestal(
            InformacionPresupuestalDTO informacionPresupuestalDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Linea de Inversion
     *
     * @param lineaDeInversionDTO objeto de tipo LineaDeInversionDTO que contiene el archivo procesado
     * @return un objeto de tipo LineaDeInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public LineaDeInversionDTO guardarLineaDeInversion(LineaDeInversionDTO lineaDeInversionDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Lista Compuesta
     *
     * @param listaCompuestaDTO objeto de tipo ListaCompuestaDTO que contiene el archivo procesado
     * @return un objeto de tipo ListaCompuestaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ListaCompuestaDTO guardarListaCompuesta(ListaCompuestaDTO listaCompuestaDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Lista Simple
     *
     * @param listaSimpleDTO objeto de tipo ListaSimpleDTO que contiene el archivo procesado
     * @return un objeto de tipo ListaSimpleDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ListaSimpleDTO guardarListaSimple(ListaSimpleDTO listaSimpleDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Parametro General
     *
     * @param parametroGeneralDTO objeto DTO de tipo parametroGeneralDTO que contiene la informacion para filtrar
     * @return un objeto de tipo ParametroGeneralDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ParametroGeneralDTO guardarParametroGeneral(ParametroGeneralDTO parametroGeneralDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Pot Proyecto Instrumento
     *
     * @param potProyectoInstrumentoDTO objeto de tipo PotProyectoInstrumentoDTO que contiene la informacion para
     *                                  filtrar
     * @return un objeto de tipo PotProyectoInstrumentoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotProyectoInstrumentoDTO guardarPotProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar Proyecto Inversion
     *
     * @param proyectoInversionDTO objeto de tipo ProyectoInversionDTO que contiene el archivo procesado
     * @return un objeto de tipo ProyectoInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ProyectoInversionDTO guardarProyectoInversion(ProyectoInversionDTO proyectoInversionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar Proyectos Inversion Usuario
     *
     * @param proyectosInversionUsuarioDTO objeto de tipo ProyectosInversionUsuarioDTO que contiene el archivo procesado
     * @return un objeto de tipo ProyectosInversionUsuarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ProyectosInversionUsuarioDTO guardarProyectosInversionUsuario(
            ProyectosInversionUsuarioDTO proyectosInversionUsuarioDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Territorializacion
     *
     * @param territorializacionDTO objeto DTO de tipo TerritorializacionDTO que contiene la informacion para filtrar
     * @return un objeto de tipo TerritorializacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public TerritorializacionDTO guardarTerritorializacion(TerritorializacionDTO territorializacionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite guardar Usuario Entidad
     *
     * @param usuarioEntidadDTO objeto de tipo UsuarioEntidadDTO que contiene el archivo procesado
     * @return un objeto de tipo UsuarioEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public UsuarioEntidadDTO guardarUsuarioEntidad(UsuarioEntidadDTO usuarioEntidadDTO) throws SpddExceptions;

    /* ELIMINAR */

    /**
     * Metodo que permite eliminar Componente Gestion Usuario
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarComponenteGestionUsuario(Long id) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Informacion Presupuestal
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarInformacionPresupuestal(Long id) throws SpddExceptions;

    /**
     * Metodo que permite eliminar Proyecto Inversion Usuario
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarProyectoInversionUsuario(Long id) throws SpddExceptions;

    /**
     * Metodo que permite modificar Proyecto Instrumento
     *
     * @param potProyectoInstrumentoDTO objeto de tipo PotProyectoInstrumentoDTO que contiene la informacion para
     *                                  filtrar.
     * @return un objeto de tipo PotProyectoInstrumentoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PotProyectoInstrumentoDTO modificarProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Territorializacion
     *
     * @param territorializacionDTO objeto DTO de tipo TerritorializacionDTO que contiene la informacion para filtrar
     * @return un objeto de tipo TerritorializacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public TerritorializacionDTO modificarTerritorializacion(TerritorializacionDTO territorializacionDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite modificar Equipamiento
     *
     * @param equipamientoDTO objeto de tipo EquipamientoDTO que contiene el archivo procesado
     * @return un objeto de tipo EquipamientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EquipamientoDTO modificarEquipamiento(EquipamientoDTO equipamientoDTO) throws SpddExceptions;

    /**
     * Metodo que permite modificar Componente Gasto
     *
     * @param componenteGastoDTO objeto de tipo ComponenteGastoDTO que contiene el archivo procesado
     * @return un objeto de tipo ComponenteGastoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ComponenteGastoDTO modificarComponenteGasto(ComponenteGastoDTO componenteGastoDTO) throws SpddExceptions;

    /**
     * Metodo que permite guardar Sql
     *
     * @param strQuery String que contiene el sql a guardar
     * @return un objeto de tipo int con la informacion correspondiente
     * @throws SpddExceptions      excepcion general de Segplan
     * @throws DataAccessException excepcion acceso a datos
     */
    public int guardarSql(String strQuery) throws SpddExceptions, DataAccessException;

    /**
     * Metodo que permite buscar Sql
     *
     * @param strQuery String que contiene el sql a guardar
     * @return un objeto de tipo int con la informacion correspondiente
     * @throws SpddExceptions      excepcion general de Segplan
     * @throws DataAccessException excepcion acceso a datos
     */
    public int buscarSql(String strQuery) throws SpddExceptions, DataAccessException;

    /**
     * Metodo que permite modificar Linea de Inversion
     *
     * @param lineaDeInversionDTO objeto de tipo LineaDeInversionDTO que contiene el archivo procesado
     * @return un objeto de tipo LineaDeInversionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public LineaDeInversionDTO modificarLineaDeInversion(LineaDeInversionDTO lineaDeInversionDTO) throws SpddExceptions;

    /**
     * Metodo que permite modificar Estructura Meta
     *
     * @param estructuraMetaDTO objeto de tipo EstructuraMetaDTO que contiene el archivo procesado
     * @return un objeto de tipo EstructuraMetaDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EstructuraMetaDTO modificarEstructuraMeta(EstructuraMetaDTO estructuraMetaDTO) throws SpddExceptions;

    /**
     * Metodo que permite buscar por Sector Linea
     *
     * @param sector String que contiene el sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO buscarPorSectorLinea(String sector) throws SpddExceptions;

    /**
     * Metodo que permite buscar por Localidad Territorializacion
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO buscarPorLocalidadTerritorializacion() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener el
     * argumento de lista simple por el campo de resultado
     *
     * @param resultado string que corresponde al valor por el cual se piensa buscar
     * @return un objeto de tipo ArgumentoistaSimple con la informacion
     *         correspondiente
     */
//	public ArgumentoListaSimpleDTO consultarArgumentoListaSimplePorResultadoYNombreListaSimple(String resultado, String nombreListaSimple)
//			throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre appdata y appcore para obtener el
     * argumento de lista simple por el campo argumento y el identificador de lista
     * simple
     *
     * @param argumento         string que corresponde al valor por el cual se
     *                          piensa buscar
     * @param nombreListaSimple String que representa el nombre de la lista simple
     * @return un objeto de tipo ArgumentoistaSimple con la informacion
     *         correspondiente
     */
//	public ArgumentoListaSimpleDTO consultarArgumentoListaSimplePorArgumentoYNombreListaSimple(String argumento,
//			String nombreListaSimple) throws SpddExceptions;

    /**
     * Metodo que permite validar Funcionario por Entidad y Funcion
     *
     * @param codigoEntidad String que representa el codigo de la entidad
     * @param idLsFuncion   Long del Identificador de la funcion
     * @return un objeto de tipo FuncionarioClaveEntidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public FuncionarioClaveEntidadDTO validarFuncionarioPorEntidadYFuncion(String codigoEntidad, Long idLsFuncion)
            throws SpddExceptions;

    /**
     * Metodo que permite leer Informativos
     *
     * @param idNotificacion Long que contiene el id de la notificacion
     * @return un objeto de tipo BuzonNotificacionesDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BuzonNotificacionesDTO leerInformativos(Long idNotificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Consecutivos por Plan y Entidad
     *
     * @param idPlan  Long que representa el identificado del plan de desarrollo
     * @param entidad String que representa la entidad para validar
     * @param nombre  String que representa el argumento por nombre
     * @return un objeto de tipo ConsecutivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ConsecutivoDTO obtenerConsecutivosPorPlanYEntidad(Long idPlan, String entidad, String nombre)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Terriotorios por Identificador Localidad
     *
     * @param idLocalidad Long que representa el identificador de la localidad
     * @return un objeto de tipo ConsecutivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTerritoriosPorIdLocalidad(Long idLocalidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener Lineas Inversion
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerLineasInversion() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener un ParametroGeneral por el nombre
     *
     * @param nombre String que representa el nombre del parametro general
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ParametroGeneralDTO consultarParametroGeneralPorNombre(String nombre) throws SpddExceptions;

    /**
     * Metodo que permite consultar Equipamento por Nombre
     *
     * @param nombre String que representa el nombre del parametro general
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EquipamientoDTO consultarEquipamentoPorNombre(String nombre) throws SpddExceptions;

    /**
     * Metodo que permite obtener los resultados de la ejecucion de una query de consulta
     *
     * @param strQuery String que representa la Query de consulta
     * @return retorna un lista de maps donde la KEY es el nombre del campo y el VALUE el valor que tiene ese campo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Map<String, Object>> ejecutarBuscarSql(String strQuery) throws SpddExceptions;

    /**
     * Metodo que permite eliminar un archivo procesado por su identificador
     *
     * @param idArchivo Long que presenta el identificador del archivo procesado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarArchivoProcesado(Long idArchivo) throws SpddExceptions;

    /**
     * Metodo que permite consultar Bp Preguntas Viablilidad
     *
     * @param peticion objeto de tipo BpPreguntasViabilidadDTO con la informacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarBpPreguntasViabilidad(BpPreguntasViabilidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite consultar una pregunta de viabilidad por su llave de unicidad
     *
     * @param pregunta String que representa la pregunta
     * @return un objeto de tipo BpPreguntasViabilidadDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPreguntasViabilidadDTO consultarBpPreguntasViabilidadPorPregunta(String pregunta) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para guardar un BpPreguntaViablidad en la BD
     *
     * @param bpPreguntasViabilidadDTO objeto de tipo BpPreguntasViabilidadDTO con la informacion a guardar
     * @return un objeto de tipo BpPreguntasViabilidadDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPreguntasViabilidadDTO registrarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para modficar un BpPreguntaViablidad en la BD
     *
     * @param bpPreguntasViabilidadDTO objeto de tipo BpPreguntasViabilidadDTO con la informacion a modificar
     * @return un objeto de tipo BpPreguntasViabilidadDTO con la informacion modificada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPreguntasViabilidadDTO modificarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO)
            throws SpddExceptions;

    /**
     * Metodo que permite consultar una pregunta de viabilidad por su identificador principal
     *
     * @param idPreguntaViab Long que representa el identificador principal de la pregunta de viabilidad
     * @return un objeto de tipo BpPreguntaViabilidad con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPreguntasViabilidadDTO consultarBpPreguntasViabilidadPorId(Long idPreguntaViab) throws SpddExceptions;

    /**
     * Metodo que perimte la comunicacion entre el appdata y el appcore para cosular todas la entidades de BD
     *
     * @return un objeto GenericoDTO con todas las entidades con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodasEntidades() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener la información presupuestas
     * asociada a un BpProyectoInversion
     *
     * @param codigoProyecto Long que representa el codigo del proyecto al cual esta relacionado la informacion
     *                       presupuestal
     * @return un objeto de tipo GenericoDTO de una lista de informacion presupuestal
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosInformacionPresupuestalPorCodigoBpProyectoInversion(Long codigoProyecto)
            throws SpddExceptions;

    /**
     * Metodo que me permite consultar la informacion de un Pdd
     *
     * @param idPlanDesarrollo Long que representa el id del plan de desarrollos
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddDTO consultarPddPorId(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para consultar una configuracionNotificacion por
     * merdio de la operacion origen y el modulo
     *
     * @param operacionOrigen String que representa la operacion origen
     * @param moduloOrigen    String que representa el modulo origen
     * @return un objeto de tipo ConfiguracionNotificacionDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ConfiguracionNotificacionDTO consultarConfiguracionNotificacionPorOperacionOrigenYModulo(
            String operacionOrigen, String moduloOrigen) throws SpddExceptions;

    /**
     * Metodo que permite obtener Proyectos Inversion Usuario por Usuario Y Entidad
     *
     * @param codigoUsuario String que representa al codigo de Usuario
     * @param codigoEntidad String que representa el codigo de la entidad
     * @return una lista de tipo ProyectosInversionUsuarioDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<ProyectosInversionUsuarioDTO> obtenerProyectosInversionUsuarioPorUsuarioYEntidad(String codigoUsuario,
                                                                                                 String codigoEntidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appdata y el appcore para obtener los consecutivo para los PDL
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo del cual se quiere obtener
     *                         los consecutivos
     * @param nombre           String que representa el nombre de quien requiere el consecutivo, en este caso PDL
     * @return un objeto de tipo ConsecutivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ConsecutivoDTO consultarConsecutivoParaPDL(Long idPlanDesarrollo, String nombre) throws SpddExceptions;

    /**
     * Peticion que permite la comunicacion entre el appdata y el appcore para obtener una ReglaNegocioLs por medio de
     * llave
     *
     * @param llave String que representa la llave por la cual se desea buscar
     * @return un objeto de tipo ReglaNegocioLsDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ReglaNegocioLsDTO consultarReglaNegocioLsPorLlave(String llave) throws SpddExceptions;

    /**
     * Peticion que permite obtener una ReglaNegocioLs por medio del valor o identificador del argumento de lista simple
     *
     * @param valor Long que representa el valor o identificador del argumento de lista simple
     * @return un objeto de tipo ReglaNegocioLsDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ReglaNegocioLsDTO consultarReglaNegocioLsPorValor(Long valor) throws SpddExceptions;

    /**
     * Peticion que permite obtener un consecutivo por medio del nombre para los proyectos de inversion
     *
     * @param nombre String que representa el nombre del consecutivo
     * @return un objeto de tipo ConsecutivoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ConsecutivoDTO obtenerConsecutivoParaBp(String nombre) throws SpddExceptions;

    /**
     * Petición que permite la comunicación entre el appCore y el appData para consultar las alcadías locales
     *
     * @param idArgumento Long que representa el idArgumento de la clasificación de las entidades
     * @return un objeto de tipo GenericoDTO con la lista de alcadías locales
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarAlcaldiasLocales(Long idArgumento) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todos los Componentes de Gestion de
     * usuario por medio del identificador del componente (PddNivelAtributo)
     *
     * @param idComponente Long que representa el componente de gestion (PddNivelAtributo)
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosComponenteGestionUsuarioPorIdComponenteGestion(Long idComponente)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener un equipamento por su id
     *
     * @param idEquipamento Long que representa el id del equipamento
     * @return un objeto de tipo EquipamientoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public EquipamientoDTO obtenerEquipamentoPorId(Long idEquipamento) throws SpddExceptions;

    /**
     * Metodo que permite obtener una lista de Equipamentos por sector y categoria
     *
     * @param categoria Long que representa la categoria
     * @param sector    Long que representa el Sector
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEquipamentosPorSectorYCategoria(Long categoria, Long sector)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Equipamiento Plan Desarrollo
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEquipamientoPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad Equipamiento Planificacion
     *
     * @param idEquipamento   lista de tipo long que representa el id del equipamento
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEntidadEquipamientoPlanificacion(List<Long> idEquipamento, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad por Identificadion Equipamiento
     *
     * @param idEquipamento lista de tipo long que representa el id del equipamento
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEntidadPorIdEquipamiento(List<Long> idEquipamento) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para consultar la BpPregViabilidadDirig por el
     * identificador
     *
     * @param idPregDirig Long que represnta el identificador
     * @return un objeto de tipo BpPregViabilidadDirigDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPregViabilidadDirigDTO consultarBpPregViabilidadDirigPorId(Long idPregDirig) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para una pregunta de viabilidad por el texto de
     * la pregunta y el idenficador del dirigido
     *
     * @param pregunta     String que representa la pregunta
     * @param idLsDirigido Long que represnta el identificador de hacia quien va dirigido la pregunta
     * @return un objeto de tipo BpPregViabilidadDirigDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPregViabilidadDirigDTO consultarBpPregViabilidadDirigPorPreguntaYIdLsDirigido(String pregunta, Long idLsDirigido) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para consultar una pregunta de viabilidad por la
     * llave de unicidad
     *
     * @param idPreguntaViab Long que represneta el idenficador de la pregunta de viabilidad
     * @param idLsDirigido   Long que represnta el identificador de hacia quien va dirigido la pregunta
     * @return un objeto de tipo BpPregViabilidadDirigDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPregViabilidadDirigDTO consultarBpPregViabilidadDirigPoridPreguntaYIdLsDirigido(Long idPreguntaViab, Long idLsDirigido) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las BpPregViabilidadDirig por medio de su identificador de pregunta de
     * viabilidad
     *
     * @param idPreguntaViab Long que represneta el idenficador de la pregunta de viabilidad
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpPregViabilidadDirigPoridPregunta(Long idPreguntaViab) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todas las BpPregViabilidadDirig por
     * medio del identificador de la lista simple dirigido <p>
     * Nota: Este metodo devuelve un generico DTO con una lista de BpPregViabilidadDirigDTO. Existe otro
     * metodo que devuelve un generico DTO con una lista de BpPreguntasViabilidadDTO. Este metodo se utiliza
     * despues de 11/26/2020. se realiza el cambio por un control de cambios solititado (incidencia 18479)
     *
     * @param idLsDirigido Long que representa el identificador del argumento de lista simple
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpPregViabilidadDirigPorIdLsDirigido(Long idLsDirigido) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para eliminar todos los registros por medio del
     * identificador de la pregunta
     *
     * @param idPreguntaViab Long que representa el identificador de la pregunta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosBpPregViabilidadDirigPorIdPregunta(Long idPreguntaViab) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para guardar una BpPregViabilidadDirig en la BD
     *
     * @param bpPregViabilidadDirigDTO objeto de tipo BpPregViabilidadDirigDTO con la informacion a guardar
     * @return un objeto de tipo BpPregViabilidadDirigDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPregViabilidadDirigDTO guardarBpPregViabilidadDirig(BpPregViabilidadDirigDTO bpPregViabilidadDirigDTO) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para consultar las preguntas de viabilidad por
     * el identificador del argumetno de lista simple <p>
     * Nota: Este metodo devuelve un generico DTO con una lista de BpPreguntasViabilidadDTO. Existe otro
     * metodo que devuelve un generico DTO con una lista de BpPregViabilidadDirigDTO. Este metodo se utilizaba
     * antes de 11/26/2020. se realiza el cambio por un control de cambios solititado (incidencia 18479)
     *
     * @param idLsDirigido Long que representa el identificador del argurmento de lista simple
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosBpPreguntasViabilidadPorIdLsDirigido(Long idLsDirigido) throws SpddExceptions;

    /**
     * permite obtener todos los registros en donde el "InformacionPresupuestal.codigoProyecto" no sea null, y filtrado
     * por InformacionPresupuestal.codigoDistrital y InformacionPresupuestal.idPlanDesarrollo
     *
     * @param codigoEntidad    String que representa el codigo de la entidad
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosInformacionPresupuestalPorCodigoDistritalIdPlanDesarrolloYCodigoProyectoNoNull(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para eliminar un PotProyectoInstrumento por el
     * identificador
     *
     * @param idProyectoInstrumento Long que representa el identificador del Pot Proyecto Instrumento
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPotProyectoInstrumentoPorId(Long idProyectoInstrumento) throws SpddExceptions;

    /**
     * Metodo que permite obtener toda la info presupuestal por id pdd
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosInformacionPresupuestalPorIdPlanDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las entidadaes
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosEntidad() throws SpddExceptions;

    /**
     * Metodo que permite obtener un argumento lista simple por una constante asociada a un registro de ReglaNegocioLs
     *
     * @param constanteReglaNegocio String que representa a Constante Regla Negocio
     * @return un objeto de tipo ArgumentoListaSimpleDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ArgumentoListaSimpleDTO obtenerArgumentoListaSimplePorConstanteReglaNegocio(String constanteReglaNegocio) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtener todas las entidades que NO tengan
     * la clasificacion pasada como parametro
     *
     * @param idLsClasificacion Long que representa el identificador de el argumento de lista simple por el cual se
     *                          quiere filtrar
     * @return un objeto de tipo ArgumentoListaSimpleDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodasEntidadDiferentesAIdLsClasificacion(Long idLsClasificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las entidades que NO tengan la clasificacion pasada como parametro y por tema
     * transversal - DISTRITALES
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se
     *                          quiere filtrar
     * @param temaTransversal   Lista de tipo long de temas transversales
     * @param idPdd             Long que contiene el id del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEntidadesDistritalesTemaTransversal(Long idLsClasificacion, List<Long> temaTransversal, Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades Alcaldias Tema Transversal
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se
     *                          quiere filtrar
     * @param temaTransversal   Lista de tipo long de temas transversales
     * @param idPdd             Long que contiene el id del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEntidadesAlcaldiasTemaTransversal(Long idLsClasificacion, List<Long> temaTransversal, Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Entidades Tema Tranversal
     *
     * @param temaTransversal Lista de tipo long de temas transversales
     * @param idPdd           Long que contiene el id del plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodasEntidadesTemaTransversal(List<Long> temaTransversal, Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades por Clasificacion Sector
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se
     *                          quiere filtrar
     * @param sector            String que contiene el sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEntidadesPorClasificacionSector(Long idLsClasificacion, String sector) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades Distritales por Clasificaion Sector
     *
     * @param idLsClasificacion Long que representa el identificador de lel argumento de lista simple por el cual se
     *                          quiere filtrar
     * @param sector            String que contiene el sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerEntidadesDistritalesPorClasificacionSector(Long idLsClasificacion, String sector) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Entidades por Politica Publica Identificador Pdd
     *
     * @param politicaPublica Lista de tipo Long de  politicas publicas a consultar
     * @param idPdd           Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodasEntidadesPorPoliticaPulicaIdPdd(List<Long> politicaPublica, Long idPdd) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appCore y el appData para obtenr todas las entidades relacionadas a
     * las PotObra de ultimo nivel del Pot en estado pasado como parametro
     *
     * @param estado String que representa el estado del pot
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodasEntidadRelacionadasAPotObraDeUltimoNivelDePotEnEstado(String estado) throws SpddExceptions;

    /**
     * Metodo que obtiene todas las entidades que no tengan null los campos idLsClasificacion, idLsAsociacion, y
     * idBancoProyecto
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO obtenerTodosEntidadesNoNullIdBancoProyectoIdLsClasificacionIdLsAsociacion() throws SpddExceptions;

    /**
     * Metodo que permite obtener todas las entidades ordenadas de forma descendente
     *
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO listarTodasLasEntidadesDesc() throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appDate y appCore para consultar todos los registros de
     * territorializacion por medio del identificador de la localidad
     *
     * @param idLocalidad Long que representa el identificador de la localidad.<p>
     *                    Nota: este metodo es diferente que el anterior ya que este no tiene las opciones de todos UPZ
     *                    y todos UPR
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosTerritorializacionPorIdLocalidad(Long idLocalidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appDate y appCore para obtener todos los identificadores de las UPR
     * relacionadas a la localidad
     *
     * @param idLocalidad Long que representa el identificador de la localidad
     * @return una lista de Longs que representa los identificadores de las UPR
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarTodosIdLsUprPorIdLocalidad(Long idLocalidad) throws SpddExceptions;

    /**
     * Metodo que permite la comunicacion entre el appDate y appCore para obtener todos los identificadores de las UPZ
     * relacionadas a la localidad
     *
     * @param idLocalidad Long que representa el identificador de la localidad
     * @return una lista de Longs que representa los identificadores de las UPZ
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<Long> consultarTodosIdLsUpzPorIdLocalidad(Long idLocalidad) throws SpddExceptions;

    /**
     * Metodo que ejecuta un procedimiento almacenado de forma dinamica
     *
     * @param strNombreProcedimiento String Nombre del procedimiento
     * @param lstCampos              Lista de tipo CampoSP que contiene los campos
     * @return Cadena con la info. correspondiente a la regla de negocio.
     */
    public List<CampoSP> ejecutarProcedimientoAlmacenado(String strNombreProcedimiento, List<CampoSP> lstCampos);

    /**
     * Metodo que consulta todas las planificaciones de alerta registradas
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo
     * @return lista de planificaciones con la informacion correspondiente
     */
    List<PaAfsPlanificacion> consultarTodasPlanificaciones(Long idPlanDesarrollo);

    /**
     * Método que valida los funcionarios clave por entidad y funcion
     *
     * @param codigoEntidad Entidad a filtrar
     * @param valor         valor de lista simple de función
     * @return lista de funcionarios encontrados
     * @throws SpddExceptions excepcion general
     */
    List<FuncionarioClaveEntidadDTO> validarFuncionariosPorEntidadYFuncion(String codigoEntidad, Long valor) throws SpddExceptions;

    /**
     * Método que obtiene todas las entidades por una determinada clasificacion
     *
     * @param valor ID argumento lista simple de clasificacion a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodasEntidadIgualesAIdLsClasificacion(Long valor);

    /**
     * Método que obtiene todas las entidades diferentes a una determinada clasificacion y por equipamiento
     *
     * @param idClasificacion ID argumento lista simple de clasificacion a filtrar
     * @param equipamientos   IDs equipamientos a filtrar
     * @param idPdd           ID plan desarrollo a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(Long idClasificacion, List<Long> equipamientos, Long idPdd);

    /**
     * Método que obtiene todas las entidades por una determinada clasificacion y por equipamiento
     *
     * @param idClasificacion ID argumento lista simple de clasificacion a filtrar
     * @param equipamientos   IDs equipamientos a filtrar
     * @param idPdd           ID plan desarrollo a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(Long idClasificacion, List<Long> equipamientos, Long idPdd);

    /**
     * Método que consulta la configuración de notificación por su ID
     *
     * @param idConfigNotificacion ID configuracion de notificacion a filtrar
     * @return resultado obtenido
     * @throws SpddExceptions excepcion general
     */
    ConfiguracionNotificacionDTO consultarConfiguracionNotificacionPorId(Long idConfigNotificacion) throws SpddExceptions;
}
