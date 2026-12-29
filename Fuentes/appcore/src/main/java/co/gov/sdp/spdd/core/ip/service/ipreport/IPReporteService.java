package co.gov.sdp.spdd.core.ip.service.ipreport;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaApiDTO;
import co.gov.sdp.nhspdd.common.dto.RespuestaReporteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.ip.iservice.ipreport.IIPReporteService;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.databind.ObjectMapper;
import net.sf.jasperreports.engine.JRException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Servicio encargado de manejar la logica para la generacion de reportes de IP
 *
 * @author Santiago Cardozo Q
 * @author Jefferson Rios
 * @author Juan Camilo Perilla
 * @version 1.0 30/09/2020
 */
@Service
public class IPReporteService extends TipoReferenciaConversion implements IIPReporteService {

    /**
     * inyeccion del Session Facade del modulo ip
     */
    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sector;

    @Autowired
    HttpServletRequest request;

    @Autowired
    SPDDLogger spddLogger;
    /**
     * Lista donde se guardaran las ramas
     */
    private List<Long> arrayRamas;

    /**
     * Lista donde estaran los niveles existentes
     */
    private List<Long> arrayNiveles;

    /**
     * Lista ordenada y lista para visualizar
     */
    private List<PotEncabezadoReporteDTO> listaEstructuradaPojo;

    /**
     * Lista que se obtendra desde la consulta a BD
     */
    List<PotEstructuraReporteDTO> listaPojo;

    /**
     * Variable que identifica el numero de niveles
     * en un reporte
     */
    Long numeroNiveles = 0L;

    /**
     * Uso de la logica de reportes
     */
    @Autowired
    private ReportsComponent reportsComponent;

    private static final String CONST_LIST_DATOS = "listaDatos";
    private static final String CONST_NOMBRE_PLAN = "nombrePlan";


    @Override
    public RespuestaReporteDTO generarReporteEstructuraPOT(Long idPOT, Long formatoArchivo)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta;
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_ESTRUCTURA_POT;
        String nombreReporte = "EstructuraPOT";
        obtenerListaEstructuradaPojo(idPOT);
        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put("listaEstructuraPOT", listaEstructuradaPojo);
        if (formatoArchivo == 0) {
            respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false, false, false);
        } else if (formatoArchivo == 1) {
            respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false, false);
        } else {
            respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false, false);
        }
        if (respuesta.getReporteEnBytes() == null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteEstructuraPDDPOT(Long idPOT, Long formatoArchivo)
            throws JRException, IOException, SQLException {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_ESTRUCTURA_PDD_POT;
        String nombreReporte = "EstructuraPDD-POT";
        HashMap<String, Object> parametros = new HashMap<>();
        parametros.put("id", idPOT);
        List<Object[]> listaEstructuraPDDPOT = sessionFacadeIP.obtenerInfoEstructuraPddEstructuraPot(idPOT);
        if (!isDataEmpty(listaEstructuraPDDPOT, respuesta)) {
            if (formatoArchivo == 0) {
                respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, true, true, false);
            } else if (formatoArchivo == 1) {
                respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, true,
                        true);
            } else {
                respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, true, true);
            }
            if (respuesta.getReporteEnBytes() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMensajeRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        }
        return respuesta;
    }

    /**
     * Almacena cada registro en un objeto de tipo PotEstructuraReporteDTO
     *
     * @param id ID a filtrar
     */
    private void almacenarEstructuraPOTEnPojo(Long id) {
        listaPojo = new ArrayList<>();
        listaEstructuradaPojo = new ArrayList<>();
        List<Object[]> listaEstructuraPOT = sessionFacadeIP.estructuraNivelPOT(id);
        for (Object[] objects : listaEstructuraPOT) {
            PotEstructuraReporteDTO potEstructuraReporteDTO = new PotEstructuraReporteDTO();
            potEstructuraReporteDTO.setPot(Long.valueOf(objects[0].toString()));
            potEstructuraReporteDTO.setRama(Long.valueOf(objects[1].toString()));
            potEstructuraReporteDTO.setNivel(Long.valueOf(objects[2].toString()));
            potEstructuraReporteDTO.setDescripcion(objects[3] != null ? objects[3].toString() : "---");
            potEstructuraReporteDTO.setIdNivelPadre(objects[4] != null ? Long.valueOf(objects[4].toString()) : null);
            potEstructuraReporteDTO.setIdNivelPOT(Long.valueOf(objects[5].toString()));
            potEstructuraReporteDTO.setNombreRama(objects[6] != null ? objects[6].toString() : "---");
            listaPojo.add(potEstructuraReporteDTO);
        }
        arrayRamas = listaPojo.stream().map(PotEstructuraReporteDTO::getRama).distinct().collect(Collectors.toList());
        setArrayNiveles(
                listaPojo.stream().map(PotEstructuraReporteDTO::getRama).distinct().collect(Collectors.toList()));
    }

    /**
     * Permite obtener la lista ordenada para ser visualizada
     *
     * @param idPOT ID POT a filtrar
     */
    public void obtenerListaEstructuradaPojo(Long idPOT) {
        int cantRamas = 0;
        almacenarEstructuraPOTEnPojo(idPOT);
        listaEstructuradaPojo.add(setearValorPojo(1, idPOT.toString(), null));
        for (Long rama : arrayRamas) {
            for (PotEstructuraReporteDTO potEstructuraReporteDTO : listaPojo) {
                if (Objects.equals(potEstructuraReporteDTO.getRama(), rama)) {
                    listaEstructuradaPojo.add(setearValorPojo(2,
                            potEstructuraReporteDTO.getRama() + "-" + potEstructuraReporteDTO.getNombreRama(), null));
                    break;
                }
            }
            operadorRamas(rama, cantRamas);
            cantRamas++;
        }
    }

    /**
     * Permite operar cada nivel de cada rama y los hijos que estan relacionados a
     * cada uno. Iternado cada registro podemos validar si es padre inicial o si es
     * hijo de alguno y en caso de ser hijo de alguno, se hace invocacion del metodo
     * que encuentra el padre y obtiene su posicion
     *
     * @param numRama   numero de rama a filtrar
     * @param cantRamas cantidad de ramas a filtrar
     */
    private void operadorRamas(Long numRama, int cantRamas) {
        for (int i = 0; i < listaPojo.size(); i++) {
            if (Objects.equals(listaPojo.get(i).getRama(), numRama)) {
                PotEstructuraReporteDTO fila = listaPojo.get(i);
                if (fila.getIdNivelPadre() == null) {
                    listaEstructuradaPojo.add(setearValorPojo(3, fila.getDescripcion(), fila.getIdNivelPOT()));
                } else {
                    int posLista = getPosLista(fila, i + 1 + cantRamas);
                    listaEstructuradaPojo.add(setearValorPojo(posLista, fila.getDescripcion(), fila.getIdNivelPOT()));
                }
            }
        }
    }

    /**
     * Permite setear el valor de cada nivel a un pojo, teniendo en cuenta la
     * posicion en la que va a quedar en el arbol
     *
     * @param posicionPojo posicion a setear
     * @param valor        valor a setear
     * @param idPot        ID POT a filtrar
     * @return encabezado obtenido
     */
    private PotEncabezadoReporteDTO setearValorPojo(int posicionPojo, String valor, Long idPot) {
        PotEncabezadoReporteDTO potEncabezadoReporteDTO = new PotEncabezadoReporteDTO();
        if (posicionPojo == 1) {
            potEncabezadoReporteDTO.setPot(Long.valueOf(valor));
        } else if (posicionPojo == 2) {
            potEncabezadoReporteDTO.setRama(valor);
        } else {
            potEncabezadoReporteDTO.setIdPOT(idPot);
            potEncabezadoReporteDTO.setDescripcion(valor);
            potEncabezadoReporteDTO.setPosNivel(posicionPojo);
        }
        potEncabezadoReporteDTO.setPosNivel(posicionPojo);
        return potEncabezadoReporteDTO;
    }

    /**
     * Obtiene la posicion en la que va a quedar el registro del nivel ubicado Esto
     * se hace buscando el padre del resgitro actual (de adelante hacia atras)
     *
     * @param pot estructura a filtrar
     * @param pos posicion a analizar
     * @return nivel obtenido
     */
    private int getPosLista(PotEstructuraReporteDTO pot, int pos) {
        for (int i = pos; i > 0; i--) {
            PotEncabezadoReporteDTO reporte = listaEstructuradaPojo.get(i);
            if (pot.getIdNivelPadre().toString().equals(reporte.getIdPOT().toString())) {
                return reporte.getPosNivel() + 1;
            }
        }
        return 0;
    }

    @Override
    public RespuestaReporteDTO generarReporteRecursosPorNivelYSector(Long idPdd, String idSector, String version,
                                                                     Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String rutaPlantilla = "";
        String nombreReporte = "RecursosNivel-Sector";
        HashMap<String, Object> parametros = new HashMap<>();
        Double auxSumaMont1 = 0.0;
        Double auxSumaMont2 = 0.0;
        Double auxSumaMont3 = 0.0;
        Double auxSumaMont4 = 0.0;
        Double auxSumaMont5 = 0.0;
        Double auxTotalTotales = 0.0;
        /*
         * Lista que se utiliza para hacer el informe
         */
        List<PddReporteRecursosNivelDTO> listaRecursosFinalDTO = new ArrayList<>();
        /*
         * Lista que llega con los recursos por sector
         */
        List<PddReporteRecursosNivelDTO> listaRecursosQueLleganDTO;
        /*
         * Variable pdd para saber si el pdd esta en las tablas de trabajo o hispdd
         */
        PddDTO pddFiltrado;
        /*
         * Variable para saber si se selecciono o no la version, si llega version se
         * utiliza, si no se trae la version actual de trabajo
         */
        String versionFnal = version;
        /*
         * Autorizacion para consultar api a la base de datos de seguridad
         */
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        sector.agregarToken(token.substring(6));
        /*
         * Variables para traer entidades y sector de seguridad
         */
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;
        List<EntidadSeguridadDTO> entidadesSector;

        RespuestaApiDTO<SectorSeguridadDTO> sectores;
        List<SectorSeguridadDTO> listaSectores;
        /*
         * Validacion version
         */
        if (version != null) {
            pddFiltrado = sessionFacadeIP.obtenerPddPorVersionYId(version, idPdd);
        } else {
            pddFiltrado = sessionFacadeIP.consultarPddPorID(idPdd);
            versionFnal = pddFiltrado.getVersion();
        }
        /*
         * Validacion de sector y llamado que me retorna la lista final de informacion
         * Si el sector es nulo, se trae todos los sectores
         */
        if (idSector != null) {
            entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR + idSector,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            entidadesSector = entidades.getObjetos();
            listaRecursosQueLleganDTO = obtenerRecursosPorNivelYSector(pddFiltrado, entidadesSector, idPdd, idSector,
                    versionFnal);
            if (!listaRecursosQueLleganDTO.isEmpty()) {
                for (PddReporteRecursosNivelDTO pddReporteRecursosNivelDTO : listaRecursosQueLleganDTO) {
                    auxSumaMont1 += pddReporteRecursosNivelDTO.getMontoTotal1() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal1()
                            : 0;
                    auxSumaMont2 += pddReporteRecursosNivelDTO.getMontoTotal2() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal2()
                            : 0;
                    auxSumaMont3 += pddReporteRecursosNivelDTO.getMontoTotal3() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal3()
                            : 0;
                    auxSumaMont4 += pddReporteRecursosNivelDTO.getMontoTotal4() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal4()
                            : 0;
                    auxSumaMont5 += pddReporteRecursosNivelDTO.getMontoTotal5() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal5()
                            : 0;
                    auxTotalTotales += pddReporteRecursosNivelDTO.getSumaMontoFila() != null
                            ? pddReporteRecursosNivelDTO.getSumaMontoFila()
                            : 0;
                }
                listaRecursosFinalDTO.addAll(listaRecursosQueLleganDTO);
            }
        } else {
            sectores = sector.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLER_PETICION_SECTOR_OBTENER_TODOS,
                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                    });
            listaSectores = sectores.getObjetos();
            for (SectorSeguridadDTO sectoresLista : listaSectores) {
                entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR
                                + sectoresLista.getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                entidadesSector = entidades.getObjetos();
                listaRecursosQueLleganDTO = obtenerRecursosPorNivelYSector(pddFiltrado, entidadesSector, idPdd,
                        sectoresLista.getCodigoSector(), versionFnal);
                if (!listaRecursosQueLleganDTO.isEmpty()) {
                    for (PddReporteRecursosNivelDTO pddReporteRecursosNivelDTO : listaRecursosQueLleganDTO) {
                        auxSumaMont1 += pddReporteRecursosNivelDTO.getMontoTotal1() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal1()
                                : 0;
                        auxSumaMont2 += pddReporteRecursosNivelDTO.getMontoTotal2() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal2()
                                : 0;
                        auxSumaMont3 += pddReporteRecursosNivelDTO.getMontoTotal3() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal3()
                                : 0;
                        auxSumaMont4 += pddReporteRecursosNivelDTO.getMontoTotal4() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal4()
                                : 0;
                        auxSumaMont5 += pddReporteRecursosNivelDTO.getMontoTotal5() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal5()
                                : 0;
                        auxTotalTotales += pddReporteRecursosNivelDTO.getSumaMontoFila() != null
                                ? pddReporteRecursosNivelDTO.getSumaMontoFila()
                                : 0;
                    }
                    listaRecursosFinalDTO.addAll(listaRecursosQueLleganDTO);
                }
            }

        }

        if (!isDataEmpty(listaRecursosFinalDTO, respuesta)) {
            setValuesParameters(parametros, listaRecursosFinalDTO, auxSumaMont1, auxSumaMont2, auxSumaMont3,
                    auxSumaMont4, auxSumaMont5, auxTotalTotales, false);
            rutaPlantilla = rutaPlantillaInformesRecursos(listaRecursosFinalDTO, true);
            if (formatoArchivo == 0) {
                respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false, false);
            } else if (formatoArchivo == 1) {
                respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            } else {
                respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            }
            if (respuesta.getReporteEnBytes() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMensajeRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        }
        return respuesta;
    }

    /**
     * Metodo que separa la lista en lista de nivel 1 y lista de nivel 2, tambien
     * valida si el PDD o plan de desarrollo es la version actual o si esta en el
     * historico
     *
     * @param pddFiltrado PDD a filtrar
     * @param entidades   entidades a filtrar
     * @param idPdd       ID plan distrital a filtrar
     * @param idSector    id sector a filtrar
     * @param versionFnal version del reporte
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    private List<PddReporteRecursosNivelDTO> obtenerRecursosPorNivelYSector(PddDTO pddFiltrado,
                                                                            List<EntidadSeguridadDTO> entidades, Long idPdd, String idSector, String versionFnal)
            throws SpddExceptions {
        List<EntidadSeguridadDTO> entidadesSectoraux = entidades;
        List<PddReporteRecursosNivelDTO> listaRecursosNivel1DTO = new ArrayList<>();
        List<PddReporteRecursosNivelDTO> listaRecursosNivel2DTO = new ArrayList<>();
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        sector.agregarToken(token.substring(6));
        List<PddReporteRecursosNivelDTO> listaRecursosFinal;
        RespuestaApiDTO<SectorSeguridadDTO> sectores;
        if (pddFiltrado != null) {
            List<Object[]> listaRecursosNivel = sessionFacadeIP.consultarPddRecursosNivel(idPdd, idSector, versionFnal);
            if (!listaRecursosNivel.isEmpty()) {
                for (Object[] objects : listaRecursosNivel) {
                    for (EntidadSeguridadDTO listaEntidadesSector : entidadesSectoraux) {
                        if (objects[1].toString().equals(listaEntidadesSector.getCodigoDistrital())) {
                            PddReporteRecursosNivelDTO pddRecursosNivel = new PddReporteRecursosNivelDTO();
                            pddRecursosNivel.setIdPdd(Long.valueOf(objects[0].toString()));
                            pddRecursosNivel.setCodigoEntidad(objects[1].toString());
                            pddRecursosNivel.setCodigoNivel(Long.valueOf(objects[2].toString()));
                            pddRecursosNivel.setDescripcionNivel(objects[3].toString());
                            pddRecursosNivel.setVigencia(Long.valueOf(objects[4].toString()));
                            pddRecursosNivel.setMonto(Double.valueOf(objects[5].toString()));
                            pddRecursosNivel.setCodigoSector(listaEntidadesSector.getCodigoSector());
                            sectores = sector.get(
                                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                            + listaEntidadesSector.getCodigoSector(),
                                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                                    });
                            pddRecursosNivel.setDescripcionSector(sectores.getObjetos().get(0).getDescripcion());
                            if (pddRecursosNivel.getCodigoNivel() == 1) {
                                listaRecursosNivel1DTO.add(pddRecursosNivel);
                            } else if (pddRecursosNivel.getCodigoNivel() == 2) {
                                listaRecursosNivel2DTO.add(pddRecursosNivel);
                            }

                        }
                    }

                }
            }
        } else {
            List<Object[]> listaRecursoNivelHis = sessionFacadeIP.consultarPddRecursosNivelHis(idPdd, idSector,
                    versionFnal);
            if (!listaRecursoNivelHis.isEmpty()) {
                HisVPddDTO pddHis = sessionFacadeIP.consultarHisPddPorIdYversion(idPdd, versionFnal);
                PddDTO pdd = pasarPddHisAPdd(pddHis);
                pddFiltrado = pdd;
                for (Object[] objects : listaRecursoNivelHis) {
                    for (EntidadSeguridadDTO listaEntidadesSector : entidadesSectoraux) {
                        if (objects[1].toString().equals(listaEntidadesSector.getCodigoDistrital())) {
                            PddReporteRecursosNivelDTO pddRecursosNivel = new PddReporteRecursosNivelDTO();
                            pddRecursosNivel.setIdPdd(Long.valueOf(objects[0].toString()));
                            pddRecursosNivel.setCodigoEntidad(objects[1].toString());
                            pddRecursosNivel.setCodigoNivel(Long.valueOf(objects[2].toString()));
                            pddRecursosNivel.setDescripcionNivel(objects[3].toString());
                            pddRecursosNivel.setVigencia(Long.valueOf(objects[4].toString()));
                            pddRecursosNivel.setMonto(Double.valueOf(objects[5].toString()));
                            pddRecursosNivel.setCodigoSector(listaEntidadesSector.getCodigoSector());
                            sectores = sector.get(
                                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                            + listaEntidadesSector.getCodigoSector(),
                                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                                    });
                            pddRecursosNivel.setDescripcionSector(sectores.getObjetos().get(0).getDescripcion());
                            if (pddRecursosNivel.getCodigoNivel() == 1) {
                                listaRecursosNivel1DTO.add(pddRecursosNivel);
                            } else if (pddRecursosNivel.getCodigoNivel() == 2) {
                                listaRecursosNivel2DTO.add(pddRecursosNivel);
                            }

                        }
                    }

                }

            }

        }
        listaRecursosFinal = obtenerRecursosAsignadosAlSector(listaRecursosNivel1DTO, listaRecursosNivel2DTO,
                pddFiltrado);
        return listaRecursosFinal;
    }

    /**
     * Metodo que se encarga de armar los dos pojos o DTO para enviarlos a la
     * plantilla
     *
     * @param listanivel1 lista de nivel 1
     * @param listanivel2 lista de nivel 2
     * @param pddVigencia PDD vigente
     * @return resultados obtenidos
     */
    private List<PddReporteRecursosNivelDTO> obtenerRecursosAsignadosAlSector(
            List<PddReporteRecursosNivelDTO> listanivel1, List<PddReporteRecursosNivelDTO> listanivel2,
            PddDTO pddVigencia) {
        List<PddReporteRecursosNivelDTO> listaFinal = new ArrayList<>();
        PddReporteRecursosNivelDTO dto = new PddReporteRecursosNivelDTO();
        PddReporteRecursosNivelDTO dto2 = new PddReporteRecursosNivelDTO();
        Double[] montosTotales;
        Double[] vigencias;
        if (!listanivel1.isEmpty()) {
            /*
             * Se suman los recursos de nivel 1 y se agregan a la lista final
             */
            List<Double[]> datoNivel1 = sumaRecursosLista(listanivel1, pddVigencia);
            vigencias = datoNivel1.get(0);
            dto.setIdPdd(listanivel1.get(0).getIdPdd());
            dto.setCodigoNivel(listanivel1.get(0).getCodigoNivel());
            dto.setDescripcionNivel(listanivel1.get(0).getDescripcionNivel());
            dto.setCodigoSector(listanivel1.get(0).getCodigoSector());
            dto.setDescripcionSector(listanivel1.get(0).getDescripcionSector());
            dto.setVigencia1(vigencias[0] != null ? vigencias[0].longValue() : null);
            dto.setVigencia2(vigencias[1] != null ? vigencias[1].longValue() : null);
            dto.setVigencia3(vigencias[2] != null ? vigencias[2].longValue() : null);
            dto.setVigencia4(vigencias[3] != null ? vigencias[3].longValue() : null);
            dto.setVigencia5(vigencias[4] != null ? vigencias[4].longValue() : null);
            dto.setSumaMontoFila((dto.getMontoTotal1() != null ? dto.getMontoTotal1() : 0)
                    + (dto.getMontoTotal2() != null ? dto.getMontoTotal2() : 0)
                    + (dto.getMontoTotal3() != null ? dto.getMontoTotal3() : 0)
                    + (dto.getMontoTotal4() != null ? dto.getMontoTotal4() : 0)
                    + (dto.getMontoTotal5() != null ? dto.getMontoTotal5() : 0));
            dto.setNombrePlan(pddVigencia.getNombrePlan());
            dto.setNombreVersion(versionPdd(pddVigencia.getVersion()));
            listaFinal.add(dto);
        }
        if (!listanivel2.isEmpty()) {
            /*
             * Se suman los recursos de nivel 2 y se agregan a la lista final
             */
            List<Double[]> datoNivel2 = sumaRecursosLista(listanivel2, pddVigencia);
            vigencias = datoNivel2.get(0);
            montosTotales = datoNivel2.get(1);
            dto2.setIdPdd(listanivel2.get(0).getIdPdd());
            dto2.setCodigoNivel(listanivel2.get(0).getCodigoNivel());
            dto2.setDescripcionNivel(listanivel2.get(0).getDescripcionNivel());
            dto2.setCodigoSector(listanivel2.get(0).getCodigoSector());
            dto2.setDescripcionSector(listanivel2.get(0).getDescripcionSector());
            dto2.setVigencia1(vigencias[0] != null ? vigencias[0].longValue() : null);
            dto2.setVigencia2(vigencias[1] != null ? vigencias[1].longValue() : null);
            dto2.setVigencia3(vigencias[2] != null ? vigencias[2].longValue() : null);
            dto2.setVigencia4(vigencias[3] != null ? vigencias[3].longValue() : null);
            dto2.setVigencia5(vigencias[4] != null ? vigencias[4].longValue() : null);
            dto2.setMontoTotal1(montosTotales[0]);
            dto2.setMontoTotal2(montosTotales[1]);
            dto2.setMontoTotal3(montosTotales[2]);
            dto2.setMontoTotal4(montosTotales[3]);
            dto2.setMontoTotal5(montosTotales[4]);
            dto2.setSumaMontoFila((dto2.getMontoTotal1() != null ? dto2.getMontoTotal1() : 0)
                    + (dto2.getMontoTotal2() != null ? dto2.getMontoTotal2() : 0)
                    + (dto2.getMontoTotal3() != null ? dto2.getMontoTotal3() : 0)
                    + (dto2.getMontoTotal4() != null ? dto2.getMontoTotal4() : 0)
                    + (dto2.getMontoTotal5() != null ? dto2.getMontoTotal5() : 0));
            dto2.setNombrePlan(pddVigencia.getNombrePlan());
            dto2.setNombreVersion(versionPdd(pddVigencia.getVersion()));
            listaFinal.add(dto2);
        }
        return listaFinal;
    }

    /**
     * Metodo que suma los recursos de la lista ingresada, ademas de identificar sus
     * vigencias
     *
     * @param lista       lista de reporte recursos nivel
     * @param pddVigencia PDD vigente
     * @return resultados obtenidos
     */
    private List<Double[]> sumaRecursosLista(List<PddReporteRecursosNivelDTO> lista, PddDTO pddVigencia) {
        List<Double[]> respuesta = new ArrayList<>();
        Double[] montosTotales = new Double[5];
        Double[] vigencias = new Double[5];

        int totalVigencias = (Integer.parseInt(pddVigencia.getYearFinal())
                - Integer.parseInt(pddVigencia.getYearInicio())) + 1;
        for (PddReporteRecursosNivelDTO pdd : lista) {
            Double anioAumentado = Double.valueOf(pddVigencia.getYearInicio());
            for (int i = 0; i <= totalVigencias; i++) {
                if (pdd.getVigencia() == anioAumentado.longValue()) {
                    if (montosTotales[i] == null) {
                        montosTotales[i] = 0.0;
                    }
                    montosTotales[i] += pdd.getMonto() != null ? pdd.getMonto() : 0;
                    vigencias[i] = anioAumentado;
                }
                anioAumentado += 1;

            }
        }
        respuesta.add(vigencias);
        respuesta.add(montosTotales);

        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteRecursosPorSector(Long idPdd, String idSector, String version,
                                                               Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String rutaPlantilla = "";
        String nombreReporte = "RecursosSector";
        double auxSumaMont1 = 0.0;
        double auxSumaMont2 = 0.0;
        double auxSumaMont3 = 0.0;
        double auxSumaMont4 = 0.0;
        double auxSumaMont5 = 0.0;
        double auxTotalTotales = 0.0;
        HashMap<String, Object> parametros = new HashMap<>();
        List<PddReporteRecursosNivelDTO> listaRecursosFinalDTO = new ArrayList<>();
        List<PddReporteRecursosNivelDTO> listaRecursosQueLleganDTO;
        PddDTO pddFiltrado;
        String versionFnal = version;
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        sector.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;
        List<EntidadSeguridadDTO> entidadesSector;
        RespuestaApiDTO<SectorSeguridadDTO> sectores;
        List<SectorSeguridadDTO> listaSectores;
        if (version != null) {
            pddFiltrado = sessionFacadeIP.obtenerPddPorVersionYId(version, idPdd);
        } else {
            pddFiltrado = sessionFacadeIP.consultarPddPorID(idPdd);
            versionFnal = pddFiltrado.getVersion();
        }
        if (idSector != null) {
            entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR + idSector,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            entidadesSector = entidades.getObjetos();
            listaRecursosQueLleganDTO = obtenerRecursosPorSector(pddFiltrado, entidadesSector, idPdd, idSector,
                    versionFnal);
            if (!listaRecursosQueLleganDTO.isEmpty()) {
                for (PddReporteRecursosNivelDTO pddReporteRecursosNivelDTO : listaRecursosQueLleganDTO) {
                    auxSumaMont1 += pddReporteRecursosNivelDTO.getMontoTotal1() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal1()
                            : 0;
                    auxSumaMont2 += pddReporteRecursosNivelDTO.getMontoTotal2() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal2()
                            : 0;
                    auxSumaMont3 += pddReporteRecursosNivelDTO.getMontoTotal3() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal3()
                            : 0;
                    auxSumaMont4 += pddReporteRecursosNivelDTO.getMontoTotal4() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal4()
                            : 0;
                    auxSumaMont5 += pddReporteRecursosNivelDTO.getMontoTotal5() != null
                            ? pddReporteRecursosNivelDTO.getMontoTotal5()
                            : 0;
                    auxTotalTotales += pddReporteRecursosNivelDTO.getSumaMontoFila() != null
                            ? pddReporteRecursosNivelDTO.getSumaMontoFila()
                            : 0;
                }
                listaRecursosFinalDTO.addAll(listaRecursosQueLleganDTO);
            }
        } else {
            sectores = sector.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLER_PETICION_SECTOR_OBTENER_TODOS,
                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                    });
            listaSectores = sectores.getObjetos();
            for (SectorSeguridadDTO sectorSeguridadDTO : listaSectores) {
                entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR
                                + sectorSeguridadDTO.getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                entidadesSector = entidades.getObjetos();
                listaRecursosQueLleganDTO = obtenerRecursosPorSector(pddFiltrado, entidadesSector, idPdd,
                        sectorSeguridadDTO.getCodigoSector(), versionFnal);
                if (!listaRecursosQueLleganDTO.isEmpty()) {
                    for (PddReporteRecursosNivelDTO pddReporteRecursosNivelDTO : listaRecursosQueLleganDTO) {
                        auxSumaMont1 += pddReporteRecursosNivelDTO.getMontoTotal1() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal1()
                                : 0;
                        auxSumaMont2 += pddReporteRecursosNivelDTO.getMontoTotal2() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal2()
                                : 0;
                        auxSumaMont3 += pddReporteRecursosNivelDTO.getMontoTotal3() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal3()
                                : 0;
                        auxSumaMont4 += pddReporteRecursosNivelDTO.getMontoTotal4() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal4()
                                : 0;
                        auxSumaMont5 += pddReporteRecursosNivelDTO.getMontoTotal5() != null
                                ? pddReporteRecursosNivelDTO.getMontoTotal5()
                                : 0;
                        auxTotalTotales += pddReporteRecursosNivelDTO.getSumaMontoFila() != null
                                ? pddReporteRecursosNivelDTO.getSumaMontoFila()
                                : 0;
                    }
                    listaRecursosFinalDTO.addAll(listaRecursosQueLleganDTO);
                }

            }

        }
        if (!isDataEmpty(listaRecursosFinalDTO, respuesta)) {
            setValuesParameters(parametros, listaRecursosFinalDTO, auxSumaMont1, auxSumaMont2, auxSumaMont3,
                    auxSumaMont4, auxSumaMont5, auxTotalTotales, false);
            rutaPlantilla = rutaPlantillaInformesRecursos(listaRecursosFinalDTO, false);
            if (formatoArchivo == 0) {
                respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false, false);
            } else if (formatoArchivo == 1) {
                respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            } else {
                respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            }
            if (respuesta.getReporteEnBytes() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMensajeRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener los datos de recurso por sector
     *
     * @param pddFiltrado     PDD a filtrar
     * @param entidadesSector entidades a filtrarSector
     * @param idPdd           ID plan distrital a filtrar
     * @param idSector        id sector a filtrar
     * @param versionFnal     version del reporte
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    private List<PddReporteRecursosNivelDTO> obtenerRecursosPorSector(PddDTO pddFiltrado,
                                                                      List<EntidadSeguridadDTO> entidadesSector, Long idPdd, String idSector, String versionFnal)
            throws SpddExceptions {
        List<PddReporteRecursosNivelDTO> listaRecursos = new ArrayList<>();
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        sector.agregarToken(token.substring(6));
        List<PddReporteRecursosNivelDTO> listaRecursosFinal;
        RespuestaApiDTO<SectorSeguridadDTO> sectores;
        if (pddFiltrado != null) {
            List<Object[]> listaRecursosSector = sessionFacadeIP.consultarPddRecursosSector(idPdd, idSector,
                    versionFnal);
            if (!listaRecursosSector.isEmpty()) {
                for (Object[] objects : listaRecursosSector) {
                    for (EntidadSeguridadDTO entidadSeguridadDTO : entidadesSector) {
                        if (objects[1].toString().equals(entidadSeguridadDTO.getCodigoDistrital())) {
                            PddReporteRecursosNivelDTO pddRecursosSector = new PddReporteRecursosNivelDTO();
                            pddRecursosSector.setIdPdd(objects[0] != null ? Long.valueOf(objects[0].toString()) : null);
                            pddRecursosSector.setCodigoEntidad(objects[1] != null ? objects[1].toString() : null);
                            pddRecursosSector
                                    .setVigencia(objects[3] != null ? Long.valueOf(objects[3].toString()) : null);
                            pddRecursosSector
                                    .setMonto(objects[4] != null ? Double.valueOf(objects[4].toString()) : null);
                            pddRecursosSector.setCodigoSector(entidadSeguridadDTO.getCodigoSector());
                            sectores = sector.get(
                                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                            + entidadSeguridadDTO.getCodigoSector(),
                                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                                    });
                            pddRecursosSector.setDescripcionSector(sectores.getObjetos().get(0).getDescripcion());
                            listaRecursos.add(pddRecursosSector);
                        }
                    }
                }

            }
        } else {
            List<Object[]> listaRecursosSectorHis = sessionFacadeIP.consultarPddRecursosSectorHis(idPdd, idSector,
                    versionFnal);
            if (!listaRecursosSectorHis.isEmpty()) {
                HisVPddDTO pddHis = sessionFacadeIP.consultarHisPddPorIdYversion(idPdd, versionFnal);
                if (pddHis != null) {
                    pddFiltrado = pasarPddHisAPdd(pddHis);
                    for (Object[] objects : listaRecursosSectorHis) {
                        for (EntidadSeguridadDTO entidadSeguridadDTO : entidadesSector) {
                            if (objects[1].equals(entidadSeguridadDTO.getCodigoDistrital())) {
                                PddReporteRecursosNivelDTO pddRecursosSectorHis = new PddReporteRecursosNivelDTO();
                                pddRecursosSectorHis.setIdPdd(Long.valueOf(objects[0].toString()));
                                pddRecursosSectorHis.setCodigoEntidad(objects[1].toString());
                                pddRecursosSectorHis
                                        .setVigencia(objects[3] != null ? Long.valueOf(objects[3].toString()) : null);
                                pddRecursosSectorHis
                                        .setMonto(objects[4] != null ? Double.valueOf(objects[4].toString()) : null);
                                pddRecursosSectorHis.setCodigoSector(entidadSeguridadDTO.getCodigoSector());
                                sectores = sector.get(
                                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                                + entidadSeguridadDTO.getCodigoSector(),
                                        new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                                        });
                                pddRecursosSectorHis
                                        .setDescripcionSector(sectores.getObjetos().get(0).getDescripcion());
                                listaRecursos.add(pddRecursosSectorHis);
                            }
                        }
                    }
                }
            }
        }
        listaRecursosFinal = obtenerRecursosAsignadosPorSector(listaRecursos, pddFiltrado);
        return listaRecursosFinal;
    }

    /**
     * Metodo que permite obtener los recursos asignados por sector
     *
     * @param listaRecursos lista de recursos nivel
     * @param pddFiltrado   PDD a filtrar
     * @return resultados obtenidos
     */
    private List<PddReporteRecursosNivelDTO> obtenerRecursosAsignadosPorSector(
            List<PddReporteRecursosNivelDTO> listaRecursos, PddDTO pddFiltrado) {
        List<PddReporteRecursosNivelDTO> listaFinal = new ArrayList<>();
        PddReporteRecursosNivelDTO dto = new PddReporteRecursosNivelDTO();
        Double[] montosTotales;
        Double[] vigencias;
        if (!listaRecursos.isEmpty()) {
            List<Double[]> listaDatos = sumaRecursosLista(listaRecursos, pddFiltrado);
            vigencias = listaDatos.get(0);
            montosTotales = listaDatos.get(1);
            dto.setIdPdd(listaRecursos.get(0).getIdPdd());
            dto.setCodigoNivel(listaRecursos.get(0).getCodigoNivel());
            dto.setDescripcionNivel(listaRecursos.get(0).getDescripcionNivel());
            dto.setCodigoSector(listaRecursos.get(0).getCodigoSector());
            dto.setDescripcionSector(listaRecursos.get(0).getDescripcionSector());
            dto.setVigencia1(vigencias[0] != null ? vigencias[0].longValue() : null);
            dto.setVigencia2(vigencias[1] != null ? vigencias[1].longValue() : null);
            dto.setVigencia3(vigencias[2] != null ? vigencias[2].longValue() : null);
            dto.setVigencia4(vigencias[3] != null ? vigencias[3].longValue() : null);
            dto.setVigencia5(vigencias[4] != null ? vigencias[4].longValue() : null);
            dto.setMontoTotal1(montosTotales[0]);
            dto.setMontoTotal2(montosTotales[1]);
            dto.setMontoTotal3(montosTotales[2]);
            dto.setMontoTotal4(montosTotales[3]);
            dto.setMontoTotal5(montosTotales[4]);
            dto.setSumaMontoFila((dto.getMontoTotal1() != null ? dto.getMontoTotal1() : 0)
                    + (dto.getMontoTotal2() != null ? dto.getMontoTotal2() : 0)
                    + (dto.getMontoTotal3() != null ? dto.getMontoTotal3() : 0)
                    + (dto.getMontoTotal4() != null ? dto.getMontoTotal4() : 0)
                    + (dto.getMontoTotal5() != null ? dto.getMontoTotal5() : 0));
            dto.setNombrePlan(pddFiltrado.getNombrePlan());
            dto.setNombreVersion(versionPdd(pddFiltrado.getVersion()));
            listaFinal.add(dto);
        }
        return listaFinal;
    }

    /**
     * Metodo que se encarga de convertir un DTO pdd del historico a un DTO pdd
     * normal
     *
     * @param pddHis historico pdd a pasar
     * @return resultado obtenido
     */
    private PddDTO pasarPddHisAPdd(HisVPddDTO pddHis) {
        PddDTO pdd = new PddDTO();
        pdd.setIdPlanDesarrollo(pddHis.getIdPlanDesarrollo());
        pdd.setNombrePlan(pddHis.getNombrePlan());
        pdd.setSiglaPlan(pddHis.getSiglaPlan());
        pdd.setIdLsAdoptado(pddHis.getIdLsAdoptado());
        pdd.setActoAdministrativo(pddHis.getActoAdministrativo());
        pdd.setFechaActo(pddHis.getFechaActo());
        pdd.setYearInicio(pddHis.getYearInicio());
        pdd.setIdLsNiveles(pddHis.getIdLsNiveles());
        pdd.setIdLsEstadoPlan(pddHis.getIdLsEstadoPlan());
        pdd.setNombreAlcalde(pddHis.getNombreAlcalde());
        pdd.setCorreoAlcalde(pddHis.getCorreoAlcalde());
        pdd.setProgramaGobierno(pddHis.getProgramaGobierno());
        pdd.setIdLsAvanceSgr(pddHis.getIdLsAvanceSgr());
        pdd.setYearFinal(pddHis.getYearFinal());
        pdd.setVersion(pddHis.getVersion());

        return pdd;
    }

    /**
     * Metodo que permite setear parametros a reportes en comun
     *
     * @param parametros            parametros a enviar
     * @param listaRecursosFinalDTO lista de recursos nivel
     * @param auxSumaMont1          suma monto 1
     * @param auxSumaMont2          suma monto 2
     * @param auxSumaMont3          suma monto 3
     * @param auxSumaMont4          suma monto 4
     * @param auxSumaMont5          suma monto 5
     * @param auxTotalTotales       totales
     * @param esGlobal              indica si la validacion es global
     */
    private void setValuesParameters(HashMap<String, Object> parametros,
                                     List<PddReporteRecursosNivelDTO> listaRecursosFinalDTO, Double auxSumaMont1, Double auxSumaMont2,
                                     Double auxSumaMont3, Double auxSumaMont4, Double auxSumaMont5, Double auxTotalTotales, Boolean esGlobal) {
        if (Boolean.TRUE.equals(esGlobal)) {
            parametros.put(CONST_LIST_DATOS, listaRecursosFinalDTO);
            parametros.put("version", listaRecursosFinalDTO.get(0).getNombreVersion());
            parametros.put("programaGobierno", listaRecursosFinalDTO.get(0).getProgramaGobierno());
        } else {
            parametros.put(CONST_LIST_DATOS, listaRecursosFinalDTO);
            parametros.put("totalMonto1", auxSumaMont1);
            parametros.put("totalMonto2", auxSumaMont2);
            parametros.put("totalMonto3", auxSumaMont3);
            parametros.put("totalMonto4", auxSumaMont4);
            parametros.put("totalMonto5", auxSumaMont5);
            parametros.put("totalMontos", auxTotalTotales);
            parametros.put("vigencia1", listaRecursosFinalDTO.get(0).getVigencia1());
            parametros.put("vigencia2", listaRecursosFinalDTO.get(0).getVigencia2());
            parametros.put("vigencia3", listaRecursosFinalDTO.get(0).getVigencia3());
            parametros.put("vigencia4", listaRecursosFinalDTO.get(0).getVigencia4());
            parametros.put("vigencia5", listaRecursosFinalDTO.get(0).getVigencia5());
            parametros.put("version", listaRecursosFinalDTO.get(0).getNombreVersion());
            parametros.put(CONST_NOMBRE_PLAN, listaRecursosFinalDTO.get(0).getNombrePlan());
        }
    }

    @Override
    public RespuestaApiDTO<SectorSeguridadDTO> cargarTodosSectoresSeguridad() {
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        sector.agregarToken(token.substring(6));
        return sector.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLER_PETICION_SECTOR_OBTENER_TODOS,
                new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                });
    }

    /**
     * Método que permite validar si la lista de la query tiene datos
     *
     * @param lista     de la query
     * @param respuesta respuesta que se va a enviar
     * @return true si tiene datos false de lo contrario
     */
    private boolean isDataEmpty(List<?> lista, RespuestaReporteDTO respuesta) {
        if (lista.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_NO_HAY_INFORMACION_RELACIONADA,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            return true;
        }
        return false;
    }

    /**
     * Funcion que permite determinar la version del pdd
     *
     * @param version String a evaluar
     * @return string que contiene la version a la que pertenece
     */
    private String versionPdd(String version) {
        String respuesta = "";
        if (version.equals("1")) {
            respuesta = "Versión PDD 1-CTPD";
        } else if (version.equals("2")) {
            respuesta = "Versión PDD 2-Radicada concejo Bogotá";
        } else if (version.equals("3")) {
            respuesta = "Versión PDD 3-Ajuste y trabajo en CB";
        }
        return respuesta;
    }

    /**
     * Metodo que permite asignar la ruta a un informe segun el caso correspondiente
     *
     * @param isSectorAndNivel      indica si es sector y nivel
     * @param listaRecursosFinalDTO lista de recursos nivel
     * @return ruta de plantilla
     */
    private String rutaPlantillaInformesRecursos(List<PddReporteRecursosNivelDTO> listaRecursosFinalDTO,
                                                 boolean isSectorAndNivel) {
        String rutaPlantilla = "";
        if (listaRecursosFinalDTO.get(0).getVigencia5() == null && listaRecursosFinalDTO.get(0).getVigencia4() != null
                && listaRecursosFinalDTO.get(0).getVigencia3() != null
                && listaRecursosFinalDTO.get(0).getVigencia2() != null
                && listaRecursosFinalDTO.get(0).getVigencia1() != null) {
            rutaPlantilla = isSectorAndNivel
                    ? NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_4
                    : NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_4;
        } else if (listaRecursosFinalDTO.get(0).getVigencia4() == null
                && listaRecursosFinalDTO.get(0).getVigencia3() != null
                && listaRecursosFinalDTO.get(0).getVigencia2() != null
                && listaRecursosFinalDTO.get(0).getVigencia1() != null) {
            rutaPlantilla = isSectorAndNivel
                    ? NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_3
                    : NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_3;
        } else if (listaRecursosFinalDTO.get(0).getVigencia3() == null
                && listaRecursosFinalDTO.get(0).getVigencia2() != null
                && listaRecursosFinalDTO.get(0).getVigencia1() != null) {
            rutaPlantilla = isSectorAndNivel
                    ? NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_2
                    : NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_2;
        } else if (listaRecursosFinalDTO.get(0).getVigencia2() == null
                && listaRecursosFinalDTO.get(0).getVigencia1() != null) {
            rutaPlantilla = isSectorAndNivel
                    ? NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_1
                    : NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_1;
        } else {
            rutaPlantilla = isSectorAndNivel
                    ? NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_NIVEL_5
                    : NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_SECTOR_5;
        }
        return rutaPlantilla;
    }

    /**
     * obtiene el array de niveles
     *
     * @return lista de niveles
     */
    public List<Long> getArrayNiveles() {
        return arrayNiveles;
    }

    /**
     * Setear el array de niveles
     *
     * @param arrayNiveles the arrayNiveles to set
     */
    public void setArrayNiveles(List<Long> arrayNiveles) {
        this.arrayNiveles = arrayNiveles;
    }

    @Override
    public RespuestaReporteDTO generarReporteRecursosGlobal(Long idPdd, String version, Long codigoNivel,
                                                            Long idAtributo, String codigoSector, Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions {

        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_RESULTADOS_RECURSOS_GLOBAL;
        String nombreReporte = "RecursosGlobal";
        HashMap<String, Object> parametros = new HashMap<>();
        List<PddReporteRecursosNivelDTO> listaRecursosFinalDTO = new ArrayList<>();
        List<PddReporteRecursosNivelDTO> listaRecursosQueLleganDTO;
        PddDTO pddFiltrado;
        String versionFinal = version;
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        sector.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;
        List<EntidadSeguridadDTO> entidadesSector = new ArrayList<>();
        RespuestaApiDTO<SectorSeguridadDTO> sectores;
        List<SectorSeguridadDTO> listaSectores;
        Double auxSumaMont1 = 0.0;
        Double auxSumaMont2 = 0.0;
        Double auxSumaMont3 = 0.0;
        Double auxSumaMont4 = 0.0;
        Double auxSumaMont5 = 0.0;
        Double auxTotalTotales = 0.0;
        if (version != null) {
            pddFiltrado = sessionFacadeIP.obtenerPddPorVersionYId(versionFinal, idPdd);
        } else {
            pddFiltrado = sessionFacadeIP.consultarPddPorID(idPdd);
            versionFinal = pddFiltrado.getVersion();
        }
        if (codigoSector != null) {
            entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR + codigoSector,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            entidadesSector = entidades.getObjetos();
            listaRecursosQueLleganDTO = obtenerRecursosGlobal(pddFiltrado, entidadesSector, idAtributo, codigoNivel,
                    versionFinal, idPdd);
            if (!listaRecursosQueLleganDTO.isEmpty()) {
                listaRecursosFinalDTO.addAll(listaRecursosQueLleganDTO);
            }
        } else {
            sectores = sector.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLER_PETICION_SECTOR_OBTENER_TODOS,
                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                    });
            listaSectores = sectores.getObjetos();
            for (SectorSeguridadDTO sectorSeguridadDTO : listaSectores) {
                entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR
                                + sectorSeguridadDTO.getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                entidadesSector.addAll(entidades.getObjetos());
            }
            listaRecursosQueLleganDTO = obtenerRecursosGlobal(pddFiltrado, entidadesSector, idAtributo, codigoNivel,
                    versionFinal, idPdd);
            if (!listaRecursosQueLleganDTO.isEmpty()) {
                listaRecursosFinalDTO.addAll(listaRecursosQueLleganDTO);
            }

        }
        // AQUI METEMOS LA VALIDACION DE SI ES LA PLANTILLA CON TITULO O CAMPOS EN LA
        // TABLA
        if (!isDataEmpty(listaRecursosFinalDTO, respuesta)) {
            setValuesParameters(parametros, listaRecursosFinalDTO, auxSumaMont1, auxSumaMont2, auxSumaMont3,
                    auxSumaMont4, auxSumaMont5, auxTotalTotales, true);
            if (formatoArchivo == 0) {
                respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false, false);
            } else if (formatoArchivo == 1) {
                respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            } else {
                respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            }
            if (respuesta.getReporteEnBytes() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMensajeRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener Recursos Global
     *
     * @param pddFiltrado     obejto de tipo PddDTO que contiene el pdd filtrado
     * @param entidadesSector lista que contiene las entidaddes del sector
     * @param idAtributo      Long que contiene el id del atributo para filtrar la consulta
     * @param codigoNivel     Long que contiene el codigo del nivel para filtrar la consulta
     * @param versionFinal    String que contiene la version
     * @param idPdd           Long que contien el id del plan de desarrollo para filtrar la consulta
     * @return una listado con todois los recursos globales del pdd
     * @throws SpddExceptions excepcion general de Segplan
     */
    private List<PddReporteRecursosNivelDTO> obtenerRecursosGlobal(PddDTO pddFiltrado,
                                                                   List<EntidadSeguridadDTO> entidadesSector, Long idAtributo, Long codigoNivel, String versionFinal,
                                                                   Long idPdd) throws SpddExceptions {
        List<PddReporteRecursosNivelDTO> listaNiveles = new ArrayList<>();
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        sector.agregarToken(token.substring(6));
        RespuestaApiDTO<SectorSeguridadDTO> sectores;
        List<Long> listAuxProblematica = new ArrayList<>();
        if (pddFiltrado != null) {
            GenericoDTO cantidadNiveles = sessionFacadeIP
                    .consultarPddNivelPorIdPlanDesarrollo(pddFiltrado.getIdPlanDesarrollo());
            List<Object[]> listaConsultaNiveles = sessionFacadeIP
                    .consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributo(
                            pddFiltrado.getProgramaGobierno(), idAtributo, codigoNivel, versionFinal);
            if (!listaConsultaNiveles.isEmpty()) {
                for (Object[] objects : listaConsultaNiveles) {
                    PddReporteRecursosNivelDTO pddNiveles = new PddReporteRecursosNivelDTO();
                    pddNiveles.setCantidadNiveles(cantidadNiveles.getLstObjectsDTO().size());
                    pddNiveles.setProgramaGobierno(pddFiltrado.getProgramaGobierno());
                    pddNiveles.setVersion(versionPdd(pddFiltrado.getVersion()));
                    pddNiveles.setCodigoNivel(Long.valueOf(objects[2].toString()));
                    pddNiveles.setDescripcionNivel(objects[3].toString());
                    pddNiveles.setDenominacion(objects[6].toString());
                    pddNiveles
                            .setIdProyectoEstrategico(objects[7] != null ? Long.valueOf(objects[7].toString()) : null);
                    if (pddNiveles.getIdProyectoEstrategico() == 1L && pddNiveles.getIdProyectoEstrategico() != null) {
                        List<Object[]> listaMetaResultado = sessionFacadeIP
                                .consultarMetaResultadoPorProyectoEstrategico(Long.valueOf(objects[5].toString()));
                        if (!listaMetaResultado.isEmpty()) {
                            for (EntidadSeguridadDTO entidadSeguridadDTO : entidadesSector) {
                                for (Object[] objectMR : listaMetaResultado) {
                                    if (objectMR[7] != null && !listAuxProblematica.contains(Long.valueOf(objectMR[7].toString()))) {
                                        listAuxProblematica.add(Long.valueOf(objectMR[7].toString()));
                                    }
                                    if (objectMR[4] != null && objectMR[4].equals(entidadSeguridadDTO.getCodigoDistrital())) {
                                        pddNiveles.setDescripcionMeta(
                                                objectMR[1] != null ? objectMR[1].toString() : null);
                                        pddNiveles.setOrigenIndicador(
                                                objectMR[3] != null ? objectMR[3].toString() : null);
                                        pddNiveles.setDescripcionPrb(
                                                objectMR[5] != null ? objectMR[5].toString() : null);
                                        pddNiveles
                                                .setCausasPrb(objectMR[6] != null ? objectMR[6].toString() : null);
                                        pddNiveles.setBanderMRMP(0L);
                                        pddNiveles.setMontoGlobal(null);
                                        pddNiveles.setDescripcionSector(null);
                                        listaNiveles.add(pddNiveles);

                                        if (objectMR[2] != null) {

                                            pddNiveles = new PddReporteRecursosNivelDTO();
                                            pddNiveles.setBanderMRMP(1L);
                                            pddNiveles.setDescripcionMeta(objectMR[2].toString());
                                            sectores = sector.get(
                                                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                                            + entidadSeguridadDTO.getCodigoSector(),
                                                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                                                    });
                                            pddNiveles.setDescripcionSector(
                                                    sectores.getObjetos().get(0).getDescripcion());
                                            pddNiveles.setMontoGlobal(
                                                    objectMR[8] != null ? Double.valueOf(objectMR[8].toString())
                                                            : null);
                                            listaNiveles.add(pddNiveles);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        listaNiveles.add(pddNiveles);
                    }
                }
            }

        } else {
            HisVPddDTO pddHis = sessionFacadeIP.consultarHisPddPorIdYversion(idPdd, versionFinal);
            List<Object[]> listaConsultaNivelesHis = sessionFacadeIP
                    .consultarPddNivelesPorProgramaDeGobiernoPorVersionPorNivelYPorIdAtributoHis(
                            pddHis.getProgramaGobierno(), idAtributo, codigoNivel, versionFinal);
            GenericoDTO cantidadNiveles = sessionFacadeIP
                    .obtenerHisVPddNivelPorIdHisPlanDesarrollo(pddHis.getIdHisPlanDesarrollo());
            if (!listaConsultaNivelesHis.isEmpty()) {
                pddFiltrado = pasarPddHisAPdd(pddHis);
                for (Object[] objects : listaConsultaNivelesHis) {
                    PddReporteRecursosNivelDTO pddNiveles = new PddReporteRecursosNivelDTO();
                    pddNiveles.setCantidadNiveles(cantidadNiveles.getLstObjectsDTO().size());
                    pddNiveles.setProgramaGobierno(pddFiltrado.getProgramaGobierno());
                    pddNiveles.setVersion(versionPdd(pddFiltrado.getVersion()));
                    pddNiveles.setVersion(versionPdd(pddFiltrado.getVersion()));
                    pddNiveles.setCodigoNivel(Long.valueOf(objects[2].toString()));
                    pddNiveles.setDescripcionNivel(objects[3].toString());
                    pddNiveles.setDenominacion(objects[6].toString());
                    pddNiveles.setIdProyectoEstrategico(
                            objects[7] != null ? Long.valueOf(objects[7].toString()) : null);
                    if (pddNiveles.getIdProyectoEstrategico() == 1L
                            && pddNiveles.getIdProyectoEstrategico() != null) {
                        List<Object[]> listaMetaResultadoHis = sessionFacadeIP
                                .consultarMetaResultadoPorProyectoEstrategicoHis(
                                        Long.valueOf(objects[5].toString()));
                        if (!listaMetaResultadoHis.isEmpty()) {
                            for (EntidadSeguridadDTO entidadSeguridadDTO : entidadesSector) {
                                for (Object[] objectMR : listaMetaResultadoHis) {
                                    if (!listAuxProblematica.contains(Long.valueOf(objectMR[7].toString()))) {
                                        listAuxProblematica.add(Long.valueOf(objectMR[7].toString()));
                                    }

                                    if (objectMR[4] != null && objectMR[4].equals(entidadSeguridadDTO.getCodigoDistrital())) {

                                        pddNiveles.setDescripcionMeta(
                                                objectMR[1] != null ? objectMR[1].toString() : null);
                                        pddNiveles.setOrigenIndicador(
                                                objectMR[3] != null ? objectMR[3].toString() : null);
                                        pddNiveles.setDescripcionPrb(
                                                objectMR[5] != null ? objectMR[5].toString() : null);
                                        pddNiveles.setCausasPrb(
                                                objectMR[6] != null ? objectMR[6].toString() : null);
                                        pddNiveles.setBanderMRMP(0L);
                                        listaNiveles.add(pddNiveles);

                                        if (objectMR[2] != null) {

                                            pddNiveles = new PddReporteRecursosNivelDTO();
                                            pddNiveles.setBanderMRMP(1L);
                                            pddNiveles.setDescripcionMeta(
                                                    objectMR[2] != null ? objectMR[2].toString() : null);
                                            sectores = sector.get(
                                                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                                            + entidadSeguridadDTO.getCodigoSector(),
                                                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                                                    });
                                            pddNiveles.setDescripcionSector(
                                                    sectores.getObjetos().get(0).getDescripcion());
                                            pddNiveles.setMontoGlobal(
                                                    objectMR[8] != null ? Double.valueOf(objectMR[8].toString())
                                                            : null);
                                            listaNiveles.add(pddNiveles);

                                        }

                                    }
                                }
                            }

                        }
                    } else {
                        listaNiveles.add(pddNiveles);
                    }
                }
            }
        }
        if (listAuxProblematica.size() > 1) {
            listaNiveles.get(0).setBanderaProblematica(1L);
        } else {
            listaNiveles.get(0).setBanderaProblematica(0L);
        }

        return listaNiveles;

    }

    /**
     * Metodo que me entrega la estructura del PDL,en una lista ordenada de forma
     * jerarquica, desde el PDL hasta la entidad
     *
     * @param idPdl identificador del plan local
     * @return resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    private List<PdlReporteDTO> genericoEstructuraPdl(Long idPdl) throws SpddExceptions {
        List<PdlReporteDTO> respuesta = new ArrayList<>();
        PdlReporteDTO pdlReporte;
        PdlReporteDTO aux;
        PddMrPdlDTO mrPdl = new PddMrPdlDTO();
        PddMetaResultadoDTO metaResultado;
        List<Object[]> listaNiveles = sessionFacadeIP.obtenerEstructuraNivelesPDLPorIdPDL(idPdl);
        int contAux = 0;
        numeroNiveles = 0L;
        if (!listaNiveles.isEmpty()) {
            for (Object[] listaEstructuraNvl : listaNiveles) {

                pdlReporte = new PdlReporteDTO();
                if (Long.parseLong(listaEstructuraNvl[2].toString()) == 1L && contAux == 0) {
                    pdlReporte.setIdPdl(
                            listaEstructuraNvl[0].toString() != null ? Long.valueOf(listaEstructuraNvl[0].toString())
                                    : null);

                    pdlReporte.setNombrePdl(
                            listaEstructuraNvl[1].toString() != null ? listaEstructuraNvl[1].toString() : null);

                    contAux++;
                }
                pdlReporte.setCodigoNivel(
                        listaEstructuraNvl[2].toString() != null ? Long.valueOf(listaEstructuraNvl[2].toString())
                                : null);
                if (pdlReporte.getCodigoNivel() > numeroNiveles)
                    numeroNiveles = pdlReporte.getCodigoNivel();

                pdlReporte.setDescripcionNivel(
                        listaEstructuraNvl[3].toString() != null ? listaEstructuraNvl[3].toString() : null);

                pdlReporte.setIdAtributo(
                        listaEstructuraNvl[4].toString() != null ? Long.valueOf(listaEstructuraNvl[4].toString())
                                : null);

                pdlReporte.setPonderacion(
                        listaEstructuraNvl[8].toString() != null ? Float.parseFloat(listaEstructuraNvl[8].toString())
                                : null);

                pdlReporte.setDescripcionAtributo(
                        listaEstructuraNvl[6].toString() != null ? listaEstructuraNvl[6].toString() : null);
                respuesta.add(pdlReporte);

                pdlReporte.setNivelPdl(Long.valueOf(listaEstructuraNvl[7].toString()));
                if (Long.parseLong(listaEstructuraNvl[7].toString()) == 1L) {

                    // FALTA LA TABLA INTERMEDIA
                    mrPdl.setIdProyEstrategicoLocal(Long.valueOf(listaEstructuraNvl[4].toString()));

                    GenericoDTO lista = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(mrPdl);

                    List<PddMetaResultadoDTO> meta = objectMapper.convertValue(lista.getLstObjectsDTO(),
                            typeReferenceListaPddMetaResultadoDTO);

                    for (PddMetaResultadoDTO listaMetaResultado : meta) {
                        aux = new PdlReporteDTO();
                        metaResultado = sessionFacadeIP
                                .consultarPddMetaResultadoPorId(listaMetaResultado.getIdMetaResultado());
                        aux.setIdMetaResultado(metaResultado.getIdMetaResultado());
                        aux.setComplementoMetaResultado(metaResultado.getComplemento());
                        aux.setPonderacion(metaResultado.getSumPond().floatValue());
                        aux.setMagnitud(metaResultado.getMagnitudString());
                        respuesta.add(aux);

                        if (metaResultado.getIdProbInd() != null) {

                            PddPrbIndicadorDTO prbIndicador = sessionFacadeIP
                                    .consultarPrbIndicadorPorId(metaResultado.getIdProbInd());

                            if (prbIndicador != null) {
                                aux = new PdlReporteDTO();
                                aux.setCodigoIndicadorPrb(prbIndicador.getCodIndicador());
                                aux.setNombreIndicadorPrb(prbIndicador.getNombre());
                                respuesta.add(aux);
                            }
                        }

                        if (!meta.isEmpty()) {
                            for (PddMetaResultadoDTO listaMetaResultados : meta) {
                                aux = new PdlReporteDTO();
                                metaResultado = sessionFacadeIP
                                        .consultarPddMetaResultadoPorId(listaMetaResultados.getIdMetaResultado());
                                aux.setIdMetaResultado(metaResultado.getIdMetaResultado());
                                aux.setComplementoMetaResultado(metaResultado.getComplemento());
                                aux.setMagnitud(metaResultado.getMagnitudString());
                                respuesta.add(aux);
                                if (metaResultado.getIdProbInd() != null) {
                                    PddPrbIndicadorDTO prbIndicador = sessionFacadeIP
                                            .consultarPrbIndicadorPorId(metaResultado.getIdProbInd());

                                    if (prbIndicador != null) {
                                        aux = new PdlReporteDTO();
                                        aux.setCodigoIndicadorPrb(prbIndicador.getCodIndicador());
                                        aux.setNombreIndicadorPrb(prbIndicador.getNombre());
                                        respuesta.add(aux);
                                    }
                                }
                                PddMetaProductoDTO pddMetProducto = new PddMetaProductoDTO();

                                pddMetProducto.setIdMetaResultado(listaMetaResultado.getIdMetaResultado());
                                GenericoDTO resMetaProducto = sessionFacadeIP
                                        .consultarMetaProductoPorMR(pddMetProducto);

                                List<PddMetaProductoDTO> listaMetaProducto = objectMapper.convertValue(
                                        resMetaProducto.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);

                                for (PddMetaProductoDTO metaProductos : listaMetaProducto) {
                                    aux = new PdlReporteDTO();
                                    aux.setIdMetaProducto(metaProductos.getIdMetaProducto());
                                    aux.setComplementoMetaProducto(metaProductos.getComplemento());
                                    aux.setPonderacion(metaProductos.getSumPond().floatValue());
                                    aux.setMagnitud(metaProductos.getMagnitusString());
                                    respuesta.add(aux);

                                    PddMpIndicadorDTO mpIndicador = new PddMpIndicadorDTO();
                                    mpIndicador.setIdMetaProducto(metaProductos.getIdMetaProducto());

                                    GenericoDTO indiMetaProducto = sessionFacadeIP
                                            .consultarIndicadorMetaProducto(mpIndicador);

                                    List<PddMpIndicadorDTO> listaMpIndicador = objectMapper.convertValue(
                                            indiMetaProducto.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorDTO);

                                    if (!listaMpIndicador.isEmpty()) {
                                        for (PddMpIndicadorDTO lisMpIndi : listaMpIndicador) {
                                            aux = new PdlReporteDTO();
                                            aux.setCodigoIndicadorMP(lisMpIndi.getCodIndicador());
                                            aux.setNombreIndicadorMP(lisMpIndi.getNombreIndicador());
                                            aux.setPonderacion(lisMpIndi.getSumPond().floatValue());
                                            aux.setMagnitud(lisMpIndi.getMagnitudString());
                                            aux.setAgregacion(lisMpIndi.getStringLsAgregacionMpIndicaro());
                                            respuesta.add(aux);
                                            PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();

                                            pddMpIndicadorEntidadDTO.setIdMetaProdInd(lisMpIndi.getIdMetaProdInd());
                                            pddMpIndicadorEntidadDTO.setPagina(0);
                                            pddMpIndicadorEntidadDTO.setTamanioPagina(Integer.MAX_VALUE);
                                            GenericoDTO entidades = sessionFacadeIP
                                                    .consultarIndicadorEntidadMetaProducto(pddMpIndicadorEntidadDTO);

                                            List<PddMpIndicadorEntidadDTO> listaMpEntidad = objectMapper.convertValue(
                                                    entidades.getLstObjectsDTO(),
                                                    typeReferenceListaPddMpIndicadorEntidadDTO);

                                            if (!listaMpEntidad.isEmpty()) {
                                                for (PddMpIndicadorEntidadDTO listaEntidades : listaMpEntidad) {
                                                    aux = new PdlReporteDTO();
                                                    aux.setCodigoEntidad(listaEntidades.getCodigoEntidad());
                                                    aux.setPonderacion(listaEntidades.getPonderacion());
                                                    aux.setMagnitud(listaEntidades.getMagnitudString());
                                                    respuesta.add(aux);
                                                }
                                            }
                                        }
                                    }

                                }

                            }
                        }
                    }
                }
            }
        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReportePdlMetaProductoIndicadoresPorIdPdl(Long idPdl, Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_METAS_PLAN_DESARROLLO_LOCAL_INDICADORES;
        String nombreReporte = "MetasPlanDesarrolloLocalIndicadores";
        HashMap<String, Object> parametros = new HashMap<>();
        List<PdlReporteDTO> estructuraFinal = new ArrayList<>();
        List<PdlReporteDTO> estructuraPdl = genericoEstructuraPdl(idPdl);
        int posaux = 0;
        if (!estructuraPdl.isEmpty()) {
            for (PdlReporteDTO listaPdlReporte : estructuraPdl) {
                if (listaPdlReporte.getIdMetaProducto() != null && listaPdlReporte.getComplementoMetaProducto() != null
                        && posaux == 0) {
                    listaPdlReporte.setIdPdl(estructuraPdl.get(0).getIdPdl());
                    listaPdlReporte.setNombrePdl(estructuraPdl.get(0).getNombrePdl());
                    estructuraFinal.add(listaPdlReporte);
                    posaux++;
                } else if (listaPdlReporte.getIdMetaProducto() != null
                        && listaPdlReporte.getComplementoMetaProducto() != null) {
                    estructuraFinal.add(listaPdlReporte);
                    posaux++;
                } else if (listaPdlReporte.getCodigoIndicadorMP() != null
                        && listaPdlReporte.getNombreIndicadorMP() != null) {
                    estructuraFinal.add(listaPdlReporte);
                }
            }
            if (!isDataEmpty(estructuraFinal, respuesta)) {
                parametros.put(CONST_LIST_DATOS, estructuraFinal);
                parametros.put("nombrePdl", estructuraFinal.get(0).getNombrePdl());
                if (formatoArchivo == 0) {
                    respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false, false);
                } else if (formatoArchivo == 1) {
                    respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false);
                } else {
                    respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false);
                }
                if (respuesta.getReporteEnBytes() == null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMensajeRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }
            }
        }
        return respuesta;
    }

    // -------Metodos para validar selects de recursos gloabl en el front-------

    @Override
    public PddDTO obtenerPddPorIdPddYversion(Long idPdd, String version) throws SpddExceptions {
        return sessionFacadeIP.obtenerPddPorVersionYId(version, idPdd);
    }

    @Override
    public HisVPddDTO obtenerHisVPddPorIdPddYVersion(Long idPdd, String version) {
        return new HisVPddDTO();
    }

    @Override
    public GenericoDTO obtenerHisVPddNivelPorIdHisPlanDesarrollo(Long idHisPlanDesarrollo) throws SpddExceptions {
        return sessionFacadeIP.obtenerHisVPddNivelPorIdHisPlanDesarrollo(idHisPlanDesarrollo);
    }

    @Override
    public RespuestaReporteDTO generarReporteEstructuraPlanDeDesarrolloLocal(Long idPdl, Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions {

        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_ESTRUCTURA_PLAN_DESARROLLO_LOCAL;
        String nombreReporte = "EstructuraPlanDeDesarrolloLocal";
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        HashMap<String, Object> parametros = new HashMap<>();
        List<PdlReporteDTO> estructuraPdl = genericoEstructuraPdl(idPdl);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        sector.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;
        RespuestaApiDTO<SectorSeguridadDTO> sectores;

        if (!estructuraPdl.isEmpty()) {

            for (PdlReporteDTO listaPdlReporte : estructuraPdl) {

                if (listaPdlReporte.getCodigoEntidad() != null) {
                    entidades = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                    + listaPdlReporte.getCodigoEntidad(),
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });

                    if (!entidades.getObjetos().isEmpty()) {
                        listaPdlReporte.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                        if (entidades.getObjetos().get(0).getCodigoSector() != null) {
                            sectores = sector.get(
                                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                            + entidades.getObjetos().get(0).getCodigoSector(),
                                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                                    });
                            listaPdlReporte.setNombreSector(sectores.getObjetos().get(0).getDescripcion());
                        }
                    }

                }
            }
            for (PdlReporteDTO listaFinal : estructuraPdl) {
                spddLogger.mensajeLogger("Estructura: " + listaFinal, NHSPDDConstantes.SEVERIDAD_INFO, IPReporteService.class);
            }
            if (!isDataEmpty(estructuraPdl, respuesta)) {
                parametros.put(CONST_LIST_DATOS, estructuraPdl);
                parametros.put("nombrePdl", estructuraPdl.get(0).getNombrePdl());

                if (formatoArchivo == 0) {
                    respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false, false);
                } else if (formatoArchivo == 1) {
                    respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false);
                } else {
                    respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false);
                }
                if (respuesta.getReporteEnBytes() == null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMensajeRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }
            }
        }
        return respuesta;
    }

    /////// generarReportePonderaciondelPDL
    @Override
    public RespuestaReporteDTO generarReportePonderaciondelPDL(Long idPdl, Long formatoArchivo)
            throws JRException, IOException, SQLException, SpddExceptions {
        String rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_PONDERACION_PDL;
        String nombreReporte = "PonderaciónDelPDL";
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        HashMap<String, Object> parametros = new HashMap<>();
        List<PdlReporteDTO> estructuraFinal = new ArrayList<>();
        List<PdlReporteDTO> estructuraPdl = genericoEstructuraPdl(idPdl);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;

        if (!estructuraPdl.isEmpty()) {
            Long idPdlaux = estructuraPdl.get(0).getIdPdl();
            String nombrePdl = estructuraPdl.get(0).getNombrePdl();
            for (PdlReporteDTO listaPdlReporte : estructuraPdl) {

                if (listaPdlReporte.getNivelPdl() != null && listaPdlReporte.getNivelPdl() == 1L) {
                    listaPdlReporte.setIdPdl(idPdlaux);
                    listaPdlReporte.setNombrePdl(nombrePdl);
                    estructuraFinal.add(listaPdlReporte);
                }
                if (listaPdlReporte.getIdMetaProducto() != null) {
                    estructuraFinal.add(listaPdlReporte);
                }
                if (listaPdlReporte.getCodigoIndicadorMP() != null) {
                    estructuraFinal.add(listaPdlReporte);
                }
                if (listaPdlReporte.getCodigoEntidad() != null) {
                    entidades = entidad.get(
                            NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                    + listaPdlReporte.getCodigoEntidad(),
                            new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                            });

                    if (entidades.getObjetos().get(0).getCodigoEntidad() != null) {
                        listaPdlReporte
                                .setCodigoEntidad(String.valueOf(entidades.getObjetos().get(0).getCodigoEntidad()));
                        listaPdlReporte.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                        estructuraFinal.add(listaPdlReporte);
                        if (entidades.getObjetos().get(0).getSector() != null) {
                            listaPdlReporte.setNombreSector(entidades.getObjetos().get(0).getSector().getDescripcion());
                            estructuraFinal.add(listaPdlReporte);
                        }
                    }
                }
            }
            if (!isDataEmpty(estructuraFinal, respuesta)) {
                parametros.put(CONST_LIST_DATOS, estructuraFinal);
                parametros.put(CONST_NOMBRE_PLAN, nombrePdl);
                if (formatoArchivo == 0) {
                    respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false, false);
                } else if (formatoArchivo == 1) {
                    respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false);
                } else {
                    respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                            false);
                }
                if (respuesta.getReporteEnBytes() == null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMensajeRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
                }
            }

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INFO_VACIA,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

        }
        return respuesta;
    }

    @Override
    public RespuestaReporteDTO generarReporteEstructuraPDDSectorEntidad(Long idPdd, Long codNivel, Long idAtributo,
                                                                        String codigoSector, Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions {
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        String rutaPlantilla = "";
        String nombreReporte = "EstructuraPDDSector";
        HashMap<String, Object> parametros = new HashMap<>();
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        sector.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades;
        List<EntidadSeguridadDTO> entidadesSector;
        RespuestaApiDTO<SectorSeguridadDTO> sectores;
        List<SectorSeguridadDTO> listaSectores;
        List<Object[]> listaEstructuraFinalDTO = new ArrayList<>();
        if (codigoSector != null) {
            entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR + codigoSector,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            entidadesSector = entidades.getObjetos();
            listaEstructuraFinalDTO = obtenerEstructuraPDD(idPdd, codNivel, idAtributo, entidadesSector);
        } else {
            sectores = sector.get(NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLER_PETICION_SECTOR_OBTENER_TODOS,
                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                    });
            listaSectores = sectores.getObjetos();
            for (SectorSeguridadDTO sectorSeguridadDTO : listaSectores) {
                entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR
                                + sectorSeguridadDTO.getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                entidadesSector = entidades.getObjetos();
                listaEstructuraFinalDTO = obtenerEstructuraPDD(idPdd, codNivel, idAtributo, entidadesSector);
            }
        }
        if (!isDataEmpty(listaEstructuraFinalDTO, respuesta)) {
            parametros.put(CONST_LIST_DATOS, listaEstructuraFinalDTO);
            if (formatoArchivo == 0) {
                respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false, false);
            } else if (formatoArchivo == 1) {
                respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            } else {
                respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            }
            if (respuesta.getReporteEnBytes() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMensajeRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        }

        return respuesta;

    }

    /**
     * Metodo que permite obtener Estructura PDD
     *
     * @param idPdd           Long  que contiene el id del plan de desarrollo para filtrar la consulta
     * @param codNivel        Long que contiene el codigo del Nivel  para filtrar la consulta
     * @param idAtributo      Long que contiene el id del Atributo para filtrar la consulta
     * @param entidadesSector Lista de entidades del sector
     * @return Lista de objetos con las estructuras requeridas
     */
    private List<Object[]> obtenerEstructuraPDD(Long idPdd, Long codNivel, Long idAtributo,
                                                List<EntidadSeguridadDTO> entidadesSector) {
        List<EntidadSeguridadDTO> entidades = entidadesSector;
        List<Object[]> listaObjetos = new ArrayList<>();
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        sector.agregarToken(token.substring(6));
        RespuestaApiDTO<SectorSeguridadDTO> sectores;
        List<Object[]> listaEstructuraPDD = sessionFacadeIP.obtenerEstructuraPDDSectorEntidadd(idPdd, codNivel,
                idAtributo);
        if (!listaEstructuraPDD.isEmpty()) {
            for (Object[] objects : listaEstructuraPDD) {

                Object[] object = new Object[15];
                object[0] = objects[0];
                object[1] = objects[1];
                object[2] = objects[2];
                object[3] = objects[3];
                object[4] = objects[4];
                object[5] = objects[5];
                object[6] = objects[6];
                object[7] = objects[7];
                object[8] = objects[8];
                object[9] = objects[9];
                object[10] = objects[10];
                object[11] = objects[11];
                object[12] = objects[12];
                object[13] = objects[13];
                if (objects[14] != null) {
                    for (EntidadSeguridadDTO entidadSeguridadDTO : entidades) {
                        if (objects[14].toString().equals(entidadSeguridadDTO.getCodigoDistrital())) {
                            sectores = sector.get(
                                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                            + entidadSeguridadDTO.getCodigoSector(),
                                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                                    });
                            object[14] = sectores.getObjetos().get(0).getDescripcion();
                            listaObjetos.add(object);
                        }

                    }
                } else {
                    listaObjetos.add(object);
                }
            }
        }
        return listaObjetos;
    }

    @Override
    public RespuestaReporteDTO generarReportePlanPlurianualInversionParaCuatroAniosPorAlcaldiaLocal(Long idPpi,
                                                                                                    Long formatoArchivo) throws JRException, IOException, SQLException, SpddExceptions {
        String rutaPlantilla = "";
        String nombreReporte = "ReportePlanPlurianualInversionParaCuatroAniosPorAlcaldiaLocal";
        RespuestaReporteDTO respuesta = new RespuestaReporteDTO();
        HashMap<String, Object> parametros = new HashMap<>();
        List<PdlReporteDTO> estructuraFinal = new ArrayList<>();
        List<PdlReporteDTO> estructuraPdl = genericoEstructuraPdl(idPpi);

        if (!estructuraPdl.isEmpty()) {

            for (PdlReporteDTO listaPdlReporte : estructuraPdl) {
                if (listaPdlReporte.getCodigoNivel() != null) {
                    estructuraFinal.add(listaPdlReporte);

                }
                if (listaPdlReporte.getIdMetaProducto() != null) {
                    estructuraFinal.add(listaPdlReporte);
                }

            }
        }
        if (!isDataEmpty(estructuraFinal, respuesta)) {
            rutaPlantilla = rutaPlantillaGenericoPDL();
            parametros.put(CONST_LIST_DATOS, estructuraFinal);
            parametros.put(CONST_NOMBRE_PLAN, estructuraFinal.get(0).getNombrePdl());
            if (formatoArchivo == 0) {
                respuesta = reportsComponent.createPdfReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false, false);
            } else if (formatoArchivo == 1) {
                respuesta = reportsComponent.createXlsxReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            } else {
                respuesta = reportsComponent.createTxtReportBytes(parametros, rutaPlantilla, nombreReporte, false,
                        false);
            }
            if (respuesta.getReporteEnBytes() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMensajeRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMensajeRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_REPORTE_INFO_VACIA,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener la plantilla adecuada segun el numero de niveles
     * del reporte
     *
     * @return rutaPlantilla
     */
    private String rutaPlantillaGenericoPDL() {
        String rutaPlantilla = "";
        if (numeroNiveles == 2) {
            rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_2;
        } else if (numeroNiveles == 3) {
            rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_3;
        } else if (numeroNiveles == 4) {
            rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_4;
        } else if (numeroNiveles == 5) {
            rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_5;
        } else if (numeroNiveles == 6) {
            rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_6;
        } else {
            rutaPlantilla = NHSPDDConstantes.RUTA_PLANTILLA_REPORTE_IP_PPI_CUATRO_ANIOS_POR_CADA_ALCALDIA_7;
        }
        return rutaPlantilla;
    }
}
