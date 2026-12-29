package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoSegDTO;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultadoSeg;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre  PddMetaResultadoSeg y  PddMetaResultadoSegDTO
 * @author eleal@sumset.com
 * @version 1.0 23/10/20
 */
@Mapper
public interface PddMetaResultadoSegMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PddMetaResultadoSeg a un dto
	 * @param pddMetaResultadoSeg Objeto de tipo PddMetaResultadoSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PddMetaResultadoSegDTO mapeado
	 */
	@Mapping(source = "idPddMrSeg", target = "idPddMrSeg")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "analisis", target = "analisis")
	@Mapping(source = "idMetaResultado.idMetaResultado", target = "idMetaResultado")
	PddMetaResultadoSegDTO pddMetaResultadoSegEntityToDTO(PddMetaResultadoSeg pddMetaResultadoSeg);

	/**
	 * Metodo que permite Mapear un PddMetaResultadoSegDTO a una entidad
	 * @param pddMetaResultadoSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPddMrSeg", target = "idPddMrSeg")
	@Mapping(source = "fechaReporte", target = "fechaReporte", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "avance", target = "avance")
	@Mapping(source = "analisis", target = "analisis")
	@Mapping(source = "idMetaResultado", target = "idMetaResultado.idMetaResultado")
	PddMetaResultadoSeg pddMetaResultadoSegDTOToEntity(PddMetaResultadoSegDTO pddMetaResultadoSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMetaResultadoSeg a una lista de DTO
	 * @param listPddMetaResultadoSeg lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMetaResultadoSegDTO mapeados
	 */
	List<PddMetaResultadoSegDTO> pddMetaResultadoSegEntitiesToDTO(List<PddMetaResultadoSeg> listPddMetaResultadoSeg);

	/**
	 * Metodo que mapea una lista de PddMetaResultadoSegDTO a entidades de tipo PddMetaResultadoSeg
	 * @param listPddMetaResultadoSegDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMetaResultadoSeg> pddMetaResultadoSegDTOToEntities(List<PddMetaResultadoSegDTO> listPddMetaResultadoSegDTO);

}
