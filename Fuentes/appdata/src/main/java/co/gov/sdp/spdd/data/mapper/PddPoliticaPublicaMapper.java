package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoliticaDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPoliticaPublicaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPolitica;
import co.gov.sdp.spdd.data.model.ip.PddPoliticaPublica;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddPoliticaPublica y PddPoliticaPublicaDTO
 * @author eleal@sumset.com
 * @version 1.0 08/06/20
 */
@Mapper
public interface PddPoliticaPublicaMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad PddPoliticaPublica a un dto
	 * @param pddPoliticaPublica Objeto de tipo PddPoliticaPublica con la entidad que se desea mapear
	 * @return un objeto de tipo PddPoliticaPublicaDTO mapeado
     */
	@Mapping(source = "idPolPub", target = "idPolPub")
	@Mapping(source = "codPolitica", target = "codPolitica")
	@Mapping(source = "politica", target = "politica")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "stringPlanDesarrollo")
	PddPoliticaPublicaDTO pddPoliticaPublicaEntityToDTO(PddPoliticaPublica pddPoliticaPublica);
	
    /**
	 * Metodo que permite Mapear un PddPoliticaPublicaDTO a una entidad
	 * @param pddPoliticaPublicaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idPolPub", target = "idPolPub")
	@Mapping(source = "codPolitica", target = "codPolitica")
	@Mapping(source = "politica", target = "politica")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	PddPoliticaPublica pddPoliticaPublicaDTOToEntity(PddPoliticaPublicaDTO pddPoliticaPublicaDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PddPoliticaPublica a una lista de DTO
	 * @param listaPddPoliticaPublica lista que se desea mapear a un DTO
	 * @return una lista de objetos PddPoliticaPublicaDTO mapeados
     */
    List<PddPoliticaPublicaDTO> pddPoliticaPublicaEntitiesToDTO(List<PddPoliticaPublica> listaPddPoliticaPublica);

    /**
	 * Metodo que mapea una lista de PddPoliticaPublicaDTO a entidades de tipo PddPoliticaPublica
	 * @param listaPddPoliticaPublicaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddPoliticaPublica> pddPoliticaPublicaDTOToEntities(List<PddPoliticaPublicaDTO> listaPddPoliticaPublicaDTO);


}
