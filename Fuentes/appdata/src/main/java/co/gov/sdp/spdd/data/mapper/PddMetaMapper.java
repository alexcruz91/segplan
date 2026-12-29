package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaDTO;
import co.gov.sdp.spdd.data.model.ip.PddMeta;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMeta y PddMetaDTO
 * @author Alexander Leal
 * @version 1.0 26/02/20
 */
@Mapper
public interface PddMetaMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PddMeta a un dto
	 * @param pddMeta Objeto de tipo PddMeta con la entidad que se desea mapear
	 * @return un objeto de tipo PddMetaDTO mapeado
	 */
	@Mapping(source = "idMeta", target = "idMeta")
	@Mapping(source = "meta", target = "meta")
	@Mapping(source = "idTipoMetaLs.idArgumento", target = "idTipoMetaLs")
	@Mapping(source = "idTipoMetaLs.resultado", target = "nombreidTipoMetaLs")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idEspecifico.idEspecifico", target = "idEspecifico")
	@Mapping(source = "idEspecifico.descripcion",target ="stringEspecifico")
	PddMetaDTO pddMetaEntityToDTO(PddMeta pddMeta);

	/**
	 * Metodo que permite Mapear un PddMetaDTO a una entidad
	 * @param pddMetaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMeta", target = "idMeta")
	@Mapping(source = "meta", target = "meta")
	@Mapping(source = "idTipoMetaLs", target = "idTipoMetaLs.idArgumento")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idEspecifico", target = "idEspecifico.idEspecifico")
	PddMeta pddMetaDTOToEntity(PddMetaDTO pddMetaDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMeta a una lista de DTO
	 * @param pddMeta lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMetaDTO mapeados
	 */
	List<PddMetaDTO> pddMetaEntitiesToDTO(List<PddMeta> pddMeta);

	/**
	 * Metodo que mapea una lista de PddMetaDTO a entidades de tipo PddMeta
	 * @param pddMetaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMeta> pddMetaDTOToEntities(List<PddMetaDTO> pddMetaDTO);

}
