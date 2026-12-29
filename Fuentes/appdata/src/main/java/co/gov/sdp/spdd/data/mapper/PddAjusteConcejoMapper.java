package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddAjusteConcejoDTO;
import co.gov.sdp.spdd.data.model.ip.PddAjusteConcejo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddAjusteConcejo y PddAjusteConcejoDTO
 * @author eleal@sumset.com
 * @version 1.0 06/07/20
 */
@Mapper
public interface PddAjusteConcejoMapper extends Serializable{

	/**
	 * Metodo que permite mapear la entidad PddAjusteConcejo a un dto
	 * @param pddAjusteConsejo Objeto de tipo PddAjusteConcejo con la entidad que se desea mapear
	 * @return un objeto de tipo PddAjusteConcejoDTO mapeado
	 */
	@Mapping(source = "idAjuste", target = "idAjuste")
	@Mapping(source = "fechaRegistro", target = "fechaRegistro", dateFormat = "dd/MM/yyyy hh:mm:ss")
	@Mapping(source = "codUsuario", target = "codUsuario")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "idPlanDesarrollo.nombrePlan", target = "nombrePlan")
	PddAjusteConcejoDTO pddAjusteConsejoEntityToDTO(PddAjusteConcejo pddAjusteConsejo);

	/**
	 * Metodo que permite Mapear un PddAjusteConcejoDTO a una entidad
	 * @param pddAjusteConsejoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idAjuste", target = "idAjuste")
	@Mapping(source = "fechaRegistro", target = "fechaRegistro",dateFormat = "yyyy-MM-dd ss:mm:hh")
	@Mapping(source = "codUsuario", target = "codUsuario")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	PddAjusteConcejo pddAjusteConsejoDTOToEntity(PddAjusteConcejoDTO pddAjusteConsejoDTO);

	/**
	 * Metodo que mapea una lista de entidades PddAjusteConcejo a una lista de DTO
	 * @param listaAjusteConsejo lista que se desea mapear a un DTO
	 * @return una lista de objetos PddAjusteConcejoDTO mapeados
	 */
	List<PddAjusteConcejoDTO> pddAjusteConsejoEntitiesToDTO(List<PddAjusteConcejo> listaAjusteConsejo);

	/**
	 * Metodo que mapea una lista de PddAjusteConcejoDTO a entidades de tipo PddAjusteConcejo
	 * @param listaAjusteCosejoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddAjusteConcejo> pddAjusteConsejoDTOToEntities(List<PddAjusteConcejoDTO> listaAjusteCosejoDTO);

}
