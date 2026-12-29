package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaPOAIVProyecto;
import co.gov.sdp.spdd.data.model.pa.historicas.PaPOAIVProyectoHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado a Pa POAI VProyecto que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 27/11/2020
 */
public interface IPaPOAIVProyectoServiceRepo extends IOperacionesBasicasFacade<PaPOAIVProyecto, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los PaPOAIVProyecto por idPOAIProyecto
     * @param idPOAIProyecto Long que representa el id POAI proyecto a consultar
     * @return una lista de tipo PaPOAIVProyecto que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public List<PaPOAIVProyecto> obtenerTodosPaPOAIVProyectoPorIdPOAIProyecto(Long idPOAIProyecto)
            throws SpddExceptions;

    /**
     * Metodo que obtiene la copia poai por proyecto y por plan apertura anterior
     * @param idProyInversion        Long que representa el ID proyecto inversion a consultar
     * @param idPlanAperturaAnterior Long que representa el ID plan apertura a consultar
     * @param vigencia               Long que representa la Vigencia POAI a filtrar
     * @return una lista de tipo PaPOAIVProyectoHis que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVProyectoHis> obtenerTodosPorIdProyInversionYPlanAperturaHis(Long idProyInversion, Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions;

    /**
     * Obtiene los proyectos de inversion de POAI por plan apertura anterior
     *
     * @param idPlanAperturaAnterior ID plan apertura historico a filtrar
     * @param vigencia Vigencia a filtrar
     * @return lista de proyectos obtenidos
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaPOAIVProyectoHis> obtenerTodosPaPOAIVProyectoHisPorIdPlanAperturaAnterior(Long idPlanAperturaAnterior, Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaPOAIVProyecto por año, plan desarrollo y entidad
     *
     * @param anio año de la vigencia
     * @param idPlanDesarrollo id del plan de desarrollo
     * @param codigosEntidad lista de codigos de las entidades
     * @return lista de ids de los proyectos de inversion
     */
    List<Long> obtenerProyectosVaPoaiPorAnioYPlanDesarrolloYEntidad(Long anio, Long idPlanDesarrollo, List<String> codigosEntidad);

    /**
     * Metodo que permite obtener todos los PaPOAIVProyecto por año y proyecto
     *
     * @param anio año de la vigencia
     * @param proyectos lista de ids de los proyectos de inversion
     * @return lista de ids de los proyectos de inversion
     */
    List<Long> obtenerProyectosVaPoaiPorAnioYProyecto(Long anio, List<Long> proyectos);

    /**
     * Obtiene la lista de copia POAI por id apertura
     *
     * @param idPlanApertura id plan apertura a filtrar
     * @return resultados obtenidos
     */
    List<PaPOAIVProyecto> obtenerTodosPaPOAIVProyectoPorIdApertura(Long idPlanApertura);
}
