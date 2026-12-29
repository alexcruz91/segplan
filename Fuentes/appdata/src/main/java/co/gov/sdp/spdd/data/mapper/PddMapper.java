package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.Pdd;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre Pdd y PddDTO
 * @author Alexander Leal
 * @version 1.0 18/02/20
 */
@Mapper(uses = { ArgumentoListaSimpleMapper.class })
public interface PddMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget Pdd target, PddDTO source) {
		if (source.getIdLsAdoptado() == null)
			target.setIdLsAdoptado(null);
		if (source.getIdLsNiveles() == null)
			target.setIdLsNiveles(null);
		if (source.getIdLsEstadoPlan() == null)
			target.setIdLsEstadoPlan(null);
		if (source.getIdLsAvanceSgr() == null)
			target.setIdLsAvanceSgr(null);

	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void BeforeMapping(@MappingTarget PddDTO target, Pdd source) {
		if (source.getVersion().equals("1")) {
			target.setStringVersion("CTPD");
		} else if (source.getVersion().equals("2")) {
			target.setStringVersion("CB");
		} else if (source.getVersion().equals("3")) {
			target.setStringVersion("Ajustada-Final");
		} else if (source.getVersion().equals("4")) {
			target.setStringVersion("Versión aprobada");
		} else if (source.getVersion().equals("5")) {
			target.setStringVersion("Versión aprobada");
		}
		
		if(source.getEstadoPg().equals(1L))
		{
			target.setStringEstadoPg("Activo");
		}
		else if (source.getEstadoPg().equals(2L))
		{
			target.setStringEstadoPg("Inactivo");
		}
	}

	/**
	 * Metodo que permite mapear la entidad Pdd a un dto
	 * @param pdd Objeto de tipo Pdd con la entidad que se desea mapear
	 * @return un objeto de tipo PddDTO mapeado
	 */
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(target = "nombreConcatenado", expression = "java(pdd.getIdPlanDesarrollo() + \" - \" + pdd.getNombrePlan())")
	@Mapping(source = "nombrePlan", target = "nombrePlan")
	@Mapping(source = "siglaPlan", target = "siglaPlan")
	@Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
	@Mapping(source = "fechaActo", target = "fechaActo", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "yearInicio", target = "yearInicio")
	@Mapping(source = "nombreAlcalde", target = "nombreAlcalde")
	@Mapping(source = "correoAlcalde", target = "correoAlcalde")
	@Mapping(source = "programaGobierno", target = "programaGobierno")
	@Mapping(source = "yearFinal", target = "yearFinal")
	@Mapping(source = "idLsAdoptado.idArgumento", target = "idLsAdoptado")
	@Mapping(source = "idLsAdoptado.resultado", target = "stringAdoptado")
	@Mapping(source = "idLsAvanceSgr.idArgumento", target = "idLsAvanceSgr")
	@Mapping(source = "idLsAvanceSgr.resultado", target = "stringAvanceSgr")
	@Mapping(source = "idLsEstadoPlan.idArgumento", target = "idLsEstadoPlan")
	@Mapping(source = "idLsEstadoPlan.resultado", target = "estadoPlan")
	@Mapping(source = "idLsEstadoPlan.argumento", target = "argumentoEstadoPlan")
	@Mapping(source = "idLsNiveles.idArgumento", target = "idLsNiveles")
	@Mapping(source = "idLsNiveles.resultado", target = "stringNiveles")
	@Mapping(source = "version", target = "version")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "bloqueoCarga", target = "bloqueoCarga")
	@Mapping(source = "estadoPg", target = "estadoPg")
	@Mapping(source = "copiaPdl", target = "copiaPdl")
	@Mapping(source = "fechaArmoniza", target = "fechaArmoniza", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "estadoArmoniza", target = "estadoArmoniza")
	PddDTO pddEntityToDTO(Pdd pdd);

	/**
	 * Metodo que permite Mapear un PddDTO a una entidad
	 * @param pddDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "nombrePlan", target = "nombrePlan")
	@Mapping(source = "siglaPlan", target = "siglaPlan")
	@Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
	@Mapping(source = "fechaActo", target = "fechaActo", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "yearInicio", target = "yearInicio")
	@Mapping(source = "nombreAlcalde", target = "nombreAlcalde")
	@Mapping(source = "correoAlcalde", target = "correoAlcalde")
	@Mapping(source = "programaGobierno", target = "programaGobierno")
	@Mapping(source = "yearFinal", target = "yearFinal")
	@Mapping(source = "idLsAdoptado", target = "idLsAdoptado.idArgumento")
	@Mapping(source = "idLsAvanceSgr", target = "idLsAvanceSgr.idArgumento")
	@Mapping(source = "idLsEstadoPlan", target = "idLsEstadoPlan.idArgumento")
	@Mapping(source = "idLsNiveles", target = "idLsNiveles.idArgumento")
	@Mapping(source = "version", target = "version")
	@Mapping(source = "bloqueoCarga", target = "bloqueoCarga")
	@Mapping(source = "estadoPg", target = "estadoPg")
	@Mapping(source = "copiaPdl", target = "copiaPdl")
	@Mapping(source = "fechaArmoniza", target = "fechaArmoniza", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "estadoArmoniza", target = "estadoArmoniza")
	Pdd pddDTOToEntity(PddDTO pddDTO);

	/**
	 * Metodo que mapea una lista de entidades Pdd a una lista de DTO
	 * @param pdd lista que se desea mapear a un DTO
	 * @return una lista de objetos PddDTO mapeados
	 */
	List<PddDTO> pddEntitiesToDTO(List<Pdd> pdd);

	/**
	 * Metodo que mapea una lista de PddDTO a entidades de tipo Pdd
	 * @param pddDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<Pdd> pddDTOToEntities(List<PddDTO> pddDTO);

}
