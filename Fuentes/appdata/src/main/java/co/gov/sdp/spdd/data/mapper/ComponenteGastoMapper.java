package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ComponenteGastoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.ComponenteGasto;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ComponenteGasto y ComponenteGastoDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {ArgumentoListaSimpleMapper.class})
public interface ComponenteGastoMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@BeforeMapping
	default void beforeMapping(@MappingTarget ComponenteGastoDTO target,
			ComponenteGasto source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else  {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}
	}

    /**
     * Metodo que permite mapear la entidad ComponenteGasto a un dto
     * @param componenteGasto Objeto de tipo ComponenteGasto con la entidad que se desea mapear
     * @return un objeto de tipo ComponenteGastoDTO mapeado
     */
    @Mapping(source = "idComponenteGasto", target = "idComponenteGasto")
    @Mapping(source = "codigoComponente", target = "codigoComponente")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "nombreComponente", target = "nombreComponente")
    @Mapping(source = "idLsTipoProyecto.idArgumento", target = "idLsTipoProyecto")
    @Mapping(source = "idLsTipoProyecto.resultado", target = "tipoProyecto")
    ComponenteGastoDTO componenteGastoEntityToDTO(ComponenteGasto componenteGasto);

    /**
     * Metodo que permite Mapear un ComponenteGastoDTO a una entidad
     * @param componenteGastoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idComponenteGasto", target = "idComponenteGasto")
    @Mapping(source = "codigoComponente", target = "codigoComponente")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "nombreComponente", target = "nombreComponente")
    @Mapping(source = "idLsTipoProyecto", target = "idLsTipoProyecto.idArgumento")
    ComponenteGasto componenteGastoDTOToEntity(ComponenteGastoDTO componenteGastoDTO);

    /**
     * Metodo que mapea una lista de entidades ComponenteGasto a una lista de DTO
     * @param componenteGastoDTO lista que se desea mapear a un DTO
     * @return una lista de objetos ComponenteGastoDTO mapeados
     */
    List<ComponenteGastoDTO> componenteGastoEntitiesToDTO(List<ComponenteGasto> componenteGastoDTO);

    /**
     * Metodo que mapea una lista de ComponenteGastoDTO a entidades de tipo ComponenteGasto
     * @param componenteGastoDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ComponenteGasto> componenteGastoDTOToEntities(List<ComponenteGastoDTO> componenteGastoDTO);
}
