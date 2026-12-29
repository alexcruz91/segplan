package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.EquipamientoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.Equipamento;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre Equipamiento y EquipamientoDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {ArgumentoListaSimpleMapper.class})
public interface EquipamientoMapper extends Serializable {

	/**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
     * la variable estado.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget EquipamientoDTO target,
			Equipamento source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else  {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}
	}
	
    /**
     * Metodo que permite mapear la entidad Equipamento a un dto
     * @param equipamiento Objeto de tipo Equipamento con la entidad que se desea mapear
     * @return un objeto de tipo EquipamientoDTO mapeado
     */
    @Mapping(source = "idEquipamento", target = "idEquipamento")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "idLsCategoria.idArgumento", target = "idLsCategoria")
    @Mapping(source = "idLsSector.idArgumento", target = "idLsSector")
    @Mapping(source = "idLsCategoria.resultado", target = "nombreCategoria")
    @Mapping(source = "idLsSector.resultado", target = "nombreSector")
    EquipamientoDTO equipamientoEntityToDTO(Equipamento equipamiento);

    /**
     * Metodo que permite Mapear un EquipamientoDTO a una entidad
     * @param equipamientoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idEquipamento", target = "idEquipamento")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "idLsCategoria", target = "idLsCategoria.idArgumento")
    @Mapping(source = "idLsSector", target = "idLsSector.idArgumento")
    Equipamento equipamientoDTOToEntity(EquipamientoDTO equipamientoDTO);

    /**
     * Metodo que mapea una lista de entidades Equipamento a una lista de DTO
     * @param equipamiento lista que se desea mapear a un DTO
     * @return una lista de objetos EquipamientoDTO mapeados
     */
    List<EquipamientoDTO> equipamientoEntitiesToDTO(List<Equipamento> equipamiento);

    /**
     * Metodo que mapea una lista de EquipamientoDTO a entidades de tipo Equipamento
     * @param equipamientoDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<Equipamento> equipamientoDTOToEntities(List<EquipamientoDTO> equipamientoDTO);
}
