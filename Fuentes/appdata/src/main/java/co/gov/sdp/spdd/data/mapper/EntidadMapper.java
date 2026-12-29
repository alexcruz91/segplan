package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.spdd.data.model.afs.Entidad;
import co.gov.sdp.spdd.data.model.ip.PddPrbValoracion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre Entidad y EntidadDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {BancoDeProyectoMapper.class})
public interface EntidadMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@AfterMapping
	default void afterMapping(@MappingTarget Entidad target,EntidadDTO source)
	{
		if (source.getIdBancoProyecto() == null)
			target.setIdBancoProyecto(null);
		if (source.getIdLsAsociacion() == null)
			target.setIdLsAsociacion(null);
		if (source.getIdLsClasificacion() == null)
			target.setIdLsClasificacion(null);
	}

    /**
     * Metodo que permite mapear la entidad Entidad a un dto
     * @param entidad Objeto de tipo Entidad con la entidad que se desea mapear
     * @return un objeto de tipo EntidadDTO mapeado
     */
    @Mapping(source = "codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "gestionProyectos", target = "gestionProyectos")
    @Mapping(source = "gestionUsuarios", target = "gestionUsuarios")
    @Mapping(source = "idLsClasificacion.idArgumento", target = "idLsClasificacion")
    @Mapping(source = "idLsClasificacion.argumento", target = "stringClasificacion")
    @Mapping(source = "idLsClasificacion.resultado", target = "resultadoLsClasificacion")
    @Mapping(source = "idLsAsociacion.idArgumento", target = "idLsAsociacion")
    @Mapping(source = "idLsAsociacion.resultado", target = "stringAsociacion")
    @Mapping(source = "idLsAsociacion.argumento", target = "argumentoLsAsociacion")
    @Mapping(source = "idBancoProyecto.idBancoProyecto", target = "idBancoProyecto")
    @Mapping(source = "idBancoProyecto.nombre", target = "stringBancoProyecto")
    EntidadDTO entidadEntityToDTO(Entidad entidad);

    /**
     * Metodo que permite Mapear un EntidadDTO a una entidad
     * @param entidadDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "gestionProyectos", target = "gestionProyectos")
    @Mapping(source = "gestionUsuarios", target = "gestionUsuarios")
    @Mapping(source = "idLsClasificacion", target = "idLsClasificacion.idArgumento")
    @Mapping(source = "idLsAsociacion", target = "idLsAsociacion.idArgumento")
    @Mapping(source = "idBancoProyecto", target = "idBancoProyecto.idBancoProyecto")
    Entidad entidadDTOToEntity(EntidadDTO entidadDTO);

    /**
     * Metodo que mapea una lista de entidades Entidad a una lista de DTO
     * @param entidad lista que se desea mapear a un DTO
     * @return una lista de objetos EntidadDTO mapeados
     */
    List<EntidadDTO> entidadEntitiesToDTO(List<Entidad> entidad);

    /**
     * Metodo que mapea una lista de EntidadDTO a entidades de tipo Entidad
     * @param entidadDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<Entidad> entidadDTOToEntities(List<EntidadDTO> entidadDTO);

}
