package co.gov.sdp.nhspdd.common.validador;

import java.util.Map;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.BuzonNotificacionesDTO;
import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.dto.ComponenteGestionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.ConfiguracionNotificacionDTO;
import co.gov.sdp.nhspdd.common.dto.ConsecutivoDTO;
import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.dto.EstructuraMetaDTO;
import co.gov.sdp.nhspdd.common.dto.FuncionarioClaveEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.HistorialAdministrativoDTO;
import co.gov.sdp.nhspdd.common.dto.HistorialSectorialDTO;
import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelDTO;
import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.PotObraDTO;
import co.gov.sdp.nhspdd.common.dto.PotProyectoInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ProyectosInversionUsuarioDTO;
import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpAporteCiudadanoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAporteDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvCompAppDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvComponenteDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEspecifDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEtnicoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileEstudioDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileFormulaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFileRespDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFinanciaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFuturaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvIniciativaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvLineaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvMetaPlanDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvObraPotDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPmrDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPosteriorDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPreguntaViaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvProductoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvTipoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvViabilidadDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddAjusteConcejoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddArmonizacionProyDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompetenciaAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddEntArmonizacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadAnualizarDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpEntidadPotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMpIndicadorEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrIndicadorSegDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddObraConcretaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProblematicaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddProyectoSgrAvanceDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddSubtemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTechoHaciendaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddTemaTransversalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PdlNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotNivelDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PotRamaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEquipamentoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioAnualDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioGrupoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraInstrDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaProgramaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCrpActividadSegDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaPOAIProyectoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaTareaSegDTO;

/**
 * Clase fachada para los metodos de validacion
 *
 * @author Jose Alvaro Rodriguez Botero
 * @version 23/10/2019
 */
public class NHSPDDReglasValidacion {

    private NHSPDDReglasValidacion() {
        super();
    }

    /**
     * Metodo para validar el DTO de usuario
     *
     * @param usuariosDTO    Objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarUsuario(UsuariosDTO usuariosDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasUsuario(usuariosDTO, camposAValidar));
    }

    /**
     * Metodo para validadr el DTO de componenteGestionUsuario
     *
     * @param componenteGesionUsuarioDTO Objeto DTO a validar
     * @param camposAValidar             Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarComponenteGestionUsuario(ComponenteGestionUsuarioDTO componenteGesionUsuarioDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasComponenteGestionUsuario(componenteGesionUsuarioDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de lista simple
     *
     * @param listaSimpleDTO DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarListaSimple(ListaSimpleDTO listaSimpleDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasListaSimple(listaSimpleDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de proyectos de inversion
     *
     * @param proyectoInversionDTO Objeto DTO a validar
     * @param camposAValidar       Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarProyectoInversion(ProyectoInversionDTO proyectoInversionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasProyectoInversion(proyectoInversionDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de proyectos de inversion de usuario
     *
     * @param proyectosInversionUsuarioDTO Objeto DTO a validar
     * @param camposAValidar               Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarProyectosInversionUsuario(ProyectosInversionUsuarioDTO proyectosInversionUsuarioDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasProyectosInversionUsuario(proyectosInversionUsuarioDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de entidad
     *
     * @param entidadDTO     Objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarEntidad(EntidadDTO entidadDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasEntidad(entidadDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de estructura meta
     *
     * @param estructuraMetaDTO Objeto DTO a validar
     * @param camposAValidar    Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarEstrucuraMeta(EstructuraMetaDTO estructuraMetaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasEstructuraMeta(estructuraMetaDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de usuario entidad
     *
     * @param usuarioEntidadDTO Objeto DTO a validar
     * @param camposAValidar    Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarUsuarioEntidad(UsuarioEntidadDTO usuarioEntidadDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasUsuarioEntidad(usuarioEntidadDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de argumento lista simple
     *
     * @param argumentoListaSimpleDTO Objeto DTO a validar
     * @param camposAValidar          Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarArgumentoListaSimple(ArgumentoListaSimpleDTO argumentoListaSimpleDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasArgumentoListaSimple(argumentoListaSimpleDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de componente de gasto
     *
     * @param componenteGastoDTO Objeto DTO a validar
     * @param camposAValidar     Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarComponenteGasto(ComponenteGastoDTO componenteGastoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasComponenteGasto(componenteGastoDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de potProyectoInstrumento
     *
     * @param potProyectoInstrumentoDTO objeto DTO a validar
     * @param camposAValidar            Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPotProyectoInstrumento(PotProyectoInstrumentoDTO potProyectoInstrumentoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPotProyectoInstrumento(potProyectoInstrumentoDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de linea de inversion
     *
     * @param lineaDeInversionDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarLineaInversion(LineaDeInversionDTO lineaDeInversionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasLineaInversion(lineaDeInversionDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de valoracion
     *
     * @param pddPrbValoracionDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddPrbValoracion(PddPrbValoracionDTO pddPrbValoracionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddPrbValoracion(pddPrbValoracionDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de competencia asociada
     *
     * @param pddCompetenciaAsociadaDTO objeto DTO a validar
     * @param camposAValidar            Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddCompetenciaAsociada(PddCompetenciaAsociadaDTO pddCompetenciaAsociadaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddCompetenciaAsociada(pddCompetenciaAsociadaDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de compromiso estrategico
     *
     * @param compromisoEstrategicoDTO objeto DTO a validar
     * @param camposAValidar           Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarCompromisoEstrategico(CompromisoEstrategicoDTO compromisoEstrategicoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasCompromisoEstrategico(compromisoEstrategicoDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de pddCompromisoEspecifico
     *
     * @param pddCompromisoEspecifico objeto DTO a validar
     * @param camposAValidar          Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddCompromisoEspecifico(PddCompromisoEspecificoDTO pddCompromisoEspecifico, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddCompromisoEspecifico(pddCompromisoEspecifico, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de pddCompromiso
     *
     * @param pddCompromiso  objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddCompromiso(PddCompromisoDTO pddCompromiso, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddCompromiso(pddCompromiso, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de plan de desarrollo distrital
     *
     * @param pddDTO         objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPdd(PddDTO pddDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPdd(pddDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de plan de desarrollo distrital
     *
     * @param pddNivelDTO    objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddNivel(PddNivelDTO pddNivelDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddNivel(pddNivelDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de plan de desarrollo distrital
     *
     * @param pddNivelAtributoDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddNivelAtributo(PddNivelAtributoDTO pddNivelAtributoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddNivelAtributo(pddNivelAtributoDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de plan de desarrollo local
     *
     * @param pdlNivelAtributoDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPdlNivelAtributo(PdlNivelAtributoDTO pdlNivelAtributoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPdlNivelAtributo(pdlNivelAtributoDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de territorializacion
     *
     * @param territorializacionDTO objeto DTO a validar
     * @param camposAValidar        Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarTerritorializacion(TerritorializacionDTO territorializacionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasTerritorializacion(territorializacionDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de consecutivo
     *
     * @param consecutivoDTO objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarConsecutivo(ConsecutivoDTO consecutivoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasConsecutivo(consecutivoDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de consecutivo
     *
     * @param parametroGeneralDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarParametroGeneral(ParametroGeneralDTO parametroGeneralDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasParametroGeneral(parametroGeneralDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de buzon notificaciones
     *
     * @param buzonNotificacionesDTO objeto DTO a validar
     * @param camposAValidar         camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBuzonNotificacion(BuzonNotificacionesDTO buzonNotificacionesDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBuzonNotificacion(buzonNotificacionesDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de configuracion notificacion
     *
     * @param configuracionNotificacionDTO objeto DTO a validar
     * @param camposAValidar               camposAValidar Mapa con los campos a
     *                                     validar
     * @return Resultado validacion
     */
    public static NHSPDDResultadoValidacion validarConfiguracionNotificacion(ConfiguracionNotificacionDTO configuracionNotificacionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasConfiguracionNotificacion(configuracionNotificacionDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de equipamiento
     *
     * @param equipamientoDTO objeto DTO a validar
     * @param camposAValidar  Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarEquipamiento(EquipamientoDTO equipamientoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasEquipamiento(equipamientoDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de equipamiento
     *
     * @param informacionPresupuestalDTO objeto DTO a validar
     * @param camposAValidar             Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarInformacionPresupuestal(InformacionPresupuestalDTO informacionPresupuestalDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasInformacionPresupuestal(informacionPresupuestalDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de archivo plano
     *
     * @param archivoProcesadoDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarArchivoProcesado(ArchivoProcesadoDTO archivoProcesadoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerArchivoProcesado(archivoProcesadoDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de historial Administrativo
     *
     * @param historialAdministrativoDTO objeto DTO a validar
     * @param camposAValidar             Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarCrearHistorialAdministrativo(HistorialAdministrativoDTO historialAdministrativoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasHistorialAdministrativo(historialAdministrativoDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de historial Sectorial
     *
     * @param historialSectorialDTO objeto DTO a validar
     * @param camposAValidar        Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarCrearHistorialSectorial(HistorialSectorialDTO historialSectorialDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasHistorialSectorial(historialSectorialDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de funcionario clave entidad
     *
     * @param funcionarioClaveEntidadDTO objeto DTO a validar
     * @param camposAValidar             Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarCrearFuncionarioClaveEntidad(FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasCrearFuncionarioClaveEntidad(funcionarioClaveEntidadDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de usuario
     *
     * @param usuariosDTO    objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion consultarUsuario(UsuariosDTO usuariosDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasConsultarUsuario(usuariosDTO, camposAValidar));

    }

    /**
     * Metodo para validar PddMetas
     *
     * @param pddMetaDTO     objeto dto a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddMeta(PddMetaDTO pddMetaDTO, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddMeta(pddMetaDTO, camposAValidar));
    }

    /**
     * metodo para validar obras concretas
     *
     * @param pddObraConcretaDTO objeto dto a validar
     * @param camposAValidar     Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddObraConcreta(PddObraConcretaDTO pddObraConcretaDTO, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddObraConcreta(pddObraConcretaDTO, camposAValidar));
    }

    /**
     * Metodo que permite validar la poblacion de un PddPbr
     *
     * @param pddPrbPoblacionDTO objeto de tipo dto que contiene la informacion necesaria para realizar la consulta
     * @param camposAValidar     map que contiene los campos a validar en la consulta
     * @return un objeto de tipo NHSPDDResultadoValidacion que contiene la respuesta esperada de la consulta
     */

    public static NHSPDDResultadoValidacion validarPddPbrPoblacion(PddPrbPoblacionDTO pddPrbPoblacionDTO, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddPbrPoblacion(pddPrbPoblacionDTO, camposAValidar));
    }

    /**
     * Método para validar problematicas
     *
     * @param pddProblematicaDTO DTO a validar
     * @param camposAValidar     campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddProblematica(PddProblematicaDTO pddProblematicaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddProblematica(pddProblematicaDTO, camposAValidar));
    }

    /**
     * Metodo para validar PRB
     *
     * @param pddPrbIndicadorDTO DTO a validar
     * @param camposAValidar     campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddPrbIndicador(PddPrbIndicadorDTO pddPrbIndicadorDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddPrbIndicador(pddPrbIndicadorDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de pddCompromiso
     *
     * @param pddMetaResultadoDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddMetaResultado(PddMetaResultadoDTO pddMetaResultadoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddMetaResultado(pddMetaResultadoDTO, camposAValidar));
    }

    /**
     * Metodo que permite validar un PddMrPdl
     *
     * @param pddMrPdlDTO    objeto de tipo dto que contiene la informacion a validar
     * @param camposAValidar map que contiene los campos a validar
     * @return un objeto de tipo NHSPDDResultadoValidacion que contiene la respuesta esperada por la consulta
     */
    public static NHSPDDResultadoValidacion validarPddMrPdl(PddMrPdlDTO pddMrPdlDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddMrPdl(pddMrPdlDTO, camposAValidar));
    }

    /**
     * Metodo que valida los campos obligatorios para registrar un
     * pddProyectoSgrAvance
     *
     * @param pddProyectoSgrAvanceDTO DTO a validar
     * @param camposAValidar          campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddProyectoSgrAvance(PddProyectoSgrAvanceDTO pddProyectoSgrAvanceDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddProyectoSgrAvance(pddProyectoSgrAvanceDTO, camposAValidar));
    }

    /**
     * Metodo que valida los campos obligatorios para registrar un
     * pddProyectoSgrAvance
     *
     * @param pddMetaResultadoSegDTO DTO a validar
     * @param camposAValidar         campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddMetaResultadoSeg(PddMetaResultadoSegDTO pddMetaResultadoSegDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddMetaResultadoSeg(pddMetaResultadoSegDTO, camposAValidar));
    }

    /**
     * Metodo que valida los campos obligatorios para registrar un pddMrindicadorSeg
     *
     * @param pddMrIndicadorSegDTO DTO a validar
     * @param camposAValidar       campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddMrIndicadorSeg(PddMrIndicadorSegDTO pddMrIndicadorSegDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddMrIndicadorSeg(pddMrIndicadorSegDTO, camposAValidar));
    }

    /**
     * Método para validar problematicas
     *
     * @param pddIndicadorDTO DTO a validar
     * @param camposAValidar  campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddIndicadorYPrbIndicador(PddPrbIndicadorDTO pddIndicadorDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddIndicadorYPrbIndicador(pddIndicadorDTO, camposAValidar));
    }

    /**
     * Método para validar problematicas
     *
     * @param pddIndicadorDTO DTO a validar
     * @param camposAValidar  campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPddIndicador(PddIndicadorDTO pddIndicadorDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPddIndicador(pddIndicadorDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de plan de desarrollo local
     *
     * @param pdlDTO         objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPdl(PdlDTO pdlDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPdl(pdlDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de plan de desarrollo distrital
     *
     * @param pdlNivelDTO    objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPdlNivel(PdlNivelDTO pdlNivelDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPdlNivel(pdlNivelDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de pddCompromisoEspecifico
     *
     * @param bpProyectoInversionDTO objeto DTO a validar
     * @param camposAValidar         Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarProyectoInversionTABIndentificacionProyecto(BpProyectoInversionDTO bpProyectoInversionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasProyectoInversionTABIndentificacionProyecto(bpProyectoInversionDTO, camposAValidar));
    }

    /**
     * Metodo para validar el dto de iniciativa ciudadana
     *
     * @param bpIniciativaCiudadanaDTO objeto dto a validar
     * @param camposAValidar           campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarIniciativaCiudadana(BpIniciativaCiudadanaDTO bpIniciativaCiudadanaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasIniciativaCiudadana(bpIniciativaCiudadanaDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de BpProyInvAporte
     *
     * @param bpProyInvAporteDTO objeto DTO a validar
     * @param camposAValidar     Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvAporte(BpProyInvAporteDTO bpProyInvAporteDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvAporte(bpProyInvAporteDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de BpProyInvIniciativaDTO
     *
     * @param bpProyInvIniciativaDTO objeto DTO a validar
     * @param camposAValidar         Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvIniciativa(BpProyInvIniciativaDTO bpProyInvIniciativaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvIniciativa(bpProyInvIniciativaDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de POT
     *
     * @param potDTO         objeto a validar
     * @param camposAValidar mapa con los campos a validar
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarIpPot(PotDTO potDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasIpPot(potDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de POT_OBRA
     *
     * @param potObraDTO     objeto a validar
     * @param camposAValidar mapa con los campos a validar
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPotObra(PotObraDTO potObraDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPotObra(potObraDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de POT_OBRA
     *
     * @param potIntrumentoDTO objeto a validar
     * @param camposAValidar   mapa con los campos a validar
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPotIntrumento(PotInstrumentoDTO potIntrumentoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPotInstrumento(potIntrumentoDTO, camposAValidar));

    }

    /**
     * Metodo para validar el dto de PotRama
     *
     * @param potRamaDTO     objeto a validar
     * @param camposAValidar mapa con los campos a validar
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPotRama(PotRamaDTO potRamaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasRamaPot(potRamaDTO, camposAValidar));
    }

    /**
     * Metodo par validar Pot Nivel
     *
     * @param potNivelDTO    objeto de tipo PotNivelDTO que contiene el nivel pot
     * @param camposAValidar campos a validaar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarPotNivel(PotNivelDTO potNivelDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasNivelPot(potNivelDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de BpAporteCiudadano
     *
     * @param bpAporteCiudadanoDTO objeto DTO a validar
     * @param camposAValidar       Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpAporteCiudadano(BpAporteCiudadanoDTO bpAporteCiudadanoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpAporteCiudadano(bpAporteCiudadanoDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de BpAporteCiudadano
     *
     * @param bpProyInvPoliticaDTO objeto DTO a validar
     * @param camposAValidar       Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvPolitica(BpProyInvPoliticaDTO bpProyInvPoliticaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvPolitica(bpProyInvPoliticaDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de BpAporteCiudadano
     *
     * @param bpProyInvLineaDTO objeto DTO a validar
     * @param camposAValidar    Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvLinea(BpProyInvLineaDTO bpProyInvLineaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvLinea(bpProyInvLineaDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de bpProyInvPmr
     *
     * @param bpProyInvPmrDTO objeto DTO a validar
     * @param camposAValidar  Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvPmr(BpProyInvPmrDTO bpProyInvPmrDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvPmr(bpProyInvPmrDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de bpProyInvObraPot
     *
     * @param bpProyInvObraPotDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvObraPot(BpProyInvObraPotDTO bpProyInvObraPotDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvObraPot(bpProyInvObraPotDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de bpProyInvEspecif
     *
     * @param bpProyInvEspecifDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvEspecif(BpProyInvEspecifDTO bpProyInvEspecifDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvEspecif(bpProyInvEspecifDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de bpProyInvMetaPlan
     *
     * @param bpProyInvMetaPlanDTO objeto DTO a validar
     * @param camposAValidar       Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvMetaPlan(BpProyInvMetaPlanDTO bpProyInvMetaPlanDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvMetaPlan(bpProyInvMetaPlanDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de bpProyInvProductoDTO
     *
     * @param bpProyInvProductoDTO objeto DTO a validar
     * @param camposAValidar       Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvProducto(BpProyInvProductoDTO bpProyInvProductoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvProducto(bpProyInvProductoDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de bpProyInvActividad
     *
     * @param bpProyInvActividadDTO objeto DTO a validar
     * @param camposAValidar        Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvActividad(BpProyInvActividadDTO bpProyInvActividadDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvActividad(bpProyInvActividadDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO meta producto
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarpddMetaProducto(PddMetaProductoDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPddMetaProducto(peticion, camposAValidar));
    }

    /**
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return una validación dependiendo de lo que suceda con el campo de la vista
     * de PaActividadAsociada
     */
    public static NHSPDDResultadoValidacion validadPaActividadAsociada(PaActividadAsociadaDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPaActividadAsociada(peticion, camposAValidar));
    }

    /**
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return una validación dependiendo de lo que suceda con el campo de la vista
     * de PaCronogramaPrograma
     */
    public static NHSPDDResultadoValidacion validadPaCronogramaPrograma(PaCronogramaProgramaDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPaCronogramaPrograma(peticion, camposAValidar));
    }

    /**
     * Metodo que permite validar si los campos necesarios para guardar un
     * PaActUbiEtario vienen en la peticion
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaActUbiEtario(PaActUbiEtarioDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaActUbiEtario(peticion, camposAValidar));
    }

    /**
     * Valida el DTO de MPEntidad
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddMpEntidad(PddMpEntidadDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPddMpEntidad(peticion, camposAValidar));
    }

    /**
     * Valida el DTO de PddMpIndicadorEntidad
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddMpIndicadorEntidad(PddMpIndicadorEntidadDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPddMpIndicadorEntidad(peticion, camposAValidar));
    }

    /**
     * Valida el DTO de PaActUbiEtarioGrupo
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaActUbiEtarioGrupo(PaActUbiEtarioGrupoDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaActUbiEtarioGrupo(peticion, camposAValidar));
    }

    /**
     * Valida el DTO de PaProyInvAsociado
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaProyInvAsociado(PaProyInvAsociadoDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaProyInvAsociado(peticion, camposAValidar));
    }

    /**
     * Metodo que permite validar campos de un registro para un BpProyInvFinancia
     *
     * @param peticion       objeto de tipo BpProyInvFinanciaDTO que contiene la
     *                       informacion a registrar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarBpProyInvFinancia(BpProyInvFinanciaDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvFinancia(peticion, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de POT_OBRA
     *
     * @param bpProyInvPoblacionDTO objeto a validar
     * @param camposAValidar        mapa con los campos a validar
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvPoblacion(BpProyInvPoblacionDTO bpProyInvPoblacionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvPoblacion(bpProyInvPoblacionDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de POT_OBRA
     *
     * @param bpProyInvEtnicoDTO objeto a validar
     * @param camposAValidar     mapa con los campos a validar
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validacion
     */
    public static NHSPDDResultadoValidacion validarBpProyInvEtnico(BpProyInvEtnicoDTO bpProyInvEtnicoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvEtnico(bpProyInvEtnicoDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de EnfoqueGeneroBpProyectoInversion
     *
     * @param bpProybctoInversionDTO objeto a validar
     * @param camposAValidar         mapa con los campos a validar
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validacion
     */
    public static NHSPDDResultadoValidacion validarModificarEnfoqueGeneroBpProyectoInversion(BpProyectoInversionDTO bpProybctoInversionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasModificarEnfoqueGeneroBpProyectoInversion(bpProybctoInversionDTO, camposAValidar));
    }

    /**
     * Metodo para validar la modificacion del responsable de un proyecto de
     * inversion
     *
     * @param bpProyectoInversionDTO objeto a validar
     * @param camposAValidar         mapa con los campos a validae
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarModificarResponsableDelProyecto(BpProyectoInversionDTO bpProyectoInversionDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasModificarResponsableDelProyecto(bpProyectoInversionDTO, camposAValidar));
    }

    /**
     * Metodo para validar la modificacion de un techo hacienda
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddTechoHacienda(PddTechoHaciendaDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPddTechoHacienda(peticion, camposAValidar));
    }

    /**
     * Metodo para validar la modificacion del responsable de un proyecto de
     * inversion
     *
     * @param bpProyInvTipoDTO objeto a validar
     * @param camposAValidar   mapa con los campos a validae
     * @return si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion,sino, la lista contendra los respectivos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validatObtenerTodosBpProyInvComponenteAsociadosABpProyInvTipo(BpProyInvTipoDTO bpProyInvTipoDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasObtenerTodosBpProyInvComponenteAsociadosABpProyInvTipo(bpProyInvTipoDTO, camposAValidar));
    }

    /**
     * Metodo para validar la agregacion de un BpProyInvComponente
     *
     * @param bpProyInvComponenteDTO DTO a validar
     * @param camposAValidar         campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion obtenerReglasBpProyInvComponente(BpProyInvComponenteDTO bpProyInvComponenteDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvComponente(bpProyInvComponenteDTO, camposAValidar));
    }

    /**
     * Metodo para validar la agregacion de un BpProyInvPosterior
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarGuardarBpProyInvPosterior(BpProyInvPosteriorDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasGuardarBpProyInvPosterior(peticion, camposAValidar));
    }

    /**
     * Metodo para validar la agregacion de un BpProyInvPosterior
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarGuardarBpProyInvFutura(BpProyInvFuturaDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasGuardarBpProyInvFutura(peticion, camposAValidar));
    }

    /**
     * Metodo para validar  un PddMpEntidadAnualizar
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddMpEntidadAnualizar(PddMpEntidadAnualizarDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasModificarEntidadAnualizar(peticion, camposAValidar));
    }

    /**
     * Metodo para validar un PddMpEntidadPot
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddMpEntidadPot(PddMpEntidadPotDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasModificarEntidadPot(peticion, camposAValidar));
    }

    /**
     * Metodo para validar un PddAjusteConcejo
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddAjusteConcejo(PddAjusteConcejoDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPddAjusteConsejo(peticion, camposAValidar));
    }

    /**
     * Metodo para validar un BpProyInvFileFormula
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarBpProyInvFileFormula(BpProyInvFileFormulaDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasRegistrarBpProyInvFileFormula(peticion, camposAValidar));
    }

    /**
     * Metodo para validar un PddTemaTransversal
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddTemaTransversal(PddTemaTransversalDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPddTemaTransversal(peticion, camposAValidar));
    }

    /**
     * Metodo para validar un PddSubtemaTransversal
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddSubtemaTransversal(PddSubtemaTransversalDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPddSubtemaTransversal(peticion, camposAValidar));
    }

    /**
     * Metodo para validar un PddSubtemaEntidad
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddSubtemaEntidad(PddSubtemaEntidadDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPddSubtemaEntidad(peticion, camposAValidar));
    }

    /**
     * Metodo para validar un BpProyInvFileEstudio
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarBpProyInvFileEstudio(BpProyInvFileEstudioDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasRegistrarBpProyInvFileEstudio(peticion, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de BpAporteCiudadano
     *
     * @param bpProyInvViabilidadDTO objeto DTO a validar
     * @param camposAValidar         Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvViabilidad(BpProyInvViabilidadDTO bpProyInvViabilidadDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvViabilidad(bpProyInvViabilidadDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de BpAporteCiudadano
     *
     * @param bpProyInvFileRespDTO objeto DTO a validar
     * @param camposAValidar       Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvFileResp(BpProyInvFileRespDTO bpProyInvFileRespDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvFileResp(bpProyInvFileRespDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de BpProyInvCompApp
     *
     * @param bpProyInvCompAppDTO objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarBpProyInvCompApp(BpProyInvCompAppDTO bpProyInvCompAppDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvCompApp(bpProyInvCompAppDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de PreguntasViabilidad
     *
     * @param bpPreguntasViabilidadDTO objeto DTO a validar
     * @param camposAValidar           Mapa con los campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPreguntasViabilidad(BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpPreguntasViabilidad(bpPreguntasViabilidadDTO, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de bpProyInvPreguntaVia
     *
     * @param bpProyInvPreguntaViaDTO objeto DTO a validar
     * @param camposAValidar          Mapa con los campos a validar
     * @return Si el objeto es valido retorna un objeto con la lista vacia de
     * mensajes de validacion, sino, la lista contendra los respectvos
     * errores asociados a las validaciones
     */
    public static NHSPDDResultadoValidacion validarBpProyInvPreguntaVia(BpProyInvPreguntaViaDTO bpProyInvPreguntaViaDTO, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasBpProyInvPreguntaVia(bpProyInvPreguntaViaDTO, camposAValidar));

    }

    /**
     * Metodo para validar el DTO de AnualizarGrupoEtario
     *
     * @param paActUbiEtarioAnual objeto DTO a validar
     * @param camposAValidar      Mapa con los campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarAnualizarGrupoEtario(PaActUbiEtarioAnualDTO paActUbiEtarioAnual, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerReglasPaActUbiEtarioAnual(paActUbiEtarioAnual, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de PaActUbiTransv
     *
     * @param peticion       objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaActUbiTransv(PaActUbiTransvDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaActUbiTransv(peticion, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de PaActUbiPotObraInstr
     *
     * @param peticion       objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaActUbiPotObraInstr(PaActUbiPotObraInstrDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaActUbiPotObraInstr(peticion, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de PaActUbiPotObra
     *
     * @param peticion       objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validadPaActUbiPotObra(PaActUbiPotObraDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaActUbiPotObra(peticion, camposAValidar));
    }

    /**
     * Metodo para validar el DTO de PPaActUbiPolitica
     *
     * @param peticion       objeto DTO a validar
     * @param camposAValidar Mapa con los campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPPaActUbiPolitica(PaActUbiPoliticaDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaActUbiPolitica(peticion, camposAValidar));
    }

    /**
     * Metodo que permite validar si la petición tiene los campos necesarios para
     * continuar el proceso
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaActUbiEquipamento(PaActUbiEquipamentoDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaActUbiEquipamento(peticion, camposAValidar));
    }

    /**
     * Metodo que permite validar un PaActUbiPotObra
     *
     * @param pot            DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaActUbiPotObra(PaActUbiPotObraDTO pot, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaActUbiPotObra(pot, camposAValidar));

    }

    /**
     * Metodo que permite validar un PaAfsPlanApertura
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaAfsPlanApertura(PaAfsPlanAperturaDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaAfsPlanApertura(peticion, camposAValidar));
    }

    /**
     * Metodo que permite validar si la peticion tiene los campos necesarios para
     * continuar el proceso de obtenerEquipamentosPorSectorYCategoria
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarobtenerEquipamentosPorSectorYCategoria(EquipamientoDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerEquipamentosPorSectorYCategoria(peticion, camposAValidar));
    }

    /**
     * Metodo que permite validar si la peticion tiene los campos necesarios para
     * continuar el proceso de guardar paIndicador
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarGuardarPaIndicador(PaIndicadorDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.guardarPaIndicador(peticion, camposAValidar));
    }

    /**
     * Método que valida si la petición tiene los campos necesarios para modificar
     * la justificación y la continuidad de un PddArmonizacionProy
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validacionPddArmonizacionProy(PddArmonizacionProyDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.validacionPddArmonizacionProy(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para obtener la
     * lista de PaAfsPlanificacion
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validacionobtenerPaAfsPlanificacionPorIdPddYIdLsProceso(PaAfsPlanificacionDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para obtener la
     * lista de PaAfsPlanificacion
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validacionGuardarPddMetaProductoSeg(PddMetaProductoSegDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.guardarPddMetaProductoSegDTO(peticion, camposAValidar));
    }

    /**
     * Metodo que permite validar Pdd Ent Armonizacion
     *
     * @param pddEntArmonizacion obejeto de tipo PddEntArmonizacionDTO que contiene el filtro para la validacion
     * @param camposAValidar     campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPddEntArmonizacion(PddEntArmonizacionDTO pddEntArmonizacion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.validacionPddEntArmonizacion(pddEntArmonizacion, camposAValidar));
    }

    /**
     * Metodo que permite validar si los campos necesarios para guardar un
     * PaActUbiEtario vienen en la peticion
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaAfsPlanificacion(PaAfsPlanificacionDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaAfsPlanificacion(peticion, camposAValidar));
    }

    /**
     * Meotodo que permite verificar si la peticion tiene los campos necesarios para
     * modificar un PaAfsPlanValidacion
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaAfsPlanValidacion(PaAfsPlanValidacionDTO peticion, Map<String, Boolean> camposAValidar) {

        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaAfsPlanValidacion(peticion, camposAValidar));
    }

    /**
     * Metodo que valida los campos obligatorios que debe tener la peticion para
     * continuar el proceso
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarObtenerTotalDistribuidoPorActividadGrupoEtario(PaActUbiEtarioDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.validarObtenerTotalDistribuidoPorActividadGrupoEtario(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para guardar un
     * PaAfsPlanValidacion
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarGuardarPaAfsPLanValidacion(PaAfsPlanValidacionDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.guardarPaAfsPlanValidacion(peticion, camposAValidar));
    }

    /**
     * Metodo que validad la peticion de los campos necesarios para registrar un
     * PaAfsPOAI
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarPaAfsPOAI(PaAfsPOAIDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaAfsPOAI(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarObtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(PaAfsPOAIGlobalDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaAfsPOAIGlobalPorIdPAPOAIYCodigoEntidad(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la petición tiene los campos necesarios para
     * obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarObtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(BpProyectoInversionDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerValorDistribuidoPOAIPorIdPddYCodigoEntidad(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarObtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(PaActividadAsociadaDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerUbicacionInversionMPDPaPOAIPorIdPaActividadYAnio(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * copiarVersionPOAI
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarCopiarVersionPOAI(BpProyectoInversionDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.copiarVersionPOAI(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * ObteneridPaPOAIProyecto
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarObteneridPaPOAIProyecto(PaPOAIProyectoDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obteneridPaPOAIProyecto(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * obtenerActividadesPaPOAIPorIdProyInversionYAnio
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarObtenerActividadesPaPOAIPorIdProyInversionYAnio(PaActividadAsociadaDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerActividadesPaPOAIPorIdProyInversionYAnio(peticion, camposAValidar));
    }

    /**
     * Metodo que validad la peticion de los campos necesarios para registrar un
     * PaAfsPOAIGlobal
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */

    public static NHSPDDResultadoValidacion validarPaAfsPOAIGlobal(PaAfsPOAIGlobalDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerPaAfsPOAIGlobal(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * cambiarEstadoPaPOAIProyecto
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarCambiarEstadoPaPOAIProyecto(PaPOAIProyectoDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.cambiarEstadoPaPOAIProyecto(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarObtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(PaIndicadorDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerTodosPaIndicadorPorIdPddVigenciaYEntidad(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * registrarPaCrpActividadSeg
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarRegistrarPaCrpActividadSeg(PaCrpActividadSegDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.registrarPaCrpActividadSeg(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * editarPaCrpActividadSeg
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarEditarPaCrpActividadSeg(PaCrpActividadSegDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.editarPaCrpActividadSeg(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * obtenerFechaCorteCronogramaTareas
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarObtenerFechaCorteCronogramaTareas(PaAfsPlanificacionDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.obtenerFechaCorteCronogramaTareas(peticion, camposAValidar));
    }

    /**
     * Metodo que valida si la peticion tiene los campos necesarios para
     * registrarPaTareaSeg
     *
     * @param peticion       DTO a validar
     * @param camposAValidar campos a validar
     * @return resultado validacion
     */
    public static NHSPDDResultadoValidacion validarRegistrarPaTareaSeg(PaTareaSegDTO peticion, Map<String, Boolean> camposAValidar) {
        return new NHSPDDResultadoValidacion(NHSPDDReglasValidacionImpl.registrarPaTareaSeg(peticion, camposAValidar));
    }

}
