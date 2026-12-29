package co.gov.sdp.spdd.data.dao.impl.bp.reportefichaebi;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IBPReporteDifFichaEbiRepo;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IBpIdentificacionDelProyecto;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IReporteDifFichaEbiServiceRepo;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ReporteDifFichaEbi;
import co.gov.sdp.spdd.data.utils.reportefichaebi.SeccionesProyecto;
import co.gov.sdp.spdd.data.utils.reportefichaebi.VistaDeDatos;

/**
 * Clase que contiene los metodos y servicios de repositorio para
 * el modulo de BP Reporte Dif Ficha Ebi
 *
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */
@Service
public class BPReporteDifFichaEbiRepo implements IBPReporteDifFichaEbiRepo {

    /*new log*/
    //private static final Logger logger = LogManager.getLogger(BPReporteDifFichaEbiRepo.class);

    @PersistenceContext
    transient EntityManager em;

    @Autowired
    IBpIdentificacionDelProyecto bpIdentificacionDelProyecto;

    @Autowired
    IReporteDifFichaEbiServiceRepo reporteDifFichaEbiServiceRepo;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    /**
     * Metodo que sirve para enviar un mensaje de logueo
     *
     * @param msgLogger     String que contiene el mensaje
     * @param severidadLoger   String que contiene la severidad
     */
    private void mensajeLogger(String msgLogger, String severidadLoger) {
        spddLogger.mensajeLogger(msgLogger, severidadLoger, BPReporteDifFichaEbiRepo.class);
    }

    @Override
    public boolean crearReporteDiferenciaFichaEbi(String codigoEntidad, Long codigo, String versionInicial, String versionFinal) {
        mensajeLogger(
                "-------------------------------entra al método crearReporteDiferenciaFichaEbi -------------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
        Integer cantidadVersiones = contarVersiones(codigo);
        try {
            int cont = 0;
            if (cantidadVersiones > 1) {

                Long ultimaVersion = Long.parseLong(versionFinal); //buscarVersiofichaEbi(codigo, null);
                Long penultimaVersion = Long.parseLong(versionInicial); //buscarVersiofichaEbi(codigo, ultimaVersion);
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                List<ReporteDifFichaEbi> reporteDifFichaEbi = bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_IDENTIFICACION_PROYECTO, SeccionesProyecto.IdentificacionProyecto);
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_CLASIFICACION_PROYECTO, SeccionesProyecto.ClasificacionProyecto));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_INICIATIVAS, SeccionesProyecto.Iniciativas));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_APORTES, SeccionesProyecto.Aportes));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_OTROS_APORTES, SeccionesProyecto.OtrosAportes));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_IDENTIFICACION_DEL_PROBLEMA, SeccionesProyecto.IdentificiacionDelProblema));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_OBJETIVO_GENERAL, SeccionesProyecto.ObjetivoGeneral));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_OBJETIVO_ESPECIFICO, SeccionesProyecto.ObjetivoEspecifico));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_META_PLAN_DESARROLLO, SeccionesProyecto.MetaPlanDesarrollo));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_PRODUCTO_MGA, SeccionesProyecto.ProductoMGA));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_ACTIVIDAD, SeccionesProyecto.Actividad));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_FUENTE_FINANCIACION, SeccionesProyecto.FuenteFinanciacion));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_COMP_INVERSION_FLUJO_FINCANCIERO, SeccionesProyecto.ComponenteDeInversionYFlujoFinanciero));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_EJECUTADO_ANIOS_ANTERIORES, SeccionesProyecto.EjecutadoAnosAnteriores));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_PROYECCION_ANIOS_POSTERIORES, SeccionesProyecto.ProyeccionAniosPosteriores));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                // observaciones ?????
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_POBLACION_OBJETIVO, SeccionesProyecto.PoblacionObjetivo));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_GRUPOS_SITUA_CONDI_SECTORES, SeccionesProyecto.GruposCondicionesSectores));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_ENFOQUE_GENERO, SeccionesProyecto.EnfoqueGenero));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_UBICACION_INVERSION, SeccionesProyecto.UbicacionDeLaInversion));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_GERENCIA_PROYECTO, SeccionesProyecto.GerenciaDeProyecto));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_FORMULACION_Y_ESTUDIO, SeccionesProyecto.FormulacionyEstudio));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_CONCEPTO_VIABILIDAD_ENTIDAD, SeccionesProyecto.ViabilidadEntidad));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_ARCHIVO_RESPALDO_VIABILIDAD, SeccionesProyecto.ArchivosRespaldanViabilidadProy));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_CONCEPTO_VIABILIDAD_ENTIDAD_SUS_OBS, SeccionesProyecto.ViabilidadEntidadSustentacionObsevacion));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_RESPONSABLE_CONCEPTO_VIABILIDAD_ENTIDAD, SeccionesProyecto.ResponsableConceptoViabilidadEntidad));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_CONCEPTO_VIABILIDAD_SECTOR, SeccionesProyecto.ViabilidadCabezaSector));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_CONCEPTO_VIABILIDAD_SECTOR_SUS_OBS, SeccionesProyecto.ViabilidadCabezaSectorSustentacionObservacion));
                mensajeLogger((cont++) + "---------", NHSPDDConstantes.SEVERIDAD_INFO);
                reporteDifFichaEbi.addAll(bpIdentificacionDelProyecto.consultarSeccionesProyecto(codigoEntidad, codigo, ultimaVersion, penultimaVersion, VistaDeDatos.V_EBI_RESPONSABLE_CONCEPTO_VIABILIDAD_SECTOR, SeccionesProyecto.ResponsableConceptoViabilidadSector));

                reporteDifFichaEbiServiceRepo.borrarReporteAnterior(codigo, ultimaVersion, penultimaVersion, codigoEntidad);
                reporteDifFichaEbiServiceRepo.guardarLista(reporteDifFichaEbi);
                return true;
            } else {
                mensajeLogger("no se encontraron dos versiones de FICHA EBI", NHSPDDConstantes.SEVERIDAD_ERROR);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;

    }

    /**
     * Cuenta el número de versiones existentes por codigo de proyecto
     *
     * @param codigo long que contiene el codigo del proyecto
     * @return un Integer que contiene el numero de versiones contadas
     */
    private Integer contarVersiones(Long codigo) {
        try {
            mensajeLogger("entra al método contarVersiones -----------------------------------------------", NHSPDDConstantes.SEVERIDAD_INFO);
            String query = "select count(*) as version from V_EBI_IDENTIFICACION_PROYECTO where codigo= :codigo";
            Query q = em.createNativeQuery(query);
            q.setParameter("codigo", codigo);
            BigDecimal valor = (BigDecimal) q.getSingleResult();
            mensajeLogger("catidad " + valor, NHSPDDConstantes.SEVERIDAD_INFO);
            mensajeLogger("sale del método", NHSPDDConstantes.SEVERIDAD_INFO);
            return valor.intValue();
        } catch (Exception e) {
            mensajeLogger("entra a la excepcion: " + Arrays.toString(e.getStackTrace()), NHSPDDConstantes.SEVERIDAD_ERROR);
            e.printStackTrace();
        }
        return 0;

    }

}
