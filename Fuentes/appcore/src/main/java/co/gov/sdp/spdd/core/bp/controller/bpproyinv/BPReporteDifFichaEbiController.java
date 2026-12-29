package co.gov.sdp.spdd.core.bp.controller.bpproyinv;


import co.gov.sdp.nhspdd.common.dto.ResponseDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPReporteDifFichaEbiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


/**
 * Clase que permite que contiene los metodos y servicios para el
 * modulo de BP Reporte Dif Ficha Ebi
 *
 * @author Alexander  Chirán
 * @version 1.0 08/05/2021
 */
@RestController
public class BPReporteDifFichaEbiController {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    /**
     * Inyeccion del servicio IBPReporteDifFichaEbi
     */
    @Autowired
    private IBPReporteDifFichaEbiService bpReporteDifFichaEbiService;

    /**
     * Metodo que permite administrar un mensaje de logueo
     *
     * @param mensaje   String que contiene el mensaje de logueo
     * @param severidad String que contiene la severidad del logueo
     */
    private void mensajeLogger(String mensaje, String severidad) {
        spddLogger.mensajeLogger(mensaje, severidad, BPReporteDifFichaEbiController.class);
    }

    /**
     * Metodo que permite marcar las diferencia en las fichas Ebi
     *
     * @param codigo         Long que contiene el codigo de la ficha
     * @param codigoEntidad  String que contiene el codigo de la entidad
     * @param versionInicial String que contiene la version inical
     * @param versionFinal   String que contiene la version final
     * @return una respuesta que contiene un mensaje de exito o un null
     */
    @GetMapping(NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_REPORTE_FICHA_EBI)
    public ResponseDTO diferenciasFichaEbi(@RequestParam(name = "codigo") Long codigo, @RequestParam(name = "codigoEntidad") String codigoEntidad, @RequestParam(name = "versionInicial") String versionInicial, @RequestParam(name = "versionFinal") String versionFinal) {
        try {
            mensajeLogger("+++++++++++++++++++++++++++++++ Entra +++++++++++++++++++++++++++++++", NHSPDDConstantes.SEVERIDAD_INFO);
            mensajeLogger("entra al método con código de ficha:" + codigo, NHSPDDConstantes.SEVERIDAD_INFO);
            mensajeLogger("entra al método con entidad de ficha:" + codigoEntidad, NHSPDDConstantes.SEVERIDAD_INFO);
            mensajeLogger("entra al método versionInicial: " + versionInicial, NHSPDDConstantes.SEVERIDAD_INFO);
            mensajeLogger("entra al método versionFinal: " + versionFinal, NHSPDDConstantes.SEVERIDAD_INFO);
            ResponseDTO respuesta = new ResponseDTO(bpReporteDifFichaEbiService.crearReporteDiferenciaFichaEbi(codigoEntidad, codigo, versionInicial, versionFinal));
            mensajeLogger("+++++++++++++++++++++++++++++++ sale +++++++++++++++++++++++++++++++", NHSPDDConstantes.SEVERIDAD_INFO);
            return respuesta;
        } catch (Exception e) {
            mensajeLogger("ERROR: " + e.getStackTrace(), NHSPDDConstantes.SEVERIDAD_ERROR);
        }
        return null;
    }

}
