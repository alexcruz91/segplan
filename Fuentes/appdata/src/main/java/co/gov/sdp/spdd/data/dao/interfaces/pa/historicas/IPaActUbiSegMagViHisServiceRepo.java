package co.gov.sdp.spdd.data.dao.interfaces.pa.historicas;

import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegMagViHis;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de service repo que esta relacionado al Pa Act Ubi Seg Mag Vi His que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
public interface IPaActUbiSegMagViHisServiceRepo extends IOperacionesBasicasFacade<PaActUbiSegMagViHis, Long>, Serializable {

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagViHis por medio del identificador de ubiSeg
     * @param idUbiSeg                 Long que representa el identificador de ubiSeg
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagViHis que contiene la informacion filtrada
     */
    List<PaActUbiSegMagViHis> obtenerTodosPorIdUbiSegHis(Long idUbiSeg, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener todos el registro por su llave de unicidad
     * @param idUbiSeg     Long que representa el identificador de la ubiSeg
     * @param vigencia     Long que representa la vigencia
     * @param idValidacion Long que contiene el id de la validacion para filtrar la consulta
     * @return un objeto de tipo PaActUbiSegMagViHis que contiene la informacion filtrada
     */
    PaActUbiSegMagViHis obtenerPorIdUbiSegYVigenciaHis(Long idUbiSeg, Long vigencia, Long idValidacion);

    /**
     * Metodo que permite obtener todos los registros de PaActUbiSegMagViHis por medio del identificador de pa ubicacion
     * y el año de financiacion de PaActUbiSegMagViHis
     * @param idPaUbicacion            Long que representa el identificador de la ubicacion
     * @param yearFinanciacion         Long que representa el año de financiacion por el cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo PaActUbiSegMagViHis que contiene la informacion filtrada
     */
    List<PaActUbiSegMagViHis> obtenerTodosPorIdPaUbicacionYAnioFinanciacionHis(Long idPaUbicacion, Long yearFinanciacion, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite Obtener la sumatoria o consolidado de las maginitudes contratadas y magnitudes Entregadas de
     * todas las ubicaciones de una actividad segun la vigencia ingresada y su  yearFinanciacion
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return una lista de tipo String que contiene la informacion filtrada
     */
    List<String> obtenerConsolidadoDeMagnitudContratadaYMagnitudEntregadaPorYearFinanciacionYIdPaActividadYVigenciaHis(Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de una
     * actividad segun la vigencia ingresada y su  yearFinanciacion
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdPaActividadYVigenciaHis(Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas las ubicaciones de una actividad segun
     * la vigencia ingresada y su  yearFinanciacion
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idPaActividad            Long que representa el identificador de la actividad de PA
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdPaActividadYVigenciaHis(Long yearFinanciacion, Long idPaActividad, Long vigencia, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los recusos ejecutados de todas las ubicaciones de todas
     * las actividad del proyecto de inversion segun la vigencia ingresada y su  yearFinanciacion
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idProyInversion          Long que representa el identificador del proyecto de inversion
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosPorYearFinanciacionYIdProyInversionYVigenciaHis(Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior);

    /**
     * Metodo que permite obtener la sumatoria o consolidado de los giros de todas todas las ubicaciones de todas las
     * actividad del proyecto de inversion segun la vigencia ingresada y su  yearFinanciacion
     * @param yearFinanciacion         Long que representa el year de financiacion o la vigencia seleccionada en el filtro principal
     * @param idProyInversion          Long que representa el identificador del proyecto de inversion
     * @param vigencia                 Long que representa la vigencia de la tabla
     * @param idPlanValidacionAnterior Long que contiene el id del plan de validacion anterior para filtrar la consulta
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal obtenerConsolidadoDeGirosPorYearFinanciacionYIdProyInversionYVigenciaHis(Long yearFinanciacion, Long idProyInversion, Long vigencia, Long idPlanValidacionAnterior);


    /**
     * Metodo que permite obtener Seguimiento Ubicacion Magnitug Entregada His
     * @param idMetaPlan Long que contiene el id del Meta Plan para filtrar la consulta
     * @param vigencia   Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiSegMagViHis que contiene la informacion filtrada
     */
    List<PaActUbiSegMagViHis> obtenerSeguimientoUbicacionMagnitugEntregadaHis(Long idMetaPlan, Long vigencia);

    /**
     * Metodo que permite consultar todos los registros de la tabla SPDD_PA_ACT_UBI_SEG_MAG_VIG por ubicacion y planificacion
     * @param idUbicacion     Long que representa el Id ubicacion asociada
     * @param idPlanificacion Long que representa el Id planificacion asociada
     * @return una lista de registros encontrados
     */
    List<PaActUbiSegMagViHis> obtenerTodosPorIdPaUbicacionYPlanificacionHis(Long idUbicacion, Long idPlanificacion);
}
