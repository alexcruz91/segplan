package co.gov.sdp.spdd.core.ip.iservice.ipreport;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import net.sf.jasperreports.engine.JRException;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Interface del Servicio encargado de manejar la logica para la generacion de
 * reportes de IP
 *
 * @author Nicolas Zuluaga
 * @version 1.0 30/09/2020
 */
public interface IIPReporteService {

    /**
     * Metodo que invoca la logica de generacion de reportes y envia los parametros
     * necesarios
     *
     * @param idPOT          ID pot a filtrar
     * @param formatoArchivo formato del archivo a exportar
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteEstructuraPOT(Long idPOT, Long formatoArchivo)
            throws JRException, IOException, SQLException;

    /**
     * Metodo que permite generar el reporte de Estructura PDD - Estructura POT
     *
     * @param idPOT          ID pot a filtrar
     * @param formatoArchivo formato archivo a exportar
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException  excepcion jasper
     * @throws IOException  excepcion lectura archivo
     * @throws SQLException excepcion base de datos
     */
    RespuestaReporteDTO generarReporteEstructuraPDDPOT(Long idPOT, Long formatoArchivo)
            throws JRException, IOException, SQLException;

    /**
     * Metodo que permite generar el reporte de recursos por nivel y sector
     *
     * @param idPdd          ID pdd a filtrar
     * @param idSector       ID sector a filtrar
     * @param version        version a colocar en el reporte
     * @param formatoArchivo long que contiene el formato del archivo
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReporteRecursosPorNivelYSector(Long idPdd, String idSector, String version,
                                                              Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite generar el reporte de los recursos de un pdd por sector
     *
     * @param idPdd          ID pdd a filtrar
     * @param idSector       ID sector a filtrar
     * @param idVersion      Version a mostrar en el reporte
     * @param formatoArchivo Formato archivo a exportar
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReporteRecursosPorSector(Long idPdd, String idSector, String idVersion,
                                                        Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite generar el reporte de los recursos globales de un pdd
     *
     * @param idPdd          ID PDD a filtrar
     * @param version        version a colocar en el reporte
     * @param codigoNivel    nivel a filtrar
     * @param idAtributo     id nivel a filtrar
     * @param codigoSector   sector a filtrar
     * @param formatoArchivo formato de exportacion
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReporteRecursosGlobal(Long idPdd, String version, Long codigoNivel, Long idAtributo,
                                                     String codigoSector, Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite cargar Todos los Sectores Seguridad
     *
     * @return objeto de tipo RespuestaApiDTO que contiene el listado de los sectores cargados
     */
    RespuestaApiDTO<SectorSeguridadDTO> cargarTodosSectoresSeguridad();

    /**
     * permite generar el reporte de los metaproductos y sus indicadores de un Plan
     * de desarrollo local
     *
     * @param idPdl          ID pdl a filtrar
     * @param formatoArchivo formato archivo exportacion
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReportePdlMetaProductoIndicadoresPorIdPdl(Long idPdl, Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite obtener Pdd Por Id Pdd Y version
     *
     * @param idPdd   Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param version String que contiene la version para filtrar la consulta
     * @return objeto de tipo PddDTO que contiene el plan de desarrollo filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO obtenerPddPorIdPddYversion(Long idPdd, String version) throws SpddExceptions;

    /**
     * Metodo que permite obtener His V Pdd Por Id Pdd Y Version
     *
     * @param idPdd   Long que contiene el id del plan de desarrollo para filtrar la consulta
     * @param version String que contiene la version para filtrar la consulta
     * @return un objeto de tipo HisVPddDTO que contiene la informacion filtrar
     * @throws SpddExceptions excepcion general de Segplan
     */
    HisVPddDTO obtenerHisVPddPorIdPddYVersion(Long idPdd, String version) throws SpddExceptions;

    /**
     * Metodo que permite obtener HisV Pdd Nivel Por Id His Plan Desarrollo
     *
     * @param idHisPlanDesarrollo long que contiene el id para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerHisVPddNivelPorIdHisPlanDesarrollo(Long idHisPlanDesarrollo) throws SpddExceptions;

    /**
     * Permite generar el reporte de todos los niveles del plan de desarrollo local
     *
     * @param idPdl          ID pdl a filtrar
     * @param formatoArchivo formato de exportacion
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReporteEstructuraPlanDeDesarrolloLocal(Long idPdl, Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite generar el reporte de la estructura de un pdd por sector y entidad
     *
     * @param idPdd          ID plan distrital a filtrar
     * @param codNivel       codigo nivel a filtrar
     * @param idAtributo     ID nivel a filtrar
     * @param formatoArchivo formato archivo exportacion
     * @param codigoSector   codigo sector a filtrar
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReporteEstructuraPDDSectorEntidad(Long idPdd, Long codNivel, Long idAtributo, String codigoSector, Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Permite generar el reporte de cada uno de los niveles del PPI para los 4 años por cada alcaldia local
     *
     * @param idPpi          ID plan plurianual a filtrar
     * @param formatoArchivo formato archivo exportacion
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReportePlanPlurianualInversionParaCuatroAniosPorAlcaldiaLocal(Long idPpi,
                                                                                             Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite generar el reporte de Ponderación del PDL
     *
     * @param idPdl          identificadore del PDL
     * @param formatoArchivo indicador del formato del archivo
     * @return Reporte en base64 o respuesta de consumo
     * @throws JRException    excepcion jasper
     * @throws IOException    excepcion lectura archivo
     * @throws SQLException   excepcion base de datos
     * @throws SpddExceptions excepcion general
     */
    RespuestaReporteDTO generarReportePonderaciondelPDL(Long idPdl, Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions;

}

