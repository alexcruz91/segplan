package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvProductoDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPolitica;
import co.gov.sdp.spdd.data.model.bp.BpProyInvProducto;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvPolitica y BpProyInvPoliticaDTO
 * @author eleal@sumset.com
 * @version 1.0 08/06/20
 */
@Mapper
public interface BpProyInvPoliticaMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad BpProyInvPolitica a un dto
	 * @param bpProyInvPolitica Objeto de tipo BpProyInvPoblacion con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvPoliticaDTO mapeado
     */
	@Mapping(source = "idProyPolitica", target = "idProyPolitica")
	@Mapping(source = "idPolPub.idPolPub", target = "idPolPub")
	@Mapping(source = "idPolPub.politica", target = "stringPolPub")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
	@Mapping(source = "idProyPoliticaPadre", target = "idProyPoliticaPadre")
	BpProyInvPoliticaDTO bpProyInvPoliticaEntityToDTO(BpProyInvPolitica bpProyInvPolitica);
	
    /**
	 * Metodo que permite Mapear un BpProyInvPoliticaDTO a una entidad
	 * @param bpProyInvPoliticaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idProyPolitica", target = "idProyPolitica")
	@Mapping(source = "idPolPub", target = "idPolPub.idPolPub")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "idProyPoliticaPadre", target = "idProyPoliticaPadre")
	BpProyInvPolitica bpProyInvPoliticaDTOToEntity(BpProyInvPoliticaDTO bpProyInvPoliticaDTO);
	
    /**
	 * Metodo que mapea una lista de entidades BpProyInvPolitica a una lista de DTO
	 * @param listaBpProyInvPolitica lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvPoliticaDTO mapeados
     */
    List<BpProyInvPoliticaDTO> bpProyInvPoliticaEntitiesToDTO(List<BpProyInvPolitica> listaBpProyInvPolitica);

    /**
	 * Metodo que mapea una lista de BpProyInvPoliticaDTO a entidades de tipo BpProyInvPolitica
	 * @param listaBpProyInvPoliticaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvPolitica> bpProyInvPoliticaDTOToEntities(List<BpProyInvPoliticaDTO> listaBpProyInvPoliticaDTO);


}
