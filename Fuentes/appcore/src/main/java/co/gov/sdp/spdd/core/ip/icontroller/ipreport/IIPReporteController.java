package co.gov.sdp.spdd.core.ip.icontroller.ipreport;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.HisVPddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddReporteRecursosNivelDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import net.sf.jasperreports.engine.JRException;

import java.io.IOException;
import java.sql.SQLException;

/**
 * Controlador encargado de exponer los servicios para los reportes de IP
 *
 * @author Santiago Cardozo Q
 * @version 1.0 10/11/2020
 */
public interface IIPReporteController {

    /**
     * Controlador que permite gestionar una lista estructurada de POT
     *
     * @param idPOT          Long que contiene el idPOT para la consulta
     * @param formatoArchivo Long  que contiene el formato de archivo para la consulta
     * @return un dto que contiene el reporte de estructura POT
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws JRException  excepción de consumo de jasperserver
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReporteEstructuraPOT(Long idPOT, Long formatoArchivo) throws JRException, IOException, SQLException;

    /**
     * Controlador que permite generar el reporte de Estructura PDD - Estructura POT
     *
     * @param idPOT          Long que contiene el idPOT para la consulta
     * @param formatoArchivo Long  que contiene el formato de archivo para la consulta
     * @return un dto que contiene el reporte de estructura PDDPOT
     * @throws IOException  excepción al intentar leer o escribir en un archivo
     * @throws JRException  excepción de consumo de jasperserver
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReporteEstructuraPDDPOT(Long idPOT, Long formatoArchivo) throws JRException, IOException, SQLException;

    /**
     * Controlador que permite generar el reporte de recursos por nivel y sector
     *
     * @param peticion dto que contiene el nivel y el sector para realizar la consulta
     * @return un dto que contiene una lista con los recursos filtrados por nivel y sector
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws JRException    excepción de consumo de jasperserver
     * @throws SpddExceptions excepcion general de Segplan
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReporteRecursosPorNivelYSector(PddReporteRecursosNivelDTO peticion) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite cargar Todos Sectores Seguridad
     *
     * @return un objeto de tipo RespuestaApiDTO que contiene una respueta de exito o fracaso
     */
    RespuestaApiDTO<SectorSeguridadDTO> cargarTodosSectoresSeguridad();

    /**
     * Controlador que permite generar el reporte de recursos por sector
     *
     * @param peticion dto que contiene el sector para realizar la consulta
     * @return un dto que contiene un listado con los recursos filtrados
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws JRException    excepción de consumo de jasperserver
     * @throws SpddExceptions excepcion general de Segplan
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReporteRecursosPorSector(PddReporteRecursosNivelDTO peticion) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Controlador que permite generar el reporte de recursos global de un pdd
     *
     * @param peticion un dto con la informacion necesaria para realizar la consulta
     * @return un dto que contiene un listado de los recursos globales
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws JRException    excepción de consumo de jasperserver
     * @throws SpddExceptions excepcion general de Segplan
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     */
    RespuestaReporteDTO generarReporteRecursosGlobal(PddReporteRecursosNivelDTO peticion) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Controlador que permite generar el reporte de los metaproductos y sus
     * indicadores de un Plan de desarrollo local
     *
     * @param idPdl          Long que contiene el id PDL para la consulta
     * @param formatoArchivo Long  que contiene el formato de archivo para la consulta
     * @return un dto que contiene el listado de pdl meta de los productos indicadores filtrados
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws JRException    excepción de consumo de jasperserver
     * @throws SpddExceptions excepcion general de Segplan
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     */

    RespuestaReporteDTO generarReportePdlMetaProductoIndicadoresPorIdPdl(Long idPdl, Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite obtener el HisVPddNivel por id del plan de desarrollo
     *
     * @param idHisPlanDesarrollo Long que contiene el id del plan de desarrollo
     * @return un dto que contiene la informacion de HisVPddNivel filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO obtenerHisVPddNivelPorIdHisPlanDesarrollo(Long idHisPlanDesarrollo) throws SpddExceptions;

    /**
     * Metodo que permite obtener el HisVPddNivel por id del plan de desarrollo y la version
     *
     * @param idPdd   Long que contiene el id del plan de desarrollo
     * @param version String que contien la version del plan de desarrollo
     * @return un dto que contiene la informacion de HisVPddNivel filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    HisVPddDTO obtenerHisVPddPorIdPddYVersion(Long idPdd, String version) throws SpddExceptions;

    /**
     * Metodo que permite obtener el HisVPdd por id del plan de desarrollo
     *
     * @param idPdd   Long que contiene el id del plan de desarrollo
     * @param version String que contien la version del plan de desarrollo
     * @return un dto que contiene la informacion de HisVPddNivel filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PddDTO obtenerPddPorIdPddYversion(Long idPdd, String version) throws SpddExceptions;

    /**
     * Permite generar el reporte de cada uno de los niveles del plan de desarrollo
     * local
     *
     * @param idPdl          Long que contiene el id del plan de desarrollo local
     * @param formatoArchivo Long que contiene el formaro de archivo
     * @return un dto que contiene un listado con la estructura del plan de desarrollo local filtrado
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     */
    RespuestaReporteDTO generarReporteEstructuraPlanDeDesarrolloLocal(Long idPdl, Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Metodo que permite generar el reporte de la estructura de un pdd por sector
     *
     * @param peticion dto con la informacion necesaria para filtrar la consulta
     * @return dto que contiene  un listado con la estructura del plan de desarollo sector entidad
     * @throws JRException    excepción de consumo de jasperserver
     * @throws IOException    excepción al intentar leer o escribir en un archivo
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions excepcion general de Segplan
     **/
    RespuestaReporteDTO generarReporteEstructuraPDDSectorEntidad(PddReporteRecursosNivelDTO peticion) throws JRException, IOException, SQLException, SpddExceptions;

    /**
     * Permite generar el reporte de cada uno de los niveles del PPI para los 4 años
     * por cada alcaldia local
     *
     * @param idPpi          Long que contiene el id del Plan Plurianual inversion
     * @param formatoArchivo Long que contiene el formato de archivo
     * @return un dto que contiene un listado con los planes plurianual inversion para cuatro anios por la alcaldia local
     */
    RespuestaReporteDTO generarReportePlanPlurianualInversionParaCuatroAniosPorAlcaldiaLocal(Long idPpi, Long formatoArchivo);

    /**
     * Metodo que permite generar el reporte de Ponderación del PDL
     *
     * @param idPdl          identificadore del PDL
     * @param formatoArchivo indicador del formato del archivo
     * @return RespuestaReporteDTO con la respuesta solicitada
     */
    RespuestaReporteDTO generarReportePonderaciondelPDL(Long idPdl, Long formatoArchivo);

}
