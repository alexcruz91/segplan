package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.PotInstrumentoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.spdd.data.model.ip.PddPrbValoracion;
import co.gov.sdp.spdd.data.model.ip.PotInstrumento;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PotInstrumento y PotInstrumentoDTO
 * @author Raul Londono
 * @version 1.0 07/02/20
 */
@Mapper
public interface PotInstrumentoMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@AfterMapping
	default void afterMapping(@MappingTarget PotInstrumento target,PotInstrumentoDTO source)
	{
		if (source.getIdLsNivelInst() == null)
			target.setIdLsNivelInst(null);
	}
	
    /**
     * Metodo que permite mapear la entidad PotInstrumento a un dto
     * @param potInstrumento Objeto de tipo PotInstrumento con la entidad que se desea mapear
     * @return un objeto de tipo PdlNPotInstrumentoDTOivelDTO mapeado
     */
    @Mapping(source = "idInstrumentoPot", target = "idInstrumentoPot")
    @Mapping(source = "codigo", target = "codigoPotInstrumento")
    @Mapping(source = "denominacion.idArgumento", target = "idLsDenominacion")
    @Mapping(source = "denominacion.resultado", target = "stringLsDenominacion")
    @Mapping(source = "idPot.idPot", target = "idPot")
    @Mapping(source = "idLsNivelInst.idArgumento", target = "idLsNivelInst")
    @Mapping(source = "idLsNivelInst.resultado", target = "stringLsNivelInst")
    PotInstrumentoDTO potInstrumentoEntityToDTO(PotInstrumento potInstrumento);

    /**
     * Metodo que permite Mapear un PotInstrumentoDTO a una entidad
     * @param potInstrumentoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idInstrumentoPot", target = "idInstrumentoPot")
    @Mapping(source = "codigoPotInstrumento", target = "codigo")
    @Mapping(source = "idLsDenominacion", target = "denominacion.idArgumento")
    @Mapping(source = "idPot", target = "idPot.idPot")
    @Mapping(source = "idLsNivelInst", target = "idLsNivelInst.idArgumento")
    PotInstrumento potInstrumentoDTOToEntity(PotInstrumentoDTO potInstrumentoDTO);

    /**
     * Metodo que mapea una lista de entidades PotInstrumento a una lista de DTO
     * @param listaPotInstrumento lista que se desea mapear a un DTO
     * @return una lista de objetos PotInstrumentoDTO mapeados
     */
    List<PotInstrumentoDTO> potInstrumentoEntitiesToDTO(List<PotInstrumento> listaPotInstrumento);

    /**
     * Metodo que mapea una lista de PotInstrumentoDTO a entidades de tipo PotInstrumento
     * @param listaPotInstrumentoDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PotInstrumento> potInstrumentoDTOToEntities(List<PotInstrumentoDTO> listaPotInstrumentoDTO);
	
}
