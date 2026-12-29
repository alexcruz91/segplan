package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtario;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtarioGrupo;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtaGrupoSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Etario Grupo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Nicolas Zuluaga
 * @version 1.0 27/08/2020
 */
public interface IPaActUbiEtarioGrupoServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiEtarioGrupo, Long>, Serializable {

    /**
     * Metodo que me permite validar un PaActUbiEtarioGrupo por sus llaves de unicidad
     *
     * @param idUbiEtario Long que representa el identificador de la llave de unicidad referente a la tabla PaActUbiEtario
     * @param idGrupoProy Long que representa el identificador de la llave de unicidad referente a la tabla BpProyInvGrupo
     * @return un Objeto PaActUbiEtarioGrupo con la información obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiEtarioGrupo obtenerPaActUbiEtarioGrupoPorIdUbiEtarioYIdGrupoProy(Long idUbiEtario, Long idGrupoProy)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtarioGrupo por idUbiEtario
     *
     * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @return una lista de tipo PaActUbiEtarioGrupo que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtarioGrupo> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtario(Long idUbiEtario)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiEtarioGrupo por idUbiEtario con la nueva tabla de seguimiento
     *
     * @param idUbiEtario Long que contiene el id Ubicacion Etario para filtrar la consulta
     * @return una lista de tipo PaActUbiEtaGrupoSeg que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiEtaGrupoSeg> obtenerTodosPaActUbiEtarioGrupoPorIdUbiEtarioSeguimiento(Long idUbiEtario)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiEtarioGrupo por actividad
     *
     * @param idPaActividad Long que representa el identficador de la Actividad
     * @return una lista PaActUbiEtarioGrupo con la información correspondiente
     */
    List<PaActUbiEtarioGrupo> obetenerTodosPorIdActividad(Long idPaActividad);

    /**
     * Metodo que permite consultar Ubi Etarios Por Bp Id Poblacion
     *
     * @param idPoblacion Long que representa el identificador del grupo etario
     * @return una lista PaActUbiEtario con la información correspondiente
     */
    List<PaActUbiEtario> consultarUbiEtariosPorBpIdPoblacion(Long idPoblacion);

    /**
     * Metodo que permite consultar Todos Ubi Etario Grupo Por Bp Id Etnico
     *
     * @param idEtnico        Long que contiene el id etnico para filtrar la consulta
     * @param idProyInversion ID proyecto inversion a filtrar
     * @param idLsPoblacion   Long que representa el ID lista simple de poblacion asociada
     * @return una lista PaActUbiEtarioGrupo con la información correspondiente
     */
    List<PaActUbiEtarioGrupo> consultarTodosUbiEtarioGrupoPorBpIdEtnico(Long idEtnico, Long idProyInversion, Long idLsPoblacion);

    /**
     * Metodo que permite obtener Grupo Etario Por Id Ubicacion Y Id PaActividad
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return una lista PaActUbiEtario con la información correspondiente
     */
    List<PaActUbiEtario> obtenerGrupoEtarioPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad);

    /**
     * Metodo que permite consultar todas los grupos etarios de una ubicacion con las nuevas tablas de Seguimiento
     *
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para realizar la consulta
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return Una lista con todos los grupos etarios encontradas
     */
    List<PaActUbiEtarioSeg> obtenerGrupoEtarioSegPorIdUbicacionYIdPaActividad(Long idPaUbicacion, Long idPaActividad);

}
