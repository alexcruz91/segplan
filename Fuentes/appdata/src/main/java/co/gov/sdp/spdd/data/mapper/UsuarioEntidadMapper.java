package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.UsuarioEntidad;
import co.gov.sdp.spdd.data.model.ip.PddPrbValoracion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre UsuarioEntidad y UsuarioEntidadDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {EntidadMapper.class})
public interface UsuarioEntidadMapper extends Serializable {
	
	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget UsuarioEntidadDTO target,UsuarioEntidad source) {
		if (source.getModificarDatos() == 1) 
			target.setStringModificar(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		else
			target.setStringModificar(NHSPDDConstantes.ESTADO_STRING_INACTIVO);

	}

    /**
     * Metodo que permite mapear la entidad UsuarioEntidad a un dto
     * @param usuarioEntidad Objeto de tipo UsuarioEntidad con la entidad que se desea mapear
     * @return un objeto de tipo UsuarioEntidadDTO mapeado
     */
    @Mapping(source = "idUsuarioEntidad", target = "idUsuarioEntidad")
    @Mapping(source = "codigoUsuario", target = "codigoUsuario")
    @Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "modificarDatos", target = "modificarDatos")
    @Mapping(source = "codigoEntidad.idBancoProyecto.idBancoProyecto", target = "idBancoProyecto")
    @Mapping(source = "codigoEntidad.idBancoProyecto.nombre", target = "stringBancoProyecto")
    @Mapping(source = "codigoEntidad.idLsClasificacion.idArgumento",target = "idLsClasificacionEntidad")
    @Mapping(target = "stringModificar", ignore = true)
    UsuarioEntidadDTO usuarioEntidadEntityToDTO(UsuarioEntidad usuarioEntidad);

    /**
     * Metodo que permite Mapear un UsuarioEntidadDTO a una entidad
     * @param usuarioEntidadDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idUsuarioEntidad", target = "idUsuarioEntidad")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
    @Mapping(source = "codigoUsuario", target = "codigoUsuario")
    @Mapping(source = "modificarDatos", target = "modificarDatos")
    UsuarioEntidad usuarioEntidadDTOToEntity(UsuarioEntidadDTO usuarioEntidadDTO);

    /**
     * Metodo que mapea una lista de entidades UsuarioEntidadDTO a una lista de DTO
     * @param usuarioEntidadDTO lista que se desea mapear a un DTO
     * @return una lista de objetos UsuarioEntidad mapeados
     */
    List<UsuarioEntidad> usuarioEntidadDTOToEntities(List<UsuarioEntidadDTO> usuarioEntidadDTO);

    /**
     * Metodo que mapea una lista de UsuarioEntidad a entidades de tipo UsuarioEntidadDTO
     * @param usuarioEntidad lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<UsuarioEntidadDTO> usuarioEntidadDTOEntitiesToDTO(List<UsuarioEntidad> usuarioEntidad);
}
