package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.LineaDeInversion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre LineaDeInversion y LineaDeInversionDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = {ArgumentoListaSimpleMapper.class})
public interface LineaDeInversionMapper extends Serializable {

	/**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
     * la variable estado.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void beforeMapping(@MappingTarget LineaDeInversionDTO target,
			LineaDeInversion source) {
		if (source.getEstado() == 0) {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_INACTIVO);
		} else  {
			target.setStringEstado(NHSPDDConstantes.ESTADO_STRING_ACTIVO);
		}
	}
	
    /**
     * Metodo que permite mapear la entidad LineaDeInversion a un dto
     * @param lineaDeInversion Objeto de tipo LineaDeInversion con la entidad que se desea mapear
     * @return un objeto de tipo LineaDeInversionDTO mapeado
     */
    @Mapping(source = "idLineaInversion", target = "idLineaInversion")
    @Mapping(source = "concepto", target = "concepto")
    @Mapping(source = "establecido", target = "establecido")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "fecha", target = "fecha", dateFormat = "dd/MM/yyyy")
    @Mapping(source = "idLsSector.idArgumento", target = "idLsSector")
    @Mapping(source = "idLsSector.resultado", target = "nombreSector")
    @Mapping(source = "estado", target = "estado")
    LineaDeInversionDTO lineaDeInversionEntityToDTO(LineaDeInversion lineaDeInversion);

    /**
     * Metodo que permite Mapear un LineaDeInversionDTO a una entidad
     * @param lineaDeInversionDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idLineaInversion", target = "idLineaInversion")
    @Mapping(source = "concepto", target = "concepto")
    @Mapping(source = "establecido", target = "establecido")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "fecha", target = "fecha" , dateFormat = "dd/MM/yyyy")
    @Mapping(source = "idLsSector", target = "idLsSector.idArgumento")
    @Mapping(source = "estado", target = "estado")
    LineaDeInversion lineaDeInversionDTOToEntity(LineaDeInversionDTO lineaDeInversionDTO);

    /**
     * Metodo que mapea una lista de entidades LineaDeInversion a una lista de DTO
     * @param lineasDeInversion lista que se desea mapear a un DTO
     * @return una lista de objetos LineaDeInversionDTO mapeados
     */
    List<LineaDeInversionDTO> lineaDeInversionEntitiesTODTO(List<LineaDeInversion> lineasDeInversion);

    /**
     * Metodo que mapea una lista de LineaDeInversionDTO a entidades de tipo LineaDeInversion
     * @param lineasDeInversionDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<LineaDeInversion> lineaDeInversionDTOToEntities(List<LineaDeInversionDTO> lineasDeInversionDTO);

}
