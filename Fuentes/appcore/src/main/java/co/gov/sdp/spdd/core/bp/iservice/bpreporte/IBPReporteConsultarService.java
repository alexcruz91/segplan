package co.gov.sdp.spdd.core.bp.iservice.bpreporte;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.servlet.http.HttpServletResponse;

import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.report.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import net.sf.jasperreports.engine.JRException;

/**
 * Clase Interface que es implementada por el servicio de la consulta de reportes
 *
 * @author Pedro Pabon
 * @version 1.0 09/08/2022
 */
public interface IBPReporteConsultarService {

    /**
     * Metodo que permite consultar las participaciones ciudadanas por id de proyecto
     *
     * @param idProyecto Long que contiene el id del proyecto para realizar la consulta
     * @param response   HTTP para conexión a jasperserver
     * @return un dto que contiene el reporte de participacion ciudadana filtrada por id de proyecto
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO obtenerReporteParticipacionCiudadanaPorID(HttpServletResponse response, Long idProyecto) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Reporte ficha ebi
     *
     * @param response     HTTP response
     * @param idSector     id sector
     * @param idEntidad    id entidad
     * @param idEstado     id estado
     * @param idProyecto   id proyecto
     * @param idPlan       id plan
     * @param idNivel1     id nivel 1
     * @param idNivel2     id nivel 2
     * @param palabraClave palabra clave a buscar
     * @param check1       check1
     * @param check2       check2
     * @param check3       check3
     * @param check4       check4
     * @return lista ficha ebi encontrada
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    ArrayList<FichaEbiBuscarDto> reporteFichaEbiBuscar(HttpServletResponse response, String idSector, Long idEntidad, Long idEstado, Long idProyecto, Long idPlan, Long idNivel1, Long idNivel2, String palabraClave, Long check1, Long check2, Long check3, Long check4) throws SQLException;

    /**
     * Reporte proyecto registrado
     *
     * @param response      HTTP response
     * @param nombreReporte nombre del reporte
     * @param idSector      id sector
     * @param idEntidad     id entidad
     * @param idEstado      id estado
     * @param idNivel1      id nivel 1
     * @param idNivel2      id nivel 2
     * @param idEmpresa     nivel empresa
     * @return reporte en bytes
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO obtenerReportesProyectoRegistrado(HttpServletResponse response, String nombreReporte, String idSector, String idEntidad, Long idEstado, Long idNivel1, Long idNivel2, Long idEmpresa) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Reporte estado proyecto
     *
     * @param response  HTTP response
     * @param idSector  id sector
     * @param idEntidad id entidad
     * @param idEstado  id estado
     * @param idNivel1  id nivel 1
     * @param idNivel2  id nivel 2
     * @param empresa   empresa
     * @return Lista proyectos de inversion
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    ArrayList<ProyectoInversionDto> reporteEstadoProyectoBuscar(HttpServletResponse response, String idSector, String idEntidad, Long idEstado, Long idNivel1, Long idNivel2, Long empresa) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Reporte control de cambios
     *
     * @param response   HTTP response
     * @param idProyecto Id proyecto inversion a consultar
     * @return reporte en bytes
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO obtenerReporteControlCambio(HttpServletResponse response, Long idProyecto) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Reporte historico control de cambios
     *
     * @param response   HTTP response
     * @param idProyecto id proyecto a consultar
     * @return reporte en bytes
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO obtenerReporteControlCambioHistorico(HttpServletResponse response, Long idProyecto) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Reporte iniciativa ciudadana
     *
     * @param response     HTTP response
     * @param idIniciativa id iniciativa a consultar
     * @return reporte en bytes
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO obtenerReporteIniciativaCiudadana(HttpServletResponse response, Long idIniciativa) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Reporte estado proyecto nivel 2
     *
     * @param response HTTP response
     * @param idNivel1 id nivel 1
     * @return Lista nivel 2
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    ArrayList<Nivel2Dto> reporteEstadoProyectoNivel2(HttpServletResponse response, Long idNivel1) throws SQLException;

    /**
     * Reporte estado proyecto nivel 1
     *
     * @param response HTTP response
     * @return Lista nivel 1
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    ArrayList<Nivel1Dto> reporteEstadoProyectoNivel1(HttpServletResponse response) throws SQLException;

    /**
     * Reporte estado proyecto nivel 1 PDD
     *
     * @param response HTTP response
     * @param idPdd    id PDD
     * @return Lista nivel 1
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    ArrayList<Nivel1Dto> reporteEstadoProyectoNivel1Pdd(HttpServletResponse response, Long idPdd) throws SQLException;

    /**
     * Reporte cargar localidad
     *
     * @param response HTTP response
     * @return lista localidades
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    ArrayList<Localidad> reporteCargarLocalidad(HttpServletResponse response) throws SQLException;

    /**
     * obtener ReporteCUS4417
     *
     * @param idProyInv            ID proyecto inversion
     * @param vigencia             vigencia
     * @param codigoEntidad        codigo entidad
     * @param planAperturaAnterior plan de apertura anterior
     * @return reporte en bytes
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     * @throws JRException  excepción de consumo de jasperserver
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     */
    RespuestaReporteDTO obtenerReporteCUS4417(Long idProyInv, String vigencia, String codigoEntidad, Long planAperturaAnterior) throws JRException, IOException, SQLException;

    /**
     * Reporte iniciativa localidad
     *
     * @return lista de localidades
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    ArrayList<Localidad> reporteIniciativaLocaldiad() throws SQLException;

    /**
     * Reporte de iniciativa ciudadana
     *
     * @param response         HTTP para conexión a jasperserver
     * @param idLocalidad      id localidad
     * @param idOrigen         id origen
     * @param idPlanDesarrollo id plan desarrollo
     * @param idSector         id sector
     * @param idLineaInversion id linea inversion
     * @param idViabilidad     id viabilidad
     * @return Lista de iniciativas ciudadanas
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws JRException  excepción de consumo de jasperserver
     */
    ArrayList<IniciativaCiudadanaDTO> reporteIniciativaCiudadanaBuscar(HttpServletResponse response, Long idLocalidad, Long idOrigen, Long idPlanDesarrollo, Long idSector, Long idLineaInversion, Long idViabilidad) throws SQLException, IOException, JRException;

    /**
     * Metodo que permite obtener el reporte de una Ficha EBI especifica con el
     * id de proyInv
     *
     * @param response      HTTP para conexión a jasperserver
     * @param idProyInv     identificador del PI para realizar la consulta
     * @param version       String que contiene la version del PI para realizar la consulta
     * @param nombreEntidad String que contiene el nombre de la entidad para realizar la consulta
     * @param aplicaMeta    Integer que contiene el valor de aplica meta para realizar la consulta
     * @return un dto que contiene la informacion de un proyecto especifico FichaEBI filtrada
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO obtenerReporteProyectoEspecificoFichaEBI(
            HttpServletResponse response, Long idProyInv, String version, Integer aplicaMeta) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * @param response  HTTP para conexión a jasperserver
     * @param idEntidad identificador de la entidad
     * @param anio      String anio que sirve para realizar la consulta
     * @param pdd       String pdd que sirve para realizar la consulta
     * @return un dto que contiene el plan de acccion POAI filtrado
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO obtenerReportePlanAccionPOAI(HttpServletResponse response, String idEntidad, String anio, String pdd) throws JRException, IOException, SQLException, SpddExceptions;

}
