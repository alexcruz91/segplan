package co.gov.sdp.spdd.core.service.administracion;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.dto.seguridad.EntidadSeguridadDTO;
import co.gov.sdp.nhspdd.common.dto.seguridad.SectorSeguridadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.IEntidadAdministracionConsultar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEntidadServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IUsuarioEntidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUsuarioEntidadRepo;
import co.gov.sdp.spdd.data.mapper.EntidadMapper;
import co.gov.sdp.spdd.data.mapper.UsuarioEntidadMapper;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.afs.UsuarioEntidad;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.MetodosRest;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementacion de las funcionalidades de consulta para el modulo de
 * administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class EntidadAdministracionConsultar extends TipoReferenciaConversion implements IEntidadAdministracionConsultar {

    // Repositorio de usuario entidad
    @Autowired
    IUsuarioEntidadServiceRepo usuarioEntidadServiceRepo;

    // Repositorio de entidad
    @Autowired
    IEntidadServiceRepo entidadServiceRepo;

    // Repositorio de usuario entidad
    @Autowired
    IUsuarioEntidadRepo usuarioEntidadRepo;

    // Repositorio de Entidad
    @Autowired
    IEntidadServiceRepo entidadRepo;

    // Mapper de usuario entidad
    @Autowired
    UsuarioEntidadMapper usuarioEntidadMapper;

    // Mapper de entidad
    @Autowired
    EntidadMapper entidadMapper;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    MetodosRest<RespuestaApiDTO<HistorialSectorialDTO>> historialSectorial;

    @Autowired
    MetodosRest<RespuestaApiDTO<EntidadSeguridadDTO>> entidad;

    @Autowired
    MetodosRest<RespuestaApiDTO<SectorSeguridadDTO>> sector;

    @Autowired
    MetodosRest<RespuestaApiDTO<HistorialAdministrativoDTO>> historialAdmin;

    @Autowired
    HttpServletRequest request;

    @Autowired
    ObjectMapper mapper;

    // Logger
    @Autowired
    SPDDLogger spddLogger;

    @Override
    public GenericoDTO obtenerEntidadAsignadas(UsuariosDTO peticion) {
        GenericoDTO respuesta = new GenericoDTO();
        List<UsuarioEntidad> lista = usuarioEntidadRepo.obtenerPorUsuario(peticion.getNombreUsuario());
        List<UsuarioEntidadDTO> listaRespuesta = usuarioEntidadMapper.usuarioEntidadDTOEntitiesToDTO(lista);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        if (!listaRespuesta.isEmpty()) {
            for (UsuarioEntidadDTO listaUsuarioEntidad : listaRespuesta) {
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + listaUsuarioEntidad.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });

                listaUsuarioEntidad.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ENTIDAD_TODOS_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadTodos() {
        GenericoDTO respuesta = new GenericoDTO();
        List<Entidad> lista = entidadRepo.obtenerTodos();
        List<EntidadDTO> listaRespuesta = entidadMapper.entidadEntitiesToDTO(lista);
        listaRespuesta.sort(Comparator.comparing(EntidadDTO::getCodigoEntidad));
        List<EntidadDTO> listaEntidadesSeguridadYSegplan = new ArrayList<>();

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        listaRespuesta.forEach(entidadDTOAux -> {

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + entidadDTOAux.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            EntidadSeguridadDTO entidadSeguridadDTOAux = entidades.getObjetos().get(0);
            if (entidadSeguridadDTOAux.getCodigoDistrital() != null) {
                entidadDTOAux.setNombreEntidad(entidadSeguridadDTOAux.getNombre());
                listaEntidadesSeguridadYSegplan.add(entidadDTOAux);
            }

        });

        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidadesSeguridadYSegplan));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ENTIDAD_TODOS_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public EntidadDTO obtenerPorId(String codigo) throws SpddExceptions {
        EntidadDTO respuesta = sessionFacadeAFS.consultarEntidad(codigo);

        if (respuesta != null) {
            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            entidad.agregarToken(token.substring(6));

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL + codigo,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            if (!entidades.getObjetos().isEmpty()) {
                sector.agregarToken(token.substring(6));

                RespuestaApiDTO<SectorSeguridadDTO> sectores = sector.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_SECTOR
                                + entidades.getObjetos().get(0).getCodigoSector(),
                        new ParameterizedTypeReference<RespuestaApiDTO<SectorSeguridadDTO>>() {
                        });

                respuesta.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                respuesta.setSector(sectores.getObjetos().get(0).getDescripcion());
                respuesta.setIdSector(sectores.getObjetos().get(0).getCodigoSector());
            } else {
                respuesta.setNombreEntidad(null);
                respuesta.setSector(null);

            }

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_ENTIDAD_TODOS_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta = new EntidadDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;
    }

    @Override
    public EntidadDTO obtenerPorCodigoEntidad(String nombre) throws SpddExceptions {
        EntidadDTO respuesta = new EntidadDTO();

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));

        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD + nombre,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

        if (!entidades.getObjetos().isEmpty()) {
            respuesta = sessionFacadeAFS.consultarEntidad(entidades.getObjetos().get(0).getCodigoDistrital());
            respuesta.setIdSector(entidades.getObjetos().get(0).getCodigoSector());
            respuesta.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            respuesta.setSector(entidades.getObjetos().get(0).getSector().getDescripcion());
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                    NHSPDDConstantes.MENSAJE_OBTENER_ENTIDAD_TODOS_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                    PaqueteMensajeEnum.MENSAJES, null));
        }

        return respuesta;

    }

    @Override
    public EntidadDTO validarYRegistrarEntidadNoExistente(String codigo) throws SpddExceptions {
        EntidadDTO respuesta = sessionFacadeAFS.consultarEntidad(codigo);

        if (respuesta == null) {
            String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
            entidad.agregarToken(token.substring(6));

            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + "/api/entidad/consultarentidad/" + codigo,
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });

            String codigoEntidad = entidades.getObjetos().get(0).getCodigoDistrital();

            if (codigoEntidad != null) {
                EntidadDTO entidadDTOAux = new EntidadDTO();
                entidadDTOAux.setCodigoEntidad(entidades.getObjetos().get(0).getCodigoDistrital());
                entidadDTOAux.setGestionUsuarios(0);
                entidadDTOAux.setGestionProyectos(0);

                respuesta = sessionFacadeAFS.guardarEntidad(entidadDTOAux);
                if (respuesta.getCodigoEntidad() != null) {
                    PddDTO pddVigente = sessionFacadeIP.consultarPddVigente();
                    if (pddVigente.getIdPlanDesarrollo() != null) {
                        crearConsecutivosDeEntidad(respuesta, pddVigente.getIdPlanDesarrollo());
                    }
                }
                respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
            } else {
                respuesta = new EntidadDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                        NHSPDDConstantes.MENSAJE_ENTIDAD_NO_EXISTENTE_BD_SEGURIDAD, PaqueteMensajeEnum.MENSAJES, null));
            }
        } else {
            respuesta.setCodigo(NHSPDDConstantes.RESPUESTA_EXITOSA);
        }
        return respuesta;
    }

    /**
     * Metodo que permite agregar los consecutivos para una entidad y un plan de
     * desarrollo
     *
     * @param entidadDTO       objeto de tipo EntidadDTP que respresenta la entidad
     *                         para la cual se van a crear los consecutivos
     * @param idPlanDesarrollo Long que representa el indentificador del plan de
     *                         desarrollo al cual se le va a crear los consecutivos
     */
    private void crearConsecutivosDeEntidad(EntidadDTO entidadDTO, Long idPlanDesarrollo) {
        List<String> nombresConsecutivosAL = NHSPDDConstantes.NOMBRES_PARA_COSECUTIVOS_PARA_AL;
        List<String> descripcionConsecutivosAL = NHSPDDConstantes.DESCRIPCION_PARA_COSECUTIVOS_PARA_AL;

        List<String> nombresConsecutivos = new ArrayList<>();
        List<String> descripcionConsecutivos = new ArrayList<>();

        if (entidadDTO.getStringClasificacion() != null && entidadDTO.getStringClasificacion()
                .equalsIgnoreCase(NHSPDDConstantes.ARGUMENTO_LS_ENTIDAD_ALCALDIA)) {
            nombresConsecutivos.addAll(nombresConsecutivosAL);
            descripcionConsecutivos.addAll(descripcionConsecutivosAL);
        }

        Long secuencia = 1L;
        String vigencia = String.valueOf(Calendar.YEAR);

        nombresConsecutivos.forEach(nombreConsecutivoAux -> {
            int index = nombresConsecutivos.indexOf(nombreConsecutivoAux);
            try {
                sessionFacadeAFS.guardarConsecutivo(
                        new ConsecutivoDTO(null, nombreConsecutivoAux, descripcionConsecutivos.get(index), secuencia,
                                vigencia, entidadDTO.getCodigoEntidad(), idPlanDesarrollo));
            } catch (SpddExceptions e) {
                e.printStackTrace();
            }
        });
    }

    @Override
    public GenericoDTO obtenerEntidadLocalidadAsignadas(UsuariosDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<UsuarioEntidad> lista = usuarioEntidadRepo.obtenerPorUsuario(peticion.getNombreUsuario());
        List<UsuarioEntidadDTO> listaRespuesta = usuarioEntidadMapper.usuarioEntidadDTOEntitiesToDTO(lista);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);

        EntidadDTO entidadDTO;

        entidad.agregarToken(token.substring(6));
        if (!listaRespuesta.isEmpty()) {
            for (UsuarioEntidadDTO listaUsuarioEntidad : listaRespuesta) {
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + listaUsuarioEntidad.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });

                //Consulta la entidad por el código de la lista
                entidadDTO = sessionFacadeAFS.consultarEntidad(listaUsuarioEntidad.getCodigoEntidad());

                if (entidadDTO.getCodigoEntidad() != null) {
                    if (entidadDTO.getStringClasificacion().equals("AL")) {
                        spddLogger.mensajeLogger("Es AL: " + entidadDTO.getStringClasificacion(), NHSPDDConstantes.SEVERIDAD_INFO, EntidadAdministracionConsultar.class);
                        listaUsuarioEntidad.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
                    } else {
                        spddLogger.mensajeLogger("No es AL: " + entidadDTO.getStringClasificacion(), NHSPDDConstantes.SEVERIDAD_INFO, EntidadAdministracionConsultar.class);
                    }

                }

            }
        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ENTIDAD_TODOS_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadPorUsuarioYSector(String nombreUsuario, String idArgumento) {

        GenericoDTO respuesta = new GenericoDTO();
        List<UsuarioEntidad> lista = usuarioEntidadRepo.obtenerPorUsuario(nombreUsuario);
        List<UsuarioEntidadDTO> listaRespuesta = usuarioEntidadMapper.usuarioEntidadDTOEntitiesToDTO(lista);
        List<EntidadSeguridadDTO> respuestaEntidades = new ArrayList<>();
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        if (!listaRespuesta.isEmpty()) {
            for (UsuarioEntidadDTO listaUsuarioEntidad : listaRespuesta) {
                RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                        NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                                + listaUsuarioEntidad.getCodigoEntidad(),
                        new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                        });
                if (entidades.getObjetos().get(0).getCodigoSector().equals(idArgumento)) {
                    respuestaEntidades.add(entidades.getObjetos().get(0));

                }

            }
        }


        respuesta.setLstObjectsDTO(new ArrayList<>(respuestaEntidades));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ENTIDAD_TODOS_CORRECTO,
                PaqueteMensajeEnum.MENSAJES, respuesta.getLenguaje()));
        return respuesta;

    }

    // tiene que ser modificada para ordenar por el codigo de menos a mayor
    @Override
    public GenericoDTO consultarAlcaldiasLocales() throws SpddExceptions {
        ReglaNegocioLsDTO reglaNegocioLsDTO = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        GenericoDTO respuesta = sessionFacadeAFS.consultarAlcaldiasLocales(reglaNegocioLsDTO.getValor());
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        for (EntidadDTO entidadDTO : listaEntidades) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + entidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            if (!entidades.getObjetos().isEmpty() && entidades.getObjetos().get(0).getCodigoDistrital() != null && !entidades.getObjetos().get(0).getNombre().equals("")) {
                entidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            }

        }
        GenericoDTO res = new GenericoDTO();
        res.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return res;
    }

    @Override
    public RespuestaDTO consultarEntidadesAdscritas(String sector) throws SpddExceptions {
        RespuestaDTO respuesta = new RespuestaDTO();
        String entidadesConcatenadas = "";
        String concatena = "";
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        ReglaNegocioLsDTO adscrita = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_ENTIDAD_ADSCRITA);
        ReglaNegocioLsDTO cabezaSector = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_ENTIDAD_CABEZA_SECTOR);
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR
                        + sector,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });
        List<EntidadDTO> listaEntidades = new ArrayList<>();
        List<EntidadSeguridadDTO> respuestaEntidades;
        if (!entidades.getObjetos().isEmpty()) {
            respuestaEntidades = entidades.getObjetos();
            for (EntidadSeguridadDTO entidadSeguridadDTO : respuestaEntidades) {
                EntidadDTO entidadAds = sessionFacadeAFS.consultarEntidad(entidadSeguridadDTO.getCodigoDistrital());

                if (entidadAds.getIdLsAsociacion().equals(adscrita.getValor()) || entidadAds.getIdLsAsociacion().equals(cabezaSector.getValor())) {
                    listaEntidades.add(entidadAds);
                }
            }
        }
        for (EntidadDTO entidadDTO : listaEntidades) {
            entidadesConcatenadas = String.format("%s%s%s", entidadesConcatenadas, concatena, entidadDTO.getCodigoEntidad());
            concatena = ";";
        }
        respuesta.setMsgRespuesta(entidadesConcatenadas);
        return respuesta;
    }

    // tiene que ser modificada para ordenar por el codigo de menos a mayor
    @Override
    public GenericoDTO obtenerTodosRegistrosDEntidadClasificadasDiferentesAlcaldiaLocal() throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        GenericoDTO respuesta = sessionFacadeAFS.obtenerTodasEntidadDiferentesAIdLsClasificacion(reglaLsClasificacionAlcaldiaLocal.getValor());
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        for (EntidadDTO entidadDTO : listaEntidades) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + entidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            if (!entidades.getObjetos().isEmpty() && entidades.getObjetos().get(0).getCodigoDistrital() != null && !entidades.getObjetos().get(0).getNombre().equals("")) {
                entidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            }

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadesDistritalesTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions {
        List<Long> listTemaTransversal = genericoDTO.getLstObjectsDTO().stream().map(p -> Long.parseLong(String.valueOf(p))).collect(Collectors.toList());
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        GenericoDTO respuesta = sessionFacadeAFS.obtenerEntidadesDistritalesTemaTransversal(reglaLsClasificacionAlcaldiaLocal.getValor(), listTemaTransversal, genericoDTO.getIdPlanDesarrollo());
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadesAlcaldiasTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions {
        List<Long> listTemaTransversal = genericoDTO.getLstObjectsDTO().stream().map(p -> Long.parseLong(String.valueOf(p))).collect(Collectors.toList());
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        GenericoDTO respuesta = sessionFacadeAFS.obtenerEntidadesAlcaldiasTemaTransversal(reglaLsClasificacionAlcaldiaLocal.getValor(), listTemaTransversal, genericoDTO.getIdPlanDesarrollo());
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodasEntidadesTemaTransversal(GenericoDTO genericoDTO) throws SpddExceptions {
        List<Long> listTemaTransversal = genericoDTO.getLstObjectsDTO().stream().map(p -> Long.parseLong(String.valueOf(p))).collect(Collectors.toList());
        GenericoDTO respuesta = sessionFacadeAFS.obtenerTodasEntidadesTemaTransversal(listTemaTransversal, genericoDTO.getIdPlanDesarrollo());
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        for (EntidadDTO entidadDTO : listaEntidades) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + entidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            if (!entidades.getObjetos().isEmpty() && entidades.getObjetos().get(0).getCodigoDistrital() != null && !entidades.getObjetos().get(0).getNombre().equals("")) {
                entidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            }

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodasEntidadIgualesAIdLsClasificacion() throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        return sessionFacadeAFS.obtenerTodasEntidadIgualesAIdLsClasificacion(reglaLsClasificacionAlcaldiaLocal.getValor());
    }

    //Funcion para obtener todas las alcaldias


    @Override
    public GenericoDTO listarTodasLasEntidadesDesc() throws SpddExceptions {

        GenericoDTO respuesta = sessionFacadeAFS.listarTodasLasEntidadesDesc();
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        for (EntidadDTO entidadDTO : listaEntidades) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + entidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            entidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarTodosEntidadesPorSector(String sector) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();

        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_API_ENTIDAD_CONSULTAR_POR_SECTOR
                        + sector,
                new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                });

        List<EntidadSeguridadDTO> respuestaEntidades;
        List<EntidadDTO> listaEntidades = new ArrayList<>();
        if (!entidades.getObjetos().isEmpty()) {
            respuestaEntidades = entidades.getObjetos();
            for (EntidadSeguridadDTO entidadSeguridadDTOTemp : respuestaEntidades) {
                EntidadDTO consultarEntidad = sessionFacadeAFS.consultarEntidad(entidadSeguridadDTOTemp.getCodigoDistrital());

                if (consultarEntidad != null && consultarEntidad.getCodigoEntidad() != null) {
                    consultarEntidad.setNombreEntidad(entidadSeguridadDTOTemp.getNombre());
                    listaEntidades.add(consultarEntidad);
                }
            }
        }

        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadesPorClasificacionSector(String sector) throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        GenericoDTO respuesta = sessionFacadeAFS.obtenerEntidadesPorClasificacionSector(reglaLsClasificacionAlcaldiaLocal.getValor(), sector);
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerEntidadesDistritalesPorClasificacionSector(String sector) throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        GenericoDTO respuesta = sessionFacadeAFS.obtenerEntidadesDistritalesPorClasificacionSector(reglaLsClasificacionAlcaldiaLocal.getValor(), sector);
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodasEntidadesPorPoliticaPulicaIdPdd(GenericoDTO genericoDTO) throws SpddExceptions {
        List<Long> politicaPublica = genericoDTO.getLstObjectsDTO().stream().map(p -> Long.parseLong(String.valueOf(p))).collect(Collectors.toList());
        GenericoDTO respuesta = sessionFacadeAFS.obtenerTodasEntidadesPorPoliticaPulicaIdPdd(politicaPublica, genericoDTO.getIdPlanDesarrollo());
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        String[] equipamientos = reportesParamsDTO.getEquipamiento().split(";");
        List<Long> equipamientosLst = new ArrayList<>();
        for (String equip : equipamientos) {
            equipamientosLst.add(new Long(equip));
        }
        GenericoDTO respuesta = sessionFacadeAFS.obtenerTodasDiferentesAIdLsClasificacionYPorEquipamiento(reglaLsClasificacionAlcaldiaLocal.getValor(), equipamientosLst, reportesParamsDTO.getIdPdd());
        List<EntidadDTO> listaEntidades = mapper.convertValue(respuesta.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        String token = request.getHeader(NHSPDDConstantes.HEADER_AUTHORIZATION);
        entidad.agregarToken(token.substring(6));
        for (EntidadDTO entidadDTO : listaEntidades) {
            RespuestaApiDTO<EntidadSeguridadDTO> entidades = entidad.get(
                    NHSPDDConstantes.CONTEXTO_SEGURIDAD_API + NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_ENTIDAD_POR_CODIGO_DISTRITAL
                            + entidadDTO.getCodigoEntidad(),
                    new ParameterizedTypeReference<RespuestaApiDTO<EntidadSeguridadDTO>>() {
                    });
            if (!entidades.getObjetos().isEmpty() && entidades.getObjetos().get(0).getCodigoDistrital() != null && !entidades.getObjetos().get(0).getNombre().equals("")) {
                entidadDTO.setNombreEntidad(entidades.getObjetos().get(0).getNombre());
            }

        }
        respuesta.setLstObjectsDTO(new ArrayList<>(listaEntidades));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(ReportesParamsDTO reportesParamsDTO) throws SpddExceptions {
        ReglaNegocioLsDTO reglaLsClasificacionAlcaldiaLocal = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_AFS_CLASIFICACION_AL);
        String[] equipamientos = reportesParamsDTO.getEquipamiento().split(";");
        List<Long> equipamientosLst = new ArrayList<>();
        for (String equip : equipamientos) {
            equipamientosLst.add(new Long(equip));
        }
        return sessionFacadeAFS.obtenerTodasIgualesAIdLsClasificacionYPorEquipamiento(reglaLsClasificacionAlcaldiaLocal.getValor(), equipamientosLst, reportesParamsDTO.getIdPdd());
    }


}
