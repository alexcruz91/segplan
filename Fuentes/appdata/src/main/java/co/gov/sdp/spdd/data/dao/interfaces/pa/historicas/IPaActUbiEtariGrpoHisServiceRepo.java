package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtariGrpoHis;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioHis;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Etari Grpo His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiEtariGrpoHisServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEtariGrpoHis, Long>, Serializable {

    /**
     * Metodo que me permite validar un PaActUbiEtariGrpoHis por sus llaves de unicidad
     *
     * @param idUbiEtario Long que representa el identificador de la llave de unicidad referente a la tabla PaActUbiEtario
     * @param idGrupoProy Long que representa el identificador de la llave de unicidad referente a la tabla BpProyInvGrupo
     * @return un objeto de tipo PaActUbiEtariGrpoHis con la información obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtariGrpoHis obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProyHis(Long idUbiEtario, Long idGrupoProy)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtariGrpoHis por idUbiEtario
     *
     * @param idUbiEtario            Long que representa el identificador de la llave de unicidad referente a la tabla PaActUbiEtario
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiEtariGrpoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtariGrpoHis> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioHis(Long idUbiEtario, Long idPlanAperturaAnterior)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtariGrpoHis por idUbiEtario con la nueva tabla de seguimiento
     *
     * @param idUbiEtario Long que representa el identificador de la llave de unicidad referente a la tabla PaActUbiEtario
     * @return una lista de tipo PaActUbiEtariGrpoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtaGrupoSeg> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimientoHis(Long idUbiEtario)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiEtariGrpoHis por actividad
     *
     * @param idPaActividad Long que representa el identficador de la Actividad
     * @return una lista PaActUbiEtariGrpoHis con la información correspondiente
     */
    List<PaActUbiEtariGrpoHis> obetenerTodosPorIdActividadHis(Long idPaActividad);

    /**
     * Metodo que permite consultar Ubi Etarios Por Bp Id Poblacion His
     *
     * @param idPoblacion Long que representa el identificador del grupo etario
     * @return una lista PaActUbiEtariGrpoHis con la información correspondiente
     */
    List<PaActUbiEtarioHis> consultarUbiEtariosPorBpIdPoblacionHis(Long idPoblacion);

    /**
     * Metodo que permite consultar Todos Ubi  Etario Grupo Por Bp Id Etnico His
     *
     * @param idEtnico Long que contiene el id etnico para filtrar la consulta
     * @return una lista PaActUbiEtariGrpoHis con la información correspondiente
     */
    List<PaActUbiEtariGrpoHis> consultarTodosUbiEtarioGrupoPorBpIdEtnicoHis(Long idEtnico);

    /**
     * Metodo que permite obtener Grupo Etario Por Id Ubicacion Y Id Pa Actividad His
     *
     * @param idPaUbicacion          Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param idPaActividad          Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @param idPlanAperturaAnterior Long que contiene el id del Plan de Apertura Anterior para filtrar la consulta
     * @return una lista PaActUbiEtariGrpoHis con la información correspondiente
     */
    List<PaActUbiEtarioHis> obtenerGrupoEtarioPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanAperturaAnterior);

    /**
     * Metodo que permite consultar todas los grupos etarios de una ubicación con las nuevas tablas de Seguimiento
     *
     * @param idPaUbicacion            Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPaActividad            Long que contiene el identificador de la actividad asociada para filtrar la consulta
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @param idProyInv                Id proyecto inversion relacionado
     * @return una lista PaActUbiEtariGrpoHis con la información correspondiente
     */
    List<PaActUbiEtarioHis> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividadHis(Long idPaUbicacion, Long idPaActividad, Long idPlanValidacionAnterior, Long idProyInv);

}
