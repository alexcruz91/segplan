package co.gov.sdp.spdd.data.serviciofacade.afs;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.BpPregViabilidadDirigDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.*;
import co.gov.sdp.spdd.data.model.ip.PotProyectoInstrumento;
import co.gov.sdp.spdd.data.utils.CampoSP;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * Clase que contiene los servicios de repositorio para el modulo de Session Registro AFS para ser implementados
 * y por consiguiente ser utilizados en el facade
 *
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Component
public class SessionRegistroAFS extends SessionAFS implements Serializable {

    /**
     * Atributo de serialización.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Metodo que permite construir un objeto para la inyección del servicio Consultar del módulo AFS
     */
    public SessionRegistroAFS() {
        super();
    }

    /**
     * Metodo que permite guardar Archivo Procesado
     *
     * @param archivoProcesadoDTO objeto de tipo ArchivoProcesadoDTO que contiene el archivo procesado
     * @return un objeto de tipo ArchivoProcesadoDTO que contiene el cargue
     */
    public ArchivoProcesadoDTO guardarArchivoProcesado(ArchivoProcesadoDTO archivoProcesadoDTO) {
        ArchivoProcesado archivoProcesado = archivoProcesadoMapper.ArchivoProcesadoDTOToEntity(archivoProcesadoDTO);
        archivoProcesado.setFechaCargue(new Date());
        return archivoProcesadoMapper
                .ArchivoProcesadoEntityToDTO(archivoProcesadoServiceRepo.guardar(archivoProcesado));
    }

    /**
     * Metodo que permite guardar Argumento Lista Simple
     *
     * @param argumentoListaSimpleDTO objeto de tipo ArgumentoListaSimpleDTO que contiene el archivo procesado
     * @return un objeto de tipo ArgumentoListaSimpleDTO que contiene el cargue
     */
    public ArgumentoListaSimpleDTO guardarArgumentoListaSimple(ArgumentoListaSimpleDTO argumentoListaSimpleDTO) {

        ArgumentoListaSimple argumentoListaSimple = argumentoListaSimpleMapper
                .argumentoListaSimpleDTOToEntity(argumentoListaSimpleDTO);

        return argumentoListaSimpleMapper
                .argumentoListaSimpleEntityToDTO(argumentoListaSimpleServiceRepo.guardar(argumentoListaSimple));
    }

    /**
     * Metodo que permite guardar Banco De Proyecto
     *
     * @param bancoDeProyectoDTO objeto de tipo BancoDeProyectoDTO que contiene el archivo procesado
     * @return un objeto de tipo BancoDeProyectoDTO que contiene el cargue
     */
    public BancoDeProyectoDTO guardarBancoDeProyecto(BancoDeProyectoDTO bancoDeProyectoDTO) {
        BancoDeProyectos bancoDeProyectos = bancoDeProyectoMapper.bancoDeProyectoDTOToEntity(bancoDeProyectoDTO);
        return bancoDeProyectoMapper.bancoDeProyectoEntityToDTO(bancoDeProyectoServiceRepo.guardar(bancoDeProyectos));
    }

    /**
     * Metodo que permite guardar Buzon Notificaciones
     *
     * @param buzonNotificacionesDTO objeto de tipo BuzonNotificacionesDTO que contiene el archivo procesado
     * @return un objeto de tipo BuzonNotificacionesDTO que contiene el cargue
     */
    public BuzonNotificacionesDTO guardarBuzonNotificaciones(BuzonNotificacionesDTO buzonNotificacionesDTO) {
        BuzonNotificaciones buzonNotificaciones = buzonNotificacionesMapper
                .buzonNotificacionesDTOToEntity(buzonNotificacionesDTO);

//            buzonNotificaciones.setFechaEscritura(new Date());
        return buzonNotificacionesMapper
                .buzonNotificacionesEntityToDTO(buzonNotificacioneServiceRepo.guardar(buzonNotificaciones));
    }

    /**
     * Metodo que permite guardar Componente Gasto
     *
     * @param componenteGastoDTO objeto de tipo ComponenteGastoDTO que contiene el archivo procesado
     * @return un objeto de tipo ComponenteGastoDTO que contiene el cargue
     */
    public ComponenteGastoDTO guardarComponenteGasto(ComponenteGastoDTO componenteGastoDTO) {
        ComponenteGasto componenteGasto = componenteGastoMapper.componenteGastoDTOToEntity(componenteGastoDTO);
        return componenteGastoMapper.componenteGastoEntityToDTO(componenteGastoServiceRepo.guardar(componenteGasto));
    }

    /**
     * Metodo que permite guardar Componente Gestion usuario
     *
     * @param componenteGestionUsuarioDTO objeto de tipo ComponenteGestionUsuarioDTO que contiene el archivo procesado
     * @return un objeto de tipo ComponenteGestionUsuarioDTO que contiene el cargue
     */
    public ComponenteGestionUsuarioDTO guardarComponenteGestionusuario(
            ComponenteGestionUsuarioDTO componenteGestionUsuarioDTO) {
        ComponenteGestionUsuario componenteGestionUsuario = componenteGestionUsuarioMapper
                .componenteGestionUsuarioDTOToEntity(componenteGestionUsuarioDTO);
        return componenteGestionUsuarioMapper.componenteGestionUsuarioEntityToDTO(
                componenteGestionUsuarioServiceRepo.guardar(componenteGestionUsuario));
    }

    /**
     * Metodo que permite guardar Consecutivo
     *
     * @param consecutivoDTO objeto de tipo ConsecutivoDTO que contiene el archivo procesado
     * @return un objeto de tipo ConsecutivoDTO que contiene el cargue
     */
    public ConsecutivoDTO guardarConsecutivo(ConsecutivoDTO consecutivoDTO) {
        Consecutivo consecutivo = consecutivoMapper.consecutivoDTOTOEntity(consecutivoDTO);
        return consecutivoMapper.consecutivoEntityToDTO(consecutivoServiceRepo.guardar(consecutivo));
    }

    /**
     * Metodo que permite guardar Entidad
     *
     * @param entidadDTO objeto de tipo EntidadDTO que contiene el archivo procesado
     * @return un objeto de tipo EntidadDTO que contiene el cargue
     */
    public EntidadDTO guardarEntidad(EntidadDTO entidadDTO) {
        Entidad entidad = entidadMapper.entidadDTOToEntity(entidadDTO);
        return entidadMapper.entidadEntityToDTO(entidadServiceRepo.guardar(entidad));
    }

    /**
     * Metodo que permite guardar Equipamiento
     *
     * @param equipamientoDTO objeto de tipo EquipamientoDTO que contiene el archivo procesado
     * @return un objeto de tipo EquipamientoDTO que contiene el cargue
     */
    public EquipamientoDTO guardarEquipamiento(EquipamientoDTO equipamientoDTO) {
        Equipamento equipamento = equipamientoMapper.equipamientoDTOToEntity(equipamientoDTO);
        return equipamientoMapper.equipamientoEntityToDTO(equipamientoServiceRepo.guardar(equipamento));
    }

    /**
     * Metodo que permite guardar Estado Servicio
     *
     * @param estadoServicioDTO objeto de tipo EstadoServicioDTO que contiene el archivo procesado
     * @return un objeto de tipo EstadoServicioDTO que contiene el cargue
     */
    public EstadoServicioDTO guardarEstadoServicio(EstadoServicioDTO estadoServicioDTO) {
        EstadoServicio estadoServicio = estadoServicioMapper.estadoServicioDTOToEntity(estadoServicioDTO);
        return estadoServicioMapper.estadoServicioEntityToDTO(estadoServicioServiceRepo.guardar(estadoServicio));
    }

    /**
     * Metodo que permite guardar Estructura Meta
     *
     * @param estructuraMetaDTO objeto de tipo EstructuraMetaDTO que contiene el archivo procesado
     * @return un objeto de tipo EstructuraMetaDTO que contiene el cargue
     */
    public EstructuraMetaDTO guardarEstructuraMeta(EstructuraMetaDTO estructuraMetaDTO) {
        EstructuraMeta estructuraMeta = estructuraMetaMapper.estructuraMetaDTOToEntity(estructuraMetaDTO);
        return estructuraMetaMapper.estructuraMetaEntityToDTO(estructuraMetaServiceRepo.guardar(estructuraMeta));
    }

    /**
     * Metodo que permite guardar Funcionario Clave Entidad
     *
     * @param funcionarioClaveEntidadDTO objeto de tipo FuncionarioClaveEntidadDTO que contiene el archivo procesado
     * @return un objeto de tipo FuncionarioClaveEntidadDTO que contiene el cargue
     */
    public FuncionarioClaveEntidadDTO guardarFuncionarioClaveEntidad(
            FuncionarioClaveEntidadDTO funcionarioClaveEntidadDTO) {
        FuncionarioClaveEntidad funcionarioClaveEntidad = funcionarioClaveEntidadMapper
                .funcionarioClaveEntidadDTOToEntity(funcionarioClaveEntidadDTO);
        return funcionarioClaveEntidadMapper
                .funcionarioClaveEntidadToDTO(funcionarioClaveEntidadServiceRepo.guardar(funcionarioClaveEntidad));
    }

    /**
     * Metodo que permite guardar Informacion Presupuestal
     *
     * @param informacionPresupuestalDTO objeto de tipo InformacionPresupuestalDTO que contiene el archivo procesado
     * @return un objeto de tipo InformacionPresupuestalDTO que contiene el cargue
     */
    public InformacionPresupuestalDTO guardarInformacionPresupuestal(
            InformacionPresupuestalDTO informacionPresupuestalDTO) {
        InformacionPresupuestal informacionPresupuestal = informacionPresupuestalMapper
                .informacionPresupuestalDTOToEntity(informacionPresupuestalDTO);
        return informacionPresupuestalMapper.informacionPresupuestalEntityToDTO(
                informacionPresupuestalServiceRepo.guardar(informacionPresupuestal));
    }

    /**
     * Metodo que permite guardar Linea De Inversion
     *
     * @param lineaDeInversionDTO objeto de tipo LineaDeInversionDTO que contiene el archivo procesado
     * @return un objeto de tipo LineaDeInversionDTO que contiene el cargue
     */
    public LineaDeInversionDTO guardarLineaDeInversion(LineaDeInversionDTO lineaDeInversionDTO) {
        LineaDeInversion lineaDeInversion = lineaDeInversionMapper.lineaDeInversionDTOToEntity(lineaDeInversionDTO);
        return lineaDeInversionMapper
                .lineaDeInversionEntityToDTO(lineaDeInversionServiceRepo.guardar(lineaDeInversion));
    }

    /**
     * Metodo que permite guardar Lista Compuesta
     *
     * @param listaCompuestaDTO objeto de tipo ListaCompuestaDTO que contiene el archivo procesado
     * @return un objeto de tipo ListaCompuestaDTO que contiene el cargue
     */
    public ListaCompuestaDTO guardarListaCompuesta(ListaCompuestaDTO listaCompuestaDTO) {
        ListaCompuesta listaCompuesta = listaCompuestaMapper.listaCompuestaDTOToEntity(listaCompuestaDTO);
        return listaCompuestaMapper.listaCompuestaEntityToDTO(listaCompuestaServiceRepo.guardar(listaCompuesta));
    }

    /**
     * Metodo que permite guardar Lista Simple
     *
     * @param listaSimpleDTO objeto de tipo ListaSimpleDTO que contiene el archivo procesado
     * @return un objeto de tipo ListaSimpleDTO que contiene el cargue
     */
    public ListaSimpleDTO guardarListaSimple(ListaSimpleDTO listaSimpleDTO) {
        ListaSimple listaSimple = listaSimpleMapper.listaSimpleDTOToEntity(listaSimpleDTO);
        return listaSimpleMapper.listaSimpleEntityToDTO(listaSimpleServiceRepo.guardar(listaSimple));
    }

    /**
     * Metodo que permite guardar Parametro General
     *
     * @param parametroGeneralDTO objeto de tipo ParametroGeneralDTO que contiene el archivo procesado
     * @return un objeto de tipo ParametroGeneralDTO que contiene el cargue
     */
    public ParametroGeneralDTO guardarParametroGeneral(ParametroGeneralDTO parametroGeneralDTO) {
        ParametroGeneral parametroGeneral = parametroGeneralMapper.parametroDTOToEntity(parametroGeneralDTO);
        return parametroGeneralMapper.parametroEntityToDTO(parametroGeneralServiceRepo.guardar(parametroGeneral));
    }

    /**
     * Metodo que permite guardar Pot Proyecto Instrumento
     *
     * @param potProyectoInstrumentoDTO objeto de tipo PotProyectoInstrumentoDTO que contiene el archivo procesado
     * @return un objeto de tipo PotProyectoInstrumentoDTO que contiene el cargue
     */
    public PotProyectoInstrumentoDTO guardarPotProyectoInstrumento(
            PotProyectoInstrumentoDTO potProyectoInstrumentoDTO) {
        PotProyectoInstrumento potProyectoInstrumento = potProyectoInstrumentoMapper
                .potProyectoInstrumentoDTOToEntity(potProyectoInstrumentoDTO);
        return potProyectoInstrumentoMapper
                .potProyectoInstrumentoEntityToDTO(potProyectoInstrumentoServiceRepo.guardar(potProyectoInstrumento));
    }

    /**
     * Metodo que permite guardar Proyecto Inversion
     *
     * @param proyectoInversionDTO objeto de tipo ProyectoInversionDTO que contiene el archivo procesado
     * @return un objeto de tipo ProyectoInversionDTO que contiene el cargue
     */
    public ProyectoInversionDTO guardarProyectoInversion(ProyectoInversionDTO proyectoInversionDTO) {
        ProyectoInversion proyectoInversion = proyectoInversionMapper
                .proyectoInversionDTOToEntity(proyectoInversionDTO);
        return proyectoInversionMapper
                .proyectoInversionEntityToDTO(proyectoInversionServiceRepo.guardar(proyectoInversion));

    }

    /**
     * Metodo que permite guardar Proyectos Inversion Usuario
     *
     * @param proyectosInversionUsuarioDTO objeto de tipo ProyectosInversionUsuarioDTO que contiene el archivo procesado
     * @return un objeto de tipo ProyectosInversionUsuarioDTO que contiene el cargue
     */
    public ProyectosInversionUsuarioDTO guardarProyectosInversionUsuario(
            ProyectosInversionUsuarioDTO proyectosInversionUsuarioDTO) {
        ProyectosInversionUsuario proyectosInversionUsuario = proyectosInversionUsuarioMapper
                .proyectosInversionUsuarioDTOToEntity(proyectosInversionUsuarioDTO);
        return proyectosInversionUsuarioMapper.proyectosInversionUsuarioEntityToDTO(
                proyectosInversionUsuarioServiceRepo.guardar(proyectosInversionUsuario));

    }

    /**
     * Metodo que permite guardar Territorializacion
     *
     * @param territorializacionDTO objeto de tipo TerritorializacionDTO que contiene el archivo procesado
     * @return un objeto de tipo TerritorializacionDTO que contiene el cargue
     */
    public TerritorializacionDTO guardarTerritorializacion(TerritorializacionDTO territorializacionDTO) {

        return territorializacionMapper.territorializacionEntityToDTO(territorializacionServiceRepo
                .guardar(territorializacionMapper.territorializacionDTOToEntity(territorializacionDTO)));
    }

    /**
     * Metodo que permite guardar Usuario Entidad
     *
     * @param usuarioEntidadDTO objeto de tipo UsuarioEntidadDTO que contiene el archivo procesado
     * @return un objeto de tipo UsuarioEntidadDTO que contiene el cargue
     */
    public UsuarioEntidadDTO guardarUsuarioEntidad(UsuarioEntidadDTO usuarioEntidadDTO) {
        UsuarioEntidad usuarioEntidad = usuarioEntidadMapper.usuarioEntidadDTOToEntity(usuarioEntidadDTO);
        return usuarioEntidadMapper.usuarioEntidadEntityToDTO(usuarioEntidadServiceRepo.guardar(usuarioEntidad));
    }

    /**
     * Metodo que permite guardar
     *
     * @param strQuery String que contiene el archivo procesado
     * @return un objeto jdbcTemplate
     * @throws SpddExceptions excepcion general de Segplan
     */
    public int guardarSql(String strQuery) throws SpddExceptions, DataAccessException {
        return configCargueArchivoServiceRepo.guardarSql(strQuery);
    }

    /**
     * Metodo que permite guardar un BpPreguntaViablidad en la BD
     *
     * @param bpPreguntasViabilidadDTO objeto de tipo BpPreguntasViabilidadDTO con la informacion a guardar
     * @return un objeto de tipo BpPreguntasViabilidadDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPreguntasViabilidadDTO guardarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO) throws SpddExceptions {
        return bpPreguntasViabilidadMapper.bpPreguntasViabilidadEntityToDTO(bpPreguntasViabilidadServiceRepo.guardar(bpPreguntasViabilidadMapper.bpPreguntasViabilidadDTOToEntity(bpPreguntasViabilidadDTO)));
    }

    /**
     * Metodo que permite guardar una BpPregViabilidadDirig en la BD
     *
     * @param bpPregViabilidadDirigDTO objeto de tipo BpPregViabilidadDirigDTO con la informacion a guardar
     * @return un objeto de tipo BpPregViabilidadDirigDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpPregViabilidadDirigDTO guardarBpPregViabilidadDirig(BpPregViabilidadDirigDTO bpPregViabilidadDirigDTO) throws SpddExceptions {
        return bpPregViabilidadDirigMapper.bpPregViabilidadDirigEntityToDTO(bpPregViabilidadDirigServiceRepo.guardar(bpPregViabilidadDirigMapper.bpPregViabilidadDirigDTOToEntity(bpPregViabilidadDirigDTO)));
    }

    /**
     * Metodo que ejecuta un procedimiento almacenado de forma dinamica
     *
     * @param strNombreProcedimiento String Nombre del procedimiento
     * @param lstCampos              List   Lista de Campos
     * @return Lista de Parametros de Salida con sus respectivos valores.
     */
    public List<CampoSP> ejecutarProcedimientoAlmacenado(String strNombreProcedimiento, List<CampoSP> lstCampos) {
        return configCargueArchivoServiceRepo.ejecutarProcedimientoAlmacenado(strNombreProcedimiento, lstCampos);
    }

}
