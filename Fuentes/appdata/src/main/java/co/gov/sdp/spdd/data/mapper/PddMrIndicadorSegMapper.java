package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddMrIndicadorSegDTO;
import co.gov.sdp.spdd.data.model.ip.PddMrIndicadorSeg;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMrIndicadorSeg y PddMrIndicadorSegDTO
 * @author eleal@sumset.com
 * @version 1.0 23/10/20
 */
@Mapper
public interface PddMrIndicadorSegMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PddMrIndicadorSeg a un dto
	 * @param pddMrIndicadorSeg Objeto de tipo PddMrIndicadorSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PddMrIndicadorSegDTO mapeado
	 */
	@Mapping(source = "idMrIndSeg", target = "idMrIndSeg")
	@Mapping(source = "fechaRegistro", target = "fechaRegistro", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaSeguimiento", target = "fechaSeguimiento", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "programacion", target = "programacion")
	@Mapping(source = "ejecucionAcumulada", target = "ejecucionAcumulada")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idIndMR.idIndProxy", target = "idIndMR")
	@Mapping(source = "avance", target = "avance")
	PddMrIndicadorSegDTO pddMrIndicadorSegEntityToDTO(PddMrIndicadorSeg pddMrIndicadorSeg);

	/**
	 * Metodo que permite Mapear un PddMrIndicadorSegDTO a una entidad
	 * @param pddMrIndicadorSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idMrIndSeg", target = "idMrIndSeg")
	@Mapping(source = "fechaRegistro", target = "fechaRegistro", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaSeguimiento", target = "fechaSeguimiento", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "programacion", target = "programacion")
	@Mapping(source = "ejecucionAcumulada", target = "ejecucionAcumulada")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idIndMR", target = "idIndMR.idIndProxy")
	@Mapping(source = "avance", target = "avance")
	PddMrIndicadorSeg pddMetaResultadoSegDTOToEntity(PddMrIndicadorSegDTO pddMrIndicadorSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMrIndicadorSeg a una lista de DTO
	 * @param listPddMrIndicadorSeg lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMrIndicadorSegDTO mapeados
	 */
	List<PddMrIndicadorSegDTO> pddMrIndicadorSegEntitiesToDTO(List<PddMrIndicadorSeg> listPddMrIndicadorSeg);

	/**
	 * Metodo que mapea una lista de PddMrIndicadorSegDTO a entidades de tipo PddMrIndicadorSeg
	 * @param listPddMrIndicadorSegDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMrIndicadorSeg> pddMrIndicadorSegDTOToEntities(List<PddMrIndicadorSegDTO> listPddMrIndicadorSegDTO);

}
