package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoSegDTO;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.model.ip.PddMetaProductoSeg;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMetaProductoSeg y PddMetaProductoSegDTO
 * @author Nicolas Zuluaga
 * @version 1.0 30/10/20
 */
@Mapper
public interface PddMetaProductoSegMapper {

	/**
	 * Metodo que permite mapear la entidad PddMetaProductoSeg a un dto
	 * @param PddMetaProductoSeg Objeto de tipo PddMetaProductoSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PddMetaProductoSegDTO mapeado
	 */
	@Mapping(source = "idMpSeg", target = "idMpSeg")
	@Mapping(source = "retrasos", target = "retrasos")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "beneficios", target = "beneficios")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaCierre", target = "fechaCierre", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "estadoSeguimiento", target = "estadoSeguimiento")
	@Mapping(source = "idPlanificacion.idPlanificacion", target = "idPlanificacion")
	@Mapping(source = "idMetaProducto.idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idMetaProdInd.idMetaProdInd", target = "idMetaProdInd")
	PddMetaProductoSegDTO pddMetaProductoSegEntityToDTO(PddMetaProductoSeg PddMetaProductoSeg);

	/**
	 * Metodo que permite Mapear un PddMetaProductoSegDTO a una entidad
	 * @param pddMetaProductoSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMpSeg", target = "idMpSeg")
	@Mapping(source = "retrasos", target = "retrasos")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "beneficios", target = "beneficios")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaCierre", target = "fechaCierre", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "estadoSeguimiento", target = "estadoSeguimiento")
	@Mapping(source = "idMetaProducto", target = "idMetaProducto.idMetaProducto")
	@Mapping(source = "idPlanificacion", target = "idPlanificacion.idPlanificacion")
	@Mapping(source = "idMetaProdInd", target = "idMetaProdInd.idMetaProdInd")
	PddMetaProductoSeg pddMetaProductoSegDTOToEntity(PddMetaProductoSegDTO pddMetaProductoSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMetaProductoSeg a una lista de DTO
	 * @param listaPddMetaProductoSeg lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMetaProductoSegDTO mapeados
	 */
	List<PddMetaProductoSegDTO> pddMetaProductoSegEntitiesToDTO(List<PddMetaProductoSeg> listaPddMetaProductoSeg);

	/**
	 * Metodo que mapea una lista de PddMetaProductoSegDTO a entidades de tipo PddMetaProducto
	 * @param listaPddMetaProductoSegDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMetaProducto> pddMetaProductoSegDTOToEntities(List<PddMetaProductoSegDTO> listaPddMetaProductoSegDTO);
}
