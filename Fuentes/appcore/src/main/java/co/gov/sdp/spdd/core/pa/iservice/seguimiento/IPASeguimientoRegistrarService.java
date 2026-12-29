package co.gov.sdp.spdd.core.pa.iservice.seguimiento;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReportesParamsDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.sql.SQLException;
import java.text.ParseException;

/**
 * Iterface que contiene la declaracion de metodos de registrar Seguimiento IPA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 02/02/2021
 */
public interface IPASeguimientoRegistrarService {

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar un PaCRP en base de datos
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    PaCrpDTO registrarPaCrp(PaCrpDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la copia de una PddMpIndicador a un PaIndicador
     *
     * @param peticion DTO con datos a registrar
     * @return Registro guardado
     * @throws SpddExceptions excepcion general
     */
    RespuestaDTO copiarPddMpIndicadorEntidadToPaIndicadorSeguimiento(PaIndicadorDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para guardar
     * un registro de PaActUbiSegMag
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO con la informacion a guardar
     * @return un objeto de tipo PaActUbiSegMagDTO con la informacion guardada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    PaActUbiSegMagDTO registrarPaActUbiSegMag(PaActUbiSegMagDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y appCore para registrar
     * un PaActUbiSegPob
     *
     * @param peticion un objeto de tipo PaActUbiSegPobDTO con la información a
     *                 registrar
     * @return un objeto de tipo PaActUbiSegPobDTO con la información registrada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     * @throws ParseException          error de conversion
     */
    PaActUbiSegPobDTO registrarPaActUbiSegPob(PaActUbiSegPobDTO peticion)
            throws SpddExceptions, JsonProcessingException, ParseException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar en BD un PaCrpActividadSeg
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    PaCrpActividadSegDTO registrarPaCrpActividadSeg(PaCrpActividadSegDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar un PaTareaSeg
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    PaTareaSegDTO registrarPaTareaSeg(PaTareaSegDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar un PaIndSeguimiento
     *
     * @param peticion un objeto de tipo PaIndSeguimientoDTO con los datos a
     *                 registrar
     * @return un objeto de tipo PaIndSeguimientoDTO con la información registrada
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     * @throws ParseException excepción de conversión de fecha
     */
    PaIndSeguimientoDTO registrarPaIndSeguimiento(PaIndSeguimientoDTO peticion)
            throws SpddExceptions, JsonProcessingException, ParseException;

    /**
     * Metodo que permite la comunicación entre el appData y el appCore para
     * registrar un PaActUbiSegCond
     *
     * @param peticion DTO con datos a registrar
     * @return respuesta obtenida
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion validar JSON
     */
    PaActUbiSegCondDTO registrarPaActUbiSegCond(PaActUbiSegCondDTO peticion)
            throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite consultar Pa, Acta, Ubicacion, Seguimiento, Magnitud, Por Id Pa Ubicacion Y Planificacion
     *
     * @param peticion objeto de tipo PaActUbiSegMagDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo PaInconsistenciaDTO que contiene que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    PaActUbiSegMagDTO consultarPaActUbiSegMagPorIdPaUbicacionYPlanificacion(PaActUbiSegMagDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite registrar Inconsistencias Seguimiento
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a registrar
     * @throws SpddExceptions excepcion general de Segplan
     * @throws SQLException   excepción al intentar realizar consultas en base de datos
     */
    void registrarInconsistenciasSeguimiento(PaInconsistenciaDTO peticion) throws SpddExceptions, SQLException;

    /**
     * Metodo que permite actualizar Inconsistencias Seguimiento SP
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a actualizar
     * @return un objeto de tipo PaInconsistenciaDTO que contiene la informacion actualizada
     * @throws SQLException            excepción al intentar realizar consultas en base de datos
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    PaInconsistenciaDTO actualizaInconsistenciasSeguimientoSP(PaInconsistenciaDTO peticion) throws SQLException, SpddExceptions, JsonProcessingException;

    /**
     * Metodo que permite ejecutar Sp Reportes
     *
     * @param reporteDTO objeto de tipo  ReportesParamsDTO que contiene el reporte
     * @return un objeto de tipo GenericoDTO que contiene la informacion del reporte
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    GenericoDTO ejecutarSpReportes(ReportesParamsDTO reporteDTO) throws SQLException;

    /**
     * Metodo que permite ejecutar Sp Reportes Version Actual
     *
     * @param reporteDTO objeto de tipo ReportesParamsDTO que contiene la informacion para ejecutar la funcion
     * @return un objeto de tipo GenericoDTO que contiene la informacion requerida
     * @throws SQLException excepción al intentar realizar consultas en base de datos
     */
    GenericoDTO ejecutarSpReportesVersionActual(ReportesParamsDTO reporteDTO) throws SQLException;

    /**
     * Metodo que permite solicitar Validacion Seguimiento
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a validar
     * @return un objeto de tipo GenericoDTO que contiene la validacion
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws SQLException            excepción al intentar realizar consultas en base de datos
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO solicitarValidacionSeguimiento(PaInconsistenciaDTO peticion) throws SpddExceptions, SQLException, JsonProcessingException;

    /**
     * Metodo que permite validar Seguimiento PSDP
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene la informacion a validar
     * @return un objeto de tipo GenericoDTO que contiene la validacion
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    GenericoDTO validarSeguimientoPSDP(PaInconsistenciaDTO peticion) throws SpddExceptions, JsonProcessingException;
}
