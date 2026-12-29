package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegCondHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiSegCondHis y PaActUbiSegCondHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiSegCondHisMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PaActUbiSegCondHis a un dto
	 * @param paActUbiSegCondHis Objeto de tipo PaActUbiSegCondHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiSegCondHisDTO mapeado
     */
	@Mapping(source = "idSegCond.idSegCond", target = "idSegCond")
	@Mapping(source = "cantidad", target = "cantidad")
	@Mapping(source = "idSegPob.idSegPob.idSegPob", target = "idSegPob")
	@Mapping(source = "idEtGrupo.idEtGrupo.idEtGrupo", target = "idEtGrupo")
	@Mapping(source = "idEtGrupo.idEtnico.idLsEtnico.resultado", target = "stringCondicionPoblacional")
	@Mapping(source = "idSegCond.version", target = "version")
	PaActUbiSegCondHisDTO paActUbiSegCondHisEntityToDTO(PaActUbiSegCondHis paActUbiSegCondHis);
	
	/**
	 * Metodo que permite Mapear un PaActUbiSegCondHisDTO a una entidad
	 * @param paActUbiSegCondHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idSegCond", target = "idSegCond.idSegCond")
	@Mapping(source = "cantidad", target = "cantidad")
	@Mapping(source = "idSegPob", target = "idSegPob.idSegPob.idSegPob")
	@Mapping(source = "idEtGrupo", target = "idEtGrupo.idEtGrupo.idEtGrupo")
	@Mapping(source = "version", target = "idSegCond.version")
	PaActUbiSegCondHis paActUbiSegCondHisDTOToEntity(PaActUbiSegCondHisDTO paActUbiSegCondHisDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PaActUbiSegCondHis a una lista de DTO
	 * @param listaPaActUbiSegCond lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiSegCondHisDTO mapeados
     */
    List<PaActUbiSegCondHisDTO> paActUbiSegCondHisEntitiesToDTO(List<PaActUbiSegCondHis> listaPaActUbiSegCond);

    /**
	 * Metodo que mapea una lista de PaActUbiSegCondHisDTO a entidades de tipo PaActUbiSegCondHis
	 * @param listaPaActUbiSegCondDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaActUbiSegCondHis> paActUbiSegCondHisDTOToEntities(List<PaActUbiSegCondHisDTO> listaPaActUbiSegCondDTO);

}
