package co.gov.sdp.spdd.data.serviciofacade.pa;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagAnuaSegDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioAnualDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que representa el Facade para el servicio eliminar del modulo PA
 *
 * @author eleal@sumset.com
 * @version 1.0 17/06/2020
 */
@Component
public class SessionEliminarPA extends SessionPA implements Serializable {

    /**
     * Atributo de serialización
     */
    public SessionEliminarPA() {
        super();
    }

    /**
     * Metodo que permite eliminar Pa Act Ubi Desagregacion
     *
     * @param idDesagrega long de ID desagregacion a consultar
     */
    public void eliminarPaActUbiDesagregacion(Long idDesagrega) {
        paActUbiDesagregacionServiceRepo.eliminar(idDesagrega);
    }

    /**
     * Metodo que permite eliminar Grupo Etario Ubicacion
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     */
    public void eliminarGrupoEtarioUbicacion(Long idUbiEtario) {
        paActUbiEtarioServiceRepo.eliminar(idUbiEtario);
    }

    /**
     * Metodo que permite eliminar Pa Actividad Asociada
     *
     * @param idPaActividadAsociada Long que recibe el identificador para poder eliminar una actividadAsociada
     */
    public void eliminarPaActividadAsociada(Long idPaActividadAsociada) {
        paActividadAsociadaServiceRepo.eliminar(idPaActividadAsociada);
    }

    /**
     * Metodo que permite eliminar Pa Activiadad Ubicacion
     *
     * @param idActividad Long que representa el identificador de la actividads
     */
    public void eliminarPaActividadUbicacion(Long idActividad) {
        paActUbicacionServiceRepo.eliminar(idActividad);
    }

    /**
     * Metodo que permite eliminar Anualizacion Grupo Etario
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     * @return un objeto de tipo PaActUbiEtarioAnualDTO con la informacion correspondiente
     */
    public PaActUbiEtarioAnualDTO eliminarAnualizacionGrupoEtario(Long idEtAnual) {
        return null;
    }

    /**
     * Metodo que permite eliminar Pa Act Ubi Transversal
     *
     * @param idUbiTransv long que que representa el identificador de la ubicacion transversal
     */
    public void eliminarPaActUbiTransv(Long idUbiTransv) {
        paActUbiTransvServiceRepo.eliminar(idUbiTransv);
    }

    /**
     * Metodo que permite elimminar Pa Act Ubicacion Pot Obra
     *
     * @param idUbiPotObra Long que representa el identificador de la ubicacion Pot Obra
     */
    public void eliminarPaActUbiPotObra(Long idUbiPotObra) {
        paActUbiPotObraServiceRepo.eliminar(idUbiPotObra);
    }

    /**
     * Metodo que permite eliminar una relacion entre equipamento y ubicación del modulo PA
     *
     * @param idUbiEquip Long que representa el identificador de la ubicacion del equipamento
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEquipamento(Long idUbiEquip) throws SpddExceptions {
        iPaActUbiEquipamentoServiceRepo.eliminar(idUbiEquip);
    }

    /**
     * Metodo que permite eliminar Pa Act Ubicacion Politica
     *
     * @param idPaActUbiPolitica Long que representa el identificador Pa Act Ubicacion de la politica pública
     */
    public void eliminarPaActUbiPolitica(Long idPaActUbiPolitica) {
        iPaActUbiPoliticaServiceRepo.eliminar(idPaActUbiPolitica);
    }

    /**
     * Metodo que permite eliminar un registro de PaIndicadorAnualiza por su id
     *
     * @param idAnualizaInd Long que representa el ID anualizacion a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaIndicadorAnualiza(Long idAnualizaInd) throws SpddExceptions {
        ipaIndicadorAnualizaServiceRepo.eliminar(idAnualizaInd);
    }

    /**
     * Metodo que permite eliminar un registro de PaIndSeguimiento por su id
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar la consulta
     */
    public void eliminarPaIndSeguimientoPorIdSegInd(Long idSegInd) {
        iPaIndSeguimientoServiceRepo.eliminar(idSegInd);
    }

    /**
     * Metodo que permite eliminar un PaActUbiEtario por su id
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtario(Long idUbiEtario) throws SpddExceptions {
        paActUbiEtarioServiceRepo.eliminar(idUbiEtario);
    }

    /**
     * Metodo que permite eliminar Pa Act Ubicacion Pot Obrea Instr
     *
     * @param idPotInstr Long que representa el identificador Pot del instrumento
     */
    public void eliminarPaActUbiPotObraInstr(Long idPotInstr) {
        paActUbiPotObraInstrServiceRepo.eliminar(idPotInstr);
    }

    /**
     * Metodo que permite elominar un PaActUbiPotObraRepo por su id
     *
     * @param idUbiObra Long que representa la identificacion de la ubicacion de la obra
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiPotObraRepo(Long idUbiObra) throws SpddExceptions {
        paActUbiPotObraServiceRepo.eliminar(idUbiObra);
    }

    /**
     * Metodo que permite eliminar un PaActUbiEtarioAnual por su id
     *
     * @param idEtAnual Long que representa el identificador Et Anual
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtarioAnualPorId(Long idEtAnual) throws SpddExceptions {
        paActUbiEtarioAnualServiceRepo.eliminar(idEtAnual);
    }

    /**
     * Metodo que permite eliminarun PaActUbiEtarioGrupo por su id
     *
     * @param idEtGrupo Long que representa el identificador del grupo etario
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtarioGrupo(Long idEtGrupo) throws SpddExceptions {
        paActUbiEtarioGrupoServiceRepo.eliminar(idEtGrupo);
    }

    /**
     * Metodo que permite eliminar un PaActUbiEtGrAnual por su id
     *
     * @param idUbiGrAnual Long del identificador de Ubicacion Gr Anual
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtGrAnual(Long idUbiGrAnual) throws SpddExceptions {
        paActUbiEtGrAnualServiceRepo.eliminar(idUbiGrAnual);
    }

    /**
     * Metodo que permite eliminar un PaActUbicacion por su id
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarUbicacionDeActividad(Long id) throws SpddExceptions {
        paActUbicacionServiceRepo.eliminar(id);
    }

    /**
     * Metodo que permite elminar la GeoUbicacionPtActTx por su id
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarGeoUbicacionPtActTx(Long id) throws SpddExceptions {
        geoUbicacionPtActTxRepo.eliminar(id);
    }

    /**
     * Metodo que permite elminar la GeoUbicacionPlActTx por su id
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarGeoUbicacionPlActTx(Long id) throws SpddExceptions {
        geoUbicacionPlActTxRepo.eliminar(id);
    }

    /**
     * Metodo que permite elminar la GeoUbicacionPgActTx por su id
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarGeoUbicacionPgActTx(Long id) throws SpddExceptions {
        geoUbicacionPgActTxRepo.eliminar(id);
    }

    /**
     * Metodo que permite eliminar un cronograma tarea
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarCronogramaTarea(Long id) throws SpddExceptions {
        iPaCronogramaTareaServiceRepo.eliminar(id);
    }

    /**
     * Metodo que permite Eliminar actividades relacionadas a una tarea
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarCronogramaTareaAct(Long id) throws SpddExceptions {
        iPaCronogramaTareaActServiceRepo.eliminar(id);
    }

    /**
     * Metodo que se encarga de eliminar un registro de cuota global
     *
     * @param idPaPOAI Long que sirve como identificador del registro en la tabla para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaAfsPOAIDTOCuotaGlobal(Long idPaPOAI) throws SpddExceptions {
        iPaAfsPOAIServiceRepo.eliminar(idPaPOAI);

    }

    /*
     * Metodo que permite eliminar PaPOAIVUbicacion por su id
     *
     * @author Juan David Trujillo
     *
     * @param id
     *
     * @throws SpddExceptions
     */

    /**
     * Metodo que permite eliminar PaPOAIV Ubicacion por Identificador
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVUbicacionPorId(Long id) throws SpddExceptions {
        paPOAIVUbicacionServiceRepo.eliminar(id);
    }

    /**
     * Metodo que permite eliminar PaPOAIVActividad por su id
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVActividadPorId(Long id) throws SpddExceptions {
        paPOAIVActividadServiceRepo.eliminar(id);
    }

    /**
     * Metodo que permite eliminar PaPOAIVProyecto por su id
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVProyectoPorId(Long id) throws SpddExceptions {
        paPOAIVProyectoServiceRepo.eliminar(id);
    }

    /**
     * Metodo que permite eliminar PaPOAIProyectoCopia por su id
     *
     * @param id Long que representa el identificador
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIProyectoCopiaPorId(Long id) throws SpddExceptions {
        paPOAIProyectoCopiaServiceRepo.eliminar(id);
    }

    /**
     * Metodo que permite eliminar todos los temas transversales asociados a una ubicación
     *
     * @param idPaUbicacion Long que representa el identificador de la ubicación
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosTemasTransversalesPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        List<PaActUbiTransv> lista = paActUbiTransvServiceRepo.obtenerTodosPorIdUbicacion(idPaUbicacion);
        paActUbiTransvServiceRepo.eliminarTodosPorUbicacion(lista);
    }

    /**
     * Metodo que permite eliminar Pa Afs POAI Global por Identificador
     *
     * @param idPOAIGlobal Long de Identificador POAI Global
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaAfsPOAIGlobalPorId(Long idPOAIGlobal) throws SpddExceptions {
        iPaAfsPOAIGlobalServiceRepo.eliminar(idPOAIGlobal);
    }

    /**
     * Metodo que permite eliminar un PaActUbiDesagregacion por su id
     *
     * @param idDesagregaAnua Long  que contiene el identificador Desagrega Anua
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiDesagregacionPorId(Long idDesagregaAnua) throws SpddExceptions {
        paActUbiDesagregacionServiceRepo.eliminar(idDesagregaAnua);
    }

    /**
     * Metodo que permite eliminar un PaActUbiDesagregacion por su id
     *
     * @param idDesagrega Long  que contiene el identificador Desagrega
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiDesagregaAnuaPorId(Long idDesagrega) throws SpddExceptions {
        paActUbiDesagregaAnuaServiceRepo.eliminar(idDesagrega);
    }

    /**
     * Metodo que permite eliminar los cronograma programa por idPrograma
     *
     * @param idProgramacion Long de identificador programacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaCronogramaProgramaPorId(Long idProgramacion) throws SpddExceptions {
        paCronogramaProgramaServiceRepo.eliminar(idProgramacion);
    }

    /**
     * Metodo que permite eliminar Pa Ubicacion Asociada
     *
     * @param idPaUbicacionAsociada recibe el identificador para poder eliminar una ubicacion Asociada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaUbicacionAsociada(Long idPaUbicacionAsociada) throws SpddExceptions {
        paActUbicacionServiceRepo.eliminar(idPaUbicacionAsociada);
    }

    /**
     * Metodo que permite elimiinar Pa Act Ubicacion Seg Cond
     *
     * @param idSegCond Long que representa el identificador Seg Cond
     */
    public void eliminarPaActUbiSegCond(Long idSegCond) {
        paActUbiSegCondServiceRepo.eliminar(idSegCond);
    }

    /**
     * Metodo que permite eliminar Pa Act Ubicacion Seg Mag Vig
     *
     * @param idSegMagVig Long de identificador de Seg Mag Vig
     */
    public void eliminarPaActUbiSegMagVig(Long idSegMagVig) {
        paActUbiSegMagVigServiceRepo.eliminar(idSegMagVig);
    }

    /**
     * Metodo que permite eliminar Pa Act Ubicacion Seg Mag por Identificador Ubicacion y Planificacion
     *
     * @param idUbicacion     Long que representa el identificador de la ubicación
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiSegMagPorIdUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion) throws SpddExceptions {
        paActUbiSegMagServiceRepo.eliminarPorIdUbicacionYPlanificacion(idUbicacion, idPlanificacion);
    }

    /**
     * Metodo que permite eliminar Pa Act Ubicacion Seg Cond por Identificador Ubicacion Planificacion y Ubicacion
     * Etario
     *
     * @param idUbicacion     Long que representa el identificador de la ubicación
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @param idUbiEtario     Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiSegCondPorIdUbicacionPlanificacionYUbiEtario(Long idUbicacion, Long idPlanificacion, Long idUbiEtario) throws SpddExceptions {
        paActUbiSegPobServiceRepo.eliminarPorIdUbicacionPlanificacionYUbiEtario(idUbicacion, idPlanificacion, idUbiEtario);
    }

    /**
     * Metodo que permite eliminar Pa Ind Seguimiento Hisotico por Identificador Seg Ind y Version
     *
     * @param idSegInd               Long que contiene el id de seguimiento indicador para filtrar
     * @param idPlanAperturaAnterior Long que contiene el id Plan Apertura Anterior para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaIndSeguimientoHisPorIdSegIndYVersion(Long idSegInd, Long idPlanAperturaAnterior) throws SpddExceptions {
        iPaIndSeguimientoHisServiceRepo.eliminarPorIdYVersion(idSegInd, idPlanAperturaAnterior);
    }

    /**
     * Metodo que elimina todos los registros de Reporte Entidad
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarReporteEntidadTodos() throws SpddExceptions {
        iReporteEntidadServiceRepo.eliminarTodos();
    }

    /**
     * Metodo que eliminar todos los registros de Reporte Sector
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarTodosReporteSector() throws SpddExceptions {
        iReporteSectorServiceRepo.eliminarTodos();
    }

    /**
     * Metodo que elimina las anualizaciones de vigencia posterior de cada ubicación asociada a una actividad
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @param vigencia      Long que representa la vigencia base para detectar vigencias posteriores
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarAnualizacionVigenciasPosterioresUbicacionesPorActividadYVigenciaEnCascada(Long idPaActividad, long vigencia) throws SpddExceptions {
        iPaActUbiDesagregacionServiceRepo.eliminarVigenciasPosterioresPorActividadYVigencia(idPaActividad, vigencia);
        iPaActUbiDesagregacionServiceRepo.eliminarVigenciasPosterioresDesagregaAnuaPorActividadYVigencia(idPaActividad, vigencia);
    }

    /**
     * Metodo que elimina los registros de desagregacion asociados al desAnua seguimiento
     *
     * @param idDesagrega Long que representa el ID desagrega a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(Long idDesagrega) throws SpddExceptions {
        iPaActUbiDesagregacionServiceRepo.eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(idDesagrega);
    }

    /**
     * Metodo que elimina el registro desAnua seguimiento
     *
     * @param obj Objeto de tipo PaActUbiDesagAnuaSegDTO a eliminar de base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiDesagAnuaSegDTO(PaActUbiDesagAnuaSegDTO obj) throws SpddExceptions {
        iPaActUbiDesagregacionServiceRepo.eliminarPaActUbiDesagAnuaSegDTO(obj);
    }

    /**
     * Metodo que elimina el registro ubietario seguimiento
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtarioSegPorId(Long idUbiEtario) throws SpddExceptions {
        paActUbiEtarioServiceRepo.eliminarPaActUbiEtarioSegPorId(idUbiEtario);
    }

    /**
     * Metodo que elimina el registro ubietarAnual seguimiento
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarEtarAnualSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions {
        paActUbiEtarioServiceRepo.eliminarEtarAnualSegPorUbiEtarioSeg(idUbiEtario);
    }

    /**
     * Metodo que elimina el registro ubietGrAnual seguimiento
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions {
        paActUbiEtarioServiceRepo.eliminarPaActUbiEtGrAnualSegPorUbiEtarioSeg(idUbiEtario);
    }

    /**
     * Metodo que elimina el registro ubietaGrupo seguimiento
     *
     * @param idUbiEtario Long que contiene el id de la Ubicacion Etario para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(Long idUbiEtario) throws SpddExceptions {
        paActUbiEtarioServiceRepo.eliminarPaActUbiEtaGrupoSegPorUbiEtarioSeg(idUbiEtario);
    }

    /**
     * Metodo que elimina la anualizacion de indicador para seguimiento por su ID y version
     *
     * @param idAnualizaInd Long que representa el ID anualizacion a eliminar
     * @param version       Long que contiene la version para filtrar a eliminar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaIndicadorAnualizaSeg(Long idAnualizaInd, Long version) throws SpddExceptions {
        ipaIndicadorAnualizaSegServiceRepo.eliminarPorIdYVersion(idAnualizaInd, version);
    }

    /**
     * Metodo que elimina todos los registros de copia version POAI asociados a la actividad filtrada
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVActividadPorIdPaActividad(Long idPaActividad) throws SpddExceptions {
        paPOAIVUbicacionServiceRepo.eliminarPaPOAIVUbicacionPorIdPaActividad(idPaActividad);
        paPOAIVActividadServiceRepo.eliminarPaPOAIVActividadPorIdPaActividad(idPaActividad);
    }

    /**
     * Metodo que elimina todos los registros historicos de copia version POAI asociados a la actividad filtrada
     *
     * @param idPaActividad Long que contiene un idPa de actividad para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVActividadPorIdPaActividadHis(Long idPaActividad) throws SpddExceptions {
        paPOAIVUbicacionServiceRepo.eliminarPaPOAIVUbicacionPorIdPaActividadHis(idPaActividad);
        paPOAIVActividadServiceRepo.eliminarPaPOAIVActividadPorIdPaActividadHis(idPaActividad);
    }

    /**
     * Metodo que elimina la copia version POAI para las ubicaciones sin recursos o que el POAI no haya sido validado
     *
     * @param idPaUbicacion Long que contiene un idPa de actividad para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(Long idPaUbicacion) throws SpddExceptions {
        paPOAIVUbicacionServiceRepo.eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacion(idPaUbicacion);
    }

    /**
     * Metodo que elimina la copia version POAI para las ubicaciones sin recursos o que el POAI no haya sido validado
     *
     * @param idPaUbicacion Long que contiene un idPa de actividad para filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(Long idPaUbicacion) throws SpddExceptions {
        paPOAIVUbicacionServiceRepo.eliminarPaPOAIVUbicacionSinRecursosSinValidadoPorUbicacionHis(idPaUbicacion);
    }

    /**
     * Metodo encargado de eliminar el seguimiento de una tarea asociado a las vigencias de la planificación.
     *
     * @param idTarea            Long que contiene el id tarea a filtrar
     * @param idValidacionActual Long que representa la idValidacionActual a filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminiarTareaSegPorTareaYValidacionPlanificacion(Long idTarea, Long idValidacionActual) throws SpddExceptions {
        paTareaSegServiceRepo.eliminiarTareaSegPorTareaYValidacionPlanificacion(idTarea, idValidacionActual);
    }

    /**
     * Metodo que permite eliminar un PaIndSeguimientoDTO por su id
     *
     * @param idSegInd Long que contiene el id de seguimiento indicador para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void eliminarPaIndSegPorId(Long idSegInd) throws SpddExceptions {
        iPaIndSeguimientoServiceRepo.eliminar(idSegInd);
    }
}
