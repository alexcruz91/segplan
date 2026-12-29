package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.spdd.data.model.pa.PaActUbiSegMagVig;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Seg Mag Vig que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Nicolas Zuluaga
 * @version 1.0 04/02/2021
 */
public interface IPaActUbiSegMagVigServiceRepo extends IOperacionesBasicasFacade<PaActUbiSegMagVig, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio del identificador de ubiSeg
     *
     * @param idUbiSeg Long que representa el identificador de ubiSeg
     * @return una lista de PaActUbiSegMagVig que contiene la informacion filtrada
     */
    List<PaActUbiSegMagVig> obtenerTodosPorIdUbiSeg(Long idUbiSeg);

    /**
     * Metodo que permite obtener todos el registro por su llave de unicidad
     *
     * @param idUbiSeg Long que representa el identificador de la ubiSeg
     * @param vigencia Long que representa la vigencia
     * @return un objeto de tipo PaActUbiSegMagVig que contiene la informacion filtrada
     */
    PaActUbiSegMagVig obtenerPorIdUbiSegYVigencia(Long idUbiSeg, Long vigencia);

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagVig por medio del identificador de pa ubicacion
     * y el año de financiacion de PaActUbiSegMagVig
     *
     * @param idPaUbicacion    Long que representa el identificador de la ubicacion
     * @param yearFinanciacion Long que representa el año de financiacion por el cual se quiere filtrar
     * @return una lista de PaActUbiSegMagVig que contiene la informacion filtrada
     */
    List<PaActUbiSegMagVig> obtenerTodosPorIdPaUbicacionYAnioFinanciacion(Long idPaUbicacion, Long yearFinanciacion);

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas y magnitudes Entregadas de
     * todas las ubicaciones de una actividad segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Vigencia de ingreso de información a filtrar
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista tipo String con los consolidados correspondientes
     */
    List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigencia(Long yearFinanciacion, Long idPaActividad, Long vigencia);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de una
     * actividad segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigencia(Long yearFinanciacion, Long idPaActividad, Long vigencia);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas las ubicaciones de una actividad
     * segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idPaActividad    Long que representa el identificador de la actividad de PA
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigencia(Long yearFinanciacion, Long idPaActividad, Long vigencia);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de todas
     * las actividad del proyecto de inversion segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param vigencia         Long que representa la vigencia de la tabla
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigencia(Long yearFinanciacion, Long idProyInversion, Long vigencia);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas todas las ubicaciones de todas las
     * actividad del proyecto de inversion segun la vigencia ingresada y su  yearFinanciacion
     *
     * @param yearFinanciacion Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idProyInversion  Long que representa el identificador del proyecto de inversion
     * @param vigencia         Long que representa el año o vigencia por la cual se quiere filtrar
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigencia(Long yearFinanciacion, Long idProyInversion, Long vigencia);


    /**
     * Metodo que permite obtener la magnitud entregada
     *
     * @param idMetaPlan Long que contiene el id del Meta Plan para filtrar la consulta
     * @param vigencia   Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiSegMagVig que contiene la informacion filtrada
     */
    List<PaActUbiSegMagVig> obtenerSeguimientoUbicacionMagnitugEntregada(Long idMetaPlan, Long vigencia);

    /**
     * Metodo que permite consultar todos los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG_VIG por ubicacion y planificacion
     *
     * @param idUbicacion     Long que representa el Id ubicacion asociada
     * @param idPlanificacion Long que representa el Id planificación asociada
     * @return una lista de registros encontrados
     */
    List<PaActUbiSegMagVig> obtenerTodosPorIdPaUbicacionYPlanificacion(Long idUbicacion, Long idPlanificacion);

    /**
     * Metodo que obtiene la ultima magnitud contratada por ubicacion, vigencia y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     */
    BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg);

    /**
     * Metodo que obtiene la ultima magnitud entregada por ubicacion, vigencia y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     */
    BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long idUbiSeg);

    /**
     * Metodo que obtiene la ultima magnitud contratada por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     */
    BigDecimal obtenerUltimaMagnitudContratadaPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg);

    /**
     * Metodo que obtiene la ultima magnitud entregada por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     */
    BigDecimal obtenerUltimaMagnitudEntregadaPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg);

    /**
     * Metodo que obtiene los ultimos recursos ejecutados por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     */
    BigDecimal obtenerUltimosRecursosEjecutadosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg);

    /**
     * Metodo que obtiene los ultimos giros por ubicacion, vigencia, vigencia origen y descarta el seguimiento indicado
     *
     * @param idPaUbicacion       Ubicacion a filtrar
     * @param yearFinanciacionAux vigencia origen a filtrar
     * @param vigencia            vigencia a filtrar
     * @param idUbiSeg            Si es null se ignora, de lo contrario ignora el ID respectivo
     * @return resultado obtenido
     */
    BigDecimal obtenerUltimosGirosPorUbicacionYYearFinanciacionYVigenciaEnt(Long idPaUbicacion, Long yearFinanciacionAux, Long vigencia, Long idUbiSeg);
}
