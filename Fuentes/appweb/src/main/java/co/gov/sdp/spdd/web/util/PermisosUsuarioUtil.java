package co.gov.sdp.spdd.web.util;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.UsuariosDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanValidacionDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanificacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.web.afs.controller.administracion.usuario.AdministracionUsuariosController;
import co.gov.sdp.spdd.web.pa.controller.programacion.cronograma.tareas.ProgramacionCronogramaTareasController;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Clase util creada para verificar los permisos del usuario
 *
 * @author fsabogal
 * @version 1.0 27/05/2021
 */
@Component
public class PermisosUsuarioUtil {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private SPDDLogger spddLogger;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    @Autowired
    private MetodosRest<PaAfsPlanAperturaDTO> paAfsPlanAperturaRest;

    @Autowired
    private MetodosRest<PaAfsPlanValidacionDTO> paAfsPlanValidacionDTORest;

    @Autowired
    private MetodosRest<ReglaNegocioLsDTO> reglaNegocioLsRest;

    /**
     * Método que obtiene el código de la entidad la cual el usuario puede modificar datos
     *
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return codigo de la entidad o un string vacio en caso de que no tenga ninguna entidad para modificar datos
     */
    public String consultarEntidadModificarDatosPorUsuario(String usuarioSesion) {
        String parametro = "";
        UsuariosDTO usuario = new UsuariosDTO();

        usuario.setNombreUsuario(usuarioSesion);

        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, usuario.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
        }

        GenericoDTO listaEntidadesAsignadas = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS, NHSPDDConstantes.TIPO_CORE);
        TypeReference<List<UsuarioEntidadDTO>> typeListUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> entidadesUsuario = mapper.convertValue(listaEntidadesAsignadas.getLstObjectsDTO(),
                typeListUsuarioEntidadDTO);
        if (entidadesUsuario != null && !entidadesUsuario.isEmpty()) {
            AtomicReference<String> codigoEntidadModificarDatos = new AtomicReference<>("");
            entidadesUsuario.forEach(valor -> {
                if (valor.getModificarDatos().equals(1L)) {
                    codigoEntidadModificarDatos.set(valor.getCodigoEntidad());
                }
            });
            return codigoEntidadModificarDatos.get();
        } else {
            return "";
        }
    }

    /**
     * Método que obtiene el código de la entidad la cual el usuario puede modificar datos
     *
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return codigo de la entidad o un string vacio en caso de que no tenga ninguna entidad para modificar datos
     */
    public String consultarEntidadesConcatModificarDatosPorUsuario(String usuarioSesion) {
        String parametro = "";
        UsuariosDTO usuario = new UsuariosDTO();

        usuario.setNombreUsuario(usuarioSesion);

        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, usuario.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
        }

        GenericoDTO listaEntidadesAsignadas = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS, NHSPDDConstantes.TIPO_CORE);
        TypeReference<List<UsuarioEntidadDTO>> typeListUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> entidadesUsuario = mapper.convertValue(listaEntidadesAsignadas.getLstObjectsDTO(),
                typeListUsuarioEntidadDTO);
        if (entidadesUsuario != null && !entidadesUsuario.isEmpty()) {
            AtomicReference<String> codigoEntidadModificarDatos = new AtomicReference<>("");
            entidadesUsuario.forEach(valor -> {
                if (valor.getModificarDatos().equals(1L)) {
                    codigoEntidadModificarDatos.getAndUpdate(k-> k + ";" + valor.getCodigoEntidad());
                }
            });
            return codigoEntidadModificarDatos.get();
        } else {
            return "";
        }
    }

    /**
     * Método que obtiene el código de la entidad la cual el usuario puede modificar datos
     *
     * @param usuarioSesion String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return codigo de la entidad o un string vacio en caso de que no tenga ninguna entidad para modificar datos
     */
    public List<String> consultarEntidadesModificarDatosPorUsuario(String usuarioSesion) {
        String parametro = "";
        UsuariosDTO usuario = new UsuariosDTO();

        usuario.setNombreUsuario(usuarioSesion);

        try {
            parametro = mapper.writeValueAsString(usuario);
        } catch (JsonProcessingException e) {
            spddLogger.mensajeLogger(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, usuario.getLenguaje()),
                    NHSPDDConstantes.SEVERIDAD_FATAL, AdministracionUsuariosController.class);
        }

        GenericoDTO listaEntidadesAsignadas = listaGenerico.post(parametro, new ParameterizedTypeReference<GenericoDTO>() {
        }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_GET_OBTENER_ENTIDADES_ASIGNADOS, NHSPDDConstantes.TIPO_CORE);
        TypeReference<List<UsuarioEntidadDTO>> typeListUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> entidadesUsuario = mapper.convertValue(listaEntidadesAsignadas.getLstObjectsDTO(),
                typeListUsuarioEntidadDTO);
        if (entidadesUsuario != null && !entidadesUsuario.isEmpty()) {
            List<String> codigoEntidadModificarDatos = new ArrayList<>();
            entidadesUsuario.forEach(valor -> {
                if (valor.getModificarDatos().equals(1L)) {
                    codigoEntidadModificarDatos.add(valor.getCodigoEntidad());
                }
            });
            return codigoEntidadModificarDatos;
        } else {
            return new ArrayList<>();
        }
    }

    /**
     * Método que valida si la entidad del usuario está abierta en Planificación de Alertas para ingresar información
     *
     * @param planificacionValida objeto PaAfsPlanificacionDTO
     * @param codigoEntidad       String que contiene el código de entidad
     * @return true si está abierta, false si no está abierta
     */
    public boolean validarTienePlanificacionGestionInformacionHabilitada(PaAfsPlanificacionDTO planificacionValida, String codigoEntidad) {
        PaAfsPlanificacionDTO peticion2 = new PaAfsPlanificacionDTO();

        peticion2.setCodigoEntidad(codigoEntidad);
        peticion2.setIdPlanificacion(planificacionValida.getIdPlanificacion());

        ReglaNegocioLsDTO reglaNegocioProcesoSeguimiento = reglaNegocioLsRest.get(
                NHSPDDConstantes.CORE_CONTROLLER_PETICION_OBTENER_REGLA_NEGOCIO_LS_POR_LLAVE
                        .concat(NHSPDDConstantes.REGLA_LS_PA_AFS_PLANIFICACION_SEGUIMIENTO),
                new ParameterizedTypeReference<ReglaNegocioLsDTO>() {
                }, NHSPDDConstantes.TIPO_CORE);

        if (planificacionValida.getIdLsProceso().equals(reglaNegocioProcesoSeguimiento.getValor())) {
            PaAfsPlanValidacionDTO planValidacionDTO = paAfsPlanValidacionDTORest.get(
                    "/paafsplanvalidacion_obtener_pa_afs_plan_validacion_por_codigoentidad_y_id_planificacion/" + codigoEntidad + "/" + planificacionValida.getIdPlanificacion(),
                    new ParameterizedTypeReference<PaAfsPlanValidacionDTO>() {
                    }, NHSPDDConstantes.TIPO_CORE);
            return planValidacionDTO != null && planValidacionDTO.getIdValidacion() != null && !planValidacionDTO.getValidado().equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
        } else {
            String parametro = "";
            try {
                parametro = mapper.writeValueAsString(peticion2);
            } catch (JsonProcessingException e) {
                spddLogger.mensajeLogger(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, peticion2.getLenguaje()),
                        NHSPDDConstantes.SEVERIDAD_FATAL, ProgramacionCronogramaTareasController.class);
            }
            PaAfsPlanAperturaDTO planAperturaDTO = paAfsPlanAperturaRest.post(parametro, new ParameterizedTypeReference<PaAfsPlanAperturaDTO>() {
            }, NHSPDDConstantes.CORE_CONTROLLER_PAPROGRAMACION_OBTENER_PA_AFS_PLAN_APERTURA_POR_PLANIFICACION_Y_ENTIDAD_SOLAMENTE, NHSPDDConstantes.TIPO_CORE);

            return planAperturaDTO != null && planAperturaDTO.getIdApertura() != null && planAperturaDTO.getEstado().equals(NHSPDDConstantes.PLAN_APERTURA_ABIERTO_VALIDACION_VALIDADO);
        }
    }
}
