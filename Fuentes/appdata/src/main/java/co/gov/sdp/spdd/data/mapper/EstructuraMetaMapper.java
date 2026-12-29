package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.EstructuraMetaDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.EstructuraMeta;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre EstructuraMeta y EstructuraMetaDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = { ArgumentoListaSimpleMapper.class })
public interface EstructuraMetaMapper extends Serializable {

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget EstructuraMetaDTO target, EstructuraMeta source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}

		if (source.getTipo() == 0) {
			target.setStringTipo(NHSPDDConstantes.TIPO_PI);
		} else {
			target.setStringTipo(NHSPDDConstantes.TIPO_PD);
		}
	}

	/**
	 * Metodo que permite mapear la entidad EstructuraMeta a un dto
	 * @param estructuraMeta Objeto de tipo EstructuraMeta con la entidad que se desea mapear
	 * @return un objeto de tipo EstructuraMetaDTO mapeado
	 */
	@Mapping(source = "idEstructuraMetas", target = "idEstructuraMetas")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idLsUnidadMedida.idArgumento", target = "idLsUnidadMedida")
	@Mapping(source = "idLsVerbo.idArgumento", target = "idLsVerbo")
	@Mapping(source = "idLsUnidadMedida.resultado", target = "nombreUnidadMedida")
	@Mapping(source = "idLsVerbo.resultado", target = "nombreVerbo")
	@Mapping(source = "tipo", target = "tipo")
	EstructuraMetaDTO estructuraMetaEntityToDTO(EstructuraMeta estructuraMeta);

	/**
	 * Metodo que permite Mapear un EstructuraMetaDTO a una entidad
	 * @param estructuraMetaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idEstructuraMetas", target = "idEstructuraMetas")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida.idArgumento")
	@Mapping(source = "idLsVerbo", target = "idLsVerbo.idArgumento")
	@Mapping(source = "tipo", target = "tipo")
	EstructuraMeta estructuraMetaDTOToEntity(EstructuraMetaDTO estructuraMetaDTO);

	/**
	 * Metodo que mapea una lista de entidades EstructuraMeta a una lista de DTO
	 * @param estructurasMeta lista que se desea mapear a un DTO
	 * @return una lista de objetos EstructuraMetaDTO mapeados
	 */
	List<EstructuraMetaDTO> estructuraMetaEntitiesToDTO(List<EstructuraMeta> estructurasMeta);

	/**
	 * Metodo que mapea una lista de EstructuraMetaDTO a entidades de tipo EstructuraMeta
	 * @param estructurasMetaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<EstructuraMeta> estructuraMetaDTOToEntities(List<EstructuraMetaDTO> estructurasMetaDTO);
}
