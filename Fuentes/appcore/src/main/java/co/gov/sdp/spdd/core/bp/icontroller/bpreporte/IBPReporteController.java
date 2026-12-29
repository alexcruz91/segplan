package co.gov.sdp.spdd.core.bp.icontroller.bpreporte;

import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.report.*;

import javax.servlet.http.HttpServletResponse;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 * Clase Interface implementada por el controller de reportes BP
 *
 * @author Pedro Pabon
 * @version 1.0 10/08/2022
 */
public interface IBPReporteController {

    /**
     * Metodo que genera el reporte de aporte ciudadano
     *
     * @param idProyecto ID proyecto a filtrar
     * @param response   HTTP para conexión a jasperserver
     * @return resultado de la peticion a jasperserver
     */
    RespuestaReporteDTO reporteParticipacionCiudadana(HttpServletResponse response, Long idProyecto);

    /**
     * Reporte control cambio
     *
     * @param response   HTTP para conexión a jasperserver
     * @param idProyecto ID proyecto a filtrar
     * @return resultado de la peticion a jasperserver
     */
    RespuestaReporteDTO obtenerReporteControlCambio(HttpServletResponse response, Long idProyecto);

    /**
     * Reporte control cambio historico
     *
     * @param response   HTTP para conexión a jasperserver
     * @param idProyecto ID proyecto a filtrar
     * @return resultado de la peticion a jasperserver
     */
    RespuestaReporteDTO obtenerReporteControlCambioHistorico(HttpServletResponse response, Long idProyecto);


    /**
     * Metodo que permite  cargar localidades por reporte
     *
     * @param response HttpServletResponse que contiene una respuesta del lado del servidor
     * @return un ArrayList que contiene un listado de las localidades agregadas en el reporte
     */
    ArrayList<Localidad> reporteCargarLocalidad(HttpServletResponse response);


    /**
     * Reporte iniciativa ciudadana
     *
     * @param response         HTTP para conexión a jasperserver
     * @param idLocalidad      ID localidad a filtrar
     * @param idOrigen         ID origen a filtrar
     * @param idPlanDesarrollo ID plan a filtrar
     * @param idSector         id sector a filtrar
     * @param idLineaInversion ID linea inversion a filtrar
     * @param idViabilidad     ID viabilidad a filtrar
     * @return resultado de la peticion a jasperserver
     */
    ArrayList<IniciativaCiudadanaDTO> reporteIniciativaCiudadanaBuscar(HttpServletResponse response, Long idLocalidad, Long idOrigen, Long idPlanDesarrollo, Long idSector, Long idLineaInversion, Long idViabilidad);

    /**
     * Obtener reporte iniciativa ciudadana
     *
     * @param response     HTTP para conexión a jasperserver
     * @param idIniciativa ID iniciativa a filtrar
     * @return resultado de la peticion a jasperserver
     */
    RespuestaReporteDTO obtenerReporteIniciativaCiudadana(HttpServletResponse response, Long idIniciativa);

    /**
     * Obtener reportes proyecto registrado
     *
     * @param response      HTTP para conexión a jasperserver
     * @param nombreReporte nombre del reporte
     * @param idSector      id sector a filtrar
     * @param idEntidad     Codigo entidad a filtrar
     * @param idEstado      ID estado a filtrar
     * @param idNivel1      ID nivel 1 a filtrar
     * @param idNivel2      ID nivel 2 a filtrar
     * @param idEmpresa     ID empresa a filtrar
     * @return resultado de la peticion a jasperserver
     */
    RespuestaReporteDTO obtenerReportesProyectoRegistrado(HttpServletResponse response, String nombreReporte, String idSector, String idEntidad, Long idEstado, Long idNivel1, Long idNivel2, Long idEmpresa);

    /**
     * Reporte estado proyecto
     *
     * @param response  HTTP para conexión a jasperserver
     * @param idSector  id sector a filtrar
     * @param idEntidad Codigo entidad a filtrar
     * @param idEstado  ID estado a filtrar
     * @param idNivel1  ID nivel 1 a filtrar
     * @param idNivel2  ID nivel 2 a filtrar
     * @param empresa   empresa a filtrar
     * @return resultado de la peticion a jasperserver
     */
    ArrayList<ProyectoInversionDto> reporteEstadoProyectoBuscar(HttpServletResponse response, String idSector, String idEntidad, Long idEstado, Long idNivel1, Long idNivel2, Long empresa);

    /**
     * Reporte ficha ebi
     *
     * @param response     HTTP para conexión a jasperserver
     * @param idSector     id sector a filtrar
     * @param idEntidad    Codigo entidad a filtrar
     * @param idEstado     ID estado a filtrar
     * @param idProyecto   ID proyecto a filtrar
     * @param idPlan       ID planificacion a filtrar
     * @param idNivel1     ID nivel 1 a filtrar
     * @param idNivel2     ID nivel 2 a filtrar
     * @param palabraClave Palabra clave a filtrar
     * @param check1       check 1
     * @param check2       check 2
     * @param check3       check 3
     * @param check4       check 4
     * @return resultado de la peticion a jasperserver
     * @throws SQLException excepcion base de datos
     */
    ArrayList<FichaEbiBuscarDto> reporteFichaEbiBuscar(HttpServletResponse response, String idSector, Long idEntidad, Long idEstado, Long idProyecto, Long idPlan, Long idNivel1, Long idNivel2, String palabraClave, Long check1, Long check2, Long check3, Long check4) throws SQLException;

    /**
     * reporte estado proyecto nivel 1
     *
     * @param response HTTP para conexión a jasperserver
     * @return resultado de la peticion a jasperserver
     */
    ArrayList<Nivel1Dto> reporteEstadoProyectoNivel1(HttpServletResponse response);

    /**
     * Reporte estado proyecto nivel 1 por ID PDD
     *
     * @param response HTTP para conexión a jasperserver
     * @param idPdd    ID plan distrital a filtrar
     * @return resultado de la peticion a jasperserver
     */
    ArrayList<Nivel1Dto> reporteEstadoProyectoNivel1Pdd(HttpServletResponse response, Long idPdd);

    /**
     * Reporte estado proyecto nivel 2
     *
     * @param response HTTP para conexión a jasperserver http response
     * @param idNivel2 ID nivel 2 a filtrar id nivel 2
     * @return resultado de la peticion a jasperserver lista nivel 2
     */
    ArrayList<Nivel2Dto> reporteEstadoProyectoNivel2(HttpServletResponse response, Long idNivel2);

    /**
     * Metodo que permite generar el reporte de ficha EBI especifico
     *
     * @param response      HTTP para conexión a jasperserver
     * @param idProyInv     identificador del PI
     * @param version       String que contiene la version de la ficha EBI para la consulta
     * @param aplicaMeta    Integer  que contiene el valor de si aplica meta para la consulta
     * @return resultado de la peticion a jasperserver
     */
    RespuestaReporteDTO reporteProyectoEspecificoFichaEBI(HttpServletResponse response, Long idProyInv, String version, Integer aplicaMeta);


    /**
     * Metodo que permite generar el reporte de ficha EBI especifico
     *
     * @param response   HTTP para conexión a jasperserver
     * @param identidad codigo entidad a filtrar
     * @param anio       vigencia a filtrar
     * @param pdd        ID plan distrital a filtrar
     * @return resultado de la peticion a jasperserver
     */
    RespuestaReporteDTO reportePlanAccionPOAI(HttpServletResponse response, String identidad, String anio, String pdd);

}
