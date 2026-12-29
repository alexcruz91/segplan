package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.TerritorializacionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.Territorializacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre Territorializacion y TerritorializacionDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {ArgumentoListaSimpleMapper.class})
public interface TerritorializacionMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
     * la variable estado.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@BeforeMapping
	default void beforeMapping(@MappingTarget TerritorializacionDTO target,
			Territorializacion source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else  {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}
	}
	
    /**
     * Metodo que permite mapear la entidad Territorializacion a un dto
     * @param territorializacion Objeto de tipo Territorializacion con la entidad que se desea mapear
     * @return un objeto de tipo TerritorializacionDTO mapeado
     */
    @Mapping(source = "idTerritorializacion", target = "idTerritorializacion")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "idLsBarrio.idArgumento", target = "idLsBarrio")
    @Mapping(source = "idLsLocalidad.idArgumento", target = "idLsLocalidad")
    @Mapping(source = "idLsLocalidad.argumento", target = "argumentoLocalidad")
    @Mapping(source = "idLsUpr.idArgumento", target = "idLsUpr")
    @Mapping(source = "idLsUpz.idArgumento", target = "idLsUpz")
    @Mapping(source = "idLsVereda.idArgumento", target = "idLsVereda")
    @Mapping(source = "idLsBarrio.resultado", target = "nombreBarrio", defaultValue = "no asignado")
    @Mapping(source = "idLsLocalidad.resultado", target = "nombreLocalidad")
    @Mapping(source = "idLsUpr.resultado", target = "nombreUpr", defaultValue = "no asignado")
    @Mapping(source = "idLsUpz.resultado", target = "nombreUpz", defaultValue = "no asignado")
    @Mapping(source = "idLsVereda.resultado", target = "nombreVereda", defaultValue = "no asignado")
    TerritorializacionDTO territorializacionEntityToDTO(Territorializacion territorializacion);

    /**
     * Metodo que permite Mapear un TerritorializacionDTO a una entidad
     * @param territorializacionDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idTerritorializacion", target = "idTerritorializacion")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "idLsBarrio", target = "idLsBarrio.idArgumento")
    @Mapping(source = "idLsLocalidad", target = "idLsLocalidad.idArgumento")
    @Mapping(source = "idLsUpr", target = "idLsUpr.idArgumento")
    @Mapping(source = "idLsUpz", target = "idLsUpz.idArgumento")
    @Mapping(source = "idLsVereda", target = "idLsVereda.idArgumento")
    Territorializacion territorializacionDTOToEntity(TerritorializacionDTO territorializacionDTO);

    /**
     * Metodo que mapea una lista de entidades Territorializacion a una lista de DTO
     * @param territorializaciones lista que se desea mapear a un DTO
     * @return una lista de objetos TerritorializacionDTO mapeados
     */
    List<TerritorializacionDTO> territorializacionEntitiesToDTO(List<Territorializacion> territorializaciones);

    /**
     * Metodo que mapea una lista de TerritorializacionDTO a entidades de tipo Territorializacion
     * @param territorializacionesDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<Territorializacion> territorializacionDTOToEntities(List<TerritorializacionDTO> territorializacionesDTO);

}
