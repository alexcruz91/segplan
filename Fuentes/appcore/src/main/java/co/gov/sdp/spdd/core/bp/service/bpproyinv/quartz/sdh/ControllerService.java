package co.gov.sdp.spdd.core.bp.service.bpproyinv.quartz.sdh;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.nhspdd.common.ws.sdh.GetReportBlockSEGPLANResponse;
import co.gov.sdp.nhspdd.common.ws.sdh.TRow;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import co.gov.sdp.spdd.data.model.ip.Pdd;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Servico que contiene los metodos para el controlador
 *
 * @author Richard Costa
 * @version 1.0 01/08/2021
 */
@Service
public class ControllerService {

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    /**
     * Meetodo que permite consulta la informacion
     *
     * @return en caso de que la consulta se ejecute
     * de manera exitosa va a retornar una lista de
     * archivo de lo contrario retornara un null
     */
    public List<InformacionPresupuestal> consultarInformacion() {

        spddLogger.mensajeLogger("ENTRA-------------------------------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO, ControllerService.class);

        try (AnnotationConfigApplicationContext annotationConfigApplicationContext = new AnnotationConfigApplicationContext(SoapClientConfig.class)) {
            HaciendaClient haciendaClient = annotationConfigApplicationContext.getBean(HaciendaClient.class);
            GetReportBlockSEGPLANResponse clientBlock = haciendaClient.getBlock();

            try {
                spddLogger.mensajeLogger(clientBlock.toString(), NHSPDDConstantes.SEVERIDAD_INFO, ControllerService.class);

                spddLogger.mensajeLogger(clientBlock.getHeaders().getRow().get(0).getCell().toString(), NHSPDDConstantes.SEVERIDAD_INFO, ControllerService.class);

            } catch (Exception e) {
                spddLogger.mensajeLogger("NO SE ENCONTRARON DATOS", NHSPDDConstantes.SEVERIDAD_FATAL, ControllerService.class);

                spddLogger.mensajeLogger(clientBlock.getHeaders().getRow().get(0).getCell().toString(), NHSPDDConstantes.SEVERIDAD_INFO, ControllerService.class);

            }
            Long l = 1L;
            List<InformacionPresupuestal> listaArchivo = new ArrayList<>();
            for (TRow x : clientBlock.getTable().getRow()) {
                try {
                    InformacionPresupuestal archivo = new InformacionPresupuestal();

                    archivo.setYear(convertType(l, x.getCell().get(0)));
                    archivo.setCodigoDistrital(entidad(x.getCell().get(1)));
                    archivo.setCodigoProyecto(convertType(l, x.getCell().get(2)));
                    archivo.setMes(convertType(l, x.getCell().get(3)));
                    archivo.setApropiacionDefinitiva(convertTypeB(x.getCell().get(4)));
                    archivo.setRecursosSuspendidos(convertTypeB(x.getCell().get(5)));

                    archivo.setEjecucionVigencia(convertTypeB(x.getCell().get(7)));
                    archivo.setGirosVigencia(convertTypeB(x.getCell().get(8)));
                    archivo.setConstitucionReserva(convertTypeB(x.getCell().get(9)));
                    archivo.setApropiacionReserva(convertTypeB(x.getCell().get(10)));
                    archivo.setEjecucionGiroReservas(convertTypeB(x.getCell().get(11)));
                    archivo.setCodigoClasifPresupuestal(convertType("", x.getCell().get(12)));
                    archivo.setIdPlanDesarrollo(planDesarrollo(x.getCell().get(13)));
                    listaArchivo.add(archivo);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
            spddLogger.mensajeLogger("Retorna tamaño" + listaArchivo.size(), NHSPDDConstantes.SEVERIDAD_INFO, ControllerService.class);
            return listaArchivo;
        } catch (Exception e) {
            spddLogger.mensajeLogger("NO SE ENCONTRARON DATOS...", NHSPDDConstantes.SEVERIDAD_FATAL, ControllerService.class);
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Metodo que sirve para convertir un tipo de dato a long
     *
     * @param l   parametro necesario para ejecutar la funcion
     * @param val parametro necesario para ejecutar la funcion
     * @return un dato de tipo long si la consulta se ejecuta
     * de manera correcta de lo contrario retornara un nul
     */
    private Long convertType(Long l, Object val) {
        try {
            if (val == null || val.equals("null") || val.equals("") || val.equals(" ")) {
                return null;
            }
            return Long.parseLong(val.toString());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Metodo que sirve para convertir un tipo de dato a String
     *
     * @param s   parametro necesario para ejecutar la funcion
     * @param val parametro necesario para ejecutar la funcion
     * @return un dato de tipo String si la consulta se ejecuta
     * de manera correcta de lo contrario retornara un nul
     */
    private String convertType(String s, Object val) {
        try {
            if (val == null || val.equals("null") || val.equals("") || val.equals(" ")) {
                return null;
            }
            return val.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Metodo que sirve para convertir un tipo de dato a BigDecimal
     *
     * @param val parametro necesario para ejecutar la funcion
     * @return un dato de tipo BigDecimal si la consulta se ejecuta
     * de manera correcta de lo contrario retornara un nul
     */
    private BigDecimal convertTypeB(Object val) {
        try {
            if (val == null || val.equals("null") || val.equals("") || val.equals(" ")) {
                return null;
            }
            return BigDecimal.valueOf(Double.parseDouble(val + ""));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Metodo que sirve para retornar una entidad
     *
     * @param val objeto a evaluar en la funcion
     * @return un codigo de entidad en caso de que
     * la consulta se ejecute de manera adecuada de lo contrario retornara un null
     */
    private Entidad entidad(Object val) {
        try {
            Entidad e = new Entidad();
            e.setCodigoEntidad(val.toString());
            return e;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Metodo que sirve para retornar una id de plan de desarollo
     *
     * @param val objeto a evaluar en la funcion
     * @return un id de plan de desarollo en caso de que
     * la consulta se ejecute de manera adecuada de lo contrario retornara un null
     */
    private Pdd planDesarrollo(Object val) {
        try {
            Pdd p = new Pdd();
            p.setIdPlanDesarrollo(Long.parseLong(val.toString()));
            return p;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
