package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.FiltroDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.spdd.data.model.pa.PaProyInvAsociado;
import co.gov.sdp.spdd.data.model.pa.PaVersionProyecto;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Proyecto Inversion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Jaider Pinto
 * @version 1.0 27/01/2023
 */
public interface IPaVersionProyectoServiceRepo
        extends IOperacionesBasicasFacade<PaVersionProyecto, Long>, Serializable {
    /**
     * Método que permite obtener las versiones de proyecto por id de apertura y proyectos de inversion
     *
     * @param idPlanApertura id del plan de apertura
     * @param idsProyectosInversion ids de los proyectos de inversion
     * @return lista de versiones de proyecto
     */
    List<PaVersionProyecto> obtenerVersionesProyectoPorIdAperturaYProyectosInversion(Long idPlanApertura, List<Long> idsProyectosInversion);

    /**
     * Método que permite obtener las versiones de proyecto por id de apertura
     *
     * @param idPlanApertura id del plan de apertura
     * @return lista de versiones de proyecto
     */
    List<PaVersionProyecto> obtenerVersionesProyectoPorIdApertura(Long idPlanApertura);

    /**
     * Método que permite obtener las versiones de proyecto por id de validacion y proyectos de inversion
     *
     * @param idPlanValidacion id del plan de validacion
     * @param idsProyectosInversion ids de los proyectos de inversion
     * @return lista de versiones de proyecto
     */
    List<PaVersionProyecto> obtenerVersionesProyectoPorIdValidacionYProyectosInversion(Long idPlanValidacion, List<Long> idsProyectosInversion);

    /**
     * Método que permite obtener las versiones de proyecto por id de validacion
     *
     * @param idPlanValidacion id del plan de validacion
     * @return lista de versiones de proyecto
     */
    List<PaVersionProyecto> obtenerVersionesProyectoPorIdValidacion(Long idPlanValidacion);

    /**
     * Método que permite obtener los proyectos de inversion asociados a una version segun el tipo de plan,
     * el proceso, el anio y el plan de desarrollo de la planificacion
     *
     * @param idLsTipoPlan id del tipo de plan de la planificacion
     * @param idLsProceso id del proceso de la planificacion
     * @param anio anio de la planificacion
     * @param idPlanDesarrollo id del plan de desarrollo de la planificacion
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosPorTipoPlanYProcesoYAnioYPlanDesarrollo(Long idLsTipoPlan, Long idLsProceso, Long anio, Long idPlanDesarrollo);

    /**
     * Método que permite obtener los proyectos de inversion asociados a una version segun el proceso,
     * el anio y el plan de desarrollo de la planificacion y las entidades
     *
     * @param idLsProceso id del proceso de la planificacion
     * @param anio anio de la planificacion
     * @param idPlanDesarrollo id del plan de desarrollo de la planificacion
     * @param codigosEntidad lista de codigos de las entidades
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosPorProcesoYAnioYPlanDesarrolloYEntidad(Long idLsProceso, Long anio, Long idPlanDesarrollo, List<String> codigosEntidad);


    /**
     * Método que permite obtener los proyectos de inversion asociados a una version segun el proceso y el anio
     * de la planificacion y los proyectos de inversion
     *
     * @param idLsProceso id del proceso de la planificacion
     * @param anio anio de la planificacion
     * @param proyectos lista de ids de los proyectos de inversion
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosPorProcesoYAnioYProyecto(Long idLsProceso, Long anio, List<Long> proyectos);

    /**
     * Método que permite obtener los proyectos de inversion asociados a la fase de seguimiento de una planificacion
     *
     * @param idPlanificacion id de la planificacion
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosSeguimientoTodasEntidadesPorPlanificacion(Long idPlanificacion);

    /**
     * Método que permite obtener los proyectos de inversion asociados a la fase de seguimiento de una planificacion
     * y las entidades
     *
     * @param idPlanificacion id de la planificacion
     * @param codigosEntidad lista de codigos de las entidades
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad);

    /**
     * Método que permite obtener los proyectos de inversion asociados a la fase de seguimiento de una planificacion
     * y los proyectos de inversion
     *
     * @param idPlanificacion id de la planificacion
     * @param proyectos lista de ids de los proyectos de inversion
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosSeguimientoPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos);

    /**
     * Método que permite obtener los proyectos de inversion asociados a una fase de apertura de una planificacion
     *
     * @param idPlanificacion id de la planificacion
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosAperturaTodasEntidadesPorPlanificacion(Long idPlanificacion);

    /**
     * Método que permite obtener los proyectos de inversion asociados a una fase de apertura de una planificacion
     * y las entidades
     *
     * @param idPlanificacion id de la planificacion
     * @param codigosEntidad lista de codigos de las entidades
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYEntidad(Long idPlanificacion, List<String> codigosEntidad);

    /**
     * Método que permite obtener los proyectos de inversion asociados a una fase de apertura de una planificacion
     * y los proyectos de inversion
     *
     * @param idPlanificacion id de la planificacion
     * @param proyectos lista de ids de los proyectos de inversion
     * @return lista de ids proyectos de inversion
     */
    List<Long> obtenerProyectosHistoricosAperturaPorPlanificacionYProyecto(Long idPlanificacion, List<Long> proyectos);
}
