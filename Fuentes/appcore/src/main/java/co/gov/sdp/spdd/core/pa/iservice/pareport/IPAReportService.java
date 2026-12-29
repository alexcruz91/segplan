package co.gov.sdp.spdd.core.pa.iservice.pareport;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReportesParamsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import net.sf.jasperreports.engine.JRException;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;

/**
 * Interface del Servicio encargado de manejar la logica para la generacion de
 * reportes de PA
 *
 * @author Juan Camilo Perilla J
 * @version 1.0 22/01/2021
 */
public interface IPAReportService {

    /**
     * Mérodo que genera el reporte de actividades sin ubicación de la inversión
     * para el proyecto cuyo id es recibido por parámetro.
     *
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param idProyecto       ID proyecto a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteActividadesSinUbicacion(String codigoProyecto, String nombreProyecto,
                                                              String entidadLocalidad, String planDesarrollo, String version, String vigencia, Long idProyecto)
            throws JRException, IOException, SQLException;

    /**
     * Método que me genera un informe de inconsistencias segun la informacion
     * ingresada
     *
     * @param peticion Informacion ingresada en un cuerpo de PaInconsistenciaDTO
     * @return reporte en base64 o respuesta de consumo
     * @throws SQLException   excepcion base de datos
     * @throws IOException    excepcion lectura o escritura archivo
     * @throws JRException    excepcion jasper
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO servicioGeneralGeneracionDeReportes(PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Método que me genera Reportes POAI con subreportes
     *
     * @param parametros    Parámetros necesarios para el reporte
     * @param rutaPlantilla Ruta del reporte elegido
     * @param nombreReporte Nombre del reporte elegido
     * @param subreporte    Lista de subreportes que seran usados por el principal
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @param async Indica si el reporte se debe generar en segundo plano
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura o escritura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO servicioGeneralReportesPoaiSubReportes(
            HashMap<String, Object> parametros, String rutaPlantilla, String nombreReporte,
            List<String> subreporte, boolean async) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo general para la exportación de reportes
     *
     * @param reporteDTO parametros necesarios para el reporte
     * @return un objeto de tipo  RespuestaReporteDTO que contiene una respuesta de exito o fracaso
     * @throws JRException    excepcion de consumo de jasperserver
     * @throws IOException    excepcion al intentar leer o escribir en un archivo
     * @throws SQLException   excepcion al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO servicioGenericoReportesPA(RespuestaReporteDTO reporteDTO) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite generar Reporte Actividades Con Ponderacion Menor A 100
     *
     * @param codigoProyecto   String que contiene el codigo del Proyecto para filtrar la consulta
     * @param nombreProyecto   String que contiene el nombre del Proyecto para filtrar la consulta
     * @param entidadLocalidad String que contiene la entidad Localidad para filtrar la consulta
     * @param planDesarrollo   String que contiene el plan de Desarrollo para filtrar la consulta
     * @param version          String que contiene la version para filtrar la consulta
     * @param vigencia         String que contiene la vigencia para filtrar la consulta
     * @param idProyecto       Long que contiene el id Proyecto para filtrar la consulta
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException  excepción de consumo de jasperserver
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReporteActividadesConPonderacionMenorA100(String codigoProyecto, String nombreProyecto,
                                                                         String entidadLocalidad, String planDesarrollo, String version, String vigencia, Long idProyecto)
            throws JRException, IOException, SQLException;

    /**
     * Metodo que permite generar Reporte Proyectos Con Ponderacion Menor A 100
     *
     * @param entidadLocalidad String que contiene la entidad Localidad para filtrar la consulta
     * @param planDesarrollo   String que contiene el plan de Desarrollo para filtrar la consulta
     * @param version          String que contiene la version para filtrar la consulta
     * @param vigencia         String que contiene la vigencia para filtrar la consulta
     * @param idPD             Long que contiene el id PD para filtrar la consulta
     * @param codigoEntidad    String que contiene el codigo Entidad para filtrar la consulta
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException  excepción de consumo de jasperserver
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReporteProyectosConPonderacionMenorA100(String entidadLocalidad, String planDesarrollo,
                                                                       String version, String vigencia, Long idPD, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Metodo que permite generar Reporte Politicas Sin Programacion En PA
     *
     * @param codigoProyecto   String que contiene el codigo del Proyecto para filtrar la consulta
     * @param nombreProyecto   String que contiene el nombre del Proyecto para filtrar la consulta
     * @param entidadLocalidad String que contiene la entidad Localidad para filtrar la consulta
     * @param planDesarrollo   String que contiene el plan de Desarrollo para filtrar la consulta
     * @param version          String que contiene la version para filtrar la consulta
     * @param vigencia         String que contiene la vigencia para filtrar la consulta
     * @param idProyecto       String que contiene el id del Proyecto para filtrar la consulta
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException  excepción de consumo de jasperserver
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReportePoliticasSinProgramacionEnPA(String codigoProyecto, String nombreProyecto,
                                                                   String entidadLocalidad, String planDesarrollo, String version, String vigencia, Long idProyecto)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 1 del CUS 046, correspondiente a la inconsistencia
     * "Proyectos con tareas de ultimo nivel de desagregación sin ponderación"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte1CUS046(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 2 del CUS 046, correspondiente a la inconsistencia
     * "Proyectos con descripcion de tareas “No desagregados” cuya ponderación
     * vertical de todas las tareas es diferente al 100%"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte2CUS046(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 3 del CUS 046, correspontiente a la inconsistencia
     * "Proyectos con descripcion de tareas “No desagregados” que no han sido
     * programados en la opcion “periodicidad” en la vigencia del plan"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte3CUS046(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 4 del CUS 046, correspondiente a la inconsistencia
     * "Proyectos con descripcion de tareas “No desagregados” y que en la opcion
     * “periodiciodad” tienen sumatoria diferente al 100%"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte4CUS046(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte CUS 044, correspondiente a la inconsistencia
     * "Actividades del proyecto de inversión que no tienen tarea del cronograma
     * asociada"
     *
     * @param vigencia       vigencia a filtrar
     * @param nombreProyecto nombre del proyecto a mostrar
     * @param idProyecto     ID proyecto a filtrar
     * @param numeroReporte  numero de reporte para ejecutar la consulta
     * @param parametros     parametros necesarios para ejecutar la consulta
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */

    RespuestaReporteDTO generarReporteCUS044(String vigencia, String nombreProyecto, Long idProyecto,
                                             Integer numeroReporte, HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte CUS 045, correspondiente a la inconsistencia
     * "Actividades del proyecto de inversión que no tienen tarea del cronograma
     * asociada"
     *
     * @param vigencia       vigencia a filtrar
     * @param nombreProyecto nombre del proyecto a mostrar
     * @param idProyecto     ID proyecto a filtrar
     * @param numeroReporte  numero de reporte para ejecutar la consulta
     * @param parametros     parametros necesarios para ejecutar la consulta
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */

    RespuestaReporteDTO generarReporteCUS045(String vigencia, String nombreProyecto, Long idProyecto,
                                             Integer numeroReporte, HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 6 del CUS 046, correspondiente a la inconsistencia
     * "Actividades del proyecto de inversión que no tienen tarea del cronograma
     * asociada"
     *
     * @param vigencia       vigencia a filtrar
     * @param nombreProyecto nombre del proyecto a mostrar
     * @param idProyecto     ID proyecto a filtrar
     * @param numeroReporte  numero de reporte para ejecutar la consulta
     * @param parametros     parametros necesarios para ejecutar la consulta
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */

    RespuestaReporteDTO generarReporteCUS046(String vigencia, String nombreProyecto, Long idProyecto,
                                             Integer numeroReporte, HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 6 del CUS 046, correspondiente a la inconsistencia
     * "Actividades del proyecto de inversión que no tienen tarea del cronograma
     * asociada"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte6CUS046(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia) throws JRException, IOException, SQLException;


    /**
     * Genera el reporte 1 del CUS136, correspondiente a la alerta "Actividades del
     * proyecto sin reporte de magnitud y/o recursos y sin observaciones"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @param codigoEntidad             Codigo de la entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte1CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia, String codigoEntidad) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 2 del CUS136, correspondiente a la alerta " Seguimiento de
     * recursos cuya sumatoria total reportada es diferente a la información de
     * presupuesto"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @param codigoEntidad             Codigo de la entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte2CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia, String codigoEntidad) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 3 del CUS136, correspondiente a la alerta " Ubicación de la
     * inversión con seguimiento de recursos y sin magnitudes"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @param codigoEntidad             Codigo de la entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte3CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia, String codigoEntidad) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 4 del CUS136, correspondiente a la alerta " Ubicación de la
     * inversión con seguimiento de magnitudes y sin recursos"
     *
     * @param entidadLocalidad          codigo de la entidad o localidad
     * @param planDesarrollo            plan de desarrollo a mostrar
     * @param version                   version a mostrar
     * @param vigencia                  vigencia a filtrar
     * @param codigoProyecto            codigo del proyecto a filtrar
     * @param nombreProyecto            nombre del proyecto a mostrar
     * @param idProyecto                ID proyecto a filtrar
     * @param consecutivoInconsistencia consecutivo inconsistencia a mostrar o filtrar
     * @param codigoEntidad             Codigo de la entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte4CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto,
                                              String consecutivoInconsistencia, String codigoEntidad) throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 5 del CUS136, correspondiente a la alerta " La suma total
     * de los Crps asociados a las actividades del proyecto supera el total del
     * valor del proyecto tanto para valor neto (Compromisos) como para giros"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte5CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 6 del CUS136, correspondiente a la alerta "La suma total de
     * los Crps asociados a las actividades del proyecto es inferior al total del
     * valor del proyecto tanto para valor neto (Compromisos) como para giros"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte6CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 7 del CUS136, correspondiente a la alerta "Actividades con
     * crps asociados sin información del valor neto ingresado"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte7CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 8 del CUS136, correspondiente a la alerta "Actividades con
     * crps asociados sin información del valor giro ingresado"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte8CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 9 del CUS136, correspondiente a la alerta "La sumatoria de
     * los recursos de seguimiento de las ubicaciones asociadas a la actividad son
     * superiores o inferiores al total de los recursos de la actividad que fueron
     * asociados a través de Crps. Esto solo para el caso de Alcaldías Locales"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte9CUS136(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 1 del CUS137, correspondiente a la alerta "Proyecto de
     * Inversión con grupo etario programado en plan de acción y sin seguimiento"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte1CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 2 del CUS137, correspondiente a la alerta "Proyecto de
     * Inversión con grupos/situaciones/condiciones/sectores programado en plan de
     * acción y sin seguimiento"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte2CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 3 del CUS137, correspondiente a la alerta "Proyecto de
     * Inversión con seguimiento de grupo etario superior al programado en Plan de
     * Acción"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte3CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 4 del CUS137, correspondiente a la alerta "Proyecto de
     * Inversión con seguimiento de grupos/situaciones/condiciones/sectores superior
     * al programado en plan de acción"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte4CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 5 del CUS137, correspondiente a la alerta "Proyecto de
     * Inversión con grupo etario y/o grupos/situaciones/condiciones/sectores
     * programado en plan de acción y sin seguimiento"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte5CUS137(String entidadLocalidad, String planDesarrollo, String version,
                                              String vigencia, String codigoProyecto, String nombreProyecto, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Genera el reporte 24 CUS 044, correspondiente a la alerta "Proyecto de
     * Inversión con grupo etario y/o grupos/situaciones/condiciones/sectores
     * programado en plan de acción y sin seguimiento"
     *
     * @param entidadLocalidad codigo de la entidad o localidad
     * @param planDesarrollo   plan de desarrollo a mostrar
     * @param version          version a mostrar
     * @param vigencia         vigencia a filtrar
     * @param codigoProyecto   codigo del proyecto a filtrar
     * @param nombreProyecto   nombre del proyecto a mostrar
     * @param idProyecto       ID proyecto a filtrar
     * @param codigoEntidad    codigo entidad a filtrar
     * @return reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte24CUS044(String codigoProyecto, String nombreProyecto, String entidadLocalidad,
                                               String planDesarrollo, String version, String vigencia, Long idProyecto, String codigoEntidad)
            throws JRException, IOException, SQLException;

    /**
     * Reporte 1 de Inconsistencias POAI
     *
     * @param planDesarrollo   plan de desarrollo a mostrar   plan de desarrollo
     * @param vigencia         vigencia a filtrar         vigencia
     * @param codigoEntidad    codigo de la entidad
     * @param idProyInversion  proyecto de la inversión
     * @param idPlanDesarrollo ID del plan de desarrollo
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporte1CUS82(
            String planDesarrollo, String vigencia, List<String> codigoEntidad, Long idProyInversion, Long idPlanDesarrollo)
            throws JRException, IOException, SQLException;

    /**
     * Metodo que permite generar Reporte Grupo Etario Sin Programacion
     *
     * @param parametros HashMap que contiene la informacion necesaria para generar el reporte
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteGrupoEtarioSinProgramacion(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException;

    /**
     * Metodo que permite generar Reporte Proyecto Recursos Sin Programar
     *
     * @param parametros HashMap que contiene la informacion necesaria para generar el reporte
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteProyectoRecursosSinProgramar(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException;

    /**
     * Metodo que permite generar Reporte Atividades Vigentes Sin Programacion
     *
     * @param parametros HashMap que contiene la informacion necesaria para generar el reporte
     * @return bjeto de tipo RespuestaReporteDTO que contiene el reporte filtrado
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteAtividadesVigentesSinProgramacion(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException;

    /**
     * Metodo que permite obtener el pa del plan de desarrollo seleccionado
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaAllSelectPdd() throws SpddExceptions;

    /**
     * Metodo general para obtener las fechas de corte y pasarlas como parametro
     *
     * @param idPlanificacion Long que representa la planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene fecha corte
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanificacionDTO obtenerPlanificacionPorId(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo general para obtener las fechas de corte de plan apertura
     *
     * @param idPlanificacion Long que representa la planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanAperturaDTO que contiene fecha corte
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanAperturaDTO obtenerFechaCorteReporteApertura(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo general para obtener las fechas de corte y pasarlas como parametro
     *
     * @param idPlanificacion Long que representa la planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanValidacionDTO que contiene fecha corte
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanValidacionDTO obtenerFechaCorteReporteValidacion(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener la version PA
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaSelectVersion() throws SpddExceptions;

    /**
     * Metodo que permite obtener la versión Pa de la entidad
     *
     * @param idArgumento     Long que contiene el id del arguemento para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaSelectEntidad(Long idArgumento, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener la ultima version de la entidad
     *
     * @param idArgumento Long que contiene el id del arguemento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaSelectEntidadUltimaVersion(Long idArgumento) throws SpddExceptions;

    /**
     * Método que me permite obtener ids de ubicacion por idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     *
     * @param param paramentro de uso general que contiene varios valores separados por -, incluye idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarPaUiIdUbicacion_Sv(String param) throws SpddExceptions;


    /**
     * Método que me permite obtener codigos, tipos y ids de ubicacion por idUbicacion
     *
     * @param idUbicacion lista de ids de ubicaciones para filtrar
     * @return objeto GenericoDTO con informacion filtrada
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO consultarPaUiCodUbicacion_Sv(List<Long> idUbicacion) throws SpddExceptions;
    //********************* Junior Bonilla - Savne SAS - Reportes PA CRP*********************

    /**
     * Metodo que obtiene lista de todos los planes de desarrollo
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getCrpSelectPddSv() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades alcaldias
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPACRPSelectEntidadSv() throws SpddExceptions;

    /**
     * Metodo que obtiene parametros para validacion de historico, actual por plan de desarrollo
     *
     * @param param String de uso general para enviar multiples valores separados por - tiene plan de desarrollo y entidad
     * @return una lista de tipo GenericoDTO con valores correspondientes
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPACRPGetParametersSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de proyectos por entidad
     *
     * @param param de uso general para enviar multiples valores separados por - aunque actualmente solo se recibe el codigo de entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPACRPSelectProjectSv(String param) throws SpddExceptions;


    //********************* Junior Bonilla - Savne SAS - Reportes PA POAI*********************

    /**
     * Metodo que obtiene lista de anios por plan de desarrollo
     *
     * @param pdd plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPAPOAISelectAnioSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectEntidadSv() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de localidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectLocalidadSv() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de ubicaciones UPZ por localidad
     *
     * @param localidad localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectUpzSv(String localidad) throws SpddExceptions;

    /**
     * Metodo que obtiene validacion de entidades si es alcaldia o no
     *
     * @param entidad entidad para validar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectValidarEntidadSv(String entidad) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de ubicaciones UPR por localidad
     *
     * @param localidad localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectUprSv(String localidad) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de departamentos
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectDepartamentoSv() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de municipios por departamento
     *
     * @param departamento departamento para filtrar los municipios
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectMunicipioSv(String departamento) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de ubicaciones por municipio y departamento
     *
     * @param param String que contiene la informacion del departamento y municipio
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectUbicacionesSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Proyectos dependiendo de anio de vigencia, id_entidad, anio y plan de desarrollo
     *
     * @param param de uso general para enviar multiples valores separados por - contiene id_entidad, anio, plan de desarrollo y anio de vigencia
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectProyectoSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de sectores
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectSectorSv() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades por sector
     *
     * @param sector sector para filtrar las entidades
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectEntidadSecSv(String sector) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de cod_nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectNivel1Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de cod_nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectNivel2Sv(String param) throws SpddExceptions;
    //********************* Junior Bonilla - Savne SAS - Reportes PA IA*********************

    /**
     * Metodo que obtiene lista Procesos que se realiza a las planificacionesde del modulo de reportes Inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectVersionSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Fecha de reporte por proceso del modulo de reportes Inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectFechaSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades por reporte del modulo de reportes Inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectEntidadSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de proyectos del modulo de reportes Inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, anio, version, planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectProyectoSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de tipos de inconsistencias y alertas del modulo de reportes Inconsistencias y alertas
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectTipoSv() throws SpddExceptions;

    /**
     * Metodo que obtiene fecha inicio y final de una planificacion del modulo de reportes Inconsistencias y alertas
     *
     * @param plan planificacion para obtener valores
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaDateByPlanSv(String plan) throws SpddExceptions;

    //********************* Junior Bonilla - Savne SAS - Reportes PA Componente de gestion*********************

    /**
     * Metodo que obtiene lista Proceso que se realiza a las planificaciones del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectVersionSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Fechas de reporte de proceso del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectFechaSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectEntidadSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del modulo de reportes Componente de gestion nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectNivel1Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del modulo de reportes Componente de gestion nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version, planificacion y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectNivel2Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Sectores de clasificación de las entidades del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version, planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectSectorSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades alcaldias del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version, planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectAlcaldiaSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de lineas de inversion del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version, alcaldia y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectLineaInversionSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de equipamientos del modulo de reportes Ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, entidad y proyecto
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUiSelectEquipamientoSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene estado de planificacion del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el version, planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectValidatePLanificaionSv(String param) throws SpddExceptions;

    //********************* Junior Bonilla - Savne SAS - Reportes PA CT*********************

    /**
     * Metodo que obtiene lista de Proyectos de inversión del modulo de reportes cronograma de tareas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectProyectoSv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectNivel1Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectNivel2Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 3
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, nivel 1 y nivel 2
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectNivel3Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene cantidad de niveles de un plan de desarrollo de nivel 3 del modulo de reportes cronograma de tareas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte y plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectnivelsPddSv(String param) throws SpddExceptions;

    //*********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de inversion*********************

    /**
     * Metodo que obtiene lista entidades del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUISelectEntidad_Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista proyectos del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUISelectProyecto_Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista Metas del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUISelectMetas_Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 3
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 1 y nivel 2
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUISelectNivel3_Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 4
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 3
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUISelectNivel4_Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 5
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el  plan de desarrollo, nivel 4
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUISelectNivel5_Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 6
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 5
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUISelectNivel6_Sv(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 7
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 6
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUISelectNivel7_Sv(String param) throws SpddExceptions;
    //*********************Fernando Manjarres Reportes PA Corpodesarrollo*********************

    /**
     * Metodo que permite obtener Pdd_Sv PaCi
     *
     * @param reporte String que contiene el reporte
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectPddSv(String reporte) throws SpddExceptions;

    /**
     * Metodo que permite obtener Anio_Sv del PaCi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectAnioSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Version_Sv PaCi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectVersionSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Fecha_Sv del PaCi
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectFechaSv(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidad_Sv del Pa Ci
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectEntidadSv(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Sector_Sv de PaCi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectSectorSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Nivel1_Sv de PaCi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectNivel1Sv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Nivel2_Sv de Pa Ci
     *
     * @param nivel1 String que contiene el nivel 1  para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectNivel2Sv(String nivel1) throws SpddExceptions;

    /**
     * Reporte 2 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg1CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 2 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg2CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 3 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg3CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 4 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg4CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 5 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg5CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 6 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg6CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 7 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg7CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 8 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg8CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 9 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg9CUS136(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 10 de Inconsistencias Seguimiento CUS 136
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg10CUS136(HashMap<String, Object> parametros)
            throws JRException, IOException, SQLException;

    /**
     * Reporte 1 de Inconsistencias Seguimiento CUS 137
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg1CUS137(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 2 de Inconsistencias Seguimiento CUS 137
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg2CUS137(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 3 de Inconsistencias Seguimiento CUS 137
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg3CUS137(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 4 de Inconsistencias Seguimiento CUS 137
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg4CUS137(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 1 de Inconsistencias Seguimiento CUS 139
     *
     * @param parametros      Parámetros necesarios para el reporte
     * @param esPdl           indica si es plan local o distrital
     * @param idPlanificacion Long que contiene el id de planificaion para realizar la consulta
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura o escritura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO generarReporteSeg1CUS138(HashMap<String, Object> parametros, Long idPlanificacion, boolean esPdl) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Reporte 2 de Inconsistencias Seguimiento CUS 138
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg2CUS138(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 3 de Inconsistencias Seguimiento CUS 138
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg3CUS138(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 4 de Inconsistencias Seguimiento CUS 138
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg4CUS138(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 1 de Inconsistencias Seguimiento CUS 139
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg1CUS139(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;

    /**
     * Reporte 2 de Inconsistencias Seguimiento del CUS 139
     *
     * @param parametros Parámetros necesarios para el reporte
     * @return reporte en base64 o respuesta de consumo reporte o excepción
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura o escritura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteSeg2CUS139(HashMap<String, Object> parametros) throws JRException, IOException, SQLException;


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo UI*********************

    /**
     * Metodo que permite obtener el TemaT_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectTemaTSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Politica_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectPoliticaSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Proyecto_Sv del Pa Ui
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectProyectoSv(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Etario_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectEtarioSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Condiciones_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectCondicionesSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Localizacion_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectLocalizacionSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Localidad_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectLocalidadSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el UPZ_Sv del Pa Ui
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectUPZSv(String localidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener el UPR_Sv del Pa Ui
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectUPRSv(String localidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Departamento_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectDepartamentoSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Municipio_Sv del Pa Ui
     *
     * @param depa String que contiene el departamento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectMunicipioSv(String depa) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Nivel_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectNivelSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener NivelV_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectNivelVSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener MetaP_Sv del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectMetaPSv(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite consumir el reporte consolidado con los parámetros enviados
     *
     * @param peticion DTO con datos a generar el reporte
     * @return reporte en base64 o respuesta de consumo
     * @throws SQLException   excepcion base de datos
     * @throws IOException    excepcion lectura o escritura archivo
     * @throws JRException    excepcion jasper
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReporteConsolidadoAbrirCerrar(PaAfsPlanAperturaDTO peticion) throws SpddExceptions, JRException, SQLException, IOException;

    /**
     * Metodo que permite consultar Proyectos Inversion
     *
     * @param codigoEntidad    String que contiene el codigo Entidad para filtrar la consulta
     * @param idPlanDesarrollo Long que contiene el id Plan de Desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarProyectosInversion(String codigoEntidad, Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener Ubi Detalle Departamentos
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerUbiDetalleDepartamentos() throws SpddExceptions;

    /**
     * Metodo que permite obtener Ubi Detalle Ciudades
     *
     * @param codDepartamento String que contiene el codigo del Departamento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerUbiDetalleCiudades(String codDepartamento) throws SpddExceptions;

    /**
     * Metodo que permite obtener Politica Publica Por Plan de Desarrollo
     *
     * @param idPlanDesarrollo long que contiene el id del Plan de Desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPoliticaPublicaPorPlandeDesarrollo(long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Upz Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return un objeto de tipo GenericoDTO que contiene la informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasUpzVistaUbicacion(String nombreLoc) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Upr Vista Ubicacion
     *
     * @param nombreLoc String que representa el nombre de la locacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasUprVistaUbicacion(String nombreLoc) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades Por Sector
     *
     * @param version         Long que contiene la version para filtrar la consulta
     * @param codigoSector    String que contiene el codigo del Sector para filtrar la consulta
     * @param idPlanificacion Long que contiene el id de Planificacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesPorSector(Long version, String codigoSector, Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo que permite obtener Entidades Por Sector Ultima Version
     *
     * @param version      Long que contiene la version para filtrar la consulta
     * @param codigoSector String que contiene el codigo del Sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesPorSectorUltimaVersion(Long version, String codigoSector) throws SpddExceptions;

    /**
     * Método que obtiene las localidades de la vista V_LOCALIDADES_EVW
     *
     * @return reporte en base64 o respuesta de consumo lista de localidades encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerLocalidadeaEVW() throws SpddExceptions;

    /**
     * Metodo que permite obtener Condiciones Poblacion Por Id Poblacion
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene el id del la poblacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerCondicionesPoblacionPorIdPoblacion(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener el ID_LS_ETNICO de condicion poblacional por id poblacion
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene el id del la poblacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerArgumentoCondicionesPoblacionPorIdPoblacion(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion de manera historica segun los filtros
     * de la consulta de ubicación de la inversion
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyectosHistoricosUbicacionDeLaInversion(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion de manera historica segun los filtros
     * de la consulta de los reportes de POAI
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyectosHistoricosPoai(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;


    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion de manera historica segun los filtros
     * de la consulta de los reportes de Inconsistencias y alertas en seguimiento
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyectosHistoricosIaSeguimiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;


    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion de manera historica segun los filtros
     * de la consulta de los reportes de Inconsistencias y alertas en apertura
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyectosHistoricosIaApertura(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion de version actual segun los filtros
     * de la consulta de los reportes de POAI
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerProyectosVaPoai(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Obtiene la lista de plan apertura de POAI vigente de acuerdo a una entidad
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @param anio          Vigencia a filtrar
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general Segplan
     */
    GenericoDTO obtenerListaPlanificacionesVigentesPOAI(String codigoEntidad, Long anio) throws SpddExceptions;
}
