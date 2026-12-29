package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiSegCond;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiSegCond y PaActUbiSegCondDTO
 * @author Nicolas Zuluaga
 * @version 1.0 03/09/20
 */
@Mapper
public interface PaActUbiSegCondMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PaActUbiSegCond a un dto
	 * @param paActUbiSegCond Objeto de tipo PaActUbiSegCond con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiSegCondDTO mapeado
     */
	@Mapping(source = "idSegCond", target = "idSegCond")
	@Mapping(source = "cantidad", target = "cantidad")
	@Mapping(source = "idSegPob.idSegPob", target = "idSegPob")
	@Mapping(source = "idEtGrupo.idEtGrupo.idEtGrupo", target = "idEtGrupo")
	@Mapping(source = "idEtGrupo.idEtnico.idLsEtnico.resultado", target = "stringCondicionPoblacional")
	PaActUbiSegCondDTO paActUbiSegCondEntityToDTO(PaActUbiSegCond paActUbiSegCond);
	
    /**
	 * Metodo que permite Mapear un PaActUbiSegCondDTO a una entidad
	 * @param paActUbiSegCondDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idSegCond", target = "idSegCond")
	@Mapping(source = "cantidad", target = "cantidad")
	@Mapping(source = "idSegPob", target = "idSegPob.idSegPob")
	@Mapping(source = "idEtGrupo", target = "idEtGrupo.idEtGrupo.idEtGrupo")
	PaActUbiSegCond paActUbiSegCondDTOToEntity(PaActUbiSegCondDTO paActUbiSegCondDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PaActUbiSegCond a una lista de DTO
	 * @param listaPaActUbiSegCond lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiSegCondDTO mapeados
     */
    List<PaActUbiSegCondDTO> paActUbiSegCondEntitiesToDTO(List<PaActUbiSegCond> listaPaActUbiSegCond);

    /**
	 * Metodo que mapea una lista de PaActUbiSegCondDTO a entidades de tipo PaActUbiSegCond
	 * @param listaPaActUbiSegCondDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaActUbiSegCond> paActUbiSegCondDTOToEntities(List<PaActUbiSegCondDTO> listaPaActUbiSegCondDTO);

}
