package co.gov.sdp.spdd.data.dao.impl.bp.reportefichaebi;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.dao.interfaces.bp.reportefichaebi.IBpIdentificacionDelProyecto;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ReporteDifFichaEbi;
import co.gov.sdp.spdd.data.utils.reportefichaebi.LlavesCampos;
import co.gov.sdp.spdd.data.utils.reportefichaebi.SeccionesProyecto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.Tuple;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

/**
 * Clase que contiene los metodos y servicios de repositorio para
 * el modulo de Bp Secciones Del Proyecto
 *
 * @author Alexander Chiran
 * @version 1.0 08/05/2021
 */
@Service
public class BpSeccionesDelProyecto implements IBpIdentificacionDelProyecto {

    //private static final Logger logger = LogManager.getLogger(BpSeccionesDelProyecto.class);

    @PersistenceContext
    transient EntityManager em;

    @Autowired
    SPDDLogger spddLogger;

    @Override
    public List<ReporteDifFichaEbi> consultarSeccionesProyecto(String codigoEntidad, Long codigo, Long ultimaVersion, Long penultimaVersion, String vistaDatos, SeccionesProyecto seccion) {
        try {
            List<HashMap<String, String>> camposV1 = consultarIdentificacioProyecto(codigoEntidad, codigo, ultimaVersion, vistaDatos, seccion.toString());
            List<HashMap<String, String>> camposV2 = consultarIdentificacioProyecto(codigoEntidad, codigo, penultimaVersion, vistaDatos, seccion.toString());
            List<ReporteDifFichaEbi> listaReporteDifFichaEbi = compararCampos(camposV1, camposV2, codigoEntidad, codigo, ultimaVersion, penultimaVersion, seccion);
            return listaReporteDifFichaEbi;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ArrayList<ReporteDifFichaEbi>();

    }

    /**
     * Método que compara los diferentes campos de la ficha EBI
     *
     * @param camposV1         List que contiene los campos de la v1 a comparar
     * @param camposV2         List que contiene los campos de la v2 a comparar
     * @param codigo           long que contiene el codigo del proyecto
     * @param codigoEntidad    codigo de entidad
     * @param seccion          seccion del proyecto
     * @param ultimaVersion    Long que contiene la ultima version
     * @param penultimaVersion Long que contiene la penultima version
     * @return Lista que contiene las compararaciones entre los dos listados de campos
     */
    private List<ReporteDifFichaEbi> compararCampos(
            List<HashMap<String, String>> camposV1, List<HashMap<String, String>> camposV2,
            String codigoEntidad, Long codigo, Long ultimaVersion, Long penultimaVersion, SeccionesProyecto seccion) {
        List<ReporteDifFichaEbi> listaReporteDifFichaEbi = new ArrayList<ReporteDifFichaEbi>();
        if ((camposV1 == null || camposV1.isEmpty()) && (camposV2 != null && !camposV2.isEmpty())) {
            for (HashMap<String, String> campoV2 : camposV2) {
                LlavesCampos.listaDeCampos(seccion.toString()).forEach(campo -> listaReporteDifFichaEbi.add(crearObjetoReporteDifFichaEbi(codigoEntidad, codigo, seccion.seccion, campo.descripcion, "", ultimaVersion, campoV2.get(campo.toString()), penultimaVersion)));
            }

        } else if ((camposV1 != null && !camposV1.isEmpty()) && (camposV2 == null || camposV2.isEmpty())) {

            for (HashMap<String, String> campoV1 : camposV1) {
                LlavesCampos.listaDeCampos(seccion.toString()).forEach(campo -> listaReporteDifFichaEbi.add(crearObjetoReporteDifFichaEbi(codigoEntidad, codigo, seccion.seccion, campo.descripcion, campoV1.get(campo.toString()), ultimaVersion, "", penultimaVersion)));
            }

        } else {
            // validacion por una columna
            List<String> listaUnicoCampo = llenarlistaColumnaUnica();
            if (listaUnicoCampo.contains(seccion.toString())) {
                listaReporteDifFichaEbi.addAll(compararCamposUnicos(camposV1, camposV2, codigoEntidad, codigo, ultimaVersion, penultimaVersion, seccion));
            } else {
                //validacion por varias columnas
                if (camposV1 != null) {
                    int consecutivo = 0;
                    for (HashMap<String, String> campoV1 : camposV1) {
                        HashMap<String, String> campoV2 = obtenerHasMap(camposV2, consecutivo);

                        if (campoV2 == null) {
                            LlavesCampos.listaDeCampos(seccion.toString()).forEach(campo -> listaReporteDifFichaEbi.add(crearObjetoReporteDifFichaEbi(codigoEntidad, codigo, seccion.seccion, campo.toString(), campoV1.get(campo.toString()), ultimaVersion, "", penultimaVersion)));

                        } else {
                            LlavesCampos.listaDeCampos(seccion.toString()).forEach(campo -> {
                                //mensajeLogger(campo.toString() + ": " + campoV1.get(campo.toString()), NHSPDDConstantes.SEVERIDAD_INFO);
                                //mensajeLogger(campo.toString() + ": " + campoV2.get(campo.toString()), NHSPDDConstantes.SEVERIDAD_INFO);
                                if (!campoV1.get(campo.toString()).equals(campoV2.get(campo.toString()))) {
                                    listaReporteDifFichaEbi.add(crearObjetoReporteDifFichaEbi(codigoEntidad, codigo, seccion.seccion, campo.descripcion, campoV1.get(campo.toString()), ultimaVersion, campoV2.get(campo.toString()), penultimaVersion));
                                }
                            });
                        }
                        consecutivo++;

                    }
                }
                if (camposV2 != null && camposV1 != null) {
                    if (camposV2.size() > camposV1.size()) {
                        List<HashMap<String, String>> nuevoCamposV2 = camposV2.subList(camposV1.size(), camposV2.size());

                        for (HashMap<String, String> nuevoCampoV2 : nuevoCamposV2) {
                            LlavesCampos.listaDeCampos(seccion.toString()).forEach(campo -> listaReporteDifFichaEbi.add(crearObjetoReporteDifFichaEbi(codigoEntidad, codigo, seccion.seccion, campo.toString(), "", ultimaVersion, nuevoCampoV2.get(campo.toString()), penultimaVersion)));
                        }
                    }
                }
            }

        }
        return listaReporteDifFichaEbi;
    }

    /**
     * Metodo que permite llenar lista Columna Unica
     *
     * @return Lista llena
     */
    private List<String> llenarlistaColumnaUnica() {
        List<String> lista = new ArrayList<String>();
        lista.add(SeccionesProyecto.Iniciativas.toString());
        lista.add(SeccionesProyecto.Aportes.toString());
        lista.add(SeccionesProyecto.OtrosAportes.toString());
        lista.add(SeccionesProyecto.NoAplica.toString());
        //lista.add(SeccionesProyecto.ObjetivoGeneral.toString());
        lista.add(SeccionesProyecto.ObjetivoEspecifico.toString());
        lista.add(SeccionesProyecto.MetaPlanDesarrollo.toString());
        lista.add(SeccionesProyecto.ProductoMGA.toString());
        lista.add(SeccionesProyecto.Actividad.toString());
        lista.add(SeccionesProyecto.FuenteFinanciacion.toString());
        lista.add(SeccionesProyecto.ComponenteDeInversionYFlujoFinanciero.toString());
        lista.add(SeccionesProyecto.EjecutadoAnosAnteriores.toString());
        lista.add(SeccionesProyecto.ProyeccionAniosPosteriores.toString());
        lista.add(SeccionesProyecto.PoblacionObjetivo.toString());
        lista.add(SeccionesProyecto.GruposCondicionesSectores.toString());
        //lista.add(SeccionesProyecto.EnfoqueGenero.toString());
        lista.add(SeccionesProyecto.UbicacionDeLaInversion.toString());
        lista.add(SeccionesProyecto.ViabilidadEntidad.toString());
        lista.add(SeccionesProyecto.ArchivosRespaldanViabilidadProy.toString());
        lista.add(SeccionesProyecto.ResponsableConceptoViabilidadEntidad.toString());
        lista.add(SeccionesProyecto.ViabilidadCabezaSector.toString());
        lista.add(SeccionesProyecto.ResponsableConceptoViabilidadSector.toString());

        return lista;
    }

    /**
     * Metodo que permite comparar Campos Unicos
     *
     * @param camposV1         List que contiene los campos de la v1 a comparar
     * @param camposV2         List que contiene los campos de la v2 a comparar
     * @param codigoEntidad    String que contiene el codigo de la entidad
     * @param codigo           long que contiene el codigo del proyecto
     * @param ultimaVersion    Long que contiene la ultima version
     * @param penultimaVersion Long que contiene la penultima version
     * @param seccion          objeto de tipo SeccionesProyecto que contiene la seccion del proyecto
     * @return Lista con los campos unicos comparados
     */
    private List<ReporteDifFichaEbi> compararCamposUnicos(List<HashMap<String, String>> camposV1, List<HashMap<String, String>> camposV2, String codigoEntidad, Long codigo, Long ultimaVersion, Long penultimaVersion, SeccionesProyecto seccion) {
        try {
            List<ReporteDifFichaEbi> listaReporteDifFichaEbi = buscarValor(camposV1, camposV2, true, codigoEntidad, codigo, ultimaVersion, penultimaVersion, seccion);
            listaReporteDifFichaEbi.addAll(buscarValor(camposV2, camposV1, false, codigoEntidad, codigo, ultimaVersion, penultimaVersion, seccion));
            return listaReporteDifFichaEbi;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;

    }


    /**
     * Metodo que permite buscar un valor en el modulo de reporte ficha ebi
     *
     * @param camposHas        lista de campos Has
     * @param camposV2         Lista de campos para buscar el valor
     * @param izq              boleean que indica el izq
     * @param codigoEntidad    String que contiene el codigo de la entidad
     * @param codigo           long que contiene el codigo del proyecto
     * @param ultimaVersion    Long que contiene la ultima version
     * @param penultimaVersion Long que contiene la penultima version
     * @param seccion          objeto de tipo SeccionesProyecto que contiene la seccion del proyecto
     * @return Lista de valores encontrados segun los filtros de la parametrizacion
     */
    public List<ReporteDifFichaEbi> buscarValor(List<HashMap<String, String>> camposHas, List<HashMap<String, String>> camposV2, boolean izq, String codigoEntidad, Long codigo, Long ultimaVersion, Long penultimaVersion, SeccionesProyecto seccion) {
        List<ReporteDifFichaEbi> respuesta = new ArrayList<>();
        String campo = LlavesCampos.listaDeCampos(seccion.toString()).get(0).toString();
        String campoDescripcion = LlavesCampos.listaDeCampos(seccion.toString()).get(0).descripcion;
        if (camposHas == null) {
            return respuesta;
        }
        for (HashMap<String, String> campoV1 : camposHas) {
            for (Entry<String, String> entry : campoV1.entrySet()) {
                String valor = entry.getValue();
                if (!buscarValorEnLista(camposV2, valor)) {

                    ReporteDifFichaEbi datos = null;
                    if (izq) {
                        datos = crearObjetoReporteDifFichaEbi(codigoEntidad, codigo, seccion.seccion, campoDescripcion, campoV1.get(campo), ultimaVersion, "", penultimaVersion);

                    } else {
                        datos = crearObjetoReporteDifFichaEbi(codigoEntidad, codigo, seccion.seccion, campoDescripcion, "", ultimaVersion, campoV1.get(campo), penultimaVersion);
                    }
                    respuesta.add(datos);
                }

            }
        }
        return respuesta;
    }

    /**
     * Funcion que permite buscar Valor En Lista
     *
     * @param camposV2 campos donde se buscar el valor
     * @param valor1   String que contiene el valor a buscar
     * @return boleean que contiene la informacion si se encontro el valor o no
     */
    public static boolean buscarValorEnLista(List<HashMap<String, String>> camposV2, String valor1) {
        for (HashMap<String, String> campoV2 : camposV2) {
            for (Entry<String, String> entry : campoV2.entrySet()) {
                String valor2 = entry.getValue();
                if (valor1.equals(valor2)) {
                    return true;
                }
            }

        }
        return false;
    }


    /**
     * Devuelve un hasgMap
     *
     * @param campos campos a evaluar
     * @param index  index donde va a empezar el recorrido de los campos
     * @return un hasMap que contiene la informacion requerida
     */
    private HashMap<String, String> obtenerHasMap(List<HashMap<String, String>> campos, int index) {
        try {
            if (campos != null) {
                return campos.get(index);
            }
        } catch (Exception e) {
            mensajeLogger("No existe la posición", NHSPDDConstantes.SEVERIDAD_ERROR);
        }
        return null;
    }


    /**
     * Método que crea un nuevo ibjeto de tipo Reporte Dif Ficha Ebi
     *
     * @param codigoEntidad String que contiene el codigo de Entidad necesario para crear el objeto
     * @param codigo        Long que contiene el codigo del proyecto necesario para crear el objeto
     * @param seccion       String que contiene la seccion necesaria para crear el objeto
     * @param campo         String que contiene el campo necesario para crear el objeto
     * @param dato1         String que contiene el dato 1 necesario para crear el objeto
     * @param version1      Long que contiene la version 1 necesaria para crear el objeto
     * @param dato2         String que contiene el dato2 necesario para crear el objeto
     * @param version2      Long que contiene la version 2 necesaria para crear el objeto
     * @return objeto de tipo ReporteDifFichaEbi que contiene una respuesta de exito o fracaso
     */
    private ReporteDifFichaEbi crearObjetoReporteDifFichaEbi(String codigoEntidad, Long codigo, String seccion, String campo, String dato1, Long version1, String dato2, Long version2) {
        ReporteDifFichaEbi objeto = new ReporteDifFichaEbi(null, codigoEntidad, codigo, seccion, campo, dato1, version1, dato2, version2, new Date());
        return objeto;
    }


    /**
     * Consulta los datos de identificación del proyecto de una version de ficha EBI
     *
     * @param codigoEntidad String que contiene el codigo de la Entidad necesario para realizar la consulta
     * @param codigo        Long que contiene el codigo necesario para realizar la consulta
     * @param versionEnt    Long que contiene la version Ent necesario para realizar la consulta
     * @param vistaDeDatos  String que contiene la vista De Datos necesario para realizar la consulta
     * @param seccionEBI    String que contiene la seccion EBI necesario para realizar la consulta
     * @return contiene el listado con la identificacion del proyecto filtrado
     */
    private List<HashMap<String, String>> consultarIdentificacioProyecto(String codigoEntidad, Long codigo, Long versionEnt, String vistaDeDatos, String seccionEBI) {
        Query q;
        q = em.createNativeQuery("select * from " + vistaDeDatos + " where version= :version and codigo = :codigo  and codigo_entidad = :codigo_entidad", Tuple.class);
        q.setParameter("codigo", codigo);
        q.setParameter("version", versionEnt);
        q.setParameter("codigo_entidad", codigoEntidad);

        List<Tuple> results = q.getResultList();
        List<HashMap<String, String>> listaRegistros = new ArrayList<HashMap<String, String>>();

        if (results != null && !results.isEmpty()) {

            results.forEach(result -> {
                HashMap<String, String> campoValor = new HashMap<String, String>();
                LlavesCampos.listaDeCamposCad(seccionEBI).forEach(campo -> {
                    if (result.get(campo) != null) {
                        campoValor.put(campo, result.get(campo).toString());
                    } else {
                        campoValor.put(campo, "");
                    }
                });

                listaRegistros.add(campoValor);
            });

            return listaRegistros;
        } else {
            return null;
        }

    }

    /**
     * Metodo privado que permite setiar los valores necesarios para el log.
     *
     * @param mensaje   string que represente el mensaje que tendra el log
     * @param severidad String que representa la severidad del log
     */
    private void mensajeLogger(String mensaje, String severidad) {
        spddLogger.mensajeLogger(mensaje, severidad, BpSeccionesDelProyecto.class);
    }

}
