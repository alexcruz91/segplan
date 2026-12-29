package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.CompromisoEstrategicoDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.CompromisoEstrategico;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre CompromisoEstrategico y CompromisoEstrategicoDTO
 * @author Alexander Leal
 * @version 1.0 28/02/20
 */
@Mapper(uses = {ArgumentoListaSimpleMapper.class})
public interface CompromisoEstrategicoMapper extends Serializable {
	
	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringEstado dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget CompromisoEstrategicoDTO target,CompromisoEstrategico source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else  {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}
	}
	
    /**
     * Metodo que permite mapear la entidad CompromisoEstrategico a un dto
     * @param compromisoEstrategico Objeto de tipo CompromisoEstrategico con la entidad que se desea mapear
     * @return un objeto de tipo CompromisoEstrategicoDTO mapeado
     */
    @Mapping(source = "idCompromiso", target = "idCompromiso")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "idLsEstrategico.idArgumento", target = "idCompromisoEstrategico")
    @Mapping(source = "idLsEstrategico.resultado", target = "nombreCompromisoEstrategico")
    @Mapping(source = "idLsTematica.idArgumento", target = "idTematica")
    @Mapping(source = "idLsTematica.resultado", target = "nombreTematica")
    @Mapping(target = "stringEstado", ignore = true)
    CompromisoEstrategicoDTO compromisoEstrategicoEntityToDTO(CompromisoEstrategico compromisoEstrategico);

    /**
     * Metodo que permite Mapear un CompromisoEstrategicoDTO a una entidad
     * @param compromisoEstrategicoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idCompromiso", target = "idCompromiso")
    @Mapping(source = "estado", target = "estado")
    @Mapping(source = "idCompromisoEstrategico", target = "idLsEstrategico.idArgumento")
    @Mapping(source = "nombreCompromisoEstrategico", target = "idLsEstrategico.argumento")
    @Mapping(source = "idTematica", target = "idLsTematica.idArgumento")
    @Mapping(source = "nombreTematica", target = "idLsTematica.argumento")    
    CompromisoEstrategico compromisoEstrategicoDTOToEntity(CompromisoEstrategicoDTO compromisoEstrategicoDTO);

    /**
     * Metodo que mapea una lista de entidades CompromisoEstrategico a una lista de DTO
     * @param compromisosEstrategicos lista que se desea mapear a un DTO
     * @return una lista de objetos CompromisoEstrategicoDTO mapeados
     */
    List<CompromisoEstrategicoDTO> compromisoEstrategicoEntitiesToDTO(List<CompromisoEstrategico> compromisosEstrategicos);

    /**
     * Metodo que mapea una lista de CompromisoEstrategicoDTO a entidades de tipo CompromisoEstrategico
     * @param compromisoEstrategicoDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<CompromisoEstrategico> compromisoEstrategicoDTOToEntities(List<CompromisoEstrategicoDTO> compromisoEstrategicoDTO);


}
