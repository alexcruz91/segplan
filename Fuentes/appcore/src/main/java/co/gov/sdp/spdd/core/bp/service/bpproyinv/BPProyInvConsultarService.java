package co.gov.sdp.spdd.core.bp.service.bpproyinv;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitDTO;
import co.gov.sdp.nhspdd.common.dto.pa.GeoLimitTxDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiPotObraDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.*;
import co.gov.sdp.spdd.core.bp.iservice.bpproyinv.IBPProyInvConsultarService;
import co.gov.sdp.spdd.data.batch.fichaebibatch.job.JobBatchConfiguration;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AppCoreUtil;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ibm.icu.util.Calendar;
import org.apache.commons.lang.StringUtils;
import org.springframework.batch.core.*;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.servlet.http.HttpServletRequest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Clase que contiene los metodos y servicios para consultar BPProyInv
 *
 * @author Bryan Muños
 * @version 1.0 03/04/2020
 */
@Service
public class BPProyInvConsultarService extends TipoReferenciaConversion implements IBPProyInvConsultarService {

    /**
     * Inyeccion del SessionFacade del modulo IP
     */
    @Autowired
    ISessionFacadeBP sessionFacadeBP;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    MetodosRest<RespuestaApiDTO<HistorialSectorialDTO>> historialSectorial;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sector;

    @Autowired
    HttpServletRequest request;

    private List<PddMetaProductoDTO> listaMetasProductoDTOParaPdd;
    private List<PddMetaProductoDTO> listaMetasProductoDTOParaPdl;

    private static final String VERSION_CONST = "version";
    private static final String REGEX_CONST = "%s_%s";
    private static final String REGEX_CONST_PDD = "%s_%s_%s";
    // private List<E>

    @Autowired
    AppCoreUtil appCoreUtil;

    @Value("${ucmUrlAuth}")
    String ucmUrlAuth;
    @Value("${ucmUsername}")
    String ucmUsername;
    @Value("${ucmPassword}")
    String ucmPassword;
    @Value("${ucmUrlService}")
    String ucmUrlService;
    @Value("${ucmSecurityGroup}")
    String ucmSecurityGroup;
    @Value("${ucmAnexos}")
    String ucmAnexos;
    @Value("${ucmFichaEbi}")
    String ucmFichaEbi;

    @Override
    public GenericoDTO consultarProyectoInversionTodos(BpProyectoInversionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        PddDTO planVigente = sessionFacadeIP.consultarPddVigente();
        if (peticion.isEsOperador() && peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null &&
                peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioRegistro());
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                proyectosUsuario.forEach(proyectoUsuario -> {
                    try {
                        peticion.setIdProyInversion(proyectoUsuario.getIdProyectoInversion());
                        GenericoDTO proyectoAsociado = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
                        TypeReference<BpProyectoInversionDTO> typeProyecto = new TypeReference<BpProyectoInversionDTO>() {
                        };
                        if (!proyectoAsociado.getLstObjectsDTO().isEmpty()) {
                            BpProyectoInversionDTO proyecto = objectMapper.convertValue(proyectoAsociado.getLstObjectsDTO().get(0), typeProyecto);
                            if (!atomicProyectos.get().contains(proyecto)) {
                                atomicProyectos.get().add(proyecto);
                            }
                        }
                    } catch (SpddExceptions spddExceptions) {
                        spddExceptions.printStackTrace();
                    }
                });
                respuesta.setTotal(Long.parseLong("" + atomicProyectos.get().size()));
                respuesta.setLstObjectsDTO(new ArrayList<>(atomicProyectos.get()));
            }
        } else {
            if (peticion.getEntidadesConcatenadas() != null) {

                String[] arreglo = peticion.getEntidadesConcatenadas().split(";");
                for (String s : arreglo) {
                    peticion.setCodigoEntidad(s);

                    respuesta.getLstObjectsDTO()
                            .addAll(sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion).getLstObjectsDTO());
                }
            } else {
                respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
            }
        }

        respuesta = filtrarProyectosInversionUltimaVersionAprobada(respuesta);
        setSectorABpProyectoInversion(respuesta);

        TypeReference<List<BpProyectoInversionDTO>> typeListBpProyInvDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> bpProyectosInv = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListBpProyInvDTO);
        List<BpProyectoInversionDTO> resListAux = new ArrayList<>();
        for (BpProyectoInversionDTO bpProyectoInversionDTO : bpProyectosInv) {
            if (bpProyectoInversionDTO.getActualizado() == 1 || bpProyectoInversionDTO.getActualizado() == 2) {
                BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
                bpProyectoInversionDTOPeticionAux.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
                bpProyectoInversionDTOPeticionAux.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                bpProyectoInversionDTOPeticionAux.setActualizado(0L);
                bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
                bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
                GenericoDTO proyectosInversionAprobados = consultarProyectoInversionTodos(
                        bpProyectoInversionDTOPeticionAux);
                TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
                };

                if (!proyectosInversionAprobados.getLstObjectsDTO().isEmpty()) {
                    BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                            .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

                    bpProyectoInversionDTO.setVersion(bpProyInvDTOUltimaVersionAprogada.getVersion());
                    bpProyectoInversionDTO.setFechaVersion(bpProyInvDTOUltimaVersionAprogada.getFechaVersion());
                }
            }
            bpProyectoInversionDTO.setPertenecePlanVigente(planVigente.getIdPlanDesarrollo().equals(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital()));
            resListAux.add(bpProyectoInversionDTO);
        }
        resListAux.sort(Comparator.comparing(BpProyectoInversionDTO::getCodigo));
        respuesta.setLstObjectsDTO(new ArrayList<>(resListAux));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarProyectoInversionTodosPaginado(BpProyectoInversionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        PddDTO planVigente = sessionFacadeIP.consultarPddVigente();
        if (peticion.isEsOperador() && peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null &&
                peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            peticion.setUsuarioAsociado(peticion.getUsuarioRegistro());
        }
        if (peticion.getEntidadesConcatenadas() != null) {
            peticion.setEntidades(Arrays.asList(peticion.getEntidadesConcatenadas().split(";")));
            peticion.setEntidadesConcatenadas(null);
        }
        respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
        setSectorABpProyectoInversion(respuesta);
        for (int i = 0; i < respuesta.getLstObjectsDTO().size(); i++) {
            BpProyectoInversionDTO bpProyectoInversionDTO = (BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i);
            bpProyectoInversionDTO.setPertenecePlanVigente(planVigente.getIdPlanDesarrollo().equals(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital()));
        }
        TypeReference<List<BpProyectoInversionDTO>> typeListBpProyInvDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> bpProyectosInv10 = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListBpProyInvDTO);

        List<BpProyectoInversionDTO> resListAux = new ArrayList<>();
        for (BpProyectoInversionDTO bpProyectoInversionDTO : bpProyectosInv10) {
            BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
            bpProyectoInversionDTOPeticionAux.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
            bpProyectoInversionDTOPeticionAux.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
            bpProyectoInversionDTOPeticionAux.setActualizado(0L);
            bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
            bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
            bpProyectoInversionDTOPeticionAux.setIdLsEstado(bpProyectoInversionDTO.getIdLsEstado());

            GenericoDTO proyectosInversionAprobados = sessionFacadeBP
                    .consultarBpProyectoInversionPorFiltro(bpProyectoInversionDTOPeticionAux);

            TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
            };

            if (proyectosInversionAprobados.getLstObjectsDTO().isEmpty()) {
                bpProyectoInversionDTO
                        .setVersionUltimaVersionOficialFichaEbi(bpProyectoInversionDTO.getVersion());

                bpProyectoInversionDTO
                        .setFechaVersionUltimaVersionOficialFichaEbi(bpProyectoInversionDTO.getFechaVersion());

            } else {
                BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                        .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

                bpProyectoInversionDTO
                        .setVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getVersion());
                bpProyectoInversionDTO
                        .setFechaVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getFechaVersion());
            }
            bpProyectoInversionDTO.setPertenecePlanVigente(planVigente.getIdPlanDesarrollo().equals(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital()));
            resListAux.add(bpProyectoInversionDTO);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(resListAux));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setPagina(peticion.getPagina() + 1);
        respuesta.setTamanioPagina(peticion.getTamanioPagina());
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosProyectoInversionParaCapitulo9(BpProyectoInversionDTO peticion)
            throws SpddExceptions {
        PddDTO planVigente = sessionFacadeIP.consultarPddVigente();
//        peticion.setIdPlanDesarrolloDistrital(planVigente.getIdPlanDesarrollo());
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.isEsOperador() && peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null &&
                peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioRegistro());
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                proyectosUsuario.forEach(proyectoUsuario -> {
                    try {
                        peticion.setIdProyInversion(proyectoUsuario.getIdProyectoInversion());
                        GenericoDTO proyectoAsociado = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
                        TypeReference<BpProyectoInversionDTO> typeProyecto = new TypeReference<BpProyectoInversionDTO>() {
                        };
                        if (!proyectoAsociado.getLstObjectsDTO().isEmpty()) {
                            BpProyectoInversionDTO proyecto = objectMapper.convertValue(proyectoAsociado.getLstObjectsDTO().get(0), typeProyecto);
                            if (!atomicProyectos.get().contains(proyecto)) {
                                atomicProyectos.get().add(proyecto);
                            }
                        }
                    } catch (SpddExceptions spddExceptions) {
                        spddExceptions.printStackTrace();
                    }
                });
                respuesta.setTotal(Long.parseLong("" + atomicProyectos.get().size()));
                respuesta.setLstObjectsDTO(new ArrayList<>(atomicProyectos.get()));
            }
        } else {
            if (peticion.getEntidadesConcatenadas() != null) {

                String[] arreglo = peticion.getEntidadesConcatenadas().split(";");
                for (String s : arreglo) {
                    peticion.setCodigoEntidad(s);

                    respuesta.getLstObjectsDTO()
                            .addAll(sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion).getLstObjectsDTO());
                }
            } else {
                respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
            }
        }
        respuesta = filtrarProyectosInversionCapitulo9(respuesta);
        setSectorABpProyectoInversion(respuesta);

        TypeReference<List<BpProyectoInversionDTO>> typeListBpProyInvDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> bpProyectosInv = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListBpProyInvDTO);
        List<BpProyectoInversionDTO> resListAux = new ArrayList<>();
        for (BpProyectoInversionDTO bpProyectoInversionDTO : bpProyectosInv) {
            bpProyectoInversionDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());

            if (bpProyectoInversionDTO.getActualizado() == 1 || bpProyectoInversionDTO.getActualizado() == 2) {
                BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
                bpProyectoInversionDTOPeticionAux.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
                bpProyectoInversionDTOPeticionAux.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
                bpProyectoInversionDTOPeticionAux.setActualizado(0L);
                bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
                bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
                GenericoDTO proyectosInversionAprobados = consultarProyectoInversionTodos(
                        bpProyectoInversionDTOPeticionAux);

                TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
                };
                BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                        .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

                bpProyectoInversionDTO.setVersion(bpProyInvDTOUltimaVersionAprogada.getVersion());
                bpProyectoInversionDTO.setFechaVersion(bpProyInvDTOUltimaVersionAprogada.getFechaVersion());
            }
            bpProyectoInversionDTO.setPertenecePlanVigente(planVigente.getIdPlanDesarrollo().equals(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital()));
            resListAux.add(bpProyectoInversionDTO);
        }
        if (peticion.getTieneProyectosPOT() != null && peticion.getTieneProyectosPOT()) {
            List<BpProyectoInversionDTO> proyectosConPot = new ArrayList<>();
            for (BpProyectoInversionDTO proyectoInversionDTO : resListAux) {
                GenericoDTO genericoTienePot = consultarTodosBpProyInvObraPotPorIdProyInversion(proyectoInversionDTO.getIdProyInversion());
                if (genericoTienePot.getLstObjectsDTO() != null && !genericoTienePot.getLstObjectsDTO().isEmpty()) {
                    proyectosConPot.add(proyectoInversionDTO);
                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(proyectosConPot));
        } else {
            respuesta.setLstObjectsDTO(new ArrayList<>(resListAux));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosProyectoInversionParaCapitulo10(BpProyectoInversionDTO peticion)
            throws SpddExceptions {
        PddDTO planVigente = sessionFacadeIP.consultarPddVigente();
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.isEsOperador() && peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null &&
                peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioRegistro());
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                proyectosUsuario.forEach(proyectoUsuario -> {
                    try {
                        peticion.setIdProyInversion(proyectoUsuario.getIdProyectoInversion());
                        GenericoDTO proyectoAsociado = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
                        TypeReference<BpProyectoInversionDTO> typeProyecto = new TypeReference<BpProyectoInversionDTO>() {
                        };
                        if (!proyectoAsociado.getLstObjectsDTO().isEmpty()) {
                            BpProyectoInversionDTO proyecto = objectMapper.convertValue(proyectoAsociado.getLstObjectsDTO().get(0), typeProyecto);
                            if (!atomicProyectos.get().contains(proyecto)) {
                                atomicProyectos.get().add(proyecto);
                            }
                        }
                    } catch (SpddExceptions spddExceptions) {
                        spddExceptions.printStackTrace();
                    }
                });
                respuesta.setTotal(Long.parseLong("" + atomicProyectos.get().size()));
                respuesta.setLstObjectsDTO(new ArrayList<>(atomicProyectos.get()));
            }
        } else {
            if (peticion.getEntidadesConcatenadas() != null) {

                String[] arreglo = peticion.getEntidadesConcatenadas().split(";");
                for (String s : arreglo) {
                    peticion.setCodigoEntidad(s);

                    respuesta.getLstObjectsDTO()
                            .addAll(sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion).getLstObjectsDTO());
                }
            } else {
                respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
            }
        }
        respuesta = filtrarProyectosInversionUltimaVersionAprobadaParaCapitulo10(respuesta);
        setSectorABpProyectoInversion(respuesta);

        TypeReference<List<BpProyectoInversionDTO>> typeListBpProyInvDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> bpProyectosInv10 = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListBpProyInvDTO);

        List<BpProyectoInversionDTO> resListAux = new ArrayList<>();
        for (BpProyectoInversionDTO bpProyectoInversionDTO : bpProyectosInv10) {
            BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
            bpProyectoInversionDTOPeticionAux.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
            bpProyectoInversionDTOPeticionAux.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
            bpProyectoInversionDTOPeticionAux.setIdPlanDesarrolloDistrital(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
            bpProyectoInversionDTOPeticionAux.setActualizadoDiferente(2L);
            bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
            bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
            bpProyectoInversionDTOPeticionAux.setIdLsEstado(bpProyectoInversionDTO.getIdLsEstado());

            GenericoDTO proyectosInversionAprobados = sessionFacadeBP
                    .consultarBpProyectoInversionPorFiltro(bpProyectoInversionDTOPeticionAux);

            TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
            };
            BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                    .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

            bpProyectoInversionDTO
                    .setVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getVersion());
            bpProyectoInversionDTO
                    .setFechaVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getFechaVersion());

            bpProyectoInversionDTO.setPertenecePlanVigente(planVigente.getIdPlanDesarrollo().equals(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital()));
            resListAux.add(bpProyectoInversionDTO);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(resListAux));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosProyectoInversionParaCapitulo11(BpProyectoInversionDTO peticion)
            throws SpddExceptions {
        PddDTO planVigente = sessionFacadeIP.consultarPddVigente();
//        peticion.setIdPlanDesarrolloDistrital(planVigente.getIdPlanDesarrollo());
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.isEsOperador() && peticion.getEntidadDelegar() != null && peticion.getEntidadDelegar().getGestionProyectos() != null &&
                peticion.getEntidadDelegar().getGestionProyectos() == 1) {
            List<ProyectosInversionUsuarioDTO> proyectosUsuario = sessionFacadeAFS.consultarProyectosInversionUsuarioPorId(peticion.getUsuarioRegistro());
            AtomicReference<List<BpProyectoInversionDTO>> atomicProyectos = new AtomicReference<>(new ArrayList<>());
            if (proyectosUsuario != null) {
                proyectosUsuario.forEach(proyectoUsuario -> {
                    try {
                        peticion.setIdProyInversion(proyectoUsuario.getIdProyectoInversion());
                        GenericoDTO proyectoAsociado = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
                        TypeReference<BpProyectoInversionDTO> typeProyecto = new TypeReference<BpProyectoInversionDTO>() {
                        };
                        if (!proyectoAsociado.getLstObjectsDTO().isEmpty()) {
                            BpProyectoInversionDTO proyecto = objectMapper.convertValue(proyectoAsociado.getLstObjectsDTO().get(0), typeProyecto);
                            if (!atomicProyectos.get().contains(proyecto)) {
                                atomicProyectos.get().add(proyecto);
                            }
                        }
                    } catch (SpddExceptions spddExceptions) {
                        spddExceptions.printStackTrace();
                    }
                });
                respuesta.setTotal(Long.parseLong("" + atomicProyectos.get().size()));
                respuesta.setLstObjectsDTO(new ArrayList<>(atomicProyectos.get()));
            }
        } else {
            if (peticion.getEntidadesConcatenadas() != null) {

                String[] arreglo = peticion.getEntidadesConcatenadas().split(";");
                for (String s : arreglo) {
                    peticion.setCodigoEntidad(s);

                    respuesta.getLstObjectsDTO()
                            .addAll(sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion).getLstObjectsDTO());
                }
            } else {
                respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
            }
        }
        setSectorABpProyectoInversion(respuesta);

        TypeReference<List<BpProyectoInversionDTO>> typeListBpProyInvDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> bpProyectosInv10 = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeListBpProyInvDTO);

        List<BpProyectoInversionDTO> resListAux = new ArrayList<>();
        for (BpProyectoInversionDTO bpProyectoInversionDTO : bpProyectosInv10) {
            BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
            bpProyectoInversionDTOPeticionAux.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
            bpProyectoInversionDTOPeticionAux.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
            bpProyectoInversionDTOPeticionAux.setIdPlanDesarrolloDistrital(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
            bpProyectoInversionDTOPeticionAux.setActualizado(0L);
            bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
            bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
            bpProyectoInversionDTOPeticionAux.setIdLsEstado(bpProyectoInversionDTO.getIdLsEstado());

            GenericoDTO proyectosInversionAprobados = sessionFacadeBP
                    .consultarBpProyectoInversionPorFiltro(bpProyectoInversionDTOPeticionAux);

            TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
            };

            if (proyectosInversionAprobados.getLstObjectsDTO().isEmpty()) {
                bpProyectoInversionDTO
                        .setVersionUltimaVersionOficialFichaEbi(bpProyectoInversionDTO.getVersion());

                bpProyectoInversionDTO
                        .setFechaVersionUltimaVersionOficialFichaEbi(bpProyectoInversionDTO.getFechaVersion());

            } else {
                BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                        .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

                bpProyectoInversionDTO
                        .setVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getVersion());
                bpProyectoInversionDTO
                        .setFechaVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getFechaVersion());
            }
            bpProyectoInversionDTO.setPertenecePlanVigente(planVigente.getIdPlanDesarrollo().equals(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital()));
            resListAux.add(bpProyectoInversionDTO);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(resListAux));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }


    @Override
    public GenericoDTO consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(Long idProyecto)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP
                .consultarTodosBpAporteCiudadanoSinRelacionConProyectoInversion(idProyecto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_APORTE_CIUDADANO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO consultarBpProyectoInversionPorId(Long idProyecto) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = sessionFacadeBP.consultarProyInvPorId(idProyecto);

        ReglaNegocioLsDTO reglaEntidadClasificacionAlcaldia = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);

        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                        + respuesta.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

        String nombreEntidad = entidades.getObjetos().get(0).getNombre();
        String sectorEntidad;
        String codigoSector = "";
        if (entidades.getObjetos().get(0).getCodigoSector() != null) {
            sector.agregarToken(token.substring(6));

            RespuestaApiDTO<SectorSeguridadDTO> sectores = sector.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                            + entidades.getObjetos().get(0).getCodigoSector(),
                    new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                    });
            codigoSector = sectores.getObjetos().get(0).getCodigoSector();
            sectorEntidad = sectores.getObjetos().get(0).getDescripcion();
        } else {
            sectorEntidad = "Sin Sector";
        }

        String[] idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados;
        if (respuesta.getIdLsClasificacionEntidad().equals(reglaEntidadClasificacionAlcaldia.getValor())) {

            String[] sectoresLineasInversionDeProyecto = getSectoresDeLineasDeInversionRelacionadasProyectoInversion(
                    respuesta.getIdProyInversion());
            respuesta.setStringSector(sectoresLineasInversionDeProyecto[0]);
            respuesta.setSectoresConcatenados(sectoresLineasInversionDeProyecto[1]);
            idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados = getIdsPddOPdlNivelesAtributosNivel1YNivel2(
                    NHSPDDConstantes.OPCION_PDL, respuesta.getIdProyInversion());
        } else {
            ReglaNegocioLsDTO sectorRegla = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(
                    String.format("%s%s", NHSPDDConstantes.PREFIJO_REGLA_LS_SECTORES, codigoSector));
            respuesta.setStringSector(sectorEntidad);
            respuesta.setSectoresConcatenados(sectorRegla.getValor().toString());

            idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados = getIdsPddOPdlNivelesAtributosNivel1YNivel2(
                    NHSPDDConstantes.OPCION_PDD, respuesta.getIdProyInversion());

        }
        // seteo los niveles atributos concatenados dentro del condicional anterior
        // dependiendo si es un PDD o PDL
        respuesta.setIdsNivelAtributoDeNivel1Concatenados(idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados[0]);
        respuesta.setIdsNivelAtributoDeNivel2Concatenados(idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados[1]);

        respuesta.setStringSectorEntidad(sectorEntidad);
        respuesta.setNombreEntidad(nombreEntidad);

        // Concateno los tipos del proyecto
        String[] idsYStringYArgumentosTiposProyectos = getStringTiposProyectoInversion(respuesta.getIdProyInversion());
        String idstiposProyectos = idsYStringYArgumentosTiposProyectos[0];
        String stringstiposProyectos = idsYStringYArgumentosTiposProyectos[1];
        String argumentosTiposProyectos = idsYStringYArgumentosTiposProyectos[2];
        respuesta.setIdsTipoProy(idstiposProyectos);
        respuesta.setStringstipoProy(stringstiposProyectos);
        respuesta.setArgumentosTipoProy(argumentosTiposProyectos);

        // obtenemos version y fecha del padre
        if (respuesta.getActualizado() == 1 || respuesta.getActualizado() == 2) {
            BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
            bpProyectoInversionDTOPeticionAux.setCodigoProyecto(respuesta.getCodigoProyecto());
            bpProyectoInversionDTOPeticionAux.setCodigoEntidad(respuesta.getCodigoEntidad());
            bpProyectoInversionDTOPeticionAux.setIdPlanDesarrolloDistrital(respuesta.getIdPlanDesarrolloDistrital());
            bpProyectoInversionDTOPeticionAux.setActualizado(0L);
            bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
            bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
            GenericoDTO proyectosInversionAprobados = consultarProyectoInversionTodos(
                    bpProyectoInversionDTOPeticionAux);

            if (proyectosInversionAprobados.getLstObjectsDTO() != null && !proyectosInversionAprobados.getLstObjectsDTO().isEmpty()) {
                TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
                };
                BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                        .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

                respuesta.setVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getVersion());
                respuesta.setFechaVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getFechaVersion());
            } else {
                respuesta.setVersionUltimaVersionOficialFichaEbi(respuesta.getVersion());
                respuesta.setFechaVersionUltimaVersionOficialFichaEbi(respuesta.getFechaVersion());
            }

        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_BP_PROYECTO_INVERSION_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que se encarga de filtrar todos los proyecto de inversion para
     * retornar solo uno por cada uno de los proyectos de inversion que corresponde
     * a la ultima version existente para ese proyecto
     *
     * @param respuestaBpProyectoInversionDTO objeto de tipo GenericoDTO que contiene
     *                                        la informacion para filtrar la consulta
     * @return un GenericoDTO con los proyecto de inversion correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO filtrarProyectosInversionUltimaVersionAprobada(GenericoDTO respuestaBpProyectoInversionDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        HashMap<String, BpProyectoInversionDTO> proyectosAgregados = new HashMap<>();

        /*
         * Mapa que me permite saber si el proyecto de inversion ya tiene una version
         * registrada sabiendo que tiene versiones anteriores en estado inscrito. Cuando
         * esto para se tienen que tener en cuenta solo el proyecto de inversion
         * Registrado.
         */
        HashMap<String, BpProyectoInversionDTO> proyectosRestringidos = new HashMap<>();

        TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper
                .convertValue(respuestaBpProyectoInversionDTO.getLstObjectsDTO(), typeBpProyectoInversionDTO);
        List<BpProyectoInversionDTO> listaBpProyectoInversionSinInscripcion = new ArrayList<>();
        String llaveConcatenada = "";

        ReglaNegocioLsDTO reglaNegocioProyInvEstadoInscrito = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);
        ReglaNegocioLsDTO reglaNegocioProyInvEstadoRegistrado = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

        for (BpProyectoInversionDTO bpProyectoInversionDTOAux : listaBpProyectoInversionDTO) {
            if (bpProyectoInversionDTOAux.getCodigoProyecto() != null) {
                llaveConcatenada = String.format(REGEX_CONST, bpProyectoInversionDTOAux.getCodigoProyecto(),
                        bpProyectoInversionDTOAux.getCodigoEntidad());

                if (bpProyectoInversionDTOAux.getIdLsEstado().equals(reglaNegocioProyInvEstadoInscrito.getValor())) {
                    BpProyectoInversionDTO bpProyectoInversionPeticionAux = new BpProyectoInversionDTO();
                    bpProyectoInversionPeticionAux.setCodigoProyecto(bpProyectoInversionDTOAux.getCodigoProyecto());
                    bpProyectoInversionPeticionAux.setCodigoEntidad(bpProyectoInversionDTOAux.getCodigoEntidad());
                    bpProyectoInversionPeticionAux
                            .setIdPlanDesarrolloDistrital(bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());
                    bpProyectoInversionPeticionAux.setIdLsEstado(reglaNegocioProyInvEstadoRegistrado.getValor());

                    GenericoDTO respuestaPeticionAux = sessionFacadeBP
                            .consultarBpProyectoInversionPorFiltro(bpProyectoInversionPeticionAux);

                    if (!respuestaPeticionAux.getLstObjectsDTO().isEmpty()) {
                        proyectosRestringidos.put(llaveConcatenada, bpProyectoInversionDTOAux);
                    }
                }

                if (!proyectosAgregados.containsKey(llaveConcatenada)
                        && !proyectosRestringidos.containsKey(llaveConcatenada)) {
                    proyectosAgregados.put(llaveConcatenada, bpProyectoInversionDTOAux);
                }

            } else {
                listaBpProyectoInversionSinInscripcion.add(bpProyectoInversionDTOAux);
            }
        }

        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(
                proyectosAgregados.values());
        listaBpProyectosAgregados.addAll(listaBpProyectoInversionSinInscripcion);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal(respuestaBpProyectoInversionDTO.getTotal());
        return respuesta;
    }

    /**
     * Metodo que se encarga de filtrar todos los proyecto de inversion para
     * retornar solo uno por cada uno de los proyectos de inversion que corresponde
     * a la ultima version existente para ese proyecto
     *
     * @param respuestaBpProyectoInversionDTO objeto de tipo GenericoDTO que contiene
     *                                        la informacion para filtrar la consulta
     * @return un GenericoDTO con los proyecto de inversion correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO filtrarProyectosInversionUltimaVersionAprobada2(GenericoDTO respuestaBpProyectoInversionDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        HashMap<String, BpProyectoInversionDTO> proyectosAgregados = new HashMap<>();

        /*
         * Mapa que me permite saber si el proyecto de inversion ya tiene una version
         * registrada sabiendo que tiene versiones anteriores en estado inscrito. Cuando
         * esto para se tienen que tener en cuenta solo el proyecto de inversion
         * Registrado.
         */

        TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper
                .convertValue(respuestaBpProyectoInversionDTO.getLstObjectsDTO(), typeBpProyectoInversionDTO);
        List<BpProyectoInversionDTO> listaBpProyectoInversionSinInscripcion = new ArrayList<>();
        String llaveConcatenada = "";

        ReglaNegocioLsDTO reglaNegocioProyInvEstadoInscrito = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);
        ReglaNegocioLsDTO reglaNegocioProyInvEstadoRegistrado = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

        for (BpProyectoInversionDTO bpProyectoInversionDTOAux : listaBpProyectoInversionDTO) {
            if (bpProyectoInversionDTOAux.getCodigoProyecto() != null) {
                llaveConcatenada = String.format(REGEX_CONST_PDD, bpProyectoInversionDTOAux.getCodigoProyecto(),
                        bpProyectoInversionDTOAux.getCodigoEntidad(), bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());

                if (bpProyectoInversionDTOAux.getIdLsEstado().equals(reglaNegocioProyInvEstadoInscrito.getValor())
                        || bpProyectoInversionDTOAux.getIdLsEstado().equals(reglaNegocioProyInvEstadoRegistrado.getValor())) {
                    BpProyectoInversionDTO bpProyectoInversionPeticionAux = new BpProyectoInversionDTO();
                    bpProyectoInversionPeticionAux.setCodigoProyecto(bpProyectoInversionDTOAux.getCodigoProyecto());
                    bpProyectoInversionPeticionAux.setCodigoEntidad(bpProyectoInversionDTOAux.getCodigoEntidad());
                    bpProyectoInversionPeticionAux.setIdLsEstado(reglaNegocioProyInvEstadoRegistrado.getValor());
                    bpProyectoInversionPeticionAux.setIdPlanDesarrolloDistrital(bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());

                    bpProyectoInversionPeticionAux.setColumnaOrdenar(VERSION_CONST);
                    bpProyectoInversionPeticionAux.setTipoOrden("DESC");

                    GenericoDTO respuestaPeticionAux = sessionFacadeBP
                            .consultarBpProyectoInversionPorFiltro(bpProyectoInversionPeticionAux);

                    if (!respuestaPeticionAux.getLstObjectsDTO().isEmpty()) {
                        TypeReference<BpProyectoInversionDTO> type = new TypeReference<BpProyectoInversionDTO>() {
                        };
                        BpProyectoInversionDTO proyecto = objectMapper.convertValue(respuestaPeticionAux.getLstObjectsDTO().get(0), type);
                        proyectosAgregados.put(llaveConcatenada, proyecto);
                    } else {
                        proyectosAgregados.put(llaveConcatenada, bpProyectoInversionDTOAux);
                    }
                }

            } else {
                listaBpProyectoInversionSinInscripcion.add(bpProyectoInversionDTOAux);
            }
        }

        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(
                proyectosAgregados.values());
        listaBpProyectosAgregados.addAll(listaBpProyectoInversionSinInscripcion);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal(Long.valueOf(listaBpProyectosAgregados.size()));
        return respuesta;
    }

    /**
     * Metodo que permite filtar los proyectos de inversion para el capitulo 9. Los
     * PI necesarios son los inscritos de ultima version teniendo en cuenta que si
     * existe una version que esta en aprobacion o una version de trabajo actual no
     * se debe mostrar en el capitulo 9. solo se puede mostrar proyectos de
     * inversion en estado inscrito siempre y cuando su ultima version sea una
     * version aprobada para poder ser registrada.
     * <p>
     * Tambien se muestra los PI en esta registrado y siempre seran la version
     * oficial asi tenga versiones en aprobacion o en actualizacion.
     *
     * @param respuestaBpProyectoInversionDTO Objeto de tipo GenericoDTO con todos
     *                                        los proyectos de inversion encontrados
     * @return un GenericoDTO con los PI filtrados
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO filtrarProyectosInversionCapitulo9(GenericoDTO respuestaBpProyectoInversionDTO)
            throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        HashMap<String, BpProyectoInversionDTO> proyectosAgregados = new HashMap<>();

        /*
         * Mapa que me permite saber si el proyecto de inversion ya tiene una version
         * registrada sabiendo que tiene versiones anteriores en estado inscrito. Cuando
         * esto pasa se tienen que tener en cuenta solo el proyecto de inversion
         * Registrado.
         */
        HashMap<String, BpProyectoInversionDTO> proyectosRestringidos = new HashMap<>();

        /*
         * Mapa que me permite saber si el proyecto de inversion esta en estado de
         * aprovacion o en estado de actualizacion, si esta en alguno de estos casos no
         * se deberia mostrar en el capitulo 9
         */
        HashMap<String, BpProyectoInversionDTO> proyectosEnEstadoAprobacionOActualizacion = new HashMap<>();

        TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper
                .convertValue(respuestaBpProyectoInversionDTO.getLstObjectsDTO(), typeBpProyectoInversionDTO);

        String llaveConcatenada = "";

        ReglaNegocioLsDTO reglaNegocioProyInvEstadoInscrito = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);
        ReglaNegocioLsDTO reglaNegocioProyInvEstadoRegistrado = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

        for (BpProyectoInversionDTO bpProyectoInversionDTOAux : listaBpProyectoInversionDTO) {
            if (bpProyectoInversionDTOAux.getCodigoProyecto() != null) {
                llaveConcatenada = String.format(REGEX_CONST, bpProyectoInversionDTOAux.getCodigoProyecto(),
                        bpProyectoInversionDTOAux.getCodigoEntidad());

                if (bpProyectoInversionDTOAux.getIdLsEstado().equals(reglaNegocioProyInvEstadoInscrito.getValor())) {
                    if (bpProyectoInversionDTOAux.getActualizado().equals(2L)
                            || bpProyectoInversionDTOAux.getActualizado().equals(1L)) {
                        proyectosEnEstadoAprobacionOActualizacion.put(llaveConcatenada, bpProyectoInversionDTOAux);
                    }
                    if (validarProyectoInversionInscritoConVersionRegistrada(bpProyectoInversionDTOAux)) {
                        proyectosRestringidos.put(llaveConcatenada, bpProyectoInversionDTOAux);
                    }

                    if (!proyectosAgregados.containsKey(llaveConcatenada)
                            && !proyectosEnEstadoAprobacionOActualizacion.containsKey(llaveConcatenada)
                            && !proyectosRestringidos.containsKey(llaveConcatenada)) {
                        proyectosAgregados.put(llaveConcatenada, bpProyectoInversionDTOAux);
                    }

                }

                if (bpProyectoInversionDTOAux.getIdLsEstado().equals(reglaNegocioProyInvEstadoRegistrado.getValor())
                        && bpProyectoInversionDTOAux.getActualizado().equals(0L) && !proyectosAgregados.containsKey(llaveConcatenada)
                        && !proyectosEnEstadoAprobacionOActualizacion.containsKey(llaveConcatenada)
                        && !proyectosRestringidos.containsKey(llaveConcatenada)) {
                    proyectosAgregados.put(llaveConcatenada, bpProyectoInversionDTOAux);
                }
            }
        }

        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(
                proyectosAgregados.values());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal((long) listaBpProyectosAgregados.size());
        return respuesta;
    }

    /**
     * Metodo que permite validar si un proyecto de inversion que esta en estado
     * inscrito ya tiene una version en esta registrado, esto quiere decir que la
     * version registrado es la que se debe tener en cuenta y las versiones
     * inscritas ya no se tienen en cuenta.
     *
     * @param bpProyectoInversionDTOPeticion objeto de tipo BpProyectoInversionDTO
     *                                       con la informacion a validar
     * @return un true si el proyecto de inversion en estado inscrito tiene
     * versiones en estado registrado o false en caso contrario
     * @throws SpddExceptions excepcion general de Segplan
     */
    private boolean validarProyectoInversionInscritoConVersionRegistrada(
            BpProyectoInversionDTO bpProyectoInversionDTOPeticion) throws SpddExceptions {
        boolean retorno = true;

        ReglaNegocioLsDTO reglaNegocioProyInvEstadoInscrito = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_INSCRITO);

        ReglaNegocioLsDTO reglaNegocioProyInvEstadoRegistrado = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

        if (bpProyectoInversionDTOPeticion.getIdLsEstado().equals(reglaNegocioProyInvEstadoInscrito.getValor())) {
            BpProyectoInversionDTO bpProyectoInversionPeticionAux = new BpProyectoInversionDTO();
            bpProyectoInversionPeticionAux.setCodigoProyecto(bpProyectoInversionDTOPeticion.getCodigoProyecto());
            bpProyectoInversionPeticionAux.setCodigoEntidad(bpProyectoInversionDTOPeticion.getCodigoEntidad());
            bpProyectoInversionPeticionAux
                    .setIdPlanDesarrolloDistrital(bpProyectoInversionDTOPeticion.getIdPlanDesarrolloDistrital());
            bpProyectoInversionPeticionAux.setIdLsEstado(reglaNegocioProyInvEstadoRegistrado.getValor());

            GenericoDTO respuestaPeticionAux = sessionFacadeBP
                    .consultarBpProyectoInversionPorFiltro(bpProyectoInversionPeticionAux);

            if (respuestaPeticionAux.getLstObjectsDTO().isEmpty()) {
                retorno = false;
            }
        }

        return retorno;

    }

    /**
     * Metodo que se encarga de filtrar todos los proyecto de inversion para
     * retornar solo uno por cada uno de los proyectos de inversion que corresponde
     * a la ultima version existente para ese proyecto, este metodo esta destinado
     * para el capitulo 10 ya que si alguno de los poryecto de inversion esta con la
     * variable "actualizado=2" no deberia mostrarse en este capitulo ninguna de las
     * versiones
     *
     * @param respuestaBpProyectoInversionDTO objeto de tipo GenericoDTO que contiene
     *                                        la informacion para filtrar la consulta
     * @return un GenericoDTO con los proyecto de inversion correspondientes
     * @throws SpddExceptions excepcion general de Segplan
     */
    private GenericoDTO filtrarProyectosInversionUltimaVersionAprobadaParaCapitulo10(
            GenericoDTO respuestaBpProyectoInversionDTO) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        HashMap<String, BpProyectoInversionDTO> proyectosAgregados = new HashMap<>();

        HashMap<String, BpProyectoInversionDTO> proyectosEnEstadoAprobacion = new HashMap<>();

        /*
         * Mapa que me permite saber si el proyecto de inversion ya tiene una version
         * registrada sabiendo que tiene versiones anteriores en estado inscrito. Cuando
         * esto pasa se tienen que tener en cuenta solo el proyecto de inversion
         * Registrado.
         */
        HashMap<String, BpProyectoInversionDTO> proyectosRestringidos = new HashMap<>();

        TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };
        List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper
                .convertValue(respuestaBpProyectoInversionDTO.getLstObjectsDTO(), typeBpProyectoInversionDTO);
        String llaveCodigoEntidad = "";

        for (BpProyectoInversionDTO bpProyectoInversionDTOAux : listaBpProyectoInversionDTO) {
            if (bpProyectoInversionDTOAux.getCodigoProyecto() != null) {
                llaveCodigoEntidad = String.format(REGEX_CONST,
                        bpProyectoInversionDTOAux.getCodigoProyecto(), bpProyectoInversionDTOAux.getCodigoEntidad() + bpProyectoInversionDTOAux.getIdPlanDesarrolloDistrital());

                /*
                 * Valido cuando un proyecto de inversion esta en aprobacion para incluirlo en
                 * el hashmap y posteriormente no mostrar en la tabla principal
                 */
                if (bpProyectoInversionDTOAux.getActualizado().equals(2L)) {
                    proyectosEnEstadoAprobacion.put(llaveCodigoEntidad,
                            bpProyectoInversionDTOAux);

                }

                if (validarProyectoInversionInscritoConVersionRegistrada(bpProyectoInversionDTOAux)) {
                    proyectosRestringidos.put(llaveCodigoEntidad, bpProyectoInversionDTOAux);

                }

                if (!proyectosAgregados.containsKey(llaveCodigoEntidad)
                        && !proyectosEnEstadoAprobacion.containsKey(llaveCodigoEntidad)) {
                    proyectosAgregados.put(llaveCodigoEntidad, bpProyectoInversionDTOAux);
                }

            }
        }

        List<BpProyectoInversionDTO> listaBpProyectosAgregados = new ArrayList<>(
                proyectosAgregados.values());
        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyectosAgregados));
        respuesta.setTotal((long) listaBpProyectosAgregados.size());
        return respuesta;
    }

    /**
     * Metodo que permite setiar los sectores que estan en la entidad en la base de
     * datos de seguridad a los proyectos de inversion.
     *
     * @param respuesta objeto de tipo genericoDTO que contiene la lista de
     *                  proyectos de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setSectorABpProyectoInversion(GenericoDTO respuesta) throws SpddExceptions {
        ReglaNegocioLsDTO reglaEntidadClasificacionAlcaldia = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        for (int i = 0; i < respuesta.getLstObjectsDTO().size(); i++) {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            String nombreEntidad = entidades.getObjetos().get(0).getNombre();
            String sectorEntidad = "";
            String idSector = "";

            if (entidades.getObjetos().get(0).getCodigoSector() != null) {
                sector.agregarToken(token.substring(6));

                RespuestaApiDTO<SectorSeguridadDTO> sectores = sector.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                + entidades.getObjetos().get(0).getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                        });

                sectorEntidad = sectores.getObjetos().get(0).getDescripcion();
                idSector = sectores.getObjetos().get(0).getCodigoSector();
            } else {
                sectorEntidad = "Sin Sector";
            }

            String[] idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados;

            if (((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdLsClasificacionEntidad()
                    .equals(reglaEntidadClasificacionAlcaldia.getValor())) {
                String[] sectoresLineasInversionDeProyecto = getSectoresDeLineasDeInversionRelacionadasProyectoInversion(
                        ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setStringSector(sectoresLineasInversionDeProyecto[0]);
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setSectoresConcatenados(sectoresLineasInversionDeProyecto[1]);

                idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados = getIdsPddOPdlNivelesAtributosNivel1YNivel2(
                        NHSPDDConstantes.OPCION_PDL,
                        ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
            } else {
                ReglaNegocioLsDTO sectorRegla = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(
                        String.format("%s%s", NHSPDDConstantes.PREFIJO_REGLA_LS_SECTORES, idSector));
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setStringSector(sectorEntidad);
                ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                        .setSectoresConcatenados(sectorRegla.getValor().toString());
                idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados = getIdsPddOPdlNivelesAtributosNivel1YNivel2(
                        NHSPDDConstantes.OPCION_PDD,
                        ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
            }
            // seteo los niveles atributos concatenados dentro del condicional anterior
            // dependiendo si es un PDD o PDL
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                    .setIdsNivelAtributoDeNivel1Concatenados(idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados[0]);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                    .setIdsNivelAtributoDeNivel2Concatenados(idsPddOPdlNivelAtributosDeNivel1YNivel2Concatenados[1]);

            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setStringSectorEntidad(sectorEntidad);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setNombreEntidad(nombreEntidad);

            // Concateno los tipos de cada uno de los proyectos
            String[] idsYStringYArgumentosTiposProyectos = getStringTiposProyectoInversion(
                    ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).getIdProyInversion());
            String idstiposProyectos = idsYStringYArgumentosTiposProyectos[0];
            String stringstiposProyectos = idsYStringYArgumentosTiposProyectos[1];
            String argumentosTiposProyectos = idsYStringYArgumentosTiposProyectos[2];
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setIdsTipoProy(idstiposProyectos);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i)).setStringstipoProy(stringstiposProyectos);
            ((BpProyectoInversionDTO) respuesta.getLstObjectsDTO().get(i))
                    .setArgumentosTipoProy(argumentosTiposProyectos);
        }

    }

    /**
     * Metodo que se encarga de obtener la cadena que representa la concatenacion de
     * todos los tipos que tiene un proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto al cual
     *                   se le van a buscar los tipos para ser concatenados
     * @return un arreglo de String que representa la concatenacion de los tipos de
     * un proyecto de inversion, en la posicion 0 estan los ids concatenados
     * y en la posicion 2 estan los strings de los ids concatenados
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String[] getStringTiposProyectoInversion(Long idProyecto) throws SpddExceptions {
        GenericoDTO tiposProyecto = sessionFacadeBP.consultarBpProyInvTipoPorIdProyectoInversion(idProyecto);
        BpProyInvTipoDTO tipoDTOTemp = null;
        StringBuilder retornoStringsTipos = new StringBuilder();
        StringBuilder retornoIdsTipos = new StringBuilder();
        StringBuilder retornoArgumentosTipos = new StringBuilder();

        String concatenador = "";
        String tipo = "";
        Long id;
        String argumento = "";
        if (tiposProyecto != null) {
            for (Object objectoTemp : tiposProyecto.getLstObjectsDTO()) {
                tipoDTOTemp = (BpProyInvTipoDTO) objectoTemp;
                tipo = tipoDTOTemp.getStringLsTipo();
                id = tipoDTOTemp.getIdLsTipo();
                argumento = tipoDTOTemp.getArgumentoLsTipo();
                if (!retornoStringsTipos.toString().contains(tipo)) {
                    retornoStringsTipos.append(String.format("%s%s", concatenador, tipo));

                    retornoIdsTipos.append(String.format("%s%d", concatenador, id));

                    retornoArgumentosTipos.append(String.format("%s%s", concatenador, argumento));

                    concatenador = ";";
                }
            }
        }
        return new String[]{retornoIdsTipos.toString(), retornoStringsTipos.toString(),
                retornoArgumentosTipos.toString()};
    }

    /**
     * Metodo que se encarga de obtener la cadena que representa la concatenacion de
     * todos las upl que tiene un proyecto de inversion
     *
     * @param idProyecto Long que representa el identificador del proyecto al cual
     *                   se le van a buscar las upl para ser concatenadas
     * @return un arreglo de String que representa la concatenacion de las upl de
     * un proyecto de inversion, en la posicion 0 estan los ids concatenados
     * y en la posicion 2 estan los strings de los ids concatenados
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String[] getStringUplsProyectoInversion(Long idProyecto) throws SpddExceptions {
        List<BpProyInvUplDto> upls = sessionFacadeBP.obtenerBpProyInvUplPorIdProyectoInversion(idProyecto);
        StringBuilder retornoStringsUpls = new StringBuilder();
        StringBuilder retornoIdsUpls = new StringBuilder();
        StringBuilder retornoArgumentosUpls = new StringBuilder();

        String concatenador = "";
        String uplsLs;
        Long id;
        String argumento;
        for (BpProyInvUplDto upl : upls) {
            uplsLs = upl.getStringLsUpl();
            id = upl.getIdLsUpl();
            argumento = upl.getArgumentoLsUpl();
            if (!retornoStringsUpls.toString().contains(uplsLs)) {
                retornoStringsUpls.append(String.format("%s%s", concatenador, uplsLs));
                retornoIdsUpls.append(String.format("%s%d", concatenador, id));
                retornoArgumentosUpls.append(String.format("%s%s", concatenador, argumento));
                concatenador = ";";
            }
        }
        return new String[]{retornoIdsUpls.toString(), retornoStringsUpls.toString(),
                retornoArgumentosUpls.toString()};
    }

    /**
     * Metodo que permite obtener los sectores concatenados que tienen las lineas de
     * inversion relacionadas a un proyecto de inversion estos sectores componente
     * el sector del proyecto de inversion cuando el proyecto de inversion pertenece
     * a una entidad que es alcaldia local.
     *
     * @param idProyInversion Long que representa el proyecto de inversion del cual
     *                        se desea conocer las lineas de inversion
     * @return un String que contiene los sectores concatenados de las lienas de
     * inversion.
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String[] getSectoresDeLineasDeInversionRelacionadasProyectoInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuestaBpProyInvLineaDTO = sessionFacadeBP
                .consultarTodosBpProyInvLineaPorIdProyectoInversion(idProyInversion);
        List<BpProyInvLineaDTO> listaBpProyInvLineaDTO = objectMapper
                .convertValue(respuestaBpProyInvLineaDTO.getLstObjectsDTO(), typeReferenceListBpProyInvLineaDTO);
        String[] arreglo = new String[2];
        StringBuilder sectoresConcatenados = new StringBuilder();
        StringBuilder idSectoresConcatenados = new StringBuilder();
        String concatenador = "";

        for (BpProyInvLineaDTO bpProyInvLineaDTO : listaBpProyInvLineaDTO) {
            sectoresConcatenados
                    .append(String.format("%s%s", concatenador, bpProyInvLineaDTO.getStringLsSectorLineaInversion()));
            idSectoresConcatenados
                    .append(String.format("%s%s", concatenador, bpProyInvLineaDTO.getIdLsSectorLineaInversion()));
            concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
        }
        arreglo[0] = sectoresConcatenados.toString();
        arreglo[1] = idSectoresConcatenados.toString();
        return arreglo;
    }

    /**
     * Metodo que permite obtener los ids del plan de desarrollo y Pdl Niveles Atributos Nivel 1 Y Nivel 2
     *
     * @param opcion          String que contiene la opcion para filtrar la informacion
     * @param idProyInversion Long que contiene el id edl proyecto inversion para filtrar la consulta
     * @return un String con los ids requeridos concatenados
     * @throws SpddExceptions excepcion general de Segplan
     */
    private String[] getIdsPddOPdlNivelesAtributosNivel1YNivel2(String opcion, Long idProyInversion)
            throws SpddExceptions {
        StringBuilder idsAtributosDeNivel1Concatenados = new StringBuilder();
        StringBuilder idsAtributosDeNivel2Concatenados = new StringBuilder();
        GenericoDTO genericoIdsAtributosDTO;

        if (opcion.equalsIgnoreCase(NHSPDDConstantes.OPCION_PDD)) {
            genericoIdsAtributosDTO = sessionFacadeBP
                    .consultarTodosBpProyInvAtribPddPorIdProyInversion(idProyInversion);

            TypeReference<List<BpProyInvAtribPddDTO>> typeBpProyInvAtribPddDTO = new TypeReference<List<BpProyInvAtribPddDTO>>() {
            };
            List<BpProyInvAtribPddDTO> listatypeBpProyInvAtribPddDTO = objectMapper
                    .convertValue(genericoIdsAtributosDTO.getLstObjectsDTO(), typeBpProyInvAtribPddDTO);

            String concatenador = "";
            String concatenadorAux = "";
            for (BpProyInvAtribPddDTO bpProyInvAtribPddDTOAux : listatypeBpProyInvAtribPddDTO) {
                idsAtributosDeNivel2Concatenados
                        .append(String.format("%s%d", concatenador, bpProyInvAtribPddDTOAux.getIdAtributo()));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;

                PddNivelAtributoDTO pddNivelAtributoDeNivel2 = sessionFacadeIP
                        .consultarPddNivelAtributoPorId(bpProyInvAtribPddDTOAux.getIdAtributo());
                if (pddNivelAtributoDeNivel2.getIdAtributoPadre() != null) {
                    PddNivelAtributoDTO pddNivelAtributoDeNivel1 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(pddNivelAtributoDeNivel2.getIdAtributoPadre());

                    if (!idsAtributosDeNivel1Concatenados.toString()
                            .contains(pddNivelAtributoDeNivel1.getIdAtributo().toString())) {
                        idsAtributosDeNivel1Concatenados
                                .append(String.format("%s%d", concatenadorAux, pddNivelAtributoDeNivel1.getIdAtributo()));
                        concatenadorAux = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                    }
                }
            }

        } else if (opcion.equalsIgnoreCase(NHSPDDConstantes.OPCION_PDL)) {
            genericoIdsAtributosDTO = sessionFacadeBP
                    .consultarTodosBpProyInvAtribPdlPorIdProyInversion(idProyInversion);

            TypeReference<List<BpProyInvAtribPdlDTO>> typeBpProyInvAtribPdlDTO = new TypeReference<List<BpProyInvAtribPdlDTO>>() {
            };
            List<BpProyInvAtribPdlDTO> listatypeBpProyInvAtribPddDTO = objectMapper
                    .convertValue(genericoIdsAtributosDTO.getLstObjectsDTO(), typeBpProyInvAtribPdlDTO);

            String concatenador = "";
            String concatenadorAux = "";
            for (BpProyInvAtribPdlDTO bpProyInvAtribPdlDTOAux : listatypeBpProyInvAtribPddDTO) {
                idsAtributosDeNivel2Concatenados
                        .append(String.format("%s%d", concatenador, bpProyInvAtribPdlDTOAux.getIdAtributo()));
                concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;

                PdlNivelAtributoDTO pdlNivelAtributoDeNivel2 = sessionFacadeIP
                        .consultarPdlNivelAtributoPorId(bpProyInvAtribPdlDTOAux.getIdAtributo());
                PdlNivelAtributoDTO pdlNivelAtributoDeNivel1 = sessionFacadeIP
                        .consultarPdlNivelAtributoPorId(pdlNivelAtributoDeNivel2.getIdAtributoPadre());

                if (!idsAtributosDeNivel1Concatenados.toString()
                        .contains(pdlNivelAtributoDeNivel1.getIdAtributo().toString())) {
                    idsAtributosDeNivel1Concatenados
                            .append(String.format("%s%d", concatenadorAux, pdlNivelAtributoDeNivel1.getIdAtributo()));
                    concatenadorAux = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
                }
            }
        }

        return new String[]{idsAtributosDeNivel1Concatenados.toString(),
                idsAtributosDeNivel2Concatenados.toString()};
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvAportePorIdProyInversionPaginado(BpProyInvAporteDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvAportePorIdProyInversionPaginado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROY_INV_APORTE_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public BpAporteCiudadanoDTO consultarBpAporteCiudadanoPorId(Long idAporte) throws SpddExceptions {
        BpAporteCiudadanoDTO respuesta = sessionFacadeBP.consultarBpAporteCiudadanoPorId(idAporte);
        if (respuesta != null && respuesta.getIdAporte() > 0) {
            PddNivelAtributoDTO pddNivelAtributoAux3;
            PddNivelAtributoDTO pddNivelAtributoAux2;
            PddNivelAtributoDTO pddNivelAtributoAux1;

            // Aportes ciudadanos que tienen nivel atributo relacionado
            if (respuesta.getNumeroPddNivel() != null) {
                if (respuesta.getNumeroPddNivel().equals(3L)) {
                    pddNivelAtributoAux3 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(respuesta.getIdNivelAtributoPdd());
                    respuesta.setIdNivelAtributoPddOpcion3(pddNivelAtributoAux3.getIdAtributo());
                    respuesta.setStringNivelAtributoPddOpcion3(pddNivelAtributoAux3.getDenominacion());

                    pddNivelAtributoAux2 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(pddNivelAtributoAux3.getIdAtributoPadre());
                    respuesta.setIdNivelAtributoPddOpcion2(pddNivelAtributoAux2.getIdAtributo());
                    respuesta.setStringNivelAtributoPddOpcion2(pddNivelAtributoAux2.getDenominacion());

                    pddNivelAtributoAux1 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(pddNivelAtributoAux2.getIdAtributoPadre());
                    respuesta.setIdNivelAtributoPddOpcion1(pddNivelAtributoAux1.getIdAtributo());
                    respuesta.setStringNivelAtributoPddOpcion1(pddNivelAtributoAux1.getDenominacion());
                } else if (respuesta.getNumeroPddNivel().equals(2L)) {
                    pddNivelAtributoAux2 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(respuesta.getIdNivelAtributoPdd());
                    respuesta.setIdNivelAtributoPddOpcion2(pddNivelAtributoAux2.getIdAtributo());
                    respuesta.setStringNivelAtributoPddOpcion2(pddNivelAtributoAux2.getDenominacion());

                    pddNivelAtributoAux1 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(pddNivelAtributoAux2.getIdAtributoPadre());
                    respuesta.setIdNivelAtributoPddOpcion1(pddNivelAtributoAux1.getIdAtributo());
                    respuesta.setStringNivelAtributoPddOpcion1(pddNivelAtributoAux1.getDenominacion());
                }
            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_BP_APORTE_CIUDADANO_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new BpAporteCiudadanoDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(
            Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP
                .colsultarTodosBpAporteCiudadanoCargadosPorArchivosConRelacionConProyectoInversion(idProyecto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_APORTE_CIUDADANO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(
            Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP
                .consultarTodosBpAportesCiudadanosCargadosPorArchivosRelacionadosConLosNivelAtributoDelProyectoInversion(
                        idProyecto);

        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            TypeReference<List<BpAporteCiudadanoDTO>> type = new TypeReference<List<BpAporteCiudadanoDTO>>() {
            };
            List<BpAporteCiudadanoDTO> listaBpAportesCiudadanosDTO = objectMapper
                    .convertValue(respuesta.getLstObjectsDTO(), type);

            for (BpAporteCiudadanoDTO aporteDTO : listaBpAportesCiudadanosDTO) {
                PddNivelAtributoDTO pddNivelAtributoAux3;
                PddNivelAtributoDTO pddNivelAtributoAux2;
                PddNivelAtributoDTO pddNivelAtributoAux1;
                if (aporteDTO.getNumeroPddNivel().equals(3L)) {
                    pddNivelAtributoAux3 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(aporteDTO.getIdNivelAtributoPdd());
                    aporteDTO.setIdNivelAtributoPddOpcion3(pddNivelAtributoAux3.getIdAtributo());
                    aporteDTO.setStringNivelAtributoPddOpcion3(pddNivelAtributoAux3.getDenominacion());

                    pddNivelAtributoAux2 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(pddNivelAtributoAux3.getIdAtributoPadre());
                    aporteDTO.setIdNivelAtributoPddOpcion2(pddNivelAtributoAux2.getIdAtributo());
                    aporteDTO.setStringNivelAtributoPddOpcion2(pddNivelAtributoAux2.getDenominacion());

                    pddNivelAtributoAux1 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(pddNivelAtributoAux2.getIdAtributoPadre());
                    aporteDTO.setIdNivelAtributoPddOpcion1(pddNivelAtributoAux1.getIdAtributo());
                    aporteDTO.setStringNivelAtributoPddOpcion1(pddNivelAtributoAux1.getDenominacion());
                } else if (aporteDTO.getNumeroPddNivel().equals(2L)) {
                    pddNivelAtributoAux2 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(aporteDTO.getIdNivelAtributoPdd());
                    aporteDTO.setIdNivelAtributoPddOpcion2(pddNivelAtributoAux2.getIdAtributo());
                    aporteDTO.setStringNivelAtributoPddOpcion2(pddNivelAtributoAux2.getDenominacion());

                    pddNivelAtributoAux1 = sessionFacadeIP
                            .consultarPddNivelAtributoPorId(pddNivelAtributoAux2.getIdAtributoPadre());
                    aporteDTO.setIdNivelAtributoPddOpcion1(pddNivelAtributoAux1.getIdAtributo());
                    aporteDTO.setStringNivelAtributoPddOpcion1(pddNivelAtributoAux1.getDenominacion());
                }

            }
            respuesta.setLstObjectsDTO(new ArrayList<>(listaBpAportesCiudadanosDTO));
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_APORTE_CIUDADANO_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpIniciativaCiudadanaViablesFiltradas(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions, ParseException {
        ReglaNegocioLsDTO reglaNegocioIniciativaEstadoViable = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_INICIATIVA_ESTADO_VIABLE);

        if (reglaNegocioIniciativaEstadoViable != null && reglaNegocioIniciativaEstadoViable.getValor() != null) {
            peticion.setIdLsEstadoInicia(reglaNegocioIniciativaEstadoViable.getValor());
        }

        GenericoDTO respuesta = sessionFacadeBP.consultarTodosIniciativaDeTablaOriginalPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PRESENTACION_INICIATIVA_CIUDADANA,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(Long idProyecto)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP
                .consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyecto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PRESENTACION_INICIATIVA_CIUDADANA,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarGruposEtarios(BpProyInvPoblacionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarGruposEtarios(peticion);

        if (respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_POBLACION_ASOCIADOS_A_PROYECTO_INVERSION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversion(Long idProyectoInversion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.obtenerGrupoEtarioPorIdProyectoInversion(idProyectoInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que consulta un grupo etario por proyecto de inversion
     *
     * @param idProyectoInversion ID proyecto inversion a filtrar
     * @param idLsEtario          ID proyecto inversion a filtrar
     * @return DTO con resultados obtenidos
     * @throws SpddExceptions excepcion general
     */
    @Override
    public GenericoDTO obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(Long idProyectoInversion, Long idLsEtario) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.obtenerGrupoEtarioPorIdProyectoInversionIdLsEtario(idProyectoInversion, idLsEtario);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosProyInvEtnicoAsociadosAProyectoInversion(BpProyInvEtnicoDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadeBP.consultarTodosProyInvEtnicoAsociadosAProyectoInversion(peticion);
        if (respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INVERSION_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_ETNICO_ASOCIADOS_A_PROYECTO_INVERSION,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosProyInvFianciaPorIdProyInversionPaginado(BpProyInvFinanciaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosProyInvFianciaPorIdProyInversionPaginado(peticion);

        TypeReference<List<BpProyInvFinanciaDTO>> type = new TypeReference<List<BpProyInvFinanciaDTO>>() {
        };
        List<BpProyInvFinanciaDTO> lista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), type);

        BpProyInvAnualizaDTO bpproyAnualizaDTO = new BpProyInvAnualizaDTO();

        TypeReference<List<BpProyInvAnualizaDTO>> type2 = new TypeReference<List<BpProyInvAnualizaDTO>>() {
        };

        for (BpProyInvFinanciaDTO prof : lista) {

            bpproyAnualizaDTO.setIdFuente(prof.getIdFuente());
            GenericoDTO respuesta2 = sessionFacadeBP
                    .consultarTodosProyInvAnualizaPorIdFuentePaginado(bpproyAnualizaDTO);

            List<BpProyInvAnualizaDTO> lista2 = objectMapper.convertValue(respuesta2.getLstObjectsDTO(), type2);

            if (lista2.size() == 1) {

                prof.setMontoAnio1(lista2.get(0).getMonto());
                prof.setVigencia1(lista2.get(0).getVigencia());
                prof.setMontoAnio2("0.00");
                prof.setMontoAnio3("0.00");
                prof.setMontoAnio4("0.00");
                prof.setMontoAnio5("0.00");
            }
            if (lista2.size() == 2) {

                prof.setMontoAnio1(lista2.get(0).getMonto());
                prof.setVigencia1(lista2.get(0).getVigencia());
                prof.setMontoAnio2(lista2.get(1).getMonto());
                prof.setVigencia2(lista2.get(1).getVigencia());
                prof.setMontoAnio3("0.00");
                prof.setMontoAnio4("0.00");
                prof.setMontoAnio5("0.00");
            }
            if (lista2.size() == 3) {

                prof.setMontoAnio1(lista2.get(0).getMonto());
                prof.setVigencia1(lista2.get(0).getVigencia());
                prof.setMontoAnio2(lista2.get(1).getMonto());
                prof.setVigencia2(lista2.get(1).getVigencia());
                prof.setMontoAnio3(lista2.get(2).getMonto());
                prof.setVigencia3(lista2.get(2).getVigencia());
                prof.setMontoAnio4("0.00");
                prof.setMontoAnio5("0.00");
            }
            if (lista2.size() == 4) {

                prof.setMontoAnio1(lista2.get(0).getMonto());
                prof.setVigencia1(lista2.get(0).getVigencia());
                prof.setMontoAnio2(lista2.get(1).getMonto());
                prof.setVigencia2(lista2.get(1).getVigencia());
                prof.setMontoAnio3(lista2.get(2).getMonto());
                prof.setVigencia3(lista2.get(2).getVigencia());
                prof.setMontoAnio4(lista2.get(3).getMonto());
                prof.setVigencia4(lista2.get(3).getVigencia());
                prof.setMontoAnio5("0.00");
            }
            if (lista2.size() == 5) {

                prof.setMontoAnio1(lista2.get(0).getMonto());
                prof.setVigencia1(lista2.get(0).getVigencia());
                prof.setMontoAnio2(lista2.get(1).getMonto());
                prof.setVigencia2(lista2.get(1).getVigencia());
                prof.setMontoAnio3(lista2.get(2).getMonto());
                prof.setVigencia3(lista2.get(2).getVigencia());
                prof.setMontoAnio4(lista2.get(3).getMonto());
                prof.setVigencia4(lista2.get(3).getVigencia());
                prof.setMontoAnio5(lista2.get(4).getMonto());
                prof.setVigencia5(lista2.get(4).getVigencia());
            }

        }

        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS__PROY_INV_FINANCIA_POR_ID_PROYECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPoliticaFiltrado(BpProyInvPoliticaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvPoliticaFiltrado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarBpProyInvPoliticaPorProyectoNotInUbicacion(BpProyInvPoliticaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarBpProyInvPoliticaPorProyectoNotInUbicacion(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddPoliticaPublicaFiltrado(PddPoliticaPublicaDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddPoliticaPublicaFiltrado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosPddPoliticaPublicaSinRelacionConProyectoInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP
                .consultarTodosPddPoliticaPublicaSinRelacionConProyectoInversion(idProyInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvLineaPorIdProyectoInversion(Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvLineaPorIdProyectoInversion(idProyecto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarBpProyInvLocalizacionPorIdProyInv(Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarBpProyInvLocalizacionPorIdProyInv(idProyecto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_TERRITORIALIZACIONES_PROYECTO_INVERSION_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarBpProyInvUplPorIdProyInv(Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyInvUplDto> uplsProyecto = sessionFacadeBP.obtenerBpProyInvUplPorIdProyectoInversion(idProyecto);
        respuesta.setLstObjectsDTO(new ArrayList<>(uplsProyecto));
        respuesta.setTotal((long) uplsProyecto.size());
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_UPL_PROYECTO_INVERSION_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    /**
     * Metodo que permite consulta todos los planes de desarrollo con politica publica
     *
     * @return un objeto de tipo GenericoDTO que contiene todos los planes de desarrollo consultados
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO consultarTodosPddPoliticaPublica() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeIP.consultarTodosPddPoliticaPublicaOrdenadosPorNombrePolitica();
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public BpProyectoInversionDTO obtenerFechaEstadoRegistro(Long idProyInversion) throws SpddExceptions {
        BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarProyInvPorId(idProyInversion);
        ReglaNegocioLsDTO reglaNegocioBpProyInvEstadoRegistrado =
                sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);
        List<BpProyectoInversionDTO> proyectosRegistrados =
                sessionFacadeBP.consultarProyectosRegistradosPorProyectoAsc(idProyInversion, reglaNegocioBpProyInvEstadoRegistrado.getValor());
        if (proyectosRegistrados != null && !proyectosRegistrados.isEmpty()) {
            proyecto.setFechaEstado(proyectosRegistrados.get(0).getFechaEstado());
        }
        return proyecto;
    }

    @Override
    public GenericoDTO obtenerBpProyInvFileArbolPorIdProy(Long idProyecto) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.obtenerBpProyInvFileArbolPorIdProy(idProyecto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_FILE_ARBOL_PROYECTO_INVERSION_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPmrDTOFiltrado(BpProyInvPmrDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvPmrDTOFiltrado(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvObraPotPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);

        TypeReference<List<BpProyInvObraPotDTO>> typeBpProyInvObraPotDTO = new TypeReference<List<BpProyInvObraPotDTO>>() {
        };
        List<BpProyInvObraPotDTO> listaBpProyInvObraPotDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeBpProyInvObraPotDTO);

        listaBpProyInvObraPotDTO.stream().forEach(bpProyInvObraPotDTOAux -> {

            try {
                PotNivelDTO potNivelDTO = sessionFacadeIP.obtenerNivelPotPorId(bpProyInvObraPotDTOAux.getIdNivelPot());

                List<PotNivelDTO> listaPotNivelDTO = new ArrayList<>();
                listaPotNivelDTO.add(potNivelDTO);
                while (potNivelDTO != null && potNivelDTO.getIdNivelPadre() != null) { //Recorrer cada nivel del POT
                    potNivelDTO = sessionFacadeIP.obtenerNivelPotPorId(potNivelDTO.getIdNivelPadre());
                    listaPotNivelDTO.add(potNivelDTO);
                }

                PotNivelDTO rama = new PotNivelDTO(); //Se solicitó mostrar tambien la rama
                PotRamaDTO ramaDto = sessionFacadeIP.obtenerRamaPotPorid(bpProyInvObraPotDTOAux.getIdRamaPot());
                rama.setIdNivelPot(ramaDto.getIdPotRama());
                rama.setDescripcion(ramaDto.getNombre());
                listaPotNivelDTO.add(rama);

                Collections.reverse(listaPotNivelDTO); //Para mostrar los niveles de mas general a mas especifico

                bpProyInvObraPotDTOAux.setStringNivel1Pot(NHSPDDConstantes.NO_APLICA);
                bpProyInvObraPotDTOAux.setStringNivel2Pot(NHSPDDConstantes.NO_APLICA);
                bpProyInvObraPotDTOAux.setStringNivel3Pot(NHSPDDConstantes.NO_APLICA);
                bpProyInvObraPotDTOAux.setStringNivel4Pot(NHSPDDConstantes.NO_APLICA);
                bpProyInvObraPotDTOAux.setStringNivel5Pot(NHSPDDConstantes.NO_APLICA);

                if (listaPotNivelDTO.size() >= 5) {
                    bpProyInvObraPotDTOAux.setIdNivel1Pot(listaPotNivelDTO.get(0).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel1Pot(listaPotNivelDTO.get(0).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel2Pot(listaPotNivelDTO.get(1).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel2Pot(listaPotNivelDTO.get(1).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel3Pot(listaPotNivelDTO.get(2).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel3Pot(listaPotNivelDTO.get(2).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel4Pot(listaPotNivelDTO.get(3).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel4Pot(listaPotNivelDTO.get(3).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel5Pot(listaPotNivelDTO.get(4).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel5Pot(listaPotNivelDTO.get(4).getDescripcion());
                } else if (listaPotNivelDTO.size() == 4) {
                    bpProyInvObraPotDTOAux.setIdNivel1Pot(listaPotNivelDTO.get(0).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel1Pot(listaPotNivelDTO.get(0).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel2Pot(listaPotNivelDTO.get(1).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel2Pot(listaPotNivelDTO.get(1).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel3Pot(listaPotNivelDTO.get(2).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel3Pot(listaPotNivelDTO.get(2).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel4Pot(listaPotNivelDTO.get(3).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel4Pot(listaPotNivelDTO.get(3).getDescripcion());
                } else if (listaPotNivelDTO.size() == 3) {
                    bpProyInvObraPotDTOAux.setIdNivel1Pot(listaPotNivelDTO.get(0).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel1Pot(listaPotNivelDTO.get(0).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel2Pot(listaPotNivelDTO.get(1).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel2Pot(listaPotNivelDTO.get(1).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel3Pot(listaPotNivelDTO.get(2).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel3Pot(listaPotNivelDTO.get(2).getDescripcion());
                } else if (listaPotNivelDTO.size() == 2) {
                    bpProyInvObraPotDTOAux.setIdNivel1Pot(listaPotNivelDTO.get(0).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel1Pot(listaPotNivelDTO.get(0).getDescripcion());
                    bpProyInvObraPotDTOAux.setIdNivel2Pot(listaPotNivelDTO.get(1).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel2Pot(listaPotNivelDTO.get(1).getDescripcion());

                } else if (listaPotNivelDTO.size() == 1) {
                    bpProyInvObraPotDTOAux.setIdNivel1Pot(listaPotNivelDTO.get(0).getIdNivelPot());
                    bpProyInvObraPotDTOAux.setStringNivel1Pot(listaPotNivelDTO.get(0).getDescripcion());
                }

            } catch (SpddExceptions e) {
                e.printStackTrace();
            }

        });

        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvObraPotDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO potEstaAsociadoPA(Long idProyInversion, Long idObraPot) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiPotObraDTO> listaObra = sessionFacadePA.consultarPaActUbiObraPotPoridPiObraPot(idObraPot);
        if (listaObra != null && !listaObra.isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
            respuesta.setTotal((long) listaObra.size());
            respuesta.setLstObjectsDTO(new ArrayList<>(listaObra));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setLstObjectsDTO(new ArrayList<>());
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvEspecifPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvEspecifPorIdProyInversion(idProyInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(Long idProyObjEspecif) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(idProyObjEspecif);

        TypeReference<List<BpProyInvMetaPlanDTO>> typeBpProyInvMetaPlanDTO = new TypeReference<List<BpProyInvMetaPlanDTO>>() {
        };
        List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = objectMapper.convertValue(respuesta.getLstObjectsDTO(),
                typeBpProyInvMetaPlanDTO);

        PddDTO planVigente = sessionFacadeIP.consultarPddVigente();

        listaBpProyInvMetaPlanDTO.forEach(bpProyInvMetaPlanDTOAux -> {
            try {
                PddDTO planDesarrolloMP = sessionFacadeIP.consultarPddPorIdMetaProducto(bpProyInvMetaPlanDTOAux.getIdMetaProducto());
                if (planDesarrolloMP != null && planDesarrolloMP.getIdPlanDesarrollo() != null) {
                    bpProyInvMetaPlanDTOAux.setEsPlanVigente(planVigente.getIdPlanDesarrollo().equals(planDesarrolloMP.getIdPlanDesarrollo()));
                }
                PddDTO planDesarrolloNiveles = obtenerPddNivelesProyecto(bpProyInvMetaPlanDTOAux.getIdProyInversion());
                if (planDesarrolloNiveles != null && planDesarrolloNiveles.getIdPlanDesarrollo() != null) {
                    bpProyInvMetaPlanDTOAux.setNivelesSonPlanVigente(planVigente.getIdPlanDesarrollo().equals(planDesarrolloNiveles.getIdPlanDesarrollo()));
                }
                setIdsYStringsBpProyInvMpInd(bpProyInvMetaPlanDTOAux);
            } catch (SpddExceptions e) {
                spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPProyInvConsultarService.class);
            }
        });

        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpProyInvMetaPlanDTO));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    private PddDTO obtenerPddNivelesProyecto(Long idProyecto) throws SpddExceptions {
        BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyecto);

        ReglaNegocioLsDTO reglaLsEntidadClasificacionAlcaldia = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        if (bpProyectoInversionDTO != null && bpProyectoInversionDTO.getIdProyInversion() != null) {

            GenericoDTO respuestaListaBpProyInvNivelAtributoPDLoPDD;
            if (reglaLsEntidadClasificacionAlcaldia.getValor()
                    .equals(bpProyectoInversionDTO.getIdLsClasificacionEntidad())) {
                respuestaListaBpProyInvNivelAtributoPDLoPDD = sessionFacadeBP
                        .consultarTodosBpProyInvAtribPdlPorIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                if (respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO() != null && !respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO().isEmpty()) {
                    Long idAtributo = ((BpProyInvAtribPdlDTO) respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO().get(0)).getIdAtributo();
                    return sessionFacadeIP.consultarPddPoridAtributoPdl(idAtributo);
                }
            } else {
                respuestaListaBpProyInvNivelAtributoPDLoPDD = sessionFacadeBP
                        .consultarTodosBpProyInvAtribPddPorIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
                if (respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO() != null && !respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO().isEmpty()) {
                    Long idAtributo = ((BpProyInvAtribPddDTO) respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO().get(0)).getIdAtributo();
                    return sessionFacadeIP.consultarPddPoridAtributoPdd(idAtributo);
                }
            }
        }
        return null;
    }

    /**
     * MEtodo que permite setiar el string de los indicadores asociados al objetivo
     * especifico por medio del meta plan
     *
     * @param bpProyInvMetaPlanDTO objeto de tipo BpProyInvMetaPlanDTO
     *                             que contiene la informacion necesaria para realizar la funcion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setIdsYStringsBpProyInvMpInd(BpProyInvMetaPlanDTO bpProyInvMetaPlanDTO) throws SpddExceptions {
        StringBuilder idsIndicadoresMetaProductoIndicadorConcatenados = new StringBuilder();
        StringBuilder stringsIndicadoresMetaProductoIndicadorConcatenados = new StringBuilder();
        StringBuilder idsMetaProductoIndicadorConcatenados = new StringBuilder();
        StringBuilder idsProyInvIndConcatenados = new StringBuilder();
        BpProyectoInversionDTO proyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(bpProyInvMetaPlanDTO.getIdProyInversion());
        Long idBanco = proyectoInversionDTO.getIdBancoProyecto();
        String concatenador = "";

        GenericoDTO respuestaBpProyInvMpInd = sessionFacadeBP
                .consultarTodosBpProyInvMpIndTodosPorIdProyMetaPlan(bpProyInvMetaPlanDTO.getIdProyMetaPlan());
        TypeReference<List<BpProyInvMpIndDTO>> typeBpProyInvMpIndDTO = new TypeReference<List<BpProyInvMpIndDTO>>() {
        };
        List<BpProyInvMpIndDTO> listaBpProyInvMpIndDTO = objectMapper
                .convertValue(respuestaBpProyInvMpInd.getLstObjectsDTO(), typeBpProyInvMpIndDTO);

        for (BpProyInvMpIndDTO BpProyInvMpIndDTOAux : listaBpProyInvMpIndDTO) {
            String formatIndicadores = getFormatIndicadores(BpProyInvMpIndDTOAux, idBanco, concatenador);
            stringsIndicadoresMetaProductoIndicadorConcatenados.append(formatIndicadores);
            idsIndicadoresMetaProductoIndicadorConcatenados
                    .append(String.format("%s%d", concatenador, BpProyInvMpIndDTOAux.getIdIndicadorDeMetaProdInd()));
            idsMetaProductoIndicadorConcatenados
                    .append(String.format("%s%d", concatenador, BpProyInvMpIndDTOAux.getIdMetaProdInd()));
            idsProyInvIndConcatenados.append(String.format("%s%d", concatenador, BpProyInvMpIndDTOAux.getIdProyInvInd()));
            concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
        }

        bpProyInvMetaPlanDTO.setStringsIndicadoresMetaProductoIndicadorConcatenados(
                stringsIndicadoresMetaProductoIndicadorConcatenados.toString());
        bpProyInvMetaPlanDTO.setIdsIndicadoresMetaProductoIndicadorConcatenados(
                idsIndicadoresMetaProductoIndicadorConcatenados.toString());
        bpProyInvMetaPlanDTO.setIdsMetaProductoIndicadorConcatenados(idsMetaProductoIndicadorConcatenados.toString());
        bpProyInvMetaPlanDTO.setIdsProyInvIndConcatenados(idsProyInvIndConcatenados.toString());
    }

    /**
     * Realiza la concatenacion de indicadores para cadena de valor conforme a si se encontro codigo de indicadores
     *
     * @param BpProyInvMpIndDTOAux Indicador a evaluar
     * @param idBanco              banco a evalular
     * @param concatenador         concatenador del format
     * @return string obtenido
     */
    private String getFormatIndicadores(BpProyInvMpIndDTO BpProyInvMpIndDTOAux, Long idBanco, String concatenador) {
        Long codigoIndicador = idBanco == 1L || idBanco == 2L ? BpProyInvMpIndDTOAux.getCodIndicador() : BpProyInvMpIndDTOAux.getIdMetaProdInd();
        String codIndicadorConcat = "" + (codigoIndicador == null ? "" : codigoIndicador);
        return StringUtils.isEmpty(codIndicadorConcat) ? String.format("%s%s%s", concatenador, codIndicadorConcat, BpProyInvMpIndDTOAux.getStringIndicadorDeMetaProdInd()) :
                String.format("%s%s-%s", concatenador, codIndicadorConcat, BpProyInvMpIndDTOAux.getStringIndicadorDeMetaProdInd());
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvProductoPorIdProyMetaPlan(Long idProyMetaPlan) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvProductoPorIdProyMetaPlan(idProyMetaPlan);
        PddDTO planVigente = sessionFacadeIP.consultarPddVigente();

        respuesta.getLstObjectsDTO().forEach(x -> {
            try {
                BpProyInvProductoDTO bpProyInvProductoDTOAux = (BpProyInvProductoDTO) x;
                BpProyInvMetaPlanDTO bpProyInvMetaPlanDTOAux = sessionFacadeBP
                        .consultarBpProyInvMetaPlanPorId(bpProyInvProductoDTOAux.getIdProyMetaPlan());
                PddDTO planDesarrolloMP = sessionFacadeIP.consultarPddPorIdMetaProducto(bpProyInvMetaPlanDTOAux.getIdMetaProducto());
                if (planDesarrolloMP != null && planDesarrolloMP.getIdPlanDesarrollo() != null) {
                    bpProyInvProductoDTOAux.setEsPlanVigente(planVigente.getIdPlanDesarrollo().equals(planDesarrolloMP.getIdPlanDesarrollo()));
                }
                PddDTO planDesarrolloNiveles = obtenerPddNivelesProyecto(bpProyInvProductoDTOAux.getIdProyInversion());
                if (planDesarrolloNiveles != null && planDesarrolloNiveles.getIdPlanDesarrollo() != null) {
                    bpProyInvProductoDTOAux.setNivelesSonPlanVigente(planVigente.getIdPlanDesarrollo().equals(planDesarrolloNiveles.getIdPlanDesarrollo()));
                }
            } catch (SpddExceptions e) {
                spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPProyInvConsultarService.class);
            }
        });
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvActividadPorIdProducto(Long idProducto) throws SpddExceptions {
        BpProyInvProductoDTO bpProyInvProductoDTOAux = sessionFacadeBP.consultarBpProyInvProductoPorId(idProducto);
        Long idProyInversionAux = bpProyInvProductoDTOAux != null ? bpProyInvProductoDTOAux.getIdProyInversion() : null;
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvActividadPorIdProducto(idProducto,
                idProyInversionAux);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(BpProyInvComponenteDTO peticion)
            throws SpddExceptions {

        GenericoDTO respuesta;

        // no es tipo APP
        respuesta = sessionFacadeBP.consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(peticion);

        if (respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROY_INV_COMPONENTE_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        } else {

            BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarProyInvPorId(peticion.getIdProyInversion());
            HashMap<Integer, Long> vigenciasPlan = new HashMap<>();
            if (proyecto.getIdPlanLocal() == null) {
                PddDTO pdd = sessionFacadeIP.consultarPddPorID(proyecto.getIdPlanDesarrolloDistrital());
                int anioInicial = Integer.parseInt(pdd.getYearInicio());
                int anioFinal = Integer.parseInt(pdd.getYearFinal());
                int cont = 1;
                for (int i = anioInicial; i <= anioFinal; i++) {
                    vigenciasPlan.put(cont, Long.parseLong(String.valueOf(i)));
                    cont++;
                }
            } else {
                PdlDTO pdl = sessionFacadeIP.consultarPlanDesarrolloLocalPorId(proyecto.getIdPlanLocal());
                int anioInicial = Integer.parseInt(pdl.getYearInicio());
                int anioFinal = Integer.parseInt(pdl.getYearFinal());
                int cont = 1;
                for (int i = anioInicial; i <= anioFinal; i++) {
                    vigenciasPlan.put(cont, Long.parseLong(String.valueOf(i)));
                    cont++;
                }
            }

            TypeReference<List<BpProyInvComponenteDTO>> type = new TypeReference<List<BpProyInvComponenteDTO>>() {
            };
            TypeReference<List<BpProyInvFlujoDTO>> type2 = new TypeReference<List<BpProyInvFlujoDTO>>() {
            };
            List<BpProyInvComponenteDTO> lista = objectMapper.convertValue(respuesta.getLstObjectsDTO(), type);

            for (BpProyInvComponenteDTO item : lista) {
                GenericoDTO flujosGenericDto = sessionFacadeBP
                        .consultarTodosBpProyInvFlujoAsociadosABpProyInvComponente(item.getIdComponenteInv());
                List<BpProyInvFlujoDTO> listaFlujos = objectMapper.convertValue(flujosGenericDto.getLstObjectsDTO(),
                        type2);

                item.setValor1("0");
                item.setValor2("0");
                item.setValor3("0");
                item.setValor4("0");
                item.setValor5("0");

                for (BpProyInvFlujoDTO flujo : listaFlujos) {
                    if (vigenciasPlan.size() >= 1 && Long.valueOf(flujo.getVigencia()).equals(vigenciasPlan.get(1))) {
                        item.setVigencia1(flujo.getVigencia());
                        item.setValor1(flujo.getValor());
                    }
                    if (vigenciasPlan.size() >= 2 && Long.valueOf(flujo.getVigencia()).equals(vigenciasPlan.get(2))) {
                        item.setVigencia2(flujo.getVigencia());
                        item.setValor2(flujo.getValor());
                    }
                    if (vigenciasPlan.size() >= 3 && Long.valueOf(flujo.getVigencia()).equals(vigenciasPlan.get(3))) {
                        item.setVigencia3(flujo.getVigencia());
                        item.setValor3(flujo.getValor());
                    }
                    if (vigenciasPlan.size() >= 4 && Long.valueOf(flujo.getVigencia()).equals(vigenciasPlan.get(4))) {
                        item.setVigencia4(flujo.getVigencia());
                        item.setValor4(flujo.getValor());
                    }
                    if (vigenciasPlan.size() >= 5 && Long.valueOf(flujo.getVigencia()).equals(vigenciasPlan.get(5))) {
                        item.setVigencia5(flujo.getVigencia());
                        item.setValor5(flujo.getValor());
                    }
                }

//                if (listaFlujos.isEmpty()) {
//                    item.setValor1("0");
//                    item.setValor2("0");
//                    item.setValor3("0");
//                    item.setValor4("0");
//                    item.setValor5("0");
//                }
//
//                if (listaFlujos.size() == 1) {
//                    item.setVigencia1(listaFlujos.get(0).getVigencia());
//                    item.setValor1(listaFlujos.get(0).getValor());
//                    item.setValor2("0");
//                    item.setValor3("0");
//                    item.setValor4("0");
//                    item.setValor5("0");
//                }
//                if (listaFlujos.size() == 2) {
//                    item.setVigencia1(listaFlujos.get(0).getVigencia());
//                    item.setValor1(listaFlujos.get(0).getValor());
//                    item.setVigencia2(listaFlujos.get(1).getVigencia());
//                    item.setValor2(listaFlujos.get(1).getValor());
//                    item.setValor3("0");
//                    item.setValor4("0");
//                    item.setValor5("0");
//                }
//                if (listaFlujos.size() == 3) {
//                    item.setVigencia1(listaFlujos.get(0).getVigencia());
//                    item.setValor1(listaFlujos.get(0).getValor());
//                    item.setVigencia2(listaFlujos.get(1).getVigencia());
//                    item.setValor2(listaFlujos.get(1).getValor());
//                    item.setVigencia3(listaFlujos.get(2).getVigencia());
//                    item.setValor3(listaFlujos.get(2).getValor());
//                    item.setValor4("0");
//                    item.setValor5("0");
//                }
//                if (listaFlujos.size() == 4) {
//                    item.setVigencia1(listaFlujos.get(0).getVigencia());
//                    item.setValor1(listaFlujos.get(0).getValor());
//                    item.setVigencia2(listaFlujos.get(1).getVigencia());
//                    item.setValor2(listaFlujos.get(1).getValor());
//                    item.setVigencia3(listaFlujos.get(2).getVigencia());
//                    item.setValor3(listaFlujos.get(2).getValor());
//                    item.setVigencia4(listaFlujos.get(3).getVigencia());
//                    item.setValor4(listaFlujos.get(3).getValor());
//                    item.setValor5("0");
//                }
//                if (listaFlujos.size() == 5) {
//                    item.setVigencia1(listaFlujos.get(0).getVigencia());
//                    item.setValor1(listaFlujos.get(0).getValor());
//                    item.setVigencia2(listaFlujos.get(1).getVigencia());
//                    item.setValor2(listaFlujos.get(1).getValor());
//                    item.setVigencia3(listaFlujos.get(2).getVigencia());
//                    item.setValor3(listaFlujos.get(2).getValor());
//                    item.setVigencia4(listaFlujos.get(3).getVigencia());
//                    item.setValor4(listaFlujos.get(3).getValor());
//                    item.setVigencia5(listaFlujos.get(4).getVigencia());
//                    item.setValor5(listaFlujos.get(4).getValor());
//                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(lista));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROY_INV_COMPONENTE_EXITOSO,
                            PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public BpProyInvTipoDTO obtenerPorIdProyInversionYArgumentoLs(String argumento, Long idProyInversion)
            throws SpddExceptions {

        return sessionFacadeBP.obtenerPorIdProyInversionYArgumentoLs(argumento, idProyInversion);

    }

    @Override
    public GenericoDTO consultarTodosProductoPorIdProyInversion(Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosProductoPorIdProyInversion(idProyInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(BpProyInvPosteriorDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(peticion);

        if (respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_POSTERIOR_ASOCIADOS_A_PROYECTO_INVERSION_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_POSTERIOR_ASOCIADOS_A_PROYECTO_INVERSION_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(BpProyInvFuturaDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(peticion);

        if (respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_FUTURA_ASOCIADOS_A_PROYECTO_INVERSION_LISTA_VACIA,
                    PaqueteMensajeEnum.MENSAJES, null));
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_PROYECTOS_INVERSION_FUTURA_ASOCIADOS_A_PROYECTO_INVERSION_EXITOSO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversion(
            Long idProyInversion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInversion);

        ReglaNegocioLsDTO reglaLsEntidadClasificacionAlcaldia = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        if (bpProyectoInversionDTO != null && bpProyectoInversionDTO.getIdProyInversion() != null) {

            GenericoDTO respuestaListaBpProyInvNivelAtributoPDLoPDD;

            if (reglaLsEntidadClasificacionAlcaldia.getValor()
                    .equals(bpProyectoInversionDTO.getIdLsClasificacionEntidad())) {
                listaMetasProductoDTOParaPdl = new ArrayList<>();

                respuestaListaBpProyInvNivelAtributoPDLoPDD = sessionFacadeBP
                        .consultarTodosBpProyInvAtribPdlPorIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
            } else {
                listaMetasProductoDTOParaPdd = new ArrayList<>();

                respuestaListaBpProyInvNivelAtributoPDLoPDD = sessionFacadeBP
                        .consultarTodosBpProyInvAtribPddPorIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
            }

            for (Object objAux : respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO()) {

                if (reglaLsEntidadClasificacionAlcaldia.getValor()
                        .equals(bpProyectoInversionDTO.getIdLsClasificacionEntidad())) {
                    consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdl(
                            objAux);
                } else {
                    consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(
                            objAux);
                }
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        if (bpProyectoInversionDTO != null && reglaLsEntidadClasificacionAlcaldia.getValor()
                .equals(bpProyectoInversionDTO.getIdLsClasificacionEntidad())) {
            respuesta.setLstObjectsDTO(new ArrayList<>(listaMetasProductoDTOParaPdl));
        } else {
            respuesta.setLstObjectsDTO(new ArrayList<>(listaMetasProductoDTOParaPdd));
        }

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consutarTodosPddMetaProductoRelacionadosANivelAtributoDeNivel2DeProyectoInversionYEntidad(
            Long idProyInversion, String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        BpProyectoInversionDTO bpProyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInversion);

        ReglaNegocioLsDTO reglaLsEntidadClasificacionAlcaldia = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);

        if (bpProyectoInversionDTO != null && bpProyectoInversionDTO.getIdProyInversion() != null) {

            GenericoDTO respuestaListaBpProyInvNivelAtributoPDLoPDD;

            if (reglaLsEntidadClasificacionAlcaldia.getValor()
                    .equals(bpProyectoInversionDTO.getIdLsClasificacionEntidad())) {
                listaMetasProductoDTOParaPdl = new ArrayList<>();

                respuestaListaBpProyInvNivelAtributoPDLoPDD = sessionFacadeBP
                        .consultarTodosBpProyInvAtribPdlPorIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
            } else {
                listaMetasProductoDTOParaPdd = new ArrayList<>();

                respuestaListaBpProyInvNivelAtributoPDLoPDD = sessionFacadeBP
                        .consultarTodosBpProyInvAtribPddPorIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
            }

            for (Object objAux : respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO()) {

                if (reglaLsEntidadClasificacionAlcaldia.getValor()
                        .equals(bpProyectoInversionDTO.getIdLsClasificacionEntidad())) {
                    consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdl(
                            objAux);
                } else {
                    consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(
                            objAux);
                }
            }

            PddMpIndicadorEntidadDTO peticionMpIndicadorEntidadDTO = new PddMpIndicadorEntidadDTO();
            HashMap<Long, PddMetaProductoDTO> mapaMetaProductoDTOEncontrados;

            if (reglaLsEntidadClasificacionAlcaldia.getValor()
                    .equals(bpProyectoInversionDTO.getIdLsClasificacionEntidad())) {
                peticionMpIndicadorEntidadDTO.setIdPlanLocal(bpProyectoInversionDTO.getIdPlanLocal());
                peticionMpIndicadorEntidadDTO.setCodigoEntidad(codigoEntidad);

                mapaMetaProductoDTOEncontrados = (HashMap<Long, PddMetaProductoDTO>) listaMetasProductoDTOParaPdl
                        .stream().collect(Collectors.toMap(PddMetaProductoDTO::getIdMetaProducto, Function.identity(),
                                (ghrPrevious, ghrNew) -> ghrNew));
            } else {
                peticionMpIndicadorEntidadDTO
                        .setIdPlanDesarrollo(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
                peticionMpIndicadorEntidadDTO.setCodigoEntidad(codigoEntidad);
                mapaMetaProductoDTOEncontrados = (HashMap<Long, PddMetaProductoDTO>) listaMetasProductoDTOParaPdd
                        .stream().collect(Collectors.toMap(PddMetaProductoDTO::getIdMetaProducto, Function.identity(),
                                (ghrPrevious, ghrNew) -> ghrNew));
            }

            GenericoDTO genericoPddMpIndicadorEntidad = sessionFacadeIP
                    .consultarTodosPddMpIndicadorEntidadFiltrados(peticionMpIndicadorEntidadDTO);

            List<PddMpIndicadorEntidadDTO> listaPddMpIndicadorEntidadDTO = objectMapper.convertValue(
                    genericoPddMpIndicadorEntidad.getLstObjectsDTO(), typeReferenceListaPddMpIndicadorEntidadDTO);

            HashMap<Long, PddMetaProductoDTO> mapaMetaProductoDTORespuesta = new HashMap<>();

            for (PddMpIndicadorEntidadDTO pddMpIndicadorEntidadDTOTemp : listaPddMpIndicadorEntidadDTO) {

                if (mapaMetaProductoDTOEncontrados.containsKey(pddMpIndicadorEntidadDTOTemp.getIdMetaProducto())
                        && !mapaMetaProductoDTORespuesta
                        .containsKey(pddMpIndicadorEntidadDTOTemp.getIdMetaProducto())) {
                    mapaMetaProductoDTORespuesta.put(pddMpIndicadorEntidadDTOTemp.getIdMetaProducto(),
                            mapaMetaProductoDTOEncontrados.get(pddMpIndicadorEntidadDTOTemp.getIdMetaProducto()));
                }
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(mapaMetaProductoDTORespuesta.values()));

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener todos los meta productos relacionados a los
     * niveles atributos de nivel 2 del PDD que se asociaron al proyecto de
     * inversion. Este metodo es recursivo ya que dependindo del objeto que se le
     * pase como parametro determina el flujo o accion que debe tomar, ya que el PDD
     * nivel atributo tiene una relacion recursiva que pueden tener hijos de
     * diferente nivel, entonces se tiene que navegar recursivamente hasta llegar al
     * ultimo nivel atributo el cual contiene las meta resultados, y esta a su vez
     * contienen las meta productos que son las requeridas.
     *
     * @param obj objeto de tipo Object que representa el DTO el cual estoy tratando
     *            actualmente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(
            Object obj) throws SpddExceptions {
        GenericoDTO hijos = new GenericoDTO();

        if (obj instanceof PddMetaProductoDTO) {
            if (((PddMetaProductoDTO) obj).getIdPddMrPdl() == null) {
                listaMetasProductoDTOParaPdd.add((PddMetaProductoDTO) obj);
            }

            return;
        } else if (obj instanceof BpProyInvAtribPddDTO) {
            PddNivelAtributoDTO pddNivelAtributoDTOAux = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(((BpProyInvAtribPddDTO) obj).getIdAtributo());
            consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(
                    pddNivelAtributoDTOAux);
        } else if (obj instanceof PddNivelAtributoDTO) {
            if (((PddNivelAtributoDTO) obj).getProyectoEstrategico().equals(0L)) {
                PddNivelAtributoDTO pddNivelAtributoDTOAux = new PddNivelAtributoDTO();
                pddNivelAtributoDTOAux.setIdAtributoPadre(((PddNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP
                        .consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(pddNivelAtributoDTOAux, null);
            } else {
                PddMetaResultadoDTO pddMetaResultadoDTOAux = new PddMetaResultadoDTO();
                pddMetaResultadoDTOAux.setIdProyEstrategico(((PddNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP.consultarPddMetaResultado(pddMetaResultadoDTOAux);
            }
        } else if (obj instanceof PddMetaResultadoDTO) {
            PddMetaProductoDTO pddMetaProductoDTOAux = new PddMetaProductoDTO();
            pddMetaProductoDTOAux.setIdMetaResultado(((PddMetaResultadoDTO) obj).getIdMetaResultado());
            hijos = sessionFacadeIP.consultarMetaProductoPorMR(pddMetaProductoDTOAux);
        }

        for (Object objAux : hijos.getLstObjectsDTO()) {
            consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdd(objAux);
        }

    }

    /**
     * Metodo que permite obtener todos los meta productos relacionados a los
     * niveles atributos de nivel 2 del PDL que se asociaron al proyecto de
     * inversion. Este metodo es recursivo ya que dependindo del objeto que se le
     * pase como parametro determina el flujo o accion que debe tomar, ya que el PDL
     * nivel atributo tiene una relacion recursiva que pueden tener hijos de
     * diferente nivel, entonces se tiene que navegar recursivamente hasta llegar al
     * ultimo nivel atributo el cual contiene las meta resultados, y esta a su vez
     * contienen las meta productos que son las requeridas.
     *
     * @param obj objeto de tipo Object que representa el DTO el cual estoy tratando
     *            actualmente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdl(
            Object obj) throws SpddExceptions {
        GenericoDTO hijos = new GenericoDTO();

        if (obj instanceof PddMetaProductoDTO) {
            listaMetasProductoDTOParaPdl.add((PddMetaProductoDTO) obj);
            return;
        } else if (obj instanceof BpProyInvAtribPdlDTO) {
            PdlNivelAtributoDTO pdlNivelAtributoDTOAux = sessionFacadeIP
                    .consultarPdlNivelAtributoPorId(((BpProyInvAtribPdlDTO) obj).getIdAtributo());
            consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdl(
                    pdlNivelAtributoDTOAux);
        } else if (obj instanceof PdlNivelAtributoDTO) {
            if (((PdlNivelAtributoDTO) obj).getProyectoEstrategico().equals(0L)) {
                PdlNivelAtributoDTO pdlNivelAtributoDTOAux = new PdlNivelAtributoDTO();
                pdlNivelAtributoDTOAux.setIdAtributoPadre(((PdlNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP.consultarTodosPdlNivelAtributoPorIdAtributoPadre(pdlNivelAtributoDTOAux);
            } else {
                PddMrPdlDTO pddMrPdlDTOAux = new PddMrPdlDTO();
                pddMrPdlDTOAux.setIdProyEstrategicoLocal(((PdlNivelAtributoDTO) obj).getIdAtributo());
                hijos = sessionFacadeIP.consultarTodosMetaResultadoParaPdlFiltrados(pddMrPdlDTOAux);
            }
        } else if (obj instanceof PddMrPdlDTO) {
            PddMetaProductoDTO pddMetaProductoDTOAux = new PddMetaProductoDTO();
            pddMetaProductoDTOAux.setIdPddMrPdl(((PddMrPdlDTO) obj).getIdPddMrPdl());
            hijos = sessionFacadeIP.consultarMetaProductoPorMR(pddMetaProductoDTOAux);
        }

        for (Object objAux : hijos.getLstObjectsDTO()) {
            consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdl(objAux);
        }

    }

    @Override
    public GenericoDTO consultarTodosBPProyectoIversionActualizar() throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyectoInversionActualizar();
        setSectorABpProyectoInversion(respuesta);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_ACTUAIZAR_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBPProyectoIversionPorEntidad(String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyectoInversionPorEntidad(codigoEntidad);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_POR_ENTIDAD_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosProyInvFileEstudioPorIdProyInv(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosProyInvFileEstudioPorIdProyInv(bpProyInvFileEstudioDTO);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROY_INV_FILE_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public BpProyInvViabilidadDTO consultarBpProyInvViabilidadPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        BpProyInvViabilidadDTO respuesta = sessionFacadeBP
                .consultarBpProyInvViabilidadPorIdProyInversion(idProyInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public RespuestaDTO validarReglasNegocioDeCadenaDeValor(Long idProyInversion) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        GenericoDTO respuestaBpProyInvEspecif = sessionFacadeBP
                .consultarTodosBpProyInvEspecifPorIdProyInversion(idProyInversion);

        if (respuestaBpProyInvEspecif.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_VALIDACION_SIN_BPPROYINVESPECIFIC, PaqueteMensajeEnum.MENSAJES, null));
            return respuesta;
        } else {
            TypeReference<List<BpProyInvEspecifDTO>> typeBpProyInvEspecifDTO = new TypeReference<List<BpProyInvEspecifDTO>>() {
            };
            List<BpProyInvEspecifDTO> listaBpProyInvEspecifDTO = objectMapper
                    .convertValue(respuestaBpProyInvEspecif.getLstObjectsDTO(), typeBpProyInvEspecifDTO);

            for (BpProyInvEspecifDTO bpProyInvEspecifDTOAux : listaBpProyInvEspecifDTO) {
                GenericoDTO respuestaBpProyInvMetaPlan = sessionFacadeBP
                        .consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(
                                bpProyInvEspecifDTOAux.getIdProyObjEspecif());
                if (respuestaBpProyInvMetaPlan.getLstObjectsDTO().isEmpty()) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_SIN_BPPROYINVMETAPLAN,
                                    PaqueteMensajeEnum.MENSAJES, null));
                    return respuesta;
                } else {

                    TypeReference<List<BpProyInvMetaPlanDTO>> typeBpProyInvMetaPlanDTO = new TypeReference<List<BpProyInvMetaPlanDTO>>() {
                    };
                    List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = objectMapper
                            .convertValue(respuestaBpProyInvMetaPlan.getLstObjectsDTO(), typeBpProyInvMetaPlanDTO);

                    PddDTO planVigente = sessionFacadeIP.consultarPddVigente();

                    AtomicBoolean tieneTodosNivelesValidos = new AtomicBoolean(true);

                    listaBpProyInvMetaPlanDTO.forEach(bpProyInvMetaPlanDTOAux -> {
                        try {
                            boolean esPlanVigente = true;
                            boolean esNivelConPlanVigente = false;
                            PddDTO planDesarrolloMP = sessionFacadeIP.consultarPddPorIdMetaProducto(bpProyInvMetaPlanDTOAux.getIdMetaProducto());
                            if (planDesarrolloMP != null && planDesarrolloMP.getIdPlanDesarrollo() != null) {
                                esPlanVigente = planVigente.getIdPlanDesarrollo().equals(planDesarrolloMP.getIdPlanDesarrollo());
                            }
                            PddDTO planDesarrolloNiveles = obtenerPddNivelesProyecto(bpProyInvMetaPlanDTOAux.getIdProyInversion());
                            if (planDesarrolloNiveles != null && planDesarrolloNiveles.getIdPlanDesarrollo() != null) {
                                esNivelConPlanVigente = planVigente.getIdPlanDesarrollo().equals(planDesarrolloNiveles.getIdPlanDesarrollo());
                            }
                            if (tieneTodosNivelesValidos.get()) {
                                tieneTodosNivelesValidos.set(esPlanVigente && esNivelConPlanVigente);
                            }
                        } catch (SpddExceptions e) {
                            spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPProyInvConsultarService.class);
                        }
                    });

                    if (!tieneTodosNivelesValidos.get()) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                        respuesta.setMsgRespuesta(
                                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_SIN_BPPROYINVMETAPLAN,
                                        PaqueteMensajeEnum.MENSAJES, null));
                        return respuesta;
                    }
                    tieneTodosNivelesValidos.set(true);

                    for (BpProyInvMetaPlanDTO BpProyInvMetaPlanDTOAux : listaBpProyInvMetaPlanDTO) {
                        GenericoDTO respuestaBpProyInvProducto = sessionFacadeBP
                                .consultarTodosBpProyInvProductoPorIdProyMetaPlan(
                                        BpProyInvMetaPlanDTOAux.getIdProyMetaPlan());
                        if (respuestaBpProyInvProducto.getLstObjectsDTO().isEmpty()) {
                            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                    NHSPDDConstantes.MENSAJE_VALIDACION_SIN_BPPROYINVPRODUCTO,
                                    PaqueteMensajeEnum.MENSAJES, null));
                            return respuesta;
                        } else {
                            TypeReference<List<BpProyInvProductoDTO>> typeBpProyInvProductoDTO = new TypeReference<List<BpProyInvProductoDTO>>() {
                            };
                            List<BpProyInvProductoDTO> listaBpProyInvProductoDTO = objectMapper.convertValue(
                                    respuestaBpProyInvProducto.getLstObjectsDTO(), typeBpProyInvProductoDTO);

                            listaBpProyInvProductoDTO.forEach(bpProyInvProductoDTOAux -> {
                                try {
                                    boolean esPlanVigente = true;
                                    boolean esNivelConPlanVigente = false;
                                    BpProyInvMetaPlanDTO bpProyInvMetaPlanDTOAux = sessionFacadeBP
                                            .consultarBpProyInvMetaPlanPorId(bpProyInvProductoDTOAux.getIdProyMetaPlan());
                                    PddDTO planDesarrolloMP = sessionFacadeIP.consultarPddPorIdMetaProducto(bpProyInvMetaPlanDTOAux.getIdMetaProducto());
                                    if (planDesarrolloMP != null && planDesarrolloMP.getIdPlanDesarrollo() != null) {
                                        esPlanVigente = planVigente.getIdPlanDesarrollo().equals(planDesarrolloMP.getIdPlanDesarrollo());
                                    }
                                    PddDTO planDesarrolloNiveles = obtenerPddNivelesProyecto(bpProyInvProductoDTOAux.getIdProyInversion());
                                    if (planDesarrolloNiveles != null && planDesarrolloNiveles.getIdPlanDesarrollo() != null) {
                                        esNivelConPlanVigente = planVigente.getIdPlanDesarrollo().equals(planDesarrolloNiveles.getIdPlanDesarrollo());
                                    }
                                    if (tieneTodosNivelesValidos.get()) {
                                        tieneTodosNivelesValidos.set(esPlanVigente && esNivelConPlanVigente);
                                    }
                                } catch (SpddExceptions e) {
                                    spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPProyInvConsultarService.class);
                                }
                            });
                            if (!tieneTodosNivelesValidos.get()) {
                                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                        NHSPDDConstantes.MENSAJE_VALIDACION_SIN_BPPROYINVPRODUCTO,
                                        PaqueteMensajeEnum.MENSAJES, null));
                                return respuesta;
                            }
                            for (BpProyInvProductoDTO BpProyInvProductoDTOAux : listaBpProyInvProductoDTO) {
                                GenericoDTO respuestaBpProyInvActividad = sessionFacadeBP
                                        .consultarTodosBpProyInvActividadPorIdProducto(
                                                BpProyInvProductoDTOAux.getIdProducto(), null);

                                if (respuestaBpProyInvActividad.getLstObjectsDTO().isEmpty()) {
                                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                            NHSPDDConstantes.MENSAJE_VALIDACION_SIN_BPPROYINVACTIVIDAD,
                                            PaqueteMensajeEnum.MENSAJES, null));
                                    return respuesta;
                                }
                            }
                        }
                    }
                }
            }
        }
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_VALIDACION_CADENA_VALOR_CORRECTA, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvFileResFiltrado(BpProyInvFileRespDTO bpProyInvFileRespDTO)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvFileResFiltrado(bpProyInvFileRespDTO);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvCompAppPorIdProyectoInversion(Long idProyectoInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.obtenerTodosBpProyInvCompAppPorIdProyectoInversion(idProyectoInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarProyectoInversionPorActualizado(BpProyectoInversionDTO peticion) throws SpddExceptions {
        BpProyectoInversionDTO bpProyectoInversionDTO = new BpProyectoInversionDTO();
        bpProyectoInversionDTO.setActualizado(1L);
        GenericoDTO respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(bpProyectoInversionDTO);
        setSectorABpProyectoInversion(respuesta);

        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyInvPreguntaViaPorIdProyInversion(Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyInvPreguntaViaPorIdProyInversion(idProyInversion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public BpProyInvFileFormulaDTO obtenerBpProyectoInversionPorIdProyInv(Long idProyInversion) throws SpddExceptions {
        BpProyInvFileFormulaDTO respuesta = sessionFacadeBP.obtenerBpProyectoInversionPorIdProyInv(idProyInversion);
        if (respuesta.getIdArchFormul() != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_BP_PROY_INV_FILE_FORMULA, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBTENER_BP_PROY_INV_FILE_FORMULA,
                            PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodosInformacionPresupuestalPorCodigoBpProyectoInversion(Long codigoProyecto)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS
                .consultarTodosInformacionPresupuestalPorCodigoBpProyectoInversion(codigoProyecto);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosInformacionPresupuestalAniosAnterioresDeProyectoInvresion(
            BpProyectoInversionDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        if (peticion.getCodigoProyecto() != null) {
            InformacionPresupuestalDTO informacionPresupuestalDTO = new InformacionPresupuestalDTO();
            informacionPresupuestalDTO.setCodigoDistrital(peticion.getCodigoEntidad());
            informacionPresupuestalDTO.setCodigoProyecto(peticion.getCodigoProyecto());
            informacionPresupuestalDTO.setIdPlanDesarrollo(peticion.getIdPlanDesarrolloDistrital());

            PddDTO pddDTO = sessionFacadeIP.consultarPddPorID(peticion.getIdPlanDesarrolloDistrital());

            Long primerVigenciaPDD = Long.parseLong(pddDTO.getYearInicio());
            HashMap<Long, InformacionPresupuestalDTO> informacionPresupuestalAgregados = new HashMap<>();

            GenericoDTO respuestaInformacionPresupuestal = sessionFacadeAFS
                    .consultarInformacionPresupuestalPorFiltro(informacionPresupuestalDTO);
            TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
            };
            List<InformacionPresupuestalDTO> listaInformacionPresupuestalDTO = objectMapper
                    .convertValue(respuestaInformacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

            for (InformacionPresupuestalDTO informacionPresupuestalDTOAux : listaInformacionPresupuestalDTO) {

                if (!informacionPresupuestalAgregados.containsKey(informacionPresupuestalDTOAux.getYear())
                        && informacionPresupuestalDTOAux.getYear() < primerVigenciaPDD) {
                    informacionPresupuestalAgregados.put(informacionPresupuestalDTOAux.getYear(),
                            informacionPresupuestalDTOAux);
                }
            }

            respuesta.setLstObjectsDTO(new ArrayList<>(informacionPresupuestalAgregados.values()));
        } else {
            respuesta.setLstObjectsDTO(new ArrayList<>());
        }
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public void realizarFichaEBI(Long idProyInversion) {

        ApplicationContext context = new AnnotationConfigApplicationContext(JobBatchConfiguration.class);

        JobLauncher jobLauncher = context.getBean(JobLauncher.class);
        Job job = context.getBean("job", Job.class);

        JobParameters jobParameters = new JobParametersBuilder().toJobParameters();

        try {
            JobExecution jobExecution = jobLauncher.run(job, jobParameters);
            jobExecution.toString();
        } catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException |
                 JobParametersInvalidException e) {
            e.printStackTrace();
        }
    }

    @Override
    public GenericoDTO obtenerFichaEBIPorCodigoProyecto(BpProyectoInversionDTO peticion) throws SpddExceptions {

        peticion.setTipoOrden("DESC");
        peticion.setColumnaOrdenar(VERSION_CONST);
        peticion.setIdPlanDesarrolloDistrital(null);
        GenericoDTO consultaProyectos = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
        GenericoDTO respuesta = new GenericoDTO();

        if (consultaProyectos.getTotal() > 0) {
            TypeReference<List<BpProyectoInversionDTO>> typeBpProyInvDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            List<BpProyectoInversionDTO> listatypeBpProyInvDTO = objectMapper
                    .convertValue(consultaProyectos.getLstObjectsDTO(), typeBpProyInvDTO);

            if (listatypeBpProyInvDTO.get(0).getActualizado() == 0
                    || ((listatypeBpProyInvDTO.get(0).getActualizado() == 1
                    || listatypeBpProyInvDTO.get(0).getActualizado() == 2)
                    && consultaProyectos.getTotal() == 1)) {

                llenarFichaEBI(respuesta, listatypeBpProyInvDTO.get(0), true);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

            } else if (consultaProyectos.getTotal() > 1) {

                llenarFichaEBI(respuesta, listatypeBpProyInvDTO.get(1), false);
                llenarFichaEBI(respuesta, listatypeBpProyInvDTO.get(0), false);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

            } else {
                // irregularidad en el PI
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBTENER_FICHA_EBI_INCONSISTENCIAS,
                                PaqueteMensajeEnum.MENSAJES, null));
            }

        } else {
            // no existe el PI
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_OBTENER_FICHA_EBI_NO_EXISTE_PI, PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;
    }

    /**
     * Metodo que permite llenar una ficha EBI dependiendo el Proyecto de inversion
     * que llegue
     *
     * @param respuesta              objeto de tipo genericoDTO, en el cual se
     *                               agregara la ficha
     * @param bpProyectoInversionDTO proyecto de inversion a llenar
     * @param isOnly                 variable booleana que permite controlar el caso
     *                               en el que la ficha incial sea igual a la final(
     *                               true: agg dos fichas EBI iguales, false: agrega
     *                               solo una ficha)
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBI(GenericoDTO respuesta, BpProyectoInversionDTO bpProyectoInversionDTO, boolean isOnly)
            throws SpddExceptions {

        ReglaNegocioLsDTO entidadAdscrita = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_ENTIDAD_ADSCRITA);
        EntidadDTO consultarEntidad = sessionFacadeAFS.consultarEntidad(bpProyectoInversionDTO.getCodigoEntidad());
        BpFichaEBIDTO bpFichaEBIDTO = new BpFichaEBIDTO();

        //////////// Agregar Info de la tabla BpProyectoInversion para las secciones
        //////////// 1-4-5-11-13
        llenarFichaEBItablaBpProyectoInversion(bpFichaEBIDTO, bpProyectoInversionDTO);
        // 4 localización
        llenarFichaEBItablaBpProyInvLocalizacion(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // archivo arbol problema
        llenarFichaEBIBpProyInvFileArbol(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        //////////// Agregar Info para
        //////////// la seccion 2
        // nivel 2, que tienen relacion con nivel 1
        if ("AL".equals(bpProyectoInversionDTO.getStringEntidad())) {
            llenarFichaEBItablaBpProyInvAtribPdl(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        } else {
            llenarFichaEBItablaBpProyInvAtribPdd(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        }
        // politica publica
        llenarFichaEBItablaBpProyInvPolitica(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // pot obra
        llenarFichaEBItablaBpProyInvObraPOT(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        /////////// Agregar Info para
        ////////// la seccion 3
        if ("AL".equals(bpProyectoInversionDTO.getArgumentoLsClasificacionEntidad())) {
            // Inicitivas ciudadanas
            llenarFichaEBItablaIniciativasCiudadanas(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        } else {
            // Aportes ciudadanos
            llenarFichaEBItablaBpProyInvAporte(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        }

        ////////// Agregar Info para
        ////////// la seccion 6 CADENA DE VALOR
        // objetivos especificos
        llenarFichaEBItablaBpProyInvEspecif(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        llenarFichaEBIcadenaDeValor(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info de la tabla BpProyInvFinancia y BpProyInvAnualiza para
        ////////// la seccion 7 FUENTES DE FINANCIACION
        llenarFichaEBItablaBpProyInvFinanciaYanualiza(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info para
        ////////// la seccion 8
        // componentes
        llenarFichaEBItablaBpProyInvComponente(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // anios anteriores
        llenarFichaEBItablaInformacionPresupuestal(bpFichaEBIDTO, bpProyectoInversionDTO.getCodigoProyecto());
        // anios posteriores
        llenarFichaEBItablaBpProyInvPosterior(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // vigencias futuras
        llenarFichaEBItablaBpProyInvFutura(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info de la tabla BpProyInvPoblacion para
        ////////// la seccion 9
        llenarFichaEBItablaBpProyInvPoblacion(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info de la tabla GeoLimit para
        ////////// la seccion 10
        llenarFichaEBItablaBpProyInvUbicacion(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info de la tabla BpProyInvFileEstudio para
        ////////// la seccion 12
        llenarFichaEBItablaBpProyInvFileEstudio(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        llenarFichaEBItablaBpProyInvFileFormula(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());


        ////////// Agregar Info para
        ////////// la seccion 14
        // preguntas viablilidad (conceptos de viabilidad)
        if (!consultarEntidad.getIdLsAsociacion().equals(entidadAdscrita.getValor())) {
            llenarFichaEBItablaBpProyInvPreguntaVia(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
            // BpProyInvViablidad asociado al PI
            llenarFichaEBIObjetoBpProyInvViablidad(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        } else {
            llenarFichaEBItablaBpProyInvPreguntaViaCabeza(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
            llenarFichaEBItablaBpProyInvPreguntaViaAdscrita(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        }

        //////////// sección para agregar las fichas EBI a la respuesta
        // se agrega a la respuesta la data
        respuesta.getLstObjectsDTO().add(bpFichaEBIDTO);
        // si isOnly=true se agrega un registro mas en la respuesta, con
        // la misma data ya que EBI inicial = EBI final
        if (isOnly)
            respuesta.getLstObjectsDTO().add(bpFichaEBIDTO);

    }

    /**
     * Metodo que permite llenar Ficha EBI tabla Bp Proy Inv Pregunta Via Adscrita
     *
     * @param bpFichaEBIDTO   objeto de tipo BpFichaEBIDTO que contiene la ficha a llenar
     * @param idProyInversion Long que contiene el id del proyecto inversion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvPreguntaViaAdscrita(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {
        ReglaNegocioLsDTO dirigidoAdscrita = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_ENTIDAD);
        GenericoDTO bpProyInvPreguntaVia = sessionFacadeBP
                .obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(idProyInversion, dirigidoAdscrita.getValor());
        TypeReference<List<BpProyInvPreguntaViaDTO>> typeBBpProyInvPreguntaViaDTO = new TypeReference<List<BpProyInvPreguntaViaDTO>>() {
        };
        List<BpProyInvPreguntaViaDTO> listaBpProyInvPreguntaViaDTO = objectMapper
                .convertValue(bpProyInvPreguntaVia.getLstObjectsDTO(), typeBBpProyInvPreguntaViaDTO);

        bpFichaEBIDTO.setListaBpProyInvPreguntaVia(listaBpProyInvPreguntaViaDTO);

        BpProyInvViabilidadDTO bpProyInvViabilidadDTO = sessionFacadeBP
                .consultarBpProyInvViabilidadPorIdProyInversion(idProyInversion);
        bpFichaEBIDTO.setBpProyInvViabilidad(bpProyInvViabilidadDTO);

    }

    /**
     * Metodo que permite obtener el BpProyInvFileArbol mas actualizado para la
     * ficha EBI
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificador del PI
     * @throws SpddExceptions error
     */
    private void llenarFichaEBIBpProyInvFileArbol(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        bpFichaEBIDTO
                .setBpProyInvFileArbol(sessionFacadeBP.obtenerUltimoArchivoPorIdProyectoInversion(idProyInversion));

    }

    /**
     * Metodo que permite llenar la ficha EBI con la informacion de la localización
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificadore del proyecto de inversión
     * @throws SpddExceptions error
     */
    private void llenarFichaEBItablaBpProyInvLocalizacion(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO bpProyInvLocalizacion = sessionFacadeBP.consultarBpProyInvLocalizacionPorIdProyInv(idProyInversion);

        TypeReference<List<BpProyInvLocalizaDTO>> typeBpProyInvLocalizaDTO = new TypeReference<List<BpProyInvLocalizaDTO>>() {
        };
        List<BpProyInvLocalizaDTO> listaBpProyInvLocalizaDTO = objectMapper
                .convertValue(bpProyInvLocalizacion.getLstObjectsDTO(), typeBpProyInvLocalizaDTO);

        if (!listaBpProyInvLocalizaDTO.isEmpty()) {
            bpFichaEBIDTO.setLocalizacionUniverso("Localidad");
        } else {
            bpFichaEBIDTO.setLocalizacionUniverso("Distrital");
        }

        bpFichaEBIDTO.setListaBpProyInvLocaliza(listaBpProyInvLocalizaDTO);

    }

    /**
     * Metodo que permite llenar la ficha EBI con la información de
     * BpProyInvViablidad asociado al PI
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificador del proyecto de inversión
     * @throws SpddExceptions error
     */
    private void llenarFichaEBIObjetoBpProyInvViablidad(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        BpProyInvViabilidadDTO bpProyInvViabilidadDTO = sessionFacadeBP
                .consultarBpProyInvViabilidadPorIdProyInversion(idProyInversion);
        bpFichaEBIDTO.setBpProyInvViabilidad(bpProyInvViabilidadDTO);
    }

    /**
     * Metodo que permite llenar Ficha EBI tabla Bp Proy Inv Pregunta Via Cabeza
     *
     * @param bpFichaEBIDTO   objeto de tipo BpFichaEBIDTO que contiene la ficha a llenar
     * @param idProyInversion Long que contiene el id del proyecto inversion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvPreguntaViaCabeza(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        ReglaNegocioLsDTO dirigidoCabeza = sessionFacadeAFS
                .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_DIRIGIDO_CABEZA_SECTOR);
        GenericoDTO bpProyInvPreguntaVia = sessionFacadeBP
                .obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(idProyInversion, dirigidoCabeza.getValor());
        TypeReference<List<BpProyInvPreguntaViaDTO>> typeBBpProyInvPreguntaViaDTO = new TypeReference<List<BpProyInvPreguntaViaDTO>>() {
        };
        List<BpProyInvPreguntaViaDTO> listaBpProyInvPreguntaViaDTO = objectMapper
                .convertValue(bpProyInvPreguntaVia.getLstObjectsDTO(), typeBBpProyInvPreguntaViaDTO);

        bpFichaEBIDTO.setListaBpProyInvPreguntaViaCabeza(listaBpProyInvPreguntaViaDTO);

        BpProyInvViabilidadDTO bpProyInvViabilidadDTO = sessionFacadeBP
                .obtenerBpProyInvViabilidadDTOPorIdProyCabeza(idProyInversion);
        bpFichaEBIDTO.setBpProyInvViabilidadCabeza(bpProyInvViabilidadDTO);
    }

    /**
     * Metodo que permite llenar la seccion de la ficha EBI de las preguntas de
     * viabilidad
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificador del proyecto de inversión
     * @throws SpddExceptions error
     */
    private void llenarFichaEBItablaBpProyInvPreguntaVia(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        GenericoDTO bpProyInvPreguntaVia = sessionFacadeBP
                .consultarTodosBpProyInvPreguntaViaPorIdProyInversion(idProyInversion);

        TypeReference<List<BpProyInvPreguntaViaDTO>> typeBBpProyInvPreguntaViaDTO = new TypeReference<List<BpProyInvPreguntaViaDTO>>() {
        };
        List<BpProyInvPreguntaViaDTO> listaBpProyInvPreguntaViaDTO = objectMapper
                .convertValue(bpProyInvPreguntaVia.getLstObjectsDTO(), typeBBpProyInvPreguntaViaDTO);

        bpFichaEBIDTO.setListaBpProyInvPreguntaVia(listaBpProyInvPreguntaViaDTO);

    }

    /**
     * Metodo que permite llenar la seccion de ficha EBI de iniciativas ciudadanas
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificador del proyecto de inversion asociado
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaIniciativasCiudadanas(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        GenericoDTO bpIniciativaCiudadana = sessionFacadeBP
                .consultarTodosBpIniciativaCiudadanaRelacionadasConProyectoInversion(idProyInversion);

        TypeReference<List<BpIniciativaCiudadanaDTO>> typeBpIniciativaCiudadanaDTO = new TypeReference<List<BpIniciativaCiudadanaDTO>>() {
        };
        List<BpIniciativaCiudadanaDTO> listaBpIniciativaCiudadanaDTO = objectMapper
                .convertValue(bpIniciativaCiudadana.getLstObjectsDTO(), typeBpIniciativaCiudadanaDTO);

        bpFichaEBIDTO.setListaBpIniciativaCiudadana(listaBpIniciativaCiudadanaDTO);
    }

    /**
     * Metodo que permite llenar la seccion de ficha EBI de participación ciudadana,
     * en el caso de que no sea AL
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificador del proyecto de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvAporte(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        BpProyInvAporteDTO bpProyInvAporteDTO = new BpProyInvAporteDTO();
        bpProyInvAporteDTO.setIdProyInversion(idProyInversion);

        GenericoDTO bpProyInvAporteAux = sessionFacadeBP
                .consultarTodosBpProyInvAportePorIdProyInversionPaginado(bpProyInvAporteDTO);

        TypeReference<List<BpProyInvAporteDTO>> typeBpProyInvAporteDTO = new TypeReference<List<BpProyInvAporteDTO>>() {
        };
        List<BpProyInvAporteDTO> listaBpProyInvAporteDTO = objectMapper
                .convertValue(bpProyInvAporteAux.getLstObjectsDTO(), typeBpProyInvAporteDTO);

        bpFichaEBIDTO.setListaBpProyInvAporte(listaBpProyInvAporteDTO);
    }

    /**
     * Metodo que permite llenar la sección de ficha EBI para la seccion cadena de
     * valor dentro de cadena de vaor
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificador del proyecto de inversion
     * @throws SpddExceptions error
     */
    private void llenarFichaEBIcadenaDeValor(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion) throws SpddExceptions {

        // obtener objetivos especificos
        GenericoDTO bpProyInvEspecifAux = sessionFacadeBP
                .consultarTodosBpProyInvEspecifPorIdProyInversion(idProyInversion);

        TypeReference<List<BpProyInvEspecifDTO>> typeBpProyInvEspecifDTO = new TypeReference<List<BpProyInvEspecifDTO>>() {
        };
        List<BpProyInvEspecifDTO> listaPddMetaProductoDTO = objectMapper
                .convertValue(bpProyInvEspecifAux.getLstObjectsDTO(), typeBpProyInvEspecifDTO);

        GenericoDTO bpProyInvMetaPlanAux;
        // recorrer todos los especificos para asociarle metaplan
        List<PddMetaProductoDTO> listPddMetaProductoDTO = new ArrayList<>();
        for (BpProyInvEspecifDTO especifico : listaPddMetaProductoDTO) {
            // obtener metaplanes por objetivos
            bpProyInvMetaPlanAux = consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(especifico.getIdProyObjEspecif());

            TypeReference<List<BpProyInvMetaPlanDTO>> typeBpProyInvMetaPlanDTO = new TypeReference<List<BpProyInvMetaPlanDTO>>() {
            };
            List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = objectMapper
                    .convertValue(bpProyInvMetaPlanAux.getLstObjectsDTO(), typeBpProyInvMetaPlanDTO);

            GenericoDTO bpProyInvProductoAux;
            // recorer todos los meta plan para agregarle productos
            for (BpProyInvMetaPlanDTO metaPlan : listaBpProyInvMetaPlanDTO) {
                PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(metaPlan.getIdMetaProducto());
                if (!listPddMetaProductoDTO.contains(metaProductoDTO)) {
                    listPddMetaProductoDTO.add(metaProductoDTO);
                }
                // obtener productos asociados a un metaplan
                bpProyInvProductoAux = sessionFacadeBP
                        .consultarTodosBpProyInvProductoPorIdProyMetaPlan(metaPlan.getIdProyMetaPlan());
                TypeReference<List<BpProyInvProductoDTO>> typeBpProyInvProductoDTO = new TypeReference<List<BpProyInvProductoDTO>>() {
                };
                List<BpProyInvProductoDTO> listaBpProyInvProductoDTO = objectMapper
                        .convertValue(bpProyInvProductoAux.getLstObjectsDTO(), typeBpProyInvProductoDTO);

                GenericoDTO bpProyInvActividadAux;
                // recorrer todos los productos para agregarle todas las actividades
                for (BpProyInvProductoDTO producto : listaBpProyInvProductoDTO) {

                    // obtengo las actividades asociadas al producto
                    bpProyInvActividadAux = sessionFacadeBP
                            .consultarTodosBpProyInvActividadPorIdProducto(producto.getIdProducto(), null);

                    TypeReference<List<BpProyInvActividadDTO>> typeBpProyInvActividadDTO = new TypeReference<List<BpProyInvActividadDTO>>() {
                    };
                    List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper
                            .convertValue(bpProyInvActividadAux.getLstObjectsDTO(), typeBpProyInvActividadDTO);

                    // asociar lista de actividades a productos
                    producto.setListaBpProyInvActividad(listaBpProyInvActividadDTO);

                    // asocio el producto al metaplan
                    metaPlan.getListaBpProyInvProducto().add(producto);
                }

                setIdsYStringsBpProyInvMpInd(metaPlan);

                // asocio el metaPlan al especifico
                especifico.getListaBpProyInvMetaPlanAsociados().add(metaPlan);
            }

        }

        bpFichaEBIDTO.setListaPddMetaProductoDTOMetasPDDvigente(listPddMetaProductoDTO);
        // añadir lista especifico a la ficha EBI
        bpFichaEBIDTO.setListaBpProyInvEspecifCadenaValor(listaPddMetaProductoDTO);

    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada con la tabla
     * BpProyInvEspecif hace referencia a objetivos especificos
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificador del proyecto de inversión
     * @throws SpddExceptions error
     */
    private void llenarFichaEBItablaBpProyInvEspecif(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        GenericoDTO bpBpProyInvEspecifAux = sessionFacadeBP
                .consultarTodosBpProyInvEspecifPorIdProyInversion(idProyInversion);

        TypeReference<List<BpProyInvEspecifDTO>> typeBpProyInvEspecifDTO = new TypeReference<List<BpProyInvEspecifDTO>>() {
        };
        List<BpProyInvEspecifDTO> listaBpProyInvEspecifDTO = objectMapper
                .convertValue(bpBpProyInvEspecifAux.getLstObjectsDTO(), typeBpProyInvEspecifDTO);

        bpFichaEBIDTO.setListabpProyInvEspecif(listaBpProyInvEspecifDTO);

    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada con la tabla
     * BpProyInvObraPot
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la información
     * @param idProyInversion identificador del proyecto de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvObraPOT(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {
        GenericoDTO bpProyInvObrasPotAux = sessionFacadeBP
                .consultarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);

        TypeReference<List<BpProyInvObraPotDTO>> typeBpProyInvObraPotDTO = new TypeReference<List<BpProyInvObraPotDTO>>() {
        };
        List<BpProyInvObraPotDTO> listaBpProyInvObraPotDTO = objectMapper
                .convertValue(bpProyInvObrasPotAux.getLstObjectsDTO(), typeBpProyInvObraPotDTO);

        bpFichaEBIDTO.setListaBpProyInvObraPot(listaBpProyInvObraPotDTO);
    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada con la tabla
     * BpProyInvPolitica
     *
     * @param bpFichaEBIDTO   objeto donde se almacenara la informacíon
     * @param idProyInversion identidficador del proyecto de inversión asociado
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvPolitica(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        BpProyInvPoliticaDTO bpProyInvPoliticaDTO = new BpProyInvPoliticaDTO();
        bpProyInvPoliticaDTO.setIdProyInversion(idProyInversion);
        bpProyInvPoliticaDTO.setColumnaOrdenar("idPolPub");
        bpProyInvPoliticaDTO.setTipoOrden("asc");

        GenericoDTO bpProyInvPoliticaAux = sessionFacadeBP
                .consultarTodosBpProyInvPoliticaFiltrado(bpProyInvPoliticaDTO);

        TypeReference<List<BpProyInvPoliticaDTO>> typeBpProyInvPoliticaDTO = new TypeReference<List<BpProyInvPoliticaDTO>>() {
        };
        List<BpProyInvPoliticaDTO> listaBpProyInvPoliticalDTO = objectMapper
                .convertValue(bpProyInvPoliticaAux.getLstObjectsDTO(), typeBpProyInvPoliticaDTO);

        bpFichaEBIDTO.setListaBpProyInvPolitica(listaBpProyInvPoliticalDTO);
    }

    /**
     * Metodo que permite llenar la ficha EBI con info relacionada en la tabla
     * BpProyInvAtribPdl, que hace referencia a los nivel 2 que tienen relación con
     * los programas
     *
     * @param bpFichaEBIDTO   objeto donde se almacenara la información
     * @param idProyInversion proyecto de inversion asociado
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvAtribPdl(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        GenericoDTO bpProyInvAtribPdlAux = sessionFacadeBP
                .consultarTodosBpProyInvAtribPdlPorIdProyInversion(idProyInversion);

        TypeReference<List<BpProyInvAtribPdlDTO>> typeBpProyInvAtribPdlDTO = new TypeReference<List<BpProyInvAtribPdlDTO>>() {
        };
        List<BpProyInvAtribPdlDTO> listatypeBpProyInvAtribPdlDTO = objectMapper
                .convertValue(bpProyInvAtribPdlAux.getLstObjectsDTO(), typeBpProyInvAtribPdlDTO);

        if (listatypeBpProyInvAtribPdlDTO != null) {
            bpFichaEBIDTO.setListaBpProyInvAtribPDL(listatypeBpProyInvAtribPdlDTO);
        } else {
            bpFichaEBIDTO.setListaBpProyInvAtribPDL(new ArrayList<>());
        }
    }

    /**
     * Metodo que permite llenar la ficha EBI con info relacionada en la tabla
     * BpProyInvAtribPdd
     *
     * @param bpFichaEBIDTO   objeto donde se almacenara la información
     * @param idProyInversion identificador del proyecto de inversion asociado
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvAtribPdd(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        GenericoDTO bpProyInvAtribPddAux = sessionFacadeBP
                .consultarTodosBpProyInvAtribPddPorIdProyInversion(idProyInversion);

        TypeReference<List<BpProyInvAtribPddDTO>> typeBpProyInvAtribPddDTO = new TypeReference<List<BpProyInvAtribPddDTO>>() {
        };
        List<BpProyInvAtribPddDTO> listatypeBpProyInvAtribPddDTO = objectMapper
                .convertValue(bpProyInvAtribPddAux.getLstObjectsDTO(), typeBpProyInvAtribPddDTO);

        bpFichaEBIDTO.setListaBpProyInvAtribPDD(listatypeBpProyInvAtribPddDTO);
    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * BpProyInvFileEstudio, que hace referencia a los estudios de respaldo
     *
     * @param bpFichaEBIDTO   objero donde se almacenara la información
     * @param idProyInversion identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvFileEstudio(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        BpProyInvFileEstudioDTO bpProyInvFileEstudioDTOAux = new BpProyInvFileEstudioDTO();
        bpProyInvFileEstudioDTOAux.setIdProyInversion(idProyInversion);
        bpProyInvFileEstudioDTOAux.setColumnaOrdenar("nombreArchivo");
        bpProyInvFileEstudioDTOAux.setTipoOrden("asc");

        GenericoDTO bpProyInvFileEstudio = sessionFacadeBP
                .consultarTodosProyInvFileEstudioPorIdProyInv(bpProyInvFileEstudioDTOAux);

        TypeReference<List<BpProyInvFileEstudioDTO>> typeBpProyInvFileEstudioDTO = new TypeReference<List<BpProyInvFileEstudioDTO>>() {
        };
        List<BpProyInvFileEstudioDTO> listatypeBProyInvFileEstudioTO = objectMapper
                .convertValue(bpProyInvFileEstudio.getLstObjectsDTO(), typeBpProyInvFileEstudioDTO);

        bpFichaEBIDTO.setListaBpProyInvFileEstudio(listatypeBProyInvFileEstudioTO);

    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * BpProyInvFileFormula, que hace referencia a la formulación del proyecto
     *
     * @param bpFichaEBIDTO   objero donde se almacenara la información
     * @param idProyInversion identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvFileFormula(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        BpProyInvFileFormulaDTO bpProyInvFileFormula = sessionFacadeBP
                .obtenerBpProyectoInversionPorIdProyInv(idProyInversion);

        bpFichaEBIDTO.setBpProyInvFileFormula(bpProyInvFileFormula);
    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * BpProyInvPoblacionDTO que hace referencia a los grupos etarios
     *
     * @param bpFichaEBIDTO   objeto donde se almacenara la información
     * @param idProyInversion identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvPoblacion(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        BpProyInvPoblacionDTO bpProyInvPoblacionDTOAux = new BpProyInvPoblacionDTO();
        bpProyInvPoblacionDTOAux.setIdProyInversion(idProyInversion);

        GenericoDTO bpProyInvPoblaciones = sessionFacadeBP.consultarGruposEtarios(bpProyInvPoblacionDTOAux);

        TypeReference<List<BpProyInvPoblacionDTO>> typeBpProyInvPoblacionDTO = new TypeReference<List<BpProyInvPoblacionDTO>>() {
        };
        List<BpProyInvPoblacionDTO> listatypeProyInvPoblacionDTO = objectMapper
                .convertValue(bpProyInvPoblaciones.getLstObjectsDTO(), typeBpProyInvPoblacionDTO);

        bpFichaEBIDTO.setListaBpProyInvPoblacio(listatypeProyInvPoblacionDTO);
    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * BpProyInvPoblacionDTO que hace referencia a los grupos etarios
     *
     * @param bpFichaEBIDTO   objeto donde se almacenara la información
     * @param idProyInversion identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvUbicacion(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        List<BpUbicacionHisDTO> listaHistoricosUbicaciones = sessionFacadeBP.obtenerHistoricoUbicacionesPorIdProyInversion(idProyInversion);

        if (listaHistoricosUbicaciones.isEmpty()) {

            GeoLimitTxDTO geoLimitTxDTO = new GeoLimitTxDTO();
            geoLimitTxDTO.setIdProyInversion(idProyInversion);

            GenericoDTO bpProyInvUbicaciones = sessionFacadeBP.consultarUbicacionesInversionPorIdProyectoInversion(geoLimitTxDTO);

            TypeReference<List<GeoLimitDTO>> typeGeoLimitDTO = new TypeReference<List<GeoLimitDTO>>() {
            };
            List<GeoLimitDTO> listatypeProyInvPoblacionDTO = objectMapper
                    .convertValue(bpProyInvUbicaciones.getLstObjectsDTO(), typeGeoLimitDTO);

            bpFichaEBIDTO.setListaGeoLimit(listatypeProyInvPoblacionDTO);
        } else {
            List<GeoLimitDTO> lista = new ArrayList<>();
            for (BpUbicacionHisDTO ubicacionHisDTO : listaHistoricosUbicaciones) {
                GeoLimitDTO obj = new GeoLimitDTO();
                obj.setNivelGeografico(ubicacionHisDTO.getNivelGeografico());
                obj.setIdGeoLimit(ubicacionHisDTO.getIdUbiHis());
                obj.setNombre(ubicacionHisDTO.getNombre());
                lista.add(obj);
            }
            bpFichaEBIDTO.setListaGeoLimit(lista);
        }
    }

    /**
     * Metodo que permite llenar la ficha EBI con lainfo relacionada en la tabla
     * BpProyInvFinancia que hace referencia a las vigencias futuras
     *
     * @param bpFichaEBIDTO   objeto donde de almacenara la informacion
     * @param idProyInversion identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvFutura(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        BpProyInvFuturaDTO bpProyInvFuturaDTO = new BpProyInvFuturaDTO();
        bpProyInvFuturaDTO.setIdProyInversion(idProyInversion);

        GenericoDTO bpProyInvFuturas = sessionFacadeBP
                .consultarTodosBpProyInvFuturaAsociadosAProyectoInversion(bpProyInvFuturaDTO);

        TypeReference<List<BpProyInvFuturaDTO>> typeBpProyInvFuturaDTO = new TypeReference<List<BpProyInvFuturaDTO>>() {
        };
        List<BpProyInvFuturaDTO> listatypeBpProyInvFuturaDTO = objectMapper
                .convertValue(bpProyInvFuturas.getLstObjectsDTO(), typeBpProyInvFuturaDTO);

        bpFichaEBIDTO.setListaBpProyInvFutura(listatypeBpProyInvFuturaDTO);
    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * BpProyInvPosterior que se refuere a los años posteriores
     *
     * @param bpFichaEBIDTO   objeto donde se almacenara la información
     * @param idProyInversion identificador del proyecto de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvPosterior(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {

        BpProyInvPosteriorDTO bpPosteriorDTOAux = new BpProyInvPosteriorDTO();

        bpPosteriorDTOAux.setIdProyInversion(idProyInversion);
        GenericoDTO aniosPosteriores = sessionFacadeBP
                .consultarTodosBpProyInvPosteriorAsociadosAProyectoInversion(bpPosteriorDTOAux);

        TypeReference<List<BpProyInvPosteriorDTO>> typeBpProyInvPosteriorDTO = new TypeReference<List<BpProyInvPosteriorDTO>>() {
        };
        List<BpProyInvPosteriorDTO> listatypeBpProyInvPosteriorDTO = objectMapper
                .convertValue(aniosPosteriores.getLstObjectsDTO(), typeBpProyInvPosteriorDTO);

        bpFichaEBIDTO.setListaBpProyInvPosterior(listatypeBpProyInvPosteriorDTO);

    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * InformacionPresupuestal que se refiere a los años anteriores
     *
     * @param bpFichaEBIDTO  objeto donde se almacenará la informacion
     * @param codigoProyecto identificador del proyecto de inversión
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaInformacionPresupuestal(BpFichaEBIDTO bpFichaEBIDTO, Long codigoProyecto)
            throws SpddExceptions {

        GenericoDTO informacionPresupuestal = obtenerTodosInformacionPresupuestalPorCodigoBpProyectoInversion(
                codigoProyecto);

        TypeReference<List<InformacionPresupuestalDTO>> typeInformacionPresupuestalDTO = new TypeReference<List<InformacionPresupuestalDTO>>() {
        };
        List<InformacionPresupuestalDTO> listatypeInformacionPresupuestalDTO = objectMapper
                .convertValue(informacionPresupuestal.getLstObjectsDTO(), typeInformacionPresupuestalDTO);

        bpFichaEBIDTO.setListInformacionPresupuestal(listatypeInformacionPresupuestalDTO);
    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * BpProyInvComponenteDTO
     *
     * @param bpFichaEBIDTO   objeto donde se almacenará la informacion
     * @param idProyInversion identificador del proyecto de inversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvComponente(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {
        BpProyInvComponenteDTO bpProyInvComponenteDTOAux = new BpProyInvComponenteDTO();
        bpProyInvComponenteDTOAux.setIdProyInversion(idProyInversion);

        GenericoDTO componentesDeInv = consultarTodosBpProyInvComponenteAsociadosAProyectoInversion(
                bpProyInvComponenteDTOAux);

        TypeReference<List<BpProyInvComponenteDTO>> typeBpProyInvCompoenteDTO = new TypeReference<List<BpProyInvComponenteDTO>>() {
        };
        List<BpProyInvComponenteDTO> listatypeBpProyInvDTO = objectMapper
                .convertValue(componentesDeInv.getLstObjectsDTO(), typeBpProyInvCompoenteDTO);

        bpFichaEBIDTO.setListBpProyInvComponente(listatypeBpProyInvDTO);

    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * BpProyInvFinancia y Anualiza
     *
     * @param bpFichaEBIDTO objeto donde se almacena la información
     * @param idProyInv     identificador del proyecto de inversíon
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyInvFinanciaYanualiza(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInv)
            throws SpddExceptions {

        BpProyInvFinanciaDTO bpProyInvFinanciaDTOAux = new BpProyInvFinanciaDTO();
        bpProyInvFinanciaDTOAux.setIdProyInversion(idProyInv);

        GenericoDTO fuentesDeFinanciacion = consultarTodosProyInvFianciaPorIdProyInversionPaginado(
                bpProyInvFinanciaDTOAux);

        TypeReference<List<BpProyInvFinanciaDTO>> typeBpProyInvFinanciaDTO = new TypeReference<List<BpProyInvFinanciaDTO>>() {
        };
        List<BpProyInvFinanciaDTO> listatypeBpProyInvDTO = objectMapper
                .convertValue(fuentesDeFinanciacion.getLstObjectsDTO(), typeBpProyInvFinanciaDTO);

        bpFichaEBIDTO.setListBpProyInvFinancia(listatypeBpProyInvDTO);

    }

    /**
     * Metodo que permite llenar la ficha EBI con la info relacionada en la tabla
     * BpProyecto de inversion
     *
     * @param bpFichaEBIDTO          objeto donde se almacenara la información
     * @param bpProyectoInversionDTO proyecto de inversión asociado
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarFichaEBItablaBpProyectoInversion(BpFichaEBIDTO bpFichaEBIDTO,
                                                        BpProyectoInversionDTO bpProyectoInversionDTO) throws SpddExceptions {

        bpFichaEBIDTO.setIdProyInversion(bpProyectoInversionDTO.getIdProyInversion());
        bpFichaEBIDTO.setCodigoProyecto(bpProyectoInversionDTO.getCodigoProyecto());
        bpFichaEBIDTO.setNombreProyecto(bpProyectoInversionDTO.getNombreProyecto());
        bpFichaEBIDTO.setCodigoBpin(bpProyectoInversionDTO.getCodigoBpin());
        bpFichaEBIDTO.setCodigoEntidad(bpProyectoInversionDTO.getCodigoEntidad());
        bpFichaEBIDTO.setIdLsClasificacionEntidad(bpProyectoInversionDTO.getIdLsClasificacionEntidad());
        bpFichaEBIDTO.setStringEntidad(bpProyectoInversionDTO.getStringEntidad());
        bpFichaEBIDTO.setArgumentoLsClasificacionEntidad(bpProyectoInversionDTO.getArgumentoLsClasificacionEntidad());
        bpFichaEBIDTO.setIdBancoProyecto(bpProyectoInversionDTO.getIdBancoProyecto());
        bpFichaEBIDTO.setStringBancoProyecto(bpProyectoInversionDTO.getStringBancoProyecto());
        bpFichaEBIDTO.setNombreBpin(bpProyectoInversionDTO.getNombreBpin());
        bpFichaEBIDTO.setIdLsEtapa(bpProyectoInversionDTO.getIdLsEtapa());
        bpFichaEBIDTO.setStringLsEtapa(bpProyectoInversionDTO.getStringLsEtapa());
        bpFichaEBIDTO.setNombrePoai(bpProyectoInversionDTO.getNombrePoai());
        bpFichaEBIDTO.setIdPlanDesarrolloDistrital(bpProyectoInversionDTO.getIdPlanDesarrolloDistrital());
        bpFichaEBIDTO.setStringPlanDesarrolloDistrital(bpProyectoInversionDTO.getStringPlanDesarrolloDistrital());
        bpFichaEBIDTO.setIdLsSectorAl(bpProyectoInversionDTO.getIdLsSectorAl());
        bpFichaEBIDTO.setStringLsSectorAl(bpProyectoInversionDTO.getStringLsSectorAl());
        bpFichaEBIDTO.setAntecedente(bpProyectoInversionDTO.getAntecedente());
        bpFichaEBIDTO.setSituacion(bpProyectoInversionDTO.getSituacion());
        bpFichaEBIDTO.setCuantificacion(bpProyectoInversionDTO.getCuantificacion());
        bpFichaEBIDTO.setIdLsUnidad(bpProyectoInversionDTO.getIdLsUnidad());
        bpFichaEBIDTO.setStringLsUnidad(bpProyectoInversionDTO.getStringLsUnidad());
        bpFichaEBIDTO.setDescripcion(bpProyectoInversionDTO.getDescripcion());
        bpFichaEBIDTO.setObjetivo(bpProyectoInversionDTO.getObjetivo());
        bpFichaEBIDTO.setObservacion(bpProyectoInversionDTO.getObservacion());
        bpFichaEBIDTO.setNombreGerente(bpProyectoInversionDTO.getNombreGerente());
        bpFichaEBIDTO.setCorreo(bpProyectoInversionDTO.getCorreo());
        bpFichaEBIDTO.setTelefono(bpProyectoInversionDTO.getTelefono());
        bpFichaEBIDTO.setCargo(bpProyectoInversionDTO.getCargo());
        bpFichaEBIDTO.setArea(bpProyectoInversionDTO.getArea());
        bpFichaEBIDTO.setFechaResponsable(bpProyectoInversionDTO.getFechaResponsable());
        bpFichaEBIDTO.setObseracionReg(bpProyectoInversionDTO.getObseracionReg());
        bpFichaEBIDTO.setVersion(bpProyectoInversionDTO.getVersion());
        bpFichaEBIDTO.setAporteCiudadano(bpProyectoInversionDTO.getAporteCiudadano());
        bpFichaEBIDTO.setBloqueo(bpProyectoInversionDTO.getBloqueo());
        bpFichaEBIDTO.setIdLsEstado(bpProyectoInversionDTO.getIdLsEstado());
        bpFichaEBIDTO.setStringLsEstado(bpProyectoInversionDTO.getStringLsEstado());
        bpFichaEBIDTO.setArgEstadoProy(bpProyectoInversionDTO.getArgEstadoProy());
        bpFichaEBIDTO.setFechaEstado(bpProyectoInversionDTO.getFechaEstado());
        bpFichaEBIDTO.setFechaVersion(bpProyectoInversionDTO.getFechaVersion());
        bpFichaEBIDTO.setIdArchUcm(bpProyectoInversionDTO.getIdArchUcm());
        bpFichaEBIDTO.setPeso(bpProyectoInversionDTO.getPeso());
        bpFichaEBIDTO.setEnfoqueGenero(bpProyectoInversionDTO.getEnfoqueGenero());
        bpFichaEBIDTO.setIdPlanLocal(bpProyectoInversionDTO.getIdPlanLocal());
        bpFichaEBIDTO.setStringPlanLocal(bpProyectoInversionDTO.getStringPlanLocal());
        bpFichaEBIDTO.setVigenciasFuturas(bpProyectoInversionDTO.getVigenciasFuturas());
        bpFichaEBIDTO.setActualizado(bpProyectoInversionDTO.getActualizado());
        bpFichaEBIDTO.setPestana(bpProyectoInversionDTO.getPestana());
        bpFichaEBIDTO.setUsuarioInscripcion(bpProyectoInversionDTO.getUsuarioInscripcion());
        bpFichaEBIDTO.setNombreEntidad(bpProyectoInversionDTO.getNombreEntidad());
        bpFichaEBIDTO.setStringstipoProy(bpProyectoInversionDTO.getStringstipoProy());
        bpFichaEBIDTO.setDescripcionUniverso(bpProyectoInversionDTO.getDescripcionUniverso());

        // Concateno los tipos del proyecto
        String[] idsYStringYArgumentosTiposProyectos = getStringTiposProyectoInversion(
                bpProyectoInversionDTO.getIdProyInversion());
        String idstiposProyectos = idsYStringYArgumentosTiposProyectos[0];
        String stringstiposProyectos = idsYStringYArgumentosTiposProyectos[1];
        String argumentosTiposProyectos = idsYStringYArgumentosTiposProyectos[2];
        bpFichaEBIDTO.setIdsTipoProy(idstiposProyectos);
        bpFichaEBIDTO.setStringstipoProy(stringstiposProyectos);
        bpFichaEBIDTO.setArgumentosTipoProy(argumentosTiposProyectos);

        // Concateno las upl del proyecto
        String[] idsYStringYArgumentosUpl = getStringUplsProyectoInversion(
                bpProyectoInversionDTO.getIdProyInversion());
        String idsUplsProyectos = idsYStringYArgumentosUpl[0];
        String stringsUplsProyectos = idsYStringYArgumentosUpl[1];
        String argumentosUplsProyectos = idsYStringYArgumentosUpl[2];
        bpFichaEBIDTO.setIdsUpl(idsUplsProyectos);
        bpFichaEBIDTO.setStringsUpl(stringsUplsProyectos);
        bpFichaEBIDTO.setArgumentosUpl(argumentosUplsProyectos);

        // datos de la entidad
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        sector.agregarToken(token.substring(6));
        entidad.agregarToken(token.substring(6));

        RespuestaApiDTO<EntidadSeguridadDTO> entidadConsultada = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                        + bpProyectoInversionDTO.getCodigoEntidad(),
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        RespuestaApiDTO<SectorSeguridadDTO> sectorConsultado = sector.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                        + entidadConsultada.getObjetos().get(0).getCodigoSector(),
                new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                });

        bpFichaEBIDTO.setStringSector(sectorConsultado.getObjetos().get(0).getDescripcion());
        bpFichaEBIDTO.setNombreEntidad(entidadConsultada.getObjetos().get(0).getNombre());

    }

    @Override
    public BpProyectoInversionDTO consultarBpProyectoInversionParaInformacionPresupuestal(
            InformacionPresupuestalDTO peticion) throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();

        if (peticion.getCodigoDistrital() != null && peticion.getCodigoProyecto() != null
                && peticion.getIdPlanDesarrollo() != null) {
            ReglaNegocioLsDTO reglaLsProyInvRegistrado = sessionFacadeAFS
                    .consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);

            BpProyectoInversionDTO bpProyectoInversionDTOPeticion = new BpProyectoInversionDTO();
            bpProyectoInversionDTOPeticion.setCodigoEntidad(peticion.getCodigoDistrital());
            bpProyectoInversionDTOPeticion.setCodigoProyecto(peticion.getCodigoProyecto());
            bpProyectoInversionDTOPeticion.setIdPlanDesarrolloDistrital(peticion.getIdPlanDesarrollo());
            bpProyectoInversionDTOPeticion.setIdLsEstado(reglaLsProyInvRegistrado.getValor());
            bpProyectoInversionDTOPeticion.setActualizado(0L);
            bpProyectoInversionDTOPeticion.setColumnaOrdenar(VERSION_CONST);
            bpProyectoInversionDTOPeticion.setTipoOrden("desc");
            GenericoDTO respuestaProyectos = sessionFacadeBP
                    .consultarBpProyectoInversionPorFiltro(bpProyectoInversionDTOPeticion);

            if (!respuestaProyectos.getLstObjectsDTO().isEmpty()) {
                TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
                };
                List<BpProyectoInversionDTO> listaBpProyectoInversionDTO = objectMapper
                        .convertValue(respuestaProyectos.getLstObjectsDTO(), typeBpProyectoInversionDTO);
                respuesta = listaBpProyectoInversionDTO.get(0);

                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_OBTENER_BP_PROYECTO_INVERSION_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_OBTENER_BP_PROYECTO_INVERSION_INCORRECTO, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_ERROR_OBLIGATORIEDAD, PaqueteMensajeEnum.ERRORES, respuesta.getLenguaje(),
                    null);
        }

        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionVersionesAprobadas(BpProyectoInversionDTO peticion)
            throws SpddExceptions {
        peticion.setActualizado(0L);
        peticion.setColumnaOrdenar(VERSION_CONST);
        peticion.setTipoOrden("desc");
        GenericoDTO respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
        respuesta = filtrarProyectosInversionUltimaVersionAprobada(respuesta);
        setSectorABpProyectoInversion(respuesta);

        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(String nombreUsuario) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyectosInversionDisponiblesParaAsociarAUsuario(nombreUsuario);
        respuesta = filtrarProyectosInversionUltimaVersionAprobada2(respuesta);
        setSectorABpProyectoInversion(respuesta);

        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_CORRECTO, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public BpProyInvFileRespDTO consultarBpProyInvFileRespPorId(Long idViabResp) throws SpddExceptions {
        BpProyInvFileRespDTO respuesta = sessionFacadeBP.consultarBpProyInvFileRespPorId(idViabResp);
        if (respuesta.getIdViabResp() != null) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        }
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosBpProyectoInversionPorActualizado(String codigoEntidad) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.consultarTodosBpProyectoInversionPorActualizado(codigoEntidad);
        setSectorABpProyectoInversion(respuesta);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_POR_ACTUALIZADO_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarBpProyectosInversionDeAcuerdoAGestionDeProyectos(UsuarioEntidadDTO peticion)
            throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyectoInversionDTO> listaFinal = new ArrayList<>();
        EntidadDTO consultarEntidad = sessionFacadeAFS.consultarEntidad(peticion.getCodigoEntidad());

        if (consultarEntidad.getGestionProyectos() == 0) {
            BpProyectoInversionDTO peticionAux = new BpProyectoInversionDTO();
            peticionAux.setColumnaOrdenar("codigo");
            peticionAux.setTipoOrden("ASC");
            peticionAux.setCodigoEntidad(peticion.getCodigoEntidad());
            peticionAux.setArgEstadoProy(
                    String.format("%s%s%s", NHSPDDConstantes.ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_REGISTRADO,
                            NHSPDDConstantes.CARACTER_PUNTOYCOMA,
                            NHSPDDConstantes.ARGUMENTO_LS_BP_PROYECTO_INV_ESTADO_INSCRITO));
            peticionAux.setActualizado(0L);
            respuesta = consultarProyectoInversionTodos(peticionAux);

        } else {
            List<ProyectosInversionUsuarioDTO> pIU = sessionFacadeAFS
                    .obtenerProyectosInversionUsuarioPorUsuarioYEntidad(peticion.getCodigoUsuario(),
                            peticion.getCodigoEntidad());
            if (!pIU.isEmpty()) {
                for (ProyectosInversionUsuarioDTO lista : pIU) {

                    BpProyectoInversionDTO pIA = sessionFacadeBP.consultarProyInvPorId(lista.getIdProyectoInversion());
                    if (pIA.getIdProyInversion() != null) {
                        listaFinal.add(pIA);
                    }
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_DE_ACUERDO_A_GESTION_DE_PROYECTOS_INCORRECTO,
                        PaqueteMensajeEnum.MENSAJES, null));
            }
            Collections.sort(listaFinal, Comparator.comparing(BpProyectoInversionDTO::getCodigo));
            respuesta.setLstObjectsDTO(new ArrayList<>(listaFinal));
        }
        if (!respuesta.getLstObjectsDTO().isEmpty()) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_BP_PROYECTO_INVERSION_DE_ACUERDO_A_GESTION_DE_PROYECTOS_CORRECTO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public EntidadSeguridadDTO obtenerEntidadPorProyectoDeInversion(Long idProyInv) throws SpddExceptions {
        EntidadSeguridadDTO respuesta = new EntidadSeguridadDTO();
        BpProyectoInversionDTO existenciabpProyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInv);

        SimpleDateFormat formatter = new SimpleDateFormat("dd-MM-yyyy");

        if (existenciabpProyectoInversionDTO.getIdProyInversion() != null
                && existenciabpProyectoInversionDTO.getCodigoEntidad() != null) {

            EntidadSeguridadDTO auxEntidad = obtenerDominioCorreoDeEntidadPorId(
                    existenciabpProyectoInversionDTO.getCodigoEntidad());

            if (auxEntidad.getCodigoEntidad() != null) {

                respuesta = auxEntidad;
                respuesta.setFechaActual(formatter.format(new Date()));

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.CORE_CONTROLLER_BPPROYINV_CONSULTAR_ENTIDAD_POR_ID_PROY_INV_CORRECTO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

            } else {

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

            }
        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PROY_INV_SELECCIONADO_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));

        }

        return respuesta;
    }

    /**
     * Metodo que permite obtener una en entidad entidad por ID
     *
     * @param idEntidad identificador de la entidad a consultar
     * @return la entidad solicitada
     */
    private EntidadSeguridadDTO obtenerDominioCorreoDeEntidadPorId(String idEntidad) {

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + idEntidad,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

        EntidadSeguridadDTO axEntidadSeguridadDTO = entidades.getObjetos().get(0);

        return axEntidadSeguridadDTO != null ? axEntidadSeguridadDTO : new EntidadSeguridadDTO();

    }

    /**
     * Metodo que permite realizar Versionamiento De Bp Proyecto Inversion
     *
     * @param idProyInversion Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
     * @return objeto de tipo BpProyectoInversionDTO que contiene el versionamiento
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyectoInversionDTO realizarVersionamientoDeBpProyectoInversion(Long idProyInversion)
            throws SpddExceptions {
        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        BpProyectoInversionDTO aux = consultarBpProyectoInversionPorId(idProyInversion);
        try {
            if (aux != null && aux.getIdProyInversion() != null) {
                if (aux.getActualizado().equals(0L)) {
                    Long idProyInversionNuevo = sessionFacadeBP
                            .realizarVersionamientoDeBpProyectoInversion(idProyInversion);
                    respuesta = consultarBpProyectoInversionPorId(idProyInversionNuevo);
                    respuesta.setIdProyInversionUltimaVersionOficialFichaEbi(aux.getIdProyInversion());
                } else if (aux.getActualizado().equals(1L)) {
                    BpProyectoInversionDTO bpProyectoInversionDTOPeticionAux = new BpProyectoInversionDTO();
                    bpProyectoInversionDTOPeticionAux.setCodigoProyecto(aux.getCodigoProyecto());
                    bpProyectoInversionDTOPeticionAux.setCodigoEntidad(aux.getCodigoEntidad());
                    bpProyectoInversionDTOPeticionAux.setIdPlanDesarrolloDistrital(aux.getIdPlanDesarrolloDistrital());
                    bpProyectoInversionDTOPeticionAux.setActualizado(0L);
                    bpProyectoInversionDTOPeticionAux.setTipoOrden("DESC");
                    bpProyectoInversionDTOPeticionAux.setColumnaOrdenar(VERSION_CONST);
                    GenericoDTO proyectosInversionAprobados = consultarProyectoInversionTodos(
                            bpProyectoInversionDTOPeticionAux);

                    if (proyectosInversionAprobados.getLstObjectsDTO() != null && !proyectosInversionAprobados.getLstObjectsDTO().isEmpty()) {
                        TypeReference<BpProyectoInversionDTO> typeBpProyInvDTO = new TypeReference<BpProyectoInversionDTO>() {
                        };
                        BpProyectoInversionDTO bpProyInvDTOUltimaVersionAprogada = objectMapper
                                .convertValue(proyectosInversionAprobados.getLstObjectsDTO().get(0), typeBpProyInvDTO);

                        respuesta = aux;
                        respuesta.setIdProyInversionUltimaVersionOficialFichaEbi(
                                bpProyInvDTOUltimaVersionAprogada.getIdProyInversion());
                        respuesta.setVersionUltimaVersionOficialFichaEbi(bpProyInvDTOUltimaVersionAprogada.getVersion());
                        respuesta.setFechaVersionUltimaVersionOficialFichaEbi(
                                bpProyInvDTOUltimaVersionAprogada.getFechaVersion());
                    } else {
                        respuesta = aux;
                        respuesta.setIdProyInversionUltimaVersionOficialFichaEbi(
                                aux.getIdProyInversion());
                        respuesta.setVersionUltimaVersionOficialFichaEbi(aux.getVersion());
                        respuesta.setFechaVersionUltimaVersionOficialFichaEbi(
                                aux.getFechaVersion());
                    }
                }
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                        NHSPDDConstantes.MENSAJE_REALIZAR_VERSIONAMIENTO_BPPROYINVERSION_CORRECTAMENTE,
                        PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
            } else {
                appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                        NHSPDDConstantes.MENSAJE_REGISTRO_NO_EXISTENTE, PaqueteMensajeEnum.MENSAJES,
                        respuesta.getLenguaje(), null);
            }

        } catch (Exception e) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_REALIZAR_VERSIONAMIENTO_BPPROYINVERSION_INCORRECTAMENTE,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }
        return respuesta;

    }

    @Override
    public GenericoDTO consultarTodosPDDNivelAtri1NivelAtri2() throws SpddExceptions {

        return new GenericoDTO();

    }

    @Override
    public GenericoDTO obtenerReporteFichaEBIPorCodigoProyecto(BpProyectoInversionDTO peticion) throws SpddExceptions {
        peticion.setTipoOrden("DESC");
        peticion.setColumnaOrdenar(VERSION_CONST);
        GenericoDTO consultaProyectos = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(peticion);
        GenericoDTO respuesta = new GenericoDTO();

        if (consultaProyectos.getTotal() > 0) {
            TypeReference<List<BpProyectoInversionDTO>> typeBpProyInvDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            List<BpProyectoInversionDTO> listatypeBpProyInvDTO = objectMapper
                    .convertValue(consultaProyectos.getLstObjectsDTO(), typeBpProyInvDTO);

            if (listatypeBpProyInvDTO.get(0).getActualizado() == 0
                    || ((listatypeBpProyInvDTO.get(0).getActualizado() == 1
                    || listatypeBpProyInvDTO.get(0).getActualizado() == 2)
                    && consultaProyectos.getTotal() == 1)) {

                llenarReporteFichaEBI(respuesta, listatypeBpProyInvDTO.get(0), true);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

            } else if (consultaProyectos.getTotal() > 1) {

                llenarReporteFichaEBI(respuesta, listatypeBpProyInvDTO.get(1), false);
                llenarReporteFichaEBI(respuesta, listatypeBpProyInvDTO.get(0), false);

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

            } else {
                // irregularidad en el PI
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_OBTENER_FICHA_EBI_INCONSISTENCIAS,
                                PaqueteMensajeEnum.MENSAJES, null));
            }

        } else {
            // no existe el PI
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_ERROR_OBTENER_FICHA_EBI_NO_EXISTE_PI, PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;
    }

    @Override
    public void llenarReporteFichaEBI(GenericoDTO respuesta, BpProyectoInversionDTO bpProyectoInversionDTO,
                                      boolean isOnly) throws SpddExceptions {
        BpFichaEBIDTO bpFichaEBIDTO = new BpFichaEBIDTO();

        //////////// Agregar Info de la tabla BpProyectoInversion para las secciones
        //////////// 1-4-5-11-13
        llenarFichaEBItablaBpProyectoInversion(bpFichaEBIDTO, bpProyectoInversionDTO);
        // 4 localización
        llenarFichaEBItablaBpProyInvLocalizacion(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // archivo arbol problema
        llenarFichaEBIBpProyInvFileArbol(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        //////////// Agregar Info para
        //////////// la seccion 2
        // nivel 2, que tienen relacion con nivel 1
        if ("AL".equals(bpProyectoInversionDTO.getStringEntidad())) {
            llenarFichaEBItablaBpProyInvAtribPdl(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        } else {
            llenarFichaEBItablaBpProyInvAtribPdd(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        }
        // politica publica
        llenarFichaEBItablaBpProyInvPolitica(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // pot obra
        llenarFichaEBItablaBpProyInvObraPOT(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        /////////// Agregar Info para
        ////////// la seccion 3
        if ("AL".equals(bpProyectoInversionDTO.getStringEntidad())) {
            // Inicitivas ciudadanas
            llenarFichaEBItablaIniciativasCiudadanas(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        } else {
            // Aportes ciudadanos
            llenarFichaEBItablaBpProyInvAporte(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        }

        ////////// Agregar Info para
        ////////// la seccion 6 CADENA DE VALOR
        // objetivos especificos
        llenarFichaEBItablaBpProyInvEspecif(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // Metas plan de desarrollo vigente
        if (bpProyectoInversionDTO.getBanderaMetasBPPA() != null
                && bpProyectoInversionDTO.getBanderaMetasBPPA()) {
            llenarReporteFichaEBIcadenaDeValor(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        } else {
            llenarFichaEBIcadenaDeValor(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        }
        ////////// Agregar Info de la tabla BpProyInvFinancia y BpProyInvAnualiza para
        ////////// la seccion 7 FUENTES DE FINANCIACION
        llenarFichaEBItablaBpProyInvFinanciaYanualiza(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info para
        ////////// la seccion 8
        // componentes
        llenarFichaEBItablaBpProyInvComponente(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // anios anteriores
        llenarFichaEBItablaInformacionPresupuestal(bpFichaEBIDTO, bpProyectoInversionDTO.getCodigoProyecto());
        // anios posteriores
        llenarFichaEBItablaBpProyInvPosterior(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // vigencias futuras
        llenarFichaEBItablaBpProyInvFutura(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info de la tabla BpProyInvPoblacion para
        ////////// la seccion 9
        llenarFichaEBItablaBpProyInvPoblacion(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info de la tabla GeoLimit para
        ////////// la seccion 10
        llenarFichaEBItablaBpProyInvUbicacion(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info de la tabla BpProyInvFileEstudio para
        ////////// la seccion 12
        llenarFichaEBItablaBpProyInvFileEstudio(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        llenarFichaEBItablaBpProyInvFileFormula(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        ////////// Agregar Info para
        ////////// la seccion 14
        // preguntas viablilidad (conceptos de viabilidad)
        llenarFichaEBItablaBpProyInvPreguntaVia(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());
        // BpProyInvViablidad asociado al PI
        llenarFichaEBIObjetoBpProyInvViablidad(bpFichaEBIDTO, bpProyectoInversionDTO.getIdProyInversion());

        //////////// sección para agregar las fichas EBI a la respuesta
        // se agrega a la respuesta la data
        respuesta.getLstObjectsDTO().add(bpFichaEBIDTO);
        // si isOnly=true se agrega un registro mas en la respuesta, con
        // la misma data ya que EBI inicial = EBI final
        if (isOnly)
            respuesta.getLstObjectsDTO().add(bpFichaEBIDTO);

    }


    /**
     * Metodo que permite llenar Reporte Ficha EBI cadena De Valor
     *
     * @param bpFichaEBIDTO   objeto de tipo BpFichaEBIDTO que contiene la ficha a llenar
     * @param idProyInversion valor para la variable idProyInversion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void llenarReporteFichaEBIcadenaDeValor(BpFichaEBIDTO bpFichaEBIDTO, Long idProyInversion)
            throws SpddExceptions {
        // obtener objetivos especificos
        GenericoDTO bpProyInvEspecifAux = sessionFacadeBP
                .consultarTodosBpProyInvEspecifPorIdProyInversion(idProyInversion);

        TypeReference<List<BpProyInvEspecifDTO>> typeBpProyInvEspecifDTO = new TypeReference<List<BpProyInvEspecifDTO>>() {
        };
        List<BpProyInvEspecifDTO> listaPddMetaProductoDTO = objectMapper
                .convertValue(bpProyInvEspecifAux.getLstObjectsDTO(), typeBpProyInvEspecifDTO);

        GenericoDTO bpProyInvMetaPlanAux;

        List<PddMetaProductoDTO> listPddMetaProductoDTO = new ArrayList<>();
        // recorrer todos los especificos para asociarle metaplan
        for (BpProyInvEspecifDTO especifico : listaPddMetaProductoDTO) {
            // obtener metaplanes por objetivos
            bpProyInvMetaPlanAux = consultarTodosBpProyInvMetaPlanPorIdProyObjEspecif(especifico.getIdProyObjEspecif());

            TypeReference<List<BpProyInvMetaPlanDTO>> typeBpProyInvMetaPlanDTO = new TypeReference<List<BpProyInvMetaPlanDTO>>() {
            };
            List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = objectMapper
                    .convertValue(bpProyInvMetaPlanAux.getLstObjectsDTO(), typeBpProyInvMetaPlanDTO);

            GenericoDTO bpProyInvProductoAux;
            // recorer todos los meta plan para agregarle productos
            for (BpProyInvMetaPlanDTO metaPlan : listaBpProyInvMetaPlanDTO) {
                PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(metaPlan.getIdMetaProducto());
                if (!listPddMetaProductoDTO.contains(metaProductoDTO)) {
                    listPddMetaProductoDTO.add(metaProductoDTO);
                }
                // obtener productos asociados a un metaplan
                bpProyInvProductoAux = sessionFacadeBP
                        .consultarTodosBpProyInvProductoPorIdProyMetaPlan(metaPlan.getIdProyMetaPlan());
                TypeReference<List<BpProyInvProductoDTO>> typeBpProyInvProductoDTO = new TypeReference<List<BpProyInvProductoDTO>>() {
                };
                List<BpProyInvProductoDTO> listaBpProyInvProductoDTO = objectMapper
                        .convertValue(bpProyInvProductoAux.getLstObjectsDTO(), typeBpProyInvProductoDTO);

                GenericoDTO bpProyInvActividadAux;
                // recorrer todos los productos para agregarle todas las actividades
                for (BpProyInvProductoDTO producto : listaBpProyInvProductoDTO) {

                    // obtengo las actividades asociadas al producto
                    bpProyInvActividadAux = sessionFacadeBP
                            .consultarTodosBpProyInvActividadPorIdProducto(producto.getIdProducto(), null);

                    TypeReference<List<BpProyInvActividadDTO>> typeBpProyInvActividadDTO = new TypeReference<List<BpProyInvActividadDTO>>() {
                    };
                    List<BpProyInvActividadDTO> listaBpProyInvActividadDTO = objectMapper
                            .convertValue(bpProyInvActividadAux.getLstObjectsDTO(), typeBpProyInvActividadDTO);

                    // asociar lista de actividades a productos
                    producto.setListaBpProyInvActividad(listaBpProyInvActividadDTO);

                    // asocio el producto al metaplan
                    metaPlan.getListaBpProyInvProducto().add(producto);
                }
                // asocio el metaPlan al especifico
                especifico.getListaBpProyInvMetaPlanAsociados().add(metaPlan);
            }
        }

        bpFichaEBIDTO.setListaPddMetaProductoDTOMetasPDDvigente(listPddMetaProductoDTO);
        // añadir lista especifico a la ficha EBI
        bpFichaEBIDTO.setListaBpProyInvEspecifCadenaValor(listaPddMetaProductoDTO);

    }

    @Override
    public BpProyectoInversionDTO consultarTodosBpProyInvObraPotPorIdProyInversionValidacionAsociacionAPotNoVigente(
            Long idProyInversion) throws SpddExceptions {

        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();
        respuesta.setEstaAsociadoAUnPotNoVigente(false);

        final BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarProyInvPorId(idProyInversion);

        GenericoDTO listaPotObraPorEntidad = sessionFacadeIP.consultarObrasPotPorEntidad(proyecto.getCodigoEntidad());

        if(!CollectionUtils.isEmpty(listaPotObraPorEntidad.getLstObjectsDTO())){
            GenericoDTO consultaAuxProyectos = sessionFacadeBP.obtenerTodosBpProyectoInversionPorEntidadNoActualizados(proyecto.getCodigoEntidad());

            TypeReference<List<BpProyectoInversionDTO>> typeBpProyectoInversion = new TypeReference<List<BpProyectoInversionDTO>>() {
            };
            List<BpProyectoInversionDTO> listaBpProyectoInversion = objectMapper.convertValue(consultaAuxProyectos.getLstObjectsDTO(),
                    typeBpProyectoInversion);

            // Se agrega proyecto actual para validar si este cuenta con POT asociado
            listaBpProyectoInversion.add(proyecto);

            AtomicBoolean tienePOTVigente = new AtomicBoolean(false);
            AtomicBoolean tienePotAsociados = new AtomicBoolean(false);
            if (listaBpProyectoInversion != null && !listaBpProyectoInversion.isEmpty()) {
                listaBpProyectoInversion.forEach(valor -> {
                    try {
                        GenericoDTO consultaAux = sessionFacadeBP.consultarTodosBpProyInvObraPotPorIdProyInversion(valor.getIdProyInversion());

                        TypeReference<List<BpProyInvObraPotDTO>> typeBpProyInvObraPotDTO = new TypeReference<List<BpProyInvObraPotDTO>>() {
                        };
                        List<BpProyInvObraPotDTO> listaBpProyInvObraPotDTO = objectMapper.convertValue(consultaAux.getLstObjectsDTO(),
                                typeBpProyInvObraPotDTO);

                        for (BpProyInvObraPotDTO item : listaBpProyInvObraPotDTO) {
                            tienePotAsociados.set(true);
                            if (!item.getStringEstadoPot().equals(NHSPDDConstantes.POT_ESTADO_FINALIZADO)) {
                                tienePOTVigente.set(true);
                                break;
                            }
                        }
                    } catch (SpddExceptions e) {
                        spddLogger.mensajeLogger(e.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPProyInvConsultarService.class);
                    }
                });
            }
            //Si hasta el momento no encuentra proyectos con al menos una asociación a POT vigente
            if (!tienePOTVigente.get()) {
                GenericoDTO consultaAux = sessionFacadeBP.consultarTodosBpProyInvObraPotPorIdProyInversion(idProyInversion);

                TypeReference<List<BpProyInvObraPotDTO>> typeBpProyInvObraPotDTO = new TypeReference<List<BpProyInvObraPotDTO>>() {
                };
                List<BpProyInvObraPotDTO> listaBpProyInvObraPotDTO = objectMapper.convertValue(consultaAux.getLstObjectsDTO(),
                        typeBpProyInvObraPotDTO);

                //Si finalmente ningun proyecto de la entidad tiene POT
                if ((listaBpProyInvObraPotDTO == null || listaBpProyInvObraPotDTO.isEmpty()) && !tienePotAsociados.get()) {
                    tienePotAsociados.set(false);
                } else if (listaBpProyInvObraPotDTO == null || listaBpProyInvObraPotDTO.isEmpty()) {
                    //Si no tiene proyecto POT y en proyectos anteriores no se pudo determinar que tuvieran POT valido
                    respuesta.setEstaAsociadoAUnPotNoVigente(true);
                } else {
                    for (BpProyInvObraPotDTO item : listaBpProyInvObraPotDTO) {
                        if (item.getStringEstadoPot().equals(NHSPDDConstantes.POT_ESTADO_FINALIZADO)) {
                            respuesta.setEstaAsociadoAUnPotNoVigente(true);
                            break;
                        }
                    }
                }
            }
            //Si ningun proyecto de la entidad tiene POT
            if (!tienePotAsociados.get()) {
                respuesta.setEstaAsociadoAUnPotNoVigente(true);
            }
        }else{
            respuesta.setEstaAsociadoAUnPotNoVigente(false);
        }

        return respuesta;
    }

    @Override
    public EntidadDTO consultarTodosBpProyInvPorEntidadValidacionAlMenosUnoAsociadoAPotVigente(String codigoEntidad)
            throws SpddExceptions {

        EntidadDTO respuesta = new EntidadDTO();
        respuesta.setTieneAlMenosUnProyectoAsociadoAPotVigente(false);

        GenericoDTO consultaProyectosEntidad = sessionFacadeBP
                .consultarTodosBpProyectoInversionPorEntidad(codigoEntidad);

        TypeReference<List<BpProyectoInversionDTO>> typeProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
        };

        TypeReference<List<BpProyInvObraPotDTO>> typeBpProyInvObraPotDTO = new TypeReference<List<BpProyInvObraPotDTO>>() {
        };

        List<BpProyectoInversionDTO> listaProyectosInversion = objectMapper
                .convertValue(consultaProyectosEntidad.getLstObjectsDTO(), typeProyectoInversionDTO);

        for (BpProyectoInversionDTO item : listaProyectosInversion) {

            GenericoDTO consultaObrasPotProyecto = sessionFacadeBP
                    .consultarTodosBpProyInvObraPotPorIdProyInversion(item.getIdProyInversion());

            List<BpProyInvObraPotDTO> listaObrasPotProyecto = objectMapper
                    .convertValue(consultaObrasPotProyecto.getLstObjectsDTO(), typeBpProyInvObraPotDTO);
            if (item.getAplicaPot() != null && item.getAplicaPot().equals(1L)) {
                for (BpProyInvObraPotDTO item1 : listaObrasPotProyecto) {
                    if (item1.getStringEstadoPot().equals(NHSPDDConstantes.POT_ESTADO_VIGENTE)) {
                        respuesta.setTieneAlMenosUnProyectoAsociadoAPotVigente(true);
                        return respuesta;
                    }
                }
            }
        }

        return respuesta;
    }

    @Override
    public BpProyInvViabilidadDTO obtenerBpProyInvViabilidadDTOPorIdProyCabeza(Long idProyInversion)
            throws SpddExceptions {
        BpProyInvViabilidadDTO respuesta;
        respuesta = sessionFacadeBP.obtenerBpProyInvViabilidadDTOPorIdProyCabeza(idProyInversion);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        }
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(Long idProyInv, Long idLsDirigido)
            throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeBP.obtenerPreguntasViabilidadPorIdProyectoYIdLsDirigido(idProyInv,
                idLsDirigido);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerAllVersionesDePIPorIdProyInv(Long idProyInv) throws SpddExceptions {

        // instancia de la respuesta
        GenericoDTO respuesta = new GenericoDTO();

        // se consulta el PI por ID
        BpProyectoInversionDTO consultaBpProyectoInversionDTO = sessionFacadeBP.consultarProyInvPorId(idProyInv);

        if (consultaBpProyectoInversionDTO != null && consultaBpProyectoInversionDTO.getCodigoProyecto() != null) {

            BpProyectoInversionDTO auxBpProyectoInversionDTO = new BpProyectoInversionDTO();
            auxBpProyectoInversionDTO.setTipoOrden("DESC");
            auxBpProyectoInversionDTO.setColumnaOrdenar(VERSION_CONST);
            auxBpProyectoInversionDTO.setCodigoProyecto(consultaBpProyectoInversionDTO.getCodigoProyecto());
            auxBpProyectoInversionDTO.setCodigoEntidad(consultaBpProyectoInversionDTO.getCodigoEntidad());

            respuesta = sessionFacadeBP.consultarBpProyectoInversionPorFiltro(auxBpProyectoInversionDTO);

            // AJUSTE REALIZADO POR RCOSTA - 20210707 -- Ctl. 22643
            TypeReference<List<BpProyectoInversionDTO>> typeProyectoInversionDTO = new TypeReference<List<BpProyectoInversionDTO>>() {
            };

            List<BpProyectoInversionDTO> listaProyectosInversion = objectMapper
                    .convertValue(respuesta.getLstObjectsDTO(), typeProyectoInversionDTO);

            List<BpProyectoInversionDTO> lstBpProyectoInversionDTO = new ArrayList<>();
            for (BpProyectoInversionDTO item : listaProyectosInversion) {
                if (lstBpProyectoInversionDTO
                        .stream().noneMatch(p -> p.getVersion().equals(item.getVersion()))) {
                    lstBpProyectoInversionDTO.add(item);
                }
            }
            respuesta.setLstObjectsDTO(new ArrayList<>(lstBpProyectoInversionDTO));
            //----------------------------------------------------------------
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_TODOS_INCORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));

        }

        return respuesta;

    }

    @Override
    public GenericoDTO consultarPreguntasViabilidadPorIdLsDirigido(Long idLsDirigido) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarTodosBpPreguntasViabilidadPorIdLsDirigido(idLsDirigido);

        List<BpPreguntasViabilidadDTO> listaBpPreguntaViabilidadDTO = objectMapper
                .convertValue(respuesta.getLstObjectsDTO(), typeReferenceListBpPreguntasViabilidadDTO);

        for (BpPreguntasViabilidadDTO bpPreguntasViabilidadDTOTemp : listaBpPreguntaViabilidadDTO) {
            setIdLsDirigidoYStringLsDirigidoConcatenados(bpPreguntasViabilidadDTOTemp);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpPreguntaViabilidadDTO));
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    /**
     * Metodo que permite setear los identificadores y los string concatenados de
     * los argumentos de lista simple de Dirigido al objeto original
     *
     * @param obj objeto de tipo BpPreguntasViabilidadDTO o
     *            BpPregViabilidadDirigDTO al cual se le quiere
     *            setear la concatenacion
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void setIdLsDirigidoYStringLsDirigidoConcatenados(Object obj) throws SpddExceptions {
        Long idPreguntaViabilidad = 0L;
        if (obj instanceof BpPreguntasViabilidadDTO) {
            idPreguntaViabilidad = ((BpPreguntasViabilidadDTO) obj).getIdPreguntaViab();
        } else if (obj instanceof BpPregViabilidadDirigDTO) {
            idPreguntaViabilidad = ((BpPregViabilidadDirigDTO) obj).getIdPreguntaViab();
        }

        GenericoDTO genericoBpPregViabilidadDirig = sessionFacadeAFS
                .consultarTodosBpPregViabilidadDirigPoridPregunta(idPreguntaViabilidad);

        List<BpPregViabilidadDirigDTO> listaBpPregViabilidadDirigDTO = objectMapper.convertValue(
                genericoBpPregViabilidadDirig.getLstObjectsDTO(), typeReferenceListBpPregViabilidadDirigDTO);

        StringBuilder idsConcatenados = new StringBuilder();
        StringBuilder stringConcatenados = new StringBuilder();
        String concatenador = "";

        for (BpPregViabilidadDirigDTO bpPregViabilidadDirigDTOTemporal : listaBpPregViabilidadDirigDTO) {
            idsConcatenados.append(
                    String.format("%s%s", concatenador, bpPregViabilidadDirigDTOTemporal.getIdLsDirigido().toString()));
            stringConcatenados.append(
                    String.format("%s%s", concatenador, bpPregViabilidadDirigDTOTemporal.getStringLsDirigido()));
            concatenador = NHSPDDConstantes.CARACTER_PUNTOYCOMA;
        }

        if (obj instanceof BpPreguntasViabilidadDTO) {
            ((BpPreguntasViabilidadDTO) obj).setIdLsDirigidoConcatenados(idsConcatenados.toString());
            ((BpPreguntasViabilidadDTO) obj).setStringLsDirigidoConcatenados(stringConcatenados.toString());
        } else if (obj instanceof BpPregViabilidadDirigDTO) {
            ((BpPregViabilidadDirigDTO) obj).setIdLsDirigidoConcatenados(idsConcatenados.toString());
            ((BpPregViabilidadDirigDTO) obj).setStringLsDirigidoConcatenados(stringConcatenados.toString());
        }
    }

    @Override
    public GenericoDTO consultarTodosBpPregViabilidadDirigPorIdLsDirigido(Long idLsDirigido) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarTodosBpPregViabilidadDirigPorIdLsDirigido(idLsDirigido);

        List<BpPregViabilidadDirigDTO> listaBpPregViabilidadDirigDTO = objectMapper
                .convertValue(respuesta.getLstObjectsDTO(), typeReferenceListBpPregViabilidadDirigDTO);

        for (BpPregViabilidadDirigDTO bpPregViabilidadDirigDTOTemp : listaBpPregViabilidadDirigDTO) {
            setIdLsDirigidoYStringLsDirigidoConcatenados(bpPregViabilidadDirigDTOTemp);
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaBpPregViabilidadDirigDTO));
        appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES,
                respuesta.getLenguaje(), null);
        return respuesta;
    }

    @Override
    public BpProyInvActividadDTO consultarActividadPorId(Long idActividad) throws SpddExceptions {
        BpProyInvActividadDTO respuesta = sessionFacadeBP.consultarBpProyInvActividadPorIdActividad(idActividad);
        if (respuesta != null) {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        } else {
            respuesta = new BpProyInvActividadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
        }
        return respuesta;
    }

    @Override
    public RespuestaDTO validarAsociacionesDeEntidadConObrasPot(String codigoEntidad) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        GenericoDTO genericoPotObraEntidadDTO = sessionFacadeIP
                .consultarTodosPotObraEntidadConPotObraDeUltimoNivelDePotPorCodigoEntidad(codigoEntidad,
                        NHSPDDConstantes.POT_ESTADO_VIGENTE);

        if (genericoPotObraEntidadDTO.getLstObjectsDTO().isEmpty()) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_VALIDACION_SIN_POTOBRA_DE_POT_VIGENTE_ASOCIADAS_A_ENTIDAD,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        } else {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO,
                    NHSPDDConstantes.MENSAJE_VALIDACION_CON_POTOBRA_DE_POT_VIGENTE_ASOCIADAS_A_ENTIDAD,
                    PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje(), null);
        }

        return respuesta;
    }


    @Override
    public GestionArchivoUcmDTO consultarArchivosUcm(GestionArchivoUcmDTO peticion) throws SpddExceptions {
        GestionarArchivosUcm gestionarArchivoUcm = new GestionarArchivosUcm();
        GestionArchivoUcmDTO gestionArchivoUcmDTO = obtenerConfUcm();
        if (peticion.getNombreDocumento() != null) {
            gestionArchivoUcmDTO = gestionarArchivoUcm.getArchivoPorNombre(peticion.getNombreDocumento(), gestionArchivoUcmDTO);
        } else {

            gestionArchivoUcmDTO = gestionarArchivoUcm.getArchivoPorId((int) peticion.getIdUcm(), gestionArchivoUcmDTO);
        }
        return gestionArchivoUcmDTO;
    }

    @Override
    public GenericoDTO obtenerMetasCadenaValorPorNivel(final Long idProyInv, final Long idNivel1, final Long idNivel2) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        final BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarProyInvPorId(idProyInv);
        final ReglaNegocioLsDTO idLsClasificacionAl = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        GenericoDTO genericoListaMetas = sessionFacadeBP.consultarTodosBpProyInvMetaPlanPorIdProyInversion(idProyInv);
        final TypeReference<List<BpProyInvMetaPlanDTO>> typeBpProyInvMetaPlanDTO = new TypeReference<List<BpProyInvMetaPlanDTO>>() {
        };
        final TypeReference<List<PddNivelAtributoDTO>> typePddNivelAtributoDTO = new TypeReference<List<PddNivelAtributoDTO>>() {
        };
        List<BpProyInvMetaPlanDTO> listaBpProyInvMetaPlanDTO = objectMapper.convertValue(genericoListaMetas.getLstObjectsDTO(),
                typeBpProyInvMetaPlanDTO);
        final List<BpProyInvMetaPlanDTO> respuestas = new ArrayList<>();
        if (proyecto.getIdLsClasificacionEntidad().equals(idLsClasificacionAl.getValor())) {
            listaMetasProductoDTOParaPdl = new ArrayList<>();
            GenericoDTO respuestaListaBpProyInvNivelAtributoPDLoPDD = sessionFacadeBP
                    .consultarTodosBpProyInvAtribPdlPorIdProyInversion(idProyInv);
            for (Object objAux : respuestaListaBpProyInvNivelAtributoPDLoPDD.getLstObjectsDTO()) {
                consutarTodosMetaProductoDeRelacionadosANivelAtributoDeNivel2DeProyectoInversionRecursivoParaPdl(
                        objAux);
            }
        }
        if (listaBpProyInvMetaPlanDTO != null && !listaBpProyInvMetaPlanDTO.isEmpty()) {
            listaBpProyInvMetaPlanDTO.forEach(meta -> {
                try {
                    PddMetaProductoDTO metaProductoDTO = sessionFacadeIP.consultarPddMetaProductoPorId(meta.getIdMetaProducto());
                    PddMetaResultadoDTO metaResultadoDTO = sessionFacadeIP.consultarPddMetaResultadoPorId(metaProductoDTO.getIdMetaResultado());
                    List<PddNivelAtributoDTO> listaNivelesEstrategico = obtenerNivelesPorProyectoEstrategico(metaResultadoDTO.getIdProyEstrategico());
                    if (!idNivel2.equals(-1L)) {
                        if (proyecto.getIdLsClasificacionEntidad().equals(idLsClasificacionAl.getValor())) { // si es local
                            if (listaMetasProductoDTOParaPdl != null && !listaMetasProductoDTOParaPdl.isEmpty()) {
                                //Obtiene las metas producto asociadas al proyecto y a las relacionadas al nivel atributo del PDL
                                List<PddMetaProductoDTO> listaEncontrados = listaMetasProductoDTOParaPdl
                                        .stream().filter(p -> p.getIdMetaProducto().equals(metaProductoDTO.getIdMetaProducto()))
                                        .collect(Collectors.toList());
                                if (!listaEncontrados.isEmpty()) {
                                    respuestas.add(meta);
                                }
                            }
                        } else {
                            List<PddNivelAtributoDTO> encontrados = listaNivelesEstrategico
                                    .stream().filter(p -> idNivel2.equals(p.getIdAtributo())).collect(Collectors.toList());
                            if (!encontrados.isEmpty()) {
                                respuestas.add(meta);
                            }
                        }
                    } else if (!idNivel1.equals(-1L)) {
                        if (proyecto.getIdLsClasificacionEntidad().equals(idLsClasificacionAl.getValor())) { // si es local
                            if (listaMetasProductoDTOParaPdl != null && !listaMetasProductoDTOParaPdl.isEmpty()) {
                                //Obtiene entre todas las metas disponibles a asociar, si se encuentra alguna asociada al proyecto en cadena de valor
                                List<PddMetaProductoDTO> listaEncontrados = listaMetasProductoDTOParaPdl
                                        .stream().filter(p -> p.getIdMetaProducto().equals(metaProductoDTO.getIdMetaProducto()))
                                        .collect(Collectors.toList());
                                if (!listaEncontrados.isEmpty()) {
                                    respuestas.add(meta);
                                }
                            }
                        } else { // si es distrital
                            PddNivelAtributoDTO nivelAtributoDTO = sessionFacadeIP.consultarPddNivelAtributoPorId(idNivel1);
                            nivelAtributoDTO.setIdAtributoPadre(idNivel1);
                            final GenericoDTO genericoNiveles = sessionFacadeIP.consultarTodosPddNivelAtributoPorIdAtributoPadrePaginado(nivelAtributoDTO, null);
                            List<PddNivelAtributoDTO> listaNiveles = objectMapper.convertValue(genericoNiveles.getLstObjectsDTO(), typePddNivelAtributoDTO);
                            if (listaNiveles != null && !listaNiveles.isEmpty()) {
                                //Busca entre todos los niveles estrategicos de la meta producto se encuentre asociado alguno de la clasificación del proyecto
                                List<PddNivelAtributoDTO> encontrados = listaNivelesEstrategico
                                        .stream().filter(p -> listaNiveles.stream().map(PddNivelAtributoDTO::getIdAtributo)
                                                .collect(Collectors.toList()).contains(p.getIdAtributo())).collect(Collectors.toList());
                                if (!encontrados.isEmpty()) {
                                    respuestas.add(meta);
                                }
                            }
                        }
                    }
                } catch (SpddExceptions spddExceptions) {
                    spddLogger.mensajeLogger(spddExceptions.getMessage(), NHSPDDConstantes.SEVERIDAD_INFO, BPProyInvConsultarService.class);
                }
            });
            respuesta.setLstObjectsDTO(new ArrayList<>(respuestas));
        } else {
            respuesta.setLstObjectsDTO(new ArrayList<>());
        }
        return respuesta;
    }

    /**
     * Consulta todos los niveles del proyecto estratégico
     *
     * @param idProyEstrategico id del proyecto estrategico
     * @return lista de niveles asociados
     * @throws SpddExceptions excepcion general de Segplan
     */
    private List<PddNivelAtributoDTO> obtenerNivelesPorProyectoEstrategico(Long idProyEstrategico) throws SpddExceptions {
        List<PddNivelAtributoDTO> lista = new ArrayList<>();

        PddNivelAtributoDTO aux = sessionFacadeIP.consultarPddNivelAtributoPorId(idProyEstrategico);
        lista.add(aux);

        while (aux.getIdAtributoPadre() != null) {

            aux = sessionFacadeIP.consultarPddNivelAtributoPorId(aux.getIdAtributoPadre());
            lista.add(aux);

        }
        return lista;
    }

    @Override
    public GenericoDTO tieneUbicacionesAsociadasACodLimit(Long codLimit) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadePA.consultarPaActUbicacionPorCodLimit(codLimit);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        if (respuesta.getLstObjectsDTO() != null) {
            respuesta.setTotal((long) respuesta.getLstObjectsDTO().size());
        } else {
            respuesta.setTotal(0L);
        }
        if (respuesta.getLstObjectsDTO() != null && !respuesta.getLstObjectsDTO().isEmpty()) {
            appCoreUtil.mensajeRespuesta(respuesta, NHSPDDConstantes.RESPUESTA_EXITOSA,
                    NHSPDDConstantes.MENSAJE_TIENE_ASOCIACIONES_CODLIMIT_PA, PaqueteMensajeEnum.MENSAJES,
                    respuesta.getLenguaje(), null);
        } else {
            respuesta.setMsgRespuesta("");
        }
        return respuesta;
    }

    /**
     * Metodo que permite obtener un documento Ucm
     *
     * @param idProyInversion long que indica el identificador unico del proyecto de inversion
     * @return una lista de tipo listaArchivoUcm
     */
    @Override
    public List<ArchivoUcm> consultarDocumentoUcmPorIdUcm(Long idProyInversion) throws SpddExceptions {

        List<ArchivoUcm> listaArchivoUcm = sessionFacadeBP.consultarArchivoUcmFichaEbiPorIdProy(idProyInversion);
        return listaArchivoUcm;
    }

    @Override
    public BpProyectoInversionDTO obtenerSeccionesPendientesActualizacionPorIdProy(Long idProyecto) throws SpddExceptions {
        BpProyectoInversionDTO proyecto = sessionFacadeBP.consultarProyInvPorId(idProyecto);
        ReglaNegocioLsDTO reglaRegistrado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_BP_PROY_INV_ESTADO_REGISTRADO);
        StringBuilder pestaniasDiligenciar = new StringBuilder();
        boolean pestaniaIdentificacionProblemaDiligenciada = sessionFacadeBP.pestaniaIdentificacionProblemaDiligenciada(idProyecto);
        boolean pestaniaClasificacionDiligenciada = sessionFacadeBP.pestaniaClasificacionDiligenciada(idProyecto);
        boolean pestaniaFuentesFinanciaDiligenciada = sessionFacadeBP.pestaniaFuentesFinanciaDiligenciada(idProyecto);
        boolean pestaniaCompInversionFlujoDiligenciada = sessionFacadeBP.pestaniaCompInversionFlujoDiligenciada(idProyecto);
        boolean pestaniaPoblacionObjetivoDiligenciada = sessionFacadeBP.pestaniaPoblacionObjetivoDiligenciada(idProyecto);
        boolean pestaniaUbicacionInversionoDiligenciada = sessionFacadeBP.pestaniaUbicacionInversionoDiligenciada(idProyecto);
        boolean pestaniaFormulacionEstudioDiligenciada = true;
        boolean pestaniaViabilidadDiligenciada = true;
        if(reglaRegistrado.getValor().equals(proyecto.getIdLsEstado())){
            if(proyecto.getAplicaPot().equals(1L)){
                boolean tieneCertificadoPOT =sessionFacadeBP.tieneCertificadoPot(proyecto.getIdProyInversion());
                if(!tieneCertificadoPOT){
                    proyecto.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    proyecto.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_FALTA_CERTIFICADO_POT_BP,
                            PaqueteMensajeEnum.MENSAJES, null));
                    return proyecto;
                }
            }
            pestaniaFormulacionEstudioDiligenciada = sessionFacadeBP.pestaniaFormulacionEstudioDiligenciada(idProyecto);
            // Se omite control puesto que la tabla de preguntas y los campos abiertos se controlan en el front
            // La tabla de archivos de respaldo no es obligatoria según conversación con Liliana 18-09-2024
//            pestaniaViabilidadDiligenciada = sessionFacadeBP.pestaniaViabilidadDiligenciada(idProyecto);
        }
        if(!pestaniaIdentificacionProblemaDiligenciada){
            pestaniasDiligenciar.append("4").append(",");
        }
        if(!pestaniaClasificacionDiligenciada){
            pestaniasDiligenciar.append("2").append(",");
        }
        if(!pestaniaFuentesFinanciaDiligenciada){
            pestaniasDiligenciar.append("7").append(",");
        }
        if(!pestaniaCompInversionFlujoDiligenciada){
            pestaniasDiligenciar.append("8").append(",");
        }
        if(!pestaniaPoblacionObjetivoDiligenciada){
            pestaniasDiligenciar.append("9").append(",");
        }
        if(!pestaniaUbicacionInversionoDiligenciada){
            pestaniasDiligenciar.append("10").append(",");
        }
        if(!pestaniaFormulacionEstudioDiligenciada){
            pestaniasDiligenciar.append("11").append(",");
        }
        if(!pestaniaViabilidadDiligenciada){
            pestaniasDiligenciar.append("12").append(",");
        }
        if(!pestaniasDiligenciar.toString().isEmpty()){
            proyecto.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXCEPCION);
        }else{
            proyecto.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        }
        proyecto.setPestana(pestaniasDiligenciar.toString());
        return proyecto;
    }

    /**
     * Metodo que permite obtener Ucm
     *
     * @return un objeto de tipo Dto que contiene la gestion de archivo UCM
     */
    private GestionArchivoUcmDTO obtenerConfUcm() {
        GestionArchivoUcmDTO gestionArchivoUcmDTO = new GestionArchivoUcmDTO();
        gestionArchivoUcmDTO.setUrlAuth(ucmUrlAuth);
        gestionArchivoUcmDTO.setUrlService(ucmUrlService);
        gestionArchivoUcmDTO.setUserNameUcm(ucmUsername);
        gestionArchivoUcmDTO.setPasswordUcm(ucmPassword);
        gestionArchivoUcmDTO.setSecurityGroupUcm(ucmSecurityGroup);

        return gestionArchivoUcmDTO;
    }

}
