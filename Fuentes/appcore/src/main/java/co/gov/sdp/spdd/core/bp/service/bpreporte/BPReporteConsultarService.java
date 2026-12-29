package co.gov.sdp.spdd.core.bp.service.bpreporte;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import co.gov.sdp.nhspdd.common.dto.report.*;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpAporteCiudadanoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpIniciativaCiudadanaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAporteDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvConsultarService;
import co.gov.sdp.spdd.core.bp.iservice.bpreporte.IBPReporteConsultarService;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import net.sf.jasperreports.engine.JRException;

/**
 * Clase service que contiene el desarrollo de la generacion de los reportes
 *
 * @author eleal@sumset.com
 * @version 1.0 04/09/2020
 */
@Service
public class BPReporteConsultarService implements IBPReporteConsultarService {

    /**
     * Inyeccion del Service de consulta
     */
    @Autowired
    IBPProyInvConsultarService bPProyInvConsultarService;

    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    SPDDLogger spddLogger;

    /**
     * Instacia que permite generar los reportes en formato PDF, Excel y XML
     */
    @Autowired
    ReportsComponent reportesComponent;

    /**
     * Objeto que sirve para mappear
     */
    @Autowired
    ObjectMapper objectMapper;

    private static final String EJE_CONST = "ID_EJE";
    private static final String CONST_ID_PROYECTO = "P_ID_PROYECTO";
    private static final String CONST_LOGO_ALCALDIA = "P_LOGO_ALCALDIA";

    private static final String CONST_WHERE = "WHERE";

    private static final String CONST_UPPER = "UPPER";

    private static final String CONST_LIKE = "%') OR UPPER(ESPECIFICO) LIKE UPPER('%";
    private static final String CONST_UPPER_LIKE = "%') OR UPPER(ACTIVIDAD) LIKE UPPER('%";

    private static final String CONST_FICHA_EBI = "fichaEBI";

    @Override
    public RespuestaReporteDTO obtenerReporteParticipacionCiudadanaPorID(HttpServletResponse response, Long idProyecto) throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        GenericoDTO respuestaGenerico = new GenericoDTO();
        String rutaPlantilla = "";
        String nombreReporte;
        BpProyectoInversionDTO bpProyectoInversionDTO = new BpProyectoInversionDTO();
        bpProyectoInversionDTO.setIdProyInversion(idProyecto);
        bpProyectoInversionDTO = sessionFacadeBP.consultarBpProyectoInversion(bpProyectoInversionDTO);

        if (bpProyectoInversionDTO != null && bpProyectoInversionDTO.getIdProyInversion() != null) {
            // iniciativa ciudadana si es AL
            if (bpProyectoInversionDTO.getArgumentoLsClasificacionEntidad().equals(NHSPDDConstantes.ARGUMENTO_LS_ENTIDAD_ALCALDIA)) {
                try {
                    respuestaGenerico = bPProyInvConsultarService.consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyecto);
                } catch (SpddExceptions e) {
                    e.printStackTrace();
                }
                HashMap<String, Object> parametros = new HashMap<>();
                rutaPlantilla = "/ReportsBP/ParticipacionCiudadana/ReporteIniciativaCiudadana_files/main_jrxml";
                nombreReporte = "Participación Ciudadana";

                if (!respuestaGenerico.getLstObjectsDTO().isEmpty()) {
                    TypeReference<List<BpIniciativaCiudadanaDTO>> type = new TypeReference<List<BpIniciativaCiudadanaDTO>>() {
                    };
                    List<BpIniciativaCiudadanaDTO> listaBpIniciativaCiudadanasDTO = objectMapper.convertValue(respuestaGenerico.getLstObjectsDTO(), type);
                    parametros.put("listaIniciativasCiudadana", listaBpIniciativaCiudadanasDTO);
                    parametros.put(CONST_ID_PROYECTO, idProyecto.toString());
                    parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
                    respuesta = reportesComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);
                }
                if (respuesta.getReporteEnBytes() == null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }
            } else {
                // Aportes ciudadanos si no es AL
                List<BpAporteCiudadanoDTO> listaBpAportesCiudadanosDTO = new ArrayList<>();
                List<BpProyInvAporteDTO> listaOtrosBpAportesCiudadanosDTO = new ArrayList<>();

                // de PDD
                respuestaGenerico = bPProyInvConsultarService.consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(idProyecto);

                // otros aportes
                BpProyInvAporteDTO aporteAux = new BpProyInvAporteDTO();
                aporteAux.setIdProyInversion(idProyecto);

                GenericoDTO otrosAportesCiudadanos = bPProyInvConsultarService.consultarTodosBpProyInvAportePorIdProyInversionPaginado(aporteAux);

                HashMap<String, Object> parametros = new HashMap<>();
                rutaPlantilla = "/ReportsBP/ParticipacionCiudadana/ReporteAporteCuidadano_files/main_jrxml";
                nombreReporte = "Participación Ciudadana";

                if (!respuestaGenerico.getLstObjectsDTO().isEmpty()) {
                    TypeReference<List<BpAporteCiudadanoDTO>> type = new TypeReference<List<BpAporteCiudadanoDTO>>() {
                    };
                    listaBpAportesCiudadanosDTO = objectMapper.convertValue(respuestaGenerico.getLstObjectsDTO(), type);

                }
                if (!otrosAportesCiudadanos.getLstObjectsDTO().isEmpty()) {
                    TypeReference<List<BpProyInvAporteDTO>> type = new TypeReference<List<BpProyInvAporteDTO>>() {
                    };
                    listaOtrosBpAportesCiudadanosDTO = objectMapper.convertValue(otrosAportesCiudadanos.getLstObjectsDTO(), type);
                }
                parametros.put("listaParticipacionCiudadana", listaBpAportesCiudadanosDTO);
                parametros.put("listaOtrosAportes", listaOtrosBpAportesCiudadanosDTO);
                parametros.put(CONST_ID_PROYECTO, idProyecto.toString());
                parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());

                respuesta = reportesComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);
                if (respuesta.getReporteEnBytes() == null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }
            }
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO obtenerReporteControlCambio(HttpServletResponse response, Long idProyecto) throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = "";
        String nombreReporte = "ControlDeCambios";

        HashMap<String, Object> parametros = new HashMap<>();
        rutaPlantilla = "/ReportsBP/Control_de_cambios/ControlDeCambios_files/main_jrxml";

        parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put(CONST_ID_PROYECTO, idProyecto.toString());

        respuesta = reportesComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);
        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO obtenerReporteControlCambioHistorico(HttpServletResponse response, Long idProyecto) throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = "";
        String nombreReporte = "ControlDeCambiosHistorico";

        HashMap<String, Object> parametros = new HashMap<>();
        rutaPlantilla = "/ReportsBP/Control_de_cambios/ControlDeCambiosHis_files/main_jrxml";

        parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put(CONST_ID_PROYECTO, idProyecto.toString());

        respuesta = reportesComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);
        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO obtenerReporteIniciativaCiudadana(HttpServletResponse response, Long idIniciativa) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = "";
        String nombreReporte = "IniciativasCiudadanas";

        HashMap<String, Object> parametros = new HashMap<>();
        rutaPlantilla = "/ReportsBP/Iniciativas_Ciudadanas/IniciativasCiudadanas_files/main_jrxml";

        parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put("P_ID_INICIATIVA", BigDecimal.valueOf(idIniciativa));

        respuesta = reportesComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);
        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO obtenerReportesProyectoRegistrado(HttpServletResponse response, String nombreReporte, String idSector, String idEntidad, Long idEstado, Long idNivel1, Long idNivel2, Long idEmpresa) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = "";
        switch (nombreReporte) {
            case "EstadoDeProyectos":
                rutaPlantilla = "/ReportsBP/Estado_de_proyectos/EstadoDeProyectos_files/main_jrxml";
                break;
            case "EstadoDeProyectosEntidad":
                rutaPlantilla = "/ReportsBP/Estado_de_proyectos/EstadoDeProyectosEntidad_files/main_jrxml";
                break;
            case "EstadoDeProyectosLocaDesa":
                rutaPlantilla = "/ReportsBP/Estado_de_proyectos/EstadoDeProyectosLocaDesa_files/main_jrxml";
                break;
            case "EstadoDeProyectosLocalidad":
                rutaPlantilla = "/ReportsBP/Estado_de_proyectos/EstadoDeProyectosLocalidad_files/main_jrxml";
                break;
            case "EstadoDeProyectosSector":
                rutaPlantilla = "/ReportsBP/Estado_de_proyectos/EstadoDeProyectosSector_files/main_jrxml";
                break;
            default:
                break;

        }
        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put("P_ID_SECTOR", idSector);
        parametros.put("P_CODIGO_ENTIDAD", idEntidad);
        parametros.put("P_ESTADO", idEstado.toString());
        parametros.put("P_NIVEL1", idNivel1.toString());
        parametros.put("P_NIVEL2", idNivel2.toString());
        parametros.put("P_EMPRESA", idEmpresa.toString());

        respuesta = reportesComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, false, false);
        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO, PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }


    /**
     * Metodo para validar una consulta
     *
     * @param query String que contiene la consulta
     * @param value Long que contiene el valor de la consulta
     * @param param String que contiene el parametro para la consulta
     * @param last  Boolean que indica el ultimo de la consulta
     * @return String que contiene la consulta filtrada
     */
    private String validateQuery(String query, Long value, String param, boolean last) {
        if (value != null && value >= 1) {
            query = query + " " + param + "=" + value + " AND";
        }
        if (last) {
            int longitud = query.length();
            String cadenaFinal = query.substring(longitud - 3, longitud);
            if (cadenaFinal.equals("AND")) {
                query = query.substring(0, longitud - 4);
            }
        }
        return query;

    }

    /**
     * Metodo para validar una el tamaño de una consulta
     *
     * @param query String que contiene la consulta
     * @param value Long que contiene el valor de la consulta
     * @param param String que contiene el parametro para la consulta
     * @param last  Boolean que indica el ultimo de la consulta
     * @return String que contiene la consulta filtrada
     */
    private String validateQueryLong(String query, Long value, String param, boolean last) {
        if (value != null && value != 2) {
            query = query + " " + param + "=" + value + " AND";
        }
        if (last) {
            int longitud = query.length();
            String cadenaFinal = query.substring(longitud - 3, longitud);
            if (cadenaFinal.equals("AND")) {
                query = query.substring(0, longitud - 4);
            }
        }
        return query;

    }

    /**
     * Metodo para validar una consulta de tipo String
     *
     * @param query String que contiene la consulta
     * @param value Long que contiene el valor de la consulta
     * @param param String que contiene el parametro para la consulta
     * @param last  Boolean que indica el ultimo de la consulta
     * @return String que contiene la consulta filtrada
     */
    private String validateQueryString(String query, String value, String param, boolean last) {
        if (value != null && value.length() >= 1 && !value.equals("0")) {
            query = query + " " + param + "='" + value + "' AND";
        }
        if (last) {
            int longitud = query.length();
            String cadenaFinal = query.substring(longitud - 3, longitud);
            if (cadenaFinal.equals("AND")) {
                query = query.substring(0, longitud - 4);
            }
        }
        return query;

    }

    /**
     * Metodo para validar una consulta con un check
     *
     * @param query        String que contiene la consulta
     * @param caseInt      Integer que contiene el tipo de caso de la consulta
     * @param check        Long que contiene el check de la consulta
     * @param palabraClave String que contiene la palabra clave
     * @return String que contiene la consulta filtrada
     */
    private String validateQueryStringCheck(String query, Integer caseInt, Long check, String palabraClave) {
        if (check.toString().equals("1")) {
            int longitud = query.length();
            String cadenaFinal = query.substring(longitud - 5, longitud);
            switch (caseInt) {
                case 1:
                    if (cadenaFinal.equals(CONST_WHERE)) {
                        query = query + " UPPER(DESCRIPCION_UNIVERSO) LIKE UPPER('%" + palabraClave + "%')";
                    } else {
                        if (query.contains(CONST_UPPER)) {
                            query = query + " OR UPPER(DESCRIPCION_UNIVERSO) LIKE UPPER('%" + palabraClave + "%')";
                        } else {
                            query = query + " UPPER(DESCRIPCION_UNIVERSO) LIKE UPPER('%" + palabraClave + "%')";
                        }
                    }
                    break;
                case 2:
                    if (cadenaFinal.equals(CONST_WHERE)) {
                        query = query + " UPPER(DESCRIPCION) LIKE UPPER('%" + palabraClave + "%')";
                    } else {
                        if (query.contains(CONST_UPPER)) {
                            query = query + " OR UPPER(DESCRIPCION) LIKE UPPER('%" + palabraClave + "%')";
                        } else {
                            query = query + " UPPER(DESCRIPCION) LIKE UPPER('%" + palabraClave + "%')";
                        }
                    }
                    break;
                case 3:
                    if (cadenaFinal.equals(CONST_WHERE)) {
                        query = query + " UPPER(OBJETIVO) LIKE UPPER('%" + palabraClave + CONST_LIKE + palabraClave + CONST_UPPER_LIKE + palabraClave + "%')";
                    } else {
                        if (query.contains(CONST_UPPER)) {
                            query = query + " OR UPPER(OBJETIVO) LIKE UPPER('%" + palabraClave + CONST_LIKE + palabraClave + CONST_UPPER_LIKE + palabraClave + "%')";
                        } else {
                            query = query + " UPPER(OBJETIVO) LIKE UPPER('%" + palabraClave + CONST_LIKE + palabraClave + CONST_UPPER_LIKE + palabraClave + "%')";
                        }
                    }
                    break;
                case 4:
                    if (cadenaFinal.equals(CONST_WHERE)) {
                        query = query + " UPPER(ENFOQUE_GENERO) LIKE UPPER('%" + palabraClave + "%')";
                    } else {
                        if (query.contains(CONST_UPPER)) {
                            query = query + " OR UPPER(ENFOQUE_GENERO) LIKE UPPER('%" + palabraClave + "%')";
                        } else {
                            query = query + " UPPER(ENFOQUE_GENERO) LIKE UPPER('%" + palabraClave + "%')";
                        }
                    }
                    break;
                default:
                    break;
            }
        }
        return query;

    }

    @Override
    public ArrayList<FichaEbiBuscarDto> reporteFichaEbiBuscar(HttpServletResponse response, String idSector, Long idEntidad, Long idEstado, Long idProyecto, Long idPlan, Long idNivel1, Long idNivel2, String palabraClave, Long check1, Long check2, Long check3, Long check4) throws SQLException {
        ArrayList<FichaEbiBuscarDto> cursor = new ArrayList<>();
        FichaEbiBuscarDto objParametrizacionListasBasicasModel = null;
        String execRPC = "SELECT DISTINCT  ID_PROYECTO, ENTIDAD,  CODIGO_PROYECTO, NOMBRE_PROYECTO,  NIVEL1, NIVEL2, VERSION, FECHA_VERSION FROM V_FICHA_EBI_CONSOLIDADO ";
        ResultSet rset;
        String cadenaFinal = "";
        if ((idSector != null && !idSector.isEmpty()) || idEntidad != null || idEstado != null || idProyecto != null || idPlan != null || idNivel1 != null || idNivel2 != null || (palabraClave != null && !palabraClave.isEmpty())) {
            execRPC = execRPC + CONST_WHERE;
            execRPC = validateQueryString(execRPC, idSector, "ID_SECTOR", false);
            execRPC = validateQuery(execRPC, idEntidad, "ID_ENTIDAD", false);
            execRPC = validateQuery(execRPC, idEstado, "ID_ESTADO", false);
            execRPC = validateQuery(execRPC, idProyecto, "ID_PROYECTO", false);
            execRPC = validateQuery(execRPC, idPlan, "ID_PLAN", false);
            execRPC = validateQuery(execRPC, idNivel1, "ID_NIVEL1", false);
            execRPC = validateQuery(execRPC, idNivel2, "ID_NIVEL2", true);
            if(idSector.equals("0") && idEntidad.equals(0L) && idEstado.equals(0L) && idProyecto.equals(0L)
                    && idPlan.equals(0L) && idNivel1.equals(0L) && idNivel2.equals(0L)){
                execRPC = execRPC + " 1=1 ";
            }
        }

        if (palabraClave != null && !palabraClave.isEmpty()) {
            execRPC = execRPC + " AND (";
            execRPC = validateQueryStringCheck(execRPC, 1, check1, palabraClave);
            execRPC = validateQueryStringCheck(execRPC, 2, check2, palabraClave);
            execRPC = validateQueryStringCheck(execRPC, 3, check3, palabraClave);
            execRPC = validateQueryStringCheck(execRPC, 4, check4, palabraClave);
            execRPC = execRPC + " ) ";
        }

        int longitud = execRPC.length();
        cadenaFinal = execRPC.substring(longitud - 5, longitud);
        if (cadenaFinal.equals(CONST_WHERE)) {
            execRPC = execRPC.substring(0, longitud - 6);
        }
        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new FichaEbiBuscarDto();
                objParametrizacionListasBasicasModel.setNombreProyecto(rset.getString("NOMBRE_PROYECTO"));
                objParametrizacionListasBasicasModel.setCodigoPRoyecto(rset.getLong("CODIGO_PROYECTO"));
                objParametrizacionListasBasicasModel.setIdProyecto(rset.getLong("ID_PROYECTO"));
                objParametrizacionListasBasicasModel.setNivel1(rset.getString("NIVEL1"));
                objParametrizacionListasBasicasModel.setNivel2(rset.getString("NIVEL2"));
                objParametrizacionListasBasicasModel.setVersion(rset.getString("VERSION"));
                objParametrizacionListasBasicasModel.setEntidad(rset.getString(NHSPDDConstantes.ENTIDAD));
                objParametrizacionListasBasicasModel.setFechaVersion(rset.getDate("FECHA_VERSION"));
                cursor.add(objParametrizacionListasBasicasModel);

            }
            rset.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPReporteConsultarService.class);
            throw ex;
        }
        return cursor;
    }

    @Override
    public ArrayList<Localidad> reporteCargarLocalidad(HttpServletResponse response) throws SQLException {
        ArrayList<Localidad> cursor = new ArrayList<>();
        Localidad objParametrizacionListasBasicasModel;
        String execRPC = "SELECT * FROM V_REPORTE_LOCALIDAD ORDER BY ID  ";
        ResultSet rset;

        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new Localidad();
                objParametrizacionListasBasicasModel.setId(rset.getString("ID"));
                objParametrizacionListasBasicasModel.setVallocalidad(rset.getString("LOCALIDAD"));
                cursor.add(objParametrizacionListasBasicasModel);

            }
            rset.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            throw ex;
        }
        return cursor;
    }

    @Override
    public ArrayList<ProyectoInversionDto> reporteEstadoProyectoBuscar(HttpServletResponse response, String idSector, String idEntidad, Long idEstado, Long idNivel1, Long idNivel2, Long empresa) throws SQLException {
        ArrayList<ProyectoInversionDto> cursor = new ArrayList<>();
        ProyectoInversionDto objParametrizacionListasBasicasModel = null;
        String execRPC = "SELECT DISTINCT CON_EMPRESA, ID_PROY_INVERSION, CLASIFICACION, NOMBRE, SECTOR, ENTIDAD, ESTADO FROM V_PROYECTOS_INSCRITO ";
        ResultSet rset = null;
        if (idSector != null || idEntidad != null || idEstado != null || idNivel1 != null || idNivel2 != null) {
            execRPC = execRPC + CONST_WHERE;
            execRPC = validateQueryString(execRPC, idSector, "ID_LS_SECTOR_AL", false);
            execRPC = validateQueryString(execRPC, idEntidad, "CODIGO_ENTIDAD", false);
            execRPC = validateQuery(execRPC, idEstado, "ID_LS_ESTADO", false);
            execRPC = validateQuery(execRPC, idNivel1, "ID_NIVEL1", false);
            execRPC = validateQuery(execRPC, idNivel2, "ID_NIVEL2", false);
            execRPC = validateQueryLong(execRPC, empresa, "CON_EMPRESA ", true);
        }

        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new ProyectoInversionDto();
                objParametrizacionListasBasicasModel.setIdProyectoInversion(rset.getLong("ID_PROY_INVERSION"));
                objParametrizacionListasBasicasModel.setClasificacion(rset.getString("CLASIFICACION"));
                objParametrizacionListasBasicasModel.setNombre(rset.getString("NOMBRE"));
                objParametrizacionListasBasicasModel.setSector(rset.getString("SECTOR"));
                objParametrizacionListasBasicasModel.setEntidad(rset.getString(NHSPDDConstantes.ENTIDAD));
                objParametrizacionListasBasicasModel.setEstado(rset.getString("ESTADO"));
                cursor.add(objParametrizacionListasBasicasModel);

            }
            rset.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPReporteConsultarService.class);
            throw ex;
        }
        return cursor;
    }

    @Override
    public ArrayList<Nivel2Dto> reporteEstadoProyectoNivel2(HttpServletResponse response, Long idNivel1) throws SQLException {
        ArrayList<Nivel2Dto> cursor = new ArrayList<>();
        Nivel2Dto objParametrizacionListasBasicasModel = null;
        String execRPC = "SELECT PROGRAMA, ID_PROGRAMA,ID_EJE FROM  V_REPORTE_PROYECTO_NIVEL_2 WHERE ID_EJE =" + idNivel1;
        ResultSet rset = null;

        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new Nivel2Dto();
                objParametrizacionListasBasicasModel.setPrograma(rset.getString("PROGRAMA"));
                objParametrizacionListasBasicasModel.setIdPrograma(rset.getLong("ID_PROGRAMA"));
                objParametrizacionListasBasicasModel.setIdEje(rset.getLong(EJE_CONST));

                cursor.add(objParametrizacionListasBasicasModel);
            }

            rset.close();
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPReporteConsultarService.class);
            throw ex;
        }
        return cursor;
    }

    @Override
    public ArrayList<Nivel1Dto> reporteEstadoProyectoNivel1(HttpServletResponse response) throws SQLException {
        ArrayList<Nivel1Dto> cursor = new ArrayList<>();
        Nivel1Dto objParametrizacionListasBasicasModel;
        String execRPC = "SELECT EJE,ID_EJE FROM V_REPORTE_PROYECTO_NIVEL_1";
        ResultSet rset;

        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new Nivel1Dto();
                objParametrizacionListasBasicasModel.setEje(rset.getString("EJE"));
                objParametrizacionListasBasicasModel.setIdEje(rset.getLong(EJE_CONST));
                cursor.add(objParametrizacionListasBasicasModel);

            }
            rset.close();
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPReporteConsultarService.class);
            throw ex;
        }
        return cursor;
    }

    @Override
    public ArrayList<Nivel1Dto> reporteEstadoProyectoNivel1Pdd(HttpServletResponse response, Long idPdd) throws SQLException {
        ArrayList<Nivel1Dto> cursor = new ArrayList<>();
        Nivel1Dto objParametrizacionListasBasicasModel;
        String execRPC = "SELECT EJE,ID_EJE FROM V_REPORTE_PROYECTO_EBI_NIVEL_1 WHERE ID_PLAN_DESARROLLO =" + idPdd;
        ResultSet rset = null;

        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new Nivel1Dto();
                objParametrizacionListasBasicasModel.setEje(rset.getString("EJE"));
                objParametrizacionListasBasicasModel.setIdEje(rset.getLong(EJE_CONST));
                cursor.add(objParametrizacionListasBasicasModel);

            }
            rset.close();
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPReporteConsultarService.class);
            throw ex;
        }
        return cursor;
    }

    @Override
    public ArrayList<Localidad> reporteIniciativaLocaldiad() throws SQLException {
        ArrayList<Localidad> cursor = new ArrayList<>();
        Localidad objParametrizacionListasBasicasModel = null;
        String execRPC = "SELECT ID_ARGUMENTO AS ID, RESULTADO AS LOCALIDAD FROM SPDD_ARGUMENTO_LISTA_SIMPLE ARG_LS, SPDD_LISTA_SIMPLE LS WHERE ARG_LS.ID_LISTA_SIMPLE = LS.ID_LISTA_SIMPLE AND LS.NOMBRE = 'Localidad'";
        ResultSet rset = null;

        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new Localidad();
                objParametrizacionListasBasicasModel.setVallocalidad(rset.getString("LOCALIDAD"));
                objParametrizacionListasBasicasModel.setId(rset.getString("ID"));
                cursor.add(objParametrizacionListasBasicasModel);

            }
            rset.close();
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPReporteConsultarService.class);
            throw ex;
        }
        return cursor;
    }


    @Override
    public ArrayList<IniciativaCiudadanaDTO> reporteIniciativaCiudadanaBuscar(HttpServletResponse response, Long idLocalidad, Long idOrigen, Long idPlanDesarrollo, Long idSector, Long idLineaInversion, Long idViabilidad) throws SQLException, IOException, JRException {
        ArrayList<IniciativaCiudadanaDTO> cursor = new ArrayList<>();
        IniciativaCiudadanaDTO objParametrizacionListasBasicasModel;
        String execRPC = "SELECT * FROM V_INICIATIVA_CIUDADANA";
        ResultSet rset;
        if (idLocalidad != null || idOrigen != null || idPlanDesarrollo != null || idSector != null || idLineaInversion != null || idViabilidad != null) {
            execRPC = execRPC + " " + CONST_WHERE;
            execRPC = validateQuery(execRPC, idLocalidad, "ID_LOCALIDAD", false);
            execRPC = validateQuery(execRPC, idOrigen, "ID_ORIGEN", false);
            execRPC = validateQuery(execRPC, idPlanDesarrollo, "ID_PLAN_DESARROLLO", false);
            execRPC = validateQuery(execRPC, idSector, "ID_SECTOR", false);
            execRPC = validateQuery(execRPC, idLineaInversion, "ID_LINEA_INVERSION", false);
            execRPC = validateQuery(execRPC, idViabilidad, "ID_VIABILIDAD", true);
        }

        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new IniciativaCiudadanaDTO();
                objParametrizacionListasBasicasModel.setIniciativaCiudadana(rset.getLong("ID_INICIATIVA"));
                objParametrizacionListasBasicasModel.setNombreIniciativa(rset.getString("NOMBRE_INICIATIVA"));
                objParametrizacionListasBasicasModel.setOrigenIniciativa(rset.getString("ORIGEN_INICIATIVA"));
                objParametrizacionListasBasicasModel.setLineaInversion(rset.getString("LINEA_INVERSION"));
                objParametrizacionListasBasicasModel.setPlanDesarrollo(rset.getString("PLAN_DESARROLLO"));
                objParametrizacionListasBasicasModel.setEstado(rset.getString("ESTADO"));
                objParametrizacionListasBasicasModel.setSector(rset.getString("SECTOR"));
                objParametrizacionListasBasicasModel.setConceptop(rset.getString("CONCEPTO"));
                objParametrizacionListasBasicasModel.setViabilidad(rset.getString("VIABILIDAD"));
                cursor.add(objParametrizacionListasBasicasModel);
            }
            rset.close();
        } catch (SQLException ex) {
            spddLogger.mensajeLogger(ex.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPReporteConsultarService.class);
        }
        return cursor;
    }

    @Override
    public RespuestaReporteDTO obtenerReporteProyectoEspecificoFichaEBI(
            HttpServletResponse response, Long idProyInv, String version, Integer aplicaMeta) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        HashMap<String, Object> parametros = new HashMap<>();
        String nombreReporte = CONST_FICHA_EBI;
        String reportName = "FichaEBI_BASE";
        String folderName = CONST_FICHA_EBI;
        parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put(CONST_ID_PROYECTO, idProyInv.toString());
        parametros.put("P_APLICA_META", aplicaMeta.toString());
        if (version.isEmpty()) {
            parametros.put("version", "0");
        } else {
            parametros.put("version", version);
        }
        respuesta = reportesComponent.createPdfReportBytesLocale(parametros, nombreReporte, true, true, reportName, folderName);
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO obtenerReportePlanAccionPOAI(HttpServletResponse response, String idEntidad, String anio, String pdd) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        HashMap<String, Object> parametros = new HashMap<>();
        String nombreReporte = "ReportPOAI";
        String reportName = NHSPDDConstantes.ENTIDAD;
        String folderName = "POAI";
        parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO));
        parametros.put("ANIO", Integer.parseInt(anio));
        parametros.put("ID_ENTIDAD", Integer.parseInt(idEntidad));
        parametros.put("ID_PLAN_DESARROLLO", Integer.parseInt(pdd));
        respuesta = reportesComponent.createPdfReportBytesLocale(parametros, nombreReporte, true, true, reportName, folderName);
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO obtenerReporteCUS4417(Long idProyInv, String vigencia, String codigoEntidad, Long planAperturaAnterior) throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        HashMap<String, Object> parametros = new HashMap<>();
        String nombreReporte = "Reporte inversion 17";
        String reportName = "ReporteInversion17";
        String folderName;
        if (planAperturaAnterior != null && !planAperturaAnterior.equals(0L)) {
            folderName = "fichaEBI/historicos";
            parametros.put("PLAN_APERTURA_ANTERIOR", planAperturaAnterior);
        } else {
            folderName = CONST_FICHA_EBI;
        }
        parametros.put(CONST_LOGO_ALCALDIA, ReportsComponent.class.getClassLoader().getResource(NHSPDDConstantes.CORE_CONTROLER_PETICION_RUTA_LOGO).toString());
        parametros.put("P_VIGENCIA", vigencia);
        parametros.put("P_ID_PROYECO", idProyInv.toString());
        parametros.put("P_CODIGO_ENTIDAD", codigoEntidad);

        respuesta = reportesComponent.createPdfReportBytesLocale(parametros, nombreReporte, true, true, reportName, folderName);
        return respuesta;
    }

}
