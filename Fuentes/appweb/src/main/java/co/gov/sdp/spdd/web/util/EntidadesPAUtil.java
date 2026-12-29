package co.gov.sdp.spdd.web.util;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

/**
 * Clase util creada en la versión 1.300 para verificar las entidades que el usuario puede asignar en PA
 * @author Freddy Sabogal
 * @version 1.0 02/07/2021
 */
@Component
public class EntidadesPAUtil {

    @Autowired
    private ObjectMapper mapper;

    @Autowired
    private MetodosRest<GenericoDTO> listaGenerico;

    /**
     * Método que obtiene la lista de entidades del usuario con permiso de editar datos
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto listaUsuarioEntidadDTO con la información correspondiente
     */
    public List<UsuarioEntidadDTO> obtenerEntidadesParaAsignarPA(String usuarioSesion) {
        UsuarioEntidadDTO usuarioEntidad = new UsuarioEntidadDTO();
        usuarioEntidad.setCodigoUsuarioBusqueda(usuarioSesion);
        String parametro3 = "";
        try {
            parametro3 = mapper.writeValueAsString(usuarioEntidad);
        } catch (JsonProcessingException e) {
            e.printStackTrace();
        }

        GenericoDTO entidadesUsuario = listaGenerico.post(parametro3, new ParameterizedTypeReference<GenericoDTO>() {
                }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO_SOLO_ASIGNADAS,
                NHSPDDConstantes.TIPO_CORE);

        TypeReference<List<UsuarioEntidadDTO>> typeUsuarioEntidadDTO = new TypeReference<List<UsuarioEntidadDTO>>() {
        };
        List<UsuarioEntidadDTO> listaUsuarioEntidadDTO = mapper.convertValue(entidadesUsuario.getLstObjectsDTO(), typeUsuarioEntidadDTO);

        if (listaUsuarioEntidadDTO == null || listaUsuarioEntidadDTO.isEmpty()) {
            usuarioEntidad.setCodigoUsuarioBusqueda(null);
            try {
                parametro3 = mapper.writeValueAsString(usuarioEntidad);
            } catch (JsonProcessingException e) {
                e.printStackTrace();
            }

            entidadesUsuario = listaGenerico.post(parametro3, new ParameterizedTypeReference<GenericoDTO>() {
                    }, NHSPDDConstantes.CORE_CONTROLLER_ADMINISTRACION_POST_CONSULTAR_TODOS_USUARIOENTIDAD_FILTRADO_SOLO_ASIGNADAS,
                    NHSPDDConstantes.TIPO_CORE);
            listaUsuarioEntidadDTO = mapper.convertValue(entidadesUsuario.getLstObjectsDTO(), typeUsuarioEntidadDTO);
            Set<UsuarioEntidadDTO> set = listaUsuarioEntidadDTO.stream()
                    .collect(Collectors.toCollection(() ->
                            new TreeSet<>(Comparator.comparing(UsuarioEntidadDTO::getCodigoEntidad))));
            listaUsuarioEntidadDTO.clear();
            CollectionUtils.addAll(listaUsuarioEntidadDTO, set);
        }
        return listaUsuarioEntidadDTO;
    }

    /**
     * Implementación del metodo para obtener entidades concatenadas bp
     * @param usuarioSesion     String que contiene informacion sobre el usuario que esta realizando la consulta
     * @return objeto entidadesConcatenadas con la información correspondiente
     */
    public String obtenerEntidadesConcatenadasBP(String usuarioSesion) {
        List<UsuarioEntidadDTO> entidadesUsuario = obtenerEntidadesParaAsignarPA(usuarioSesion);
        String entidadesConcatenadas = null;
        AtomicReference<String> atomicCodigoEntidades = new AtomicReference<>("");
        if (!CollectionUtils.isEmpty(entidadesUsuario)) {
            entidadesUsuario.forEach(entidadUsuario -> atomicCodigoEntidades.getAndUpdate(v -> v + ";" + entidadUsuario.getCodigoEntidad()));
            entidadesConcatenadas = atomicCodigoEntidades.get().substring(1);
        }
        return entidadesConcatenadas;
    }
}
