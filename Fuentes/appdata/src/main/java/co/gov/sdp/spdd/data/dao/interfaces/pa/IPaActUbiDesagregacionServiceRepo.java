package co.gov.sdp.spdd.data.dao.interfaces.pa;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiDesagAnuaSegDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaActUbiDesagregacion;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiDesagAnuaSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiDesagregacSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;
import org.springframework.data.repository.query.Param;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * Interface de service repo que esta relacionado a Pa Act Ubi Desagregacion que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/2020
 */
public interface IPaActUbiDesagregacionServiceRepo
        extends IOperacionesBasicasFacade<PaActUbiDesagregacion, Long>, Serializable {

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador del MetaProductoIndicador
     * Nota: Este metodo se utiliza para la seccion de Indicadores de Alcaldia local del CUS37.
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idMetaProdInd Long que representa el indicador del meta producto indicador
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal consultarSumatoriaDeMagnitudPorVigenciaOrigenYVigenciaYIdMetaProdInd(Long vigOrigen,
                                                                                    Long vigencia, Long idMetaProdInd);

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por proyecto de inversion y vigencia
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param vigencia      Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdPaUbicacionYVigencia(Long idPaUbicacion,
                                                                                           Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por proyecto de inversion y vigencia
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @param vigencia        Long que representa el año o vigencia por la cual se quiere filtrar
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdProyInversionYVigencia(Long idProyInversion,
                                                                                             Long vigencia) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos PaActUbiDesagregacion por idDesagrega
     * @param idDesagrega Long que representa el identificador del registro a buscar
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdDesagrega(@Param("idDesagrega") Long idDesagrega)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener la sumatoria de todas las magnitudes de los registros encontrados por VigenciaOrigen,
     * vigencia y el identificador de la ubicacion
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un BigDecimal con la sumatoria correspondiente
     */
    BigDecimal consultarSumatoriaDeMagnitudSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacion(Long vigOrigen, Long vigencia,
                                                                                               Long idPaUbicacion);

    /**
     * Meodo que permite obtener la cantidad de recursos registrados para la vigencia correspondiente por medio de los
     * datos ingresados
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @param vigencia      Long que representa la vigencia de la desagregacion
     * @param idPaUbicacion Long que representa el identificador de la ubicacion
     * @return un BigDecimal con el registro correspondiente
     */
    BigDecimal consultarRecursosSeguimientoPorIdPaUbicacionYVigenciaOrigenYVigencia(Long vigOrigen, Long vigencia,
                                                                                    Long idPaUbicacion);

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por idPaActividad
     * @param idPaActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdPaActividad(Long idPaActividad)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los PaActUbiDesagregacion por proyecto de inversion
     * @param idProyInversion Long que representa el identificador de un proyecto de inversion
     * @param anioFiltro      Long que contiene el año a filtrar
     * @return una lista de tipo PaActUbiDesagregacion que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PaActUbiDesagregacion> obtenerTodosPaActUbiDesagregacionPorIdProyInversion(Long idProyInversion, Long anioFiltro)
            throws SpddExceptions;

    /**
     * Metodo que permite obtener Consolidado De Recursos Ejecutados De Pa Act Ubi Seg Mag Vig Actividad
     * @param idActividad Long que representa el identificador de la actividad para filtrar la consulta
     * @return un BigDecimal que contiene el consolidado de los recursos
     */
    BigDecimal obtenerConsolidadoDeRecursosEjecutadosDePaActUbiSegMagVigActividad(Long idActividad);

    /**
     * Metodo que permite obtener Desagregacion Por Id Ubicacion Y Por Vigencia Origen
     * @param idPaUbicacion Long que contiene el id pa de la ubicacion para filtrar la consulta
     * @param vigOrigen     Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @return una lista de tipo PaActUbiDesagregacSeg que contiene la informacion filtrada
     */
    List<PaActUbiDesagregacSeg> obtenerDesagregacionPorIdUbicacionYPorVigenciaOrigen(Long idPaUbicacion, Long vigOrigen);

    /**
     * Metodo que permite consultar Sumatoria De Magnitud De Pa Act Ubi Desagregacion Seguimiento Por Vigencia Origen
     * Y Vigencia Y Id Pa Ubicacion Consolidado
     * @param vigOrigen                 Long que representa la vigencia origen, es decir la vigencia seleccionada en el filtro principal
     * @param vigencia                  Long que representa el año o vigencia por la cual se quiere filtrar
     * @param idsUbicacionesSeguimiento Lista tipo Long que representa la lista de identificadores de ubicación a consultar
     * @return un BigDecimal que contiene la sumatoria de las magnitudes
     */
    BigDecimal consultarSumatoriaDeMagnitudDePaActUbiDesagregacionSeguimientoPorVigenciaOrigenYVigenciaYIdPaUbicacionConsolidado(
            Long vigOrigen, Long vigencia, List<Long> idsUbicacionesSeguimiento);

    /**
     * Metodo que obtiene la sumatoria de magnitudes de desagregacion por vigencia e indicador sin tener en cuenta la vigencia origen
     * @param vigencia      Long que representa el año de desagregacion a consultar
     * @param idMetaProdInd Long que representa el ID meta prod indicador a consultar
     * @return un BigDecimal que contiene la sumatoria obtenida
     */
    BigDecimal consultarSumatoriaDeMagnitudPorVigenciaYIdMetaProdInd(Long vigencia, Long idMetaProdInd);

    /**
     * Metodo que retorna consulta que indica si la actividad a modificar tiene ubicaciones con anualizaciones de
     * vigencia menor o igual a la actual
     * @param vigenciaActual Long que representa el Parametro general de vigencia actual
     * @param idPaActividad  Long que representa el ID actividad a filtrar
     * @return una Lista con booleano que indica si se cumple la verificacion
     */
    List<PaActUbiDesagregacion> obtenerPorVigenciaMenorIgualYPaActividad(Long idPaActividad, Long vigenciaActual);


    /**
     * Metodo que elimina las anualizaciones de vigencia posterior de cada ubicación asociada a una actividad
     * @param idPaActividad Long que representa el ID pa actividad a filtrar
     * @param vigencia      Long que representa la vigencia base para detectar vigencias posteriores
     */
    void eliminarVigenciasPosterioresPorActividadYVigencia(Long idPaActividad, long vigencia);

    /**
     * Metodo que consulta los registros copia de seguimiento en anualizacion asociados a una ubicacion
     * @param idPaUbicacion Long que representa el ID ubicacion a filtrar
     * @return una Lista con los resultados obtenidos y filtrados
     */
    List<PaActUbiDesagAnuaSeg> obtenerDesagAnuaSegPorUbicacion(Long idPaUbicacion);

    /**
     * Metodo que elimina los registros de desagregacion asociados al desAnua seguimiento
     * @param idDesagrega Long que representa el ID desagrega anua a filtrar
     */
    void eliminarPaActUbiDesagregacionSegPorDesagAnuaSeg(Long idDesagrega);

    /**
     * Metodo que elimina el registro desAnua seguimiento
     * @param obj Objeto a eliminar de base de datos
     */
    void eliminarPaActUbiDesagAnuaSegDTO(PaActUbiDesagAnuaSegDTO obj);

    /**
     * Metodo que permite obtener el consolidado o suma de todas las magnitudes programadas por actividad con vigencia
     * igual a la parametrizada
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarSumatoriaDeMagnitudDesagregacionPorPaActividad(Long idPaActividad);

    /**
     * Metodo que permite obtener el promedio de magnitudes programadas por actividad hasta la vigencia parametrizada
     * @param idPaActividad Long que representa el identificador de la actividad
     * @return una lista con Dos bigdecimal, uno con el resultado y otro con la cantidad de años programados
     */
    List<BigDecimal> consultarPromedioProgramadoPorPaActividad(Long idPaActividad);

    /**
     * Metodo que permite obtener el promedio de magnitudes entregadas por actividad hasta la vigencia parametrizada
     * @param idPaActividad       Long que representa el identificador de la actividad
     * @param cantidadProgramados Integer que representa la cantidad de programados para calcular promedio
     * @return un BigDecimal que representa el valor de la sumatoria
     */
    BigDecimal consultarPromedioMagEntregadaPorPaActividad(Long idPaActividad, int cantidadProgramados);

    /**
     * Metodo que elimina las anualizaciones de vigencia posterior de cada ubicacion asociada a una actividad
     * @param idPaActividad Long que representa el ID pa actividad a filtrar
     * @param vigencia      Long que representa la vigencia base para detectar vigencias posteriores
     */
    void eliminarVigenciasPosterioresDesagregaAnuaPorActividadYVigencia(Long idPaActividad, long vigencia);

    /**
     * Metodo que consulta la ultima magnitud programada por la actividad de PA indicada
     * @param idPaActividad Long que representa el ID pa actividad a filtrar
     * @return un BigDecimal con el resultado obtenido
     * @throws SpddExceptions excepcion general de Segplan
     */
    BigDecimal consultarUltimaMagnitudProgramadaPorPaActividad(Long idPaActividad) throws SpddExceptions;

    /**
     * Consulta si la ubicación tiene solo programación de reservas para la vigencia actual
     *
     * @param idPaUbicacion ID ubicación a filtrar
     * @param vigencia      vigencia actual a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    List<PaActUbiDesagregacion> obtenerDesagregacionPorUbicacionVigenciaSoloReservas(Long idPaUbicacion, Long vigencia) throws SpddExceptions;
}
