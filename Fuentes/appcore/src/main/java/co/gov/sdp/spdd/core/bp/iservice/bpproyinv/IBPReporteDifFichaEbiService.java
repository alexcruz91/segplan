package co.gov.sdp.spdd.core.bp.iservice.bpproyinv;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Metodo que contiene los metodos para ReporteDifFichaEbi
 *
 * @author Pedro Pabon
 * @version 1.0 14/07/2022
 */
public interface IBPReporteDifFichaEbiService {

    /**
     * Crea el reporte diferencia ficha EBI
     *
     * @param codigoEntidad  codigo de la entidad
     * @param codigo         codigo
     * @param versionInicial version inicial
     * @param versionFinal   version final
     * @return true si no genera errores
     * @throws SpddExceptions error SpddExceptions
     */
    boolean crearReporteDiferenciaFichaEbi(String codigoEntidad, Long codigo, String versionInicial, String versionFinal) throws SpddExceptions;
}
