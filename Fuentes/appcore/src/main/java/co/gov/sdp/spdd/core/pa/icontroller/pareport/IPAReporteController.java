package co.gov.sdp.spdd.core.pa.icontroller.pareport;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReportesParamsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.dto.report.FiltroProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import net.sf.jasperreports.engine.JRException;
import org.springframework.web.bind.annotation.RequestBody;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

/**
 * Controlador encargado de exponer los servicios para los reportes de PA
 *
 * @author Juan Camilo Perilla
 * @author Juan David Arango
 * @version 1.0 22/01/2021
 */
public interface IPAReporteController {

    /**
     * Controlador que retorna un reporte con las actividades sin ubicacion del
     * proyecto de inversion cuyo id y datos relacionados son recibidos por
     * parametro.
     *
     * @param parametros Hashmap con los datos necesarios para generar el reporte
     * @return Reporte en base64 o respuesta del consumo
     * @throws JRException  error excepcion Jasper
     * @throws IOException  error excepcion archivo
     * @throws SQLException error excepcion base de datos
     */
    RespuestaReporteDTO generarReporteActividadesSinUbicacion(Map<String, Object> parametros)
            throws JRException, IOException, SQLException;

    /**
     * Servicio rest que retorna el reporte de Proyecto con recursos, sin programar en plan de acción
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     */
    RespuestaReporteDTO generarReporteProyectoRecursosSinProgramar(HashMap<String, Object> parametros);

    /**
     * c Actividades vigentes en Banco de Proyectos son programación en Plan de Acción
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     */
    RespuestaReporteDTO generarReporteAtividadesVigentesSinProgramacion(@RequestBody HashMap<String, Object> parametros);

    /**
     * Servicio rest que retorna el reporte de Proyecto de Inversión con grupo etario definido en Banco de Proyectos sin programación en Plan de Acción
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     */
    RespuestaReporteDTO generarReporteGrupoEtarioSinProgramacion(@RequestBody HashMap<String, Object> parametros);


    /**
     * Metodo que permite generar Reporte Proyecto Inversion Politicas Publicas Asociadas
     *
     * @param parametros necesarios para realizar la consulta
     * @return objeto de tipo RespuestaReporteDTO que contiene el reporte
     * @throws JRException  excepción de consumo de jasperserver
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReporteProyectoInversionPoliticasPublicasAsociadas(Map<String, Object> parametros)
            throws JRException, IOException, SQLException;

    /**
     * Método que me genera un informe de inconsistencias segun la informacion ingresada
     *
     * @param peticion Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     * @throws JRException  error excepcion Jasper
     * @throws IOException  error excepcion archivo
     * @throws SQLException error excepcion base de datos
     */
    RespuestaReporteDTO servicioGeneralGeneracionDeReportes(PaInconsistenciaDTO peticion)
            throws JRException, IOException, SQLException;

    /**
     * Método que me genera Reportes POAI con subreportes
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     * @throws JRException  error excepcion Jasper
     * @throws IOException  error excepcion archivo
     * @throws SQLException error excepcion base de datos
     */
    RespuestaReporteDTO servicioGeneralReportesPoaiSubReportes(PaPoaiReportDTO parametros)
            throws JRException, IOException, SQLException;

    /**
     * Método que genera Reportes Cronograma de tareas con subreportes
     *
     * @param peticion Peticion con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     * @throws JRException  error excepcion Jasper
     * @throws IOException  error excepcion archivo
     * @throws SQLException error excepcion base de datos
     */
    RespuestaReporteDTO servicioGeneralReportesCtSubReportes(PaCtReportDTO peticion)
            throws JRException, IOException, SQLException;

    /**
     * Método que me genera Reportes Componente de gestion con subreportes
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     * @throws JRException    error excepcion Jasper
     * @throws IOException    error excepcion archivo
     * @throws SQLException   error excepcion base de datos
     * @throws SpddExceptions excepcion general segplan
     */
    RespuestaReporteDTO servicioGeneralReportesCgSubReportes(PaCgReportDTO parametros)
            throws JRException, IOException, SQLException, SpddExceptions;


    /**
     * Método que me genera Reportes Componente de gestion con subreportes
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     * @throws JRException  error excepcion Jasper
     * @throws IOException  error excepcion archivo
     * @throws SQLException error excepcion base de datos
     */
    RespuestaReporteDTO servicioGeneralReportesCiSubReportes(PaCgReportDTO parametros)
            throws JRException, IOException, SQLException;

    /**
     * Método que me genera Reportes inconsistenacias y alertas con subreportes
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     * @throws JRException  error excepcion Jasper
     * @throws IOException  error excepcion archivo
     * @throws SQLException error excepcion base de datos
     */
    RespuestaReporteDTO servicioGeneralReportesIaSubReportes(PaIaReportDTO parametros)
            throws JRException, IOException, SQLException;

    /**
     * Método que me genera Reportes CRP con subreportes
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     * @throws JRException  error excepcion Jasper
     * @throws IOException  error excepcion archivo
     * @throws SQLException error excepcion base de datos
     */
    RespuestaReporteDTO servicioGeneralReportesCrpSubReportes(PaCrpReportDTO parametros)
            throws JRException, IOException, SQLException;


    /**
     * Método que me genera Reportes Ubicacion de inversion con subreportes
     *
     * @param parametros Hashmap con datos necesarios para generar el reporte
     * @return Reporte en base 64 o respuesta de consumo
     * @throws JRException  error excepcion Jasper
     * @throws IOException  error excepcion archivo
     * @throws SQLException error excepcion base de datos
     */
    RespuestaReporteDTO servicioGeneralReportesUiSubReportes(PaUiReportDTO parametros)
            throws JRException, IOException, SQLException;

    /**
     * Metodo general para la exportación de reportes
     *
     * @param reporteDTO parametros necesarios para el reporte
     * @return un objeto de tipo  RespuestaReporteDTO que contiene una respuesta de exito o fracaso
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO servicioGenericoReportesPA(RespuestaReporteDTO reporteDTO) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Método que me permite obtener ids de ubicacion por idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     *
     * @param param paramentro de uso general que contiene varios valores separados por -, incluye idPlanDesarrollo, idMeta,idProyecto, nivel1, nivel2, nivel3, nivel4, nivel5, nivel6,nivel7 y equipamiento
     * @return un objetoDTO de tipo GenericoDTO con la informacion filtrada
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO consultarPaUiIdUbicacion_Ct(String param) throws SpddExceptions;


    /**
     * Método que me permite obtener codigos, tipos y ids de ubicacion por idUbicacion
     *
     * @param idUbicacion lista de ids de ubicaciones para filtrar
     * @return objeto GenericoDTO con informacion filtrada
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO consultarPaUiCodUbicacion_Ct(String idUbicacion) throws SpddExceptions;
    //********************* Junior Bonilla - Savne SAS - Reportes PA CRP CI*********************

    /**
     * Metodo que obtiene lista de todos los planes de desarrollo
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getCRPSelectPdd_Ct() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades alcaldias
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPACRPSelectEntidad_Ct() throws SpddExceptions;

    /**
     * Metodo que obtiene parametros para validacion de historico, actual por plan de desarrollo
     *
     * @param param String de uso general para enviar multiples valores separados por - tiene plan de desarrollo y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPACRPGetParameters_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de proyectos por entidad
     *
     * @param param de uso general para enviar multiples valores separados por - aunque actualmente solo se recibe el codigo de entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPACRPSelectProject_Ct(String param) throws SpddExceptions;


    //********************* Junior Bonilla - Savne SAS - Reportes PA POAI*********************

    /**
     * Metodo que obtiene lista de anios por plan de desarrollo
     *
     * @param pdd plan de desarrollo para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPAPOAISelectAnio_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectEntidad_Ct() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de localidades
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectLocalidad_Ct() throws SpddExceptions;

    /**
     * Metodo que obtiene validacion de entidades si es alcaldia o no
     *
     * @param entidad entidad para validar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectValidarEntidad_Ct(String entidad) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de ubicaciones UPZ por localidad
     *
     * @param localidad localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectUpz_Ct(String localidad) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de ubicaciones UPR por localidad
     *
     * @param localidad localidad para filtrar
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectUpr_Ct(String localidad) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de departamentos
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectDepartamento_Ct() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de municipios por departamento
     *
     * @param departamento departamento para filtrar los municipios
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectMunicipio_Ct(String departamento) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de ubicaciones por municipio y departamento
     *
     * @param param String que contiene la informacion del departamento y municipio
     * @return una lista de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectUbicaciones_Ct(String param) throws SpddExceptions;


    /**
     * Metodo que obtiene lista de Proyectos dependiendo de anio de vigencia, id_entidad, anio y plan de desarrollo
     *
     * @param param de uso general para enviar multiples valores separados por - contiene id_entidad, anio, plan de desarrollo y anio de vigencia
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectProyecto_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de sectores
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectSector_Ct() throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades por sector
     *
     * @param sector sector para filtrar las entidades
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectEntidadSec_Ct(String sector) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de cod_nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectNivel1_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de nombres de los niveles del plan de desarrollo de cod_nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por - contiene  plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaPOAISelectNivel2_Ct(String param) throws SpddExceptions;

    //********************* Junior Bonilla - Savne SAS - Reportes PA IA*********************

    /**
     * Metodo que obtiene lista Procesos que se realiza a las planificacionesde del modulo de reportes Inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectVersion_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Fecha de reporte por proceso del modulo de reportes Inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectFecha_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades por reporte del modulo de reportes Inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectEntidad_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de proyectos del modulo de reportes Inconsistencias y alertas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, anio, version, planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectProyecto_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de tipos de inconsistencias y alertas del modulo de reportes Inconsistencias y alertas
     *
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaSelectTipo_Ct() throws SpddExceptions;

    /**
     * Metodo que obtiene fecha inicio y final de una planificacion del modulo de reportes Inconsistencias y alertas
     *
     * @param plan planificacion para obtener valores
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaIaDateByPlan_Ct(String plan) throws SpddExceptions;

    //********************* Junior Bonilla - Savne SAS - Reportes PA CG*********************

    /**
     * Metodo que obtiene lista Proceso que se realiza a las planificaciones del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo y anio
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectVersion_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Fechas de reporte de proceso del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectFecha_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y version
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectEntidad_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del modulo de reportes Componente de gestion nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectNivel1_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombres de los niveles del plan de desarrollo del modulo de reportes Componente de gestion nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version, planificacion y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectNivel2_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Sectores de clasificación de las entidades del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version, planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectSector_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de entidades alcaldias del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version, planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectAlcaldia_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de lineas de inversion del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio, version, alcaldia y planificacion
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectLineaInversion_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de equipamientos del modulo de reportes Ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, entidad y proyecto
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaUiSelectEquipamiento_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene estado de planificacion del modulo de reportes Componente de gestion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el version, planificacion y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCgSelectValidatePLanificaion_Ct(String param) throws SpddExceptions;

    //********************* Junior Bonilla - Savne SAS - Reportes PA CT*********************

    /**
     * Metodo que obtiene lista de Proyectos de inversión del modulo de reportes cronograma de tareas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectProyecto_Ct(String param) throws SpddExceptions;


    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 1
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, anio y entidad
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectNivel1_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 2
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, y nivel 1
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectNivel2_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes cronograma de tareas nivel 3
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo, nivel 1 y nivel 2
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectNivel3_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene cantidad de niveles de un plan de desarrollo de nivel 3 del modulo de reportes cronograma de tareas
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte y plan de desarrollo
     * @return un objeto de tipo GenericoDTO con la lista correspondiente
     * @throws SpddExceptions error excepción general
     */
    GenericoDTO getPaCtSelectnivelsPdd_Ct(String param) throws SpddExceptions;

//*********************Junior Bonilla - Savne SAS - Reportes PA Ubicacion de inversion*********************

    /**
     * Metodo que obtiene lista entidades del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO getPaUISelectEntidad_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista proyectos del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO getPaUISelectProyectos_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista Metas del plan de desarrollo del modulo de reportes ubicacion de inversion
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el reporte, plan de desarrollo
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO getPaUISelectMetas_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 3
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 1 y nivel 2
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO getPaUISelectNivel3_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 4
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 3
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO getPaUISelectNivel4_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 5
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 4
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO getPaUISelectNivel5_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 6
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 5
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO getPaUISelectNivel6_Ct(String param) throws SpddExceptions;

    /**
     * Metodo que obtiene lista de Nombre de los niveles del plan de desarrollo del modulo de reportes ubicacion de inversion nivel 7
     *
     * @param param de uso general para enviar multiples valores separados por - contiene el plan de desarrollo, nivel 6
     * @return Lista de select Generico con resultados obtenidos
     * @throws SpddExceptions error excepción general
     */
    public GenericoDTO getPaUISelectNivel7_Ct(String param) throws SpddExceptions;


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
     * @param idPlanificacion planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanificacionDTO que contiene fecha corte
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanificacionDTO obtenerPlanificacionPorId(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo general para obtener las fechas de corte de plan apertura
     *
     * @param idPlanificacion planificación para obtener fecha corte
     * @return un objeto de tipo PaAfsPlanAperturaDTO que contiene fecha corte
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaAfsPlanAperturaDTO obtenerFechaCorteReporteApertura(Long idPlanificacion) throws SpddExceptions;

    /**
     * Metodo general para obtener las fechas de corte de plan apertura
     *
     * @param idPlanificacion planificación para obtener fecha corte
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
     */
    GenericoDTO getPaSelectEntidad(Long idArgumento, Long idPlanificacion);

    /**
     * Obtiene la lista de plan apertura de POAI vigente de acuerdo a una entidad
     *
     * @param codigoEntidad codigo entidad a filtrar
     * @param anio          Vigencia a filtrar
     * @return resultados obtenidos
     */
    GenericoDTO obtenerListaPlanificacionesVigentesPOAI(String codigoEntidad, Long anio);

    /**
     * Metodo que permite obtener la ultima version de la entidad
     *
     * @param idArgumento Long que contiene el id del arguemento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaSelectEntidadUltimaVersion(Long idArgumento) throws SpddExceptions;

    //*********************Fernando Manjarres Reportes PA Corpodesarrollo CI*********************

    /**
     * Metodo que permite obtener Pa Ci del Pdd_Ct
     *
     * @param reporte String que contiene el reporte para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectPdd_Ct(String reporte) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Pa Ci del Anio_Ct
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectAnio_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Version_Ct de Pa Ci
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectVersion_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Fecha_Ct del PaCi
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectFecha_Ct(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Entidad_Ct del PaCi
     *
     * @param para String que contiene el parametro para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectEntidad_Ct(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Sector_Ct del PaCi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectSector_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Nivel1_Ct del PaCi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectNivel1_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Nivel2_Ct del PaCi
     *
     * @param nivel1 String que contiene el nivel 1 para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaCiSelectNivel2_Ct(String nivel1) throws SpddExceptions;


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo UI*********************

    /**
     * Metodo que permite obtener el TemaT_Ct del PaUi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectTemaT_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Politica_Ct del PaUi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un ob jeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectPolitica_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Proyecto_Ct del PaUi
     *
     * @param para String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectProyecto_Ct(String para) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Etario_Ct del PaUi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectEtario_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Condiciones_Ct del PaUi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectCondiciones_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Localizacion_Ct del PaUi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectLocalizacion_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Localidad_Ct del PaUi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectLocalidad_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el UPZ_Ct del PaUi
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectUPZ_Ct(String localidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener el UPR_Ct del PaUi
     *
     * @param localidad String que contiene la localidad para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectUPR_Ct(String localidad) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Departamento_Ct del PaUi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectDepartamento_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Municipio_Ct del PaUi
     *
     * @param depa String que contiene el departamento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectMunicipio_Ct(String depa) throws SpddExceptions;

    /**
     * Metodo que permite obtener el Nivel_Ct del PaUi
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectNivel_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener el NivelV_Ct del Pa Ui
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectNivelV_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite obtener Pa Ui por MetaP_Ct
     *
     * @param pdd String que contiene el plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO getPaUiSelectMetaP_Ct(String pdd) throws SpddExceptions;

    /**
     * Metodo que permite consultar Proyectos Inversion
     *
     * @param filtroProyectoInversionDTO objeto de tipo FiltroProyectoInversionDTO para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarProyectosInversion(FiltroProyectoInversionDTO filtroProyectoInversionDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener Ubi Detalle Departamentos
     *
     * @return un objeto de tipo GenericoDTO que contiene la informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerUbiDetalleDepartamentos() throws SpddExceptions;

    /**
     * Metodo que permite obtener Ubi Detalle Ciudades
     *
     * @param codDepartamento String que contiene el codigo del departamento para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerUbiDetalleCiudades(String codDepartamento) throws SpddExceptions;

    /**
     * Metodo que permite obtener la Politica Publica Por Plan de Desarrollo
     *
     * @param idPlanDesarrollo Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerPoliticaPublicaPorPlandeDesarrollo(Long idPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas Upz Vista Ubicacion
     *
     * @param nombreLoc String que contiene el nombre de la localidad
     * @return un objeto de tipo GenericoDTO que contiene la informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasUpzVistaUbicacion(String nombreLoc) throws SpddExceptions;

    /**
     * Metodo que permite obtener Todas las Upr Vista Ubicacion
     *
     * @param nombreLoc String que representa el nombre de la locacion
     * @return un objeto de tipo GenericoDTO que contiene la informacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerTodasUprVistaUbicacion(String nombreLoc) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Entidades Por Sector
     *
     * @param version         Long que contiene la version para filtrar la consulta
     * @param idPlanificacion Long que contiene el id del planificacion para filtrar la consulta
     * @param codSector       String que contiene el codigo del sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesPorSector(Long version, Long idPlanificacion, String codSector) throws SpddExceptions;

    /**
     * Metodo que permite obtener las Entidades Por Sector Ultima Version
     *
     * @param version   Long que contiene la version para filtrar la consulta
     * @param codSector String que contiene el codigo del sector para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerEntidadesPorSectorUltimaVersion(Long version, String codSector) throws SpddExceptions;

    /**
     * Método que obtiene las localidades de la vista V_LOCALIDADES_EVW
     *
     * @return lista de localidades encontradas
     * @throws SpddExceptions excepcion general
     */
    GenericoDTO obtenerLocalidadeaEVW() throws SpddExceptions;

    /**
     * Metodo que permite obtener Condiciones Poblacion Por Id Poblacion
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene el id de la poblacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerCondicionesPoblacionPorIdPoblacion(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions;

    /**
     * Metodo que permite obtener el ID_LS_ETNICO de condicion poblacional por id poblacion
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene el id de la poblacion para filtrar la consulta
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
     * de la consulta de reporte de POAI
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO obtenerProyectosHistoricosPoai(@RequestBody ReportesParamsDTO reportesParamsDTO);

    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion de version actial segun los filtros
     * de la consulta de reporte de POAI
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO obtenerProyectosVaPoai(@RequestBody ReportesParamsDTO reportesParamsDTO);

    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion de manera historica segun los filtros
     * de la consulta de reporte de inconsistencias y alertas para seguimiento
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO obtenerProyectosHistoricosIaSeguimiento(@RequestBody ReportesParamsDTO reportesParamsDTO);

    /**
     * Metodo que permite obtener los identificadores de los proyectos de inversion de manera historica segun los filtros
     * de la consulta de reporte de inconsistencias y alertas para apertura
     *
     * @param reportesParamsDTO objeto de tipo ReportesParamsDTO que contiene los filtros de la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     */
    GenericoDTO obtenerProyectosHistoricosIaApertura(@RequestBody ReportesParamsDTO reportesParamsDTO);
}
