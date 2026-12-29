package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;

/**
 * Interface mapper de la clase Argumento Lista Simple
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {ListaSimpleMapper.class})
public interface ArgumentoListaSimpleMapper extends Serializable {
	
	/**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
     * la variable estado.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget ArgumentoListaSimpleDTO target,
			ArgumentoListaSimple source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else  {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}
	}

    /**
     * Metodo que mapea una entidad a un dto
     * @param argumentoListaSimple Objeto de tipo ArgumentoListaSimple con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
    @Mapping(source = "idArgumento", target = "idArgumento")
    @Mapping(source = "argumento", target = NHSPDDConstantes.ARGUMENTO)
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "resultado", target = "resultado")
    @Mapping(source = "idListaSimple.idListaSimple", target = "idListaSimple")
    ArgumentoListaSimpleDTO argumentoListaSimpleEntityToDTO(ArgumentoListaSimple argumentoListaSimple);

    /**
     * Metodo que mapea un dto a una entidad
     * @param argumentoListaSimpleDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
    @Mapping(source = "idArgumento", target = "idArgumento")
    @Mapping(source = "argumento", target = NHSPDDConstantes.ARGUMENTO)
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "resultado", target = "resultado")
    @Mapping(source = "idListaSimple", target = "idListaSimple.idListaSimple")
    ArgumentoListaSimple argumentoListaSimpleDTOToEntity(ArgumentoListaSimpleDTO argumentoListaSimpleDTO);

    /**
     * Metodo que mapea una lista tipo argumentosimple a una lista tipo dto
     * @param argumentosListaSimple lista de argumentosimple que se desea mapear a dto
     * @return una lista dto mapeada a partir de la lista
     */
    List<ArgumentoListaSimpleDTO> argumentoListaSimpleEntitiesToDTO(List<ArgumentoListaSimple> argumentosListaSimple);

    /**
     * Metodo que mapea una lista argumentolistasimpleDTO a una lista argumentolistasimple
     * @param argumentosListaSimpleDTO lista dto que se desea mapear a entidad argumentolistasimple
     * @return una lista tipo argumentolistasimple a partir del dto
     */
    List<ArgumentoListaSimple> argumentoListaSimpleDTOToEntities(List<ArgumentoListaSimpleDTO> argumentosListaSimpleDTO);
}
