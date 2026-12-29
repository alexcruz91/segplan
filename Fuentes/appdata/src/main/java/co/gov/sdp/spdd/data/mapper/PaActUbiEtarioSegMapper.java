package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioSegDTO;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaActUbiEtarioSeg;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtarioSeg y PaActUbiEtarioSegDTO
 * @author Freddy Sabogal
 * @version 1.0 06/10/21
 */
@Mapper
public interface PaActUbiEtarioSegMapper extends Serializable {
	
	/**
	 * Metodo que permite mapear la entidad PaActUbiEtarioSeg a un dto
	 * @param paActUbiEtarioSeg Objeto de tipo PaActUbiEtarioSeg con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtarioSegDTO mapeado
	 */
	@Mapping(source = "idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idPoblacion.idPoblacion", target = "idPoblacion")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idPoblacion.idLsEtario.resultado", target = "resultadoGrupoEtario")
	@Mapping(source = "idPoblacion.idLsEtario.argumento", target = "argumentoGrupoEtario")
	@Mapping(source = "idPoblacion.idLsEtario.idArgumento", target = "idArgumento")
	@Mapping(source = "idPoblacion.numero", target = "magnitudFichaEBI")
	@Mapping(source = "idPoblacion.idLsEtario.idArgumento", target = "idLsEtario")
	@Mapping(source = "idUbiEtario.version", target = "version")

	PaActUbiEtarioSegDTO PaActUbiEtarioSegEntityToDTO(PaActUbiEtarioSeg paActUbiEtarioSeg);
	
	/**
	 * Metodo que permite Mapear un PaActUbiEtarioSegDTO a una entidad
	 * @param paActUbiEtarioSegDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario")
	@Mapping(source = "version", target = "idUbiEtario.version")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idPoblacion", target = "idPoblacion.idPoblacion")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	PaActUbiEtarioSeg paActUbiEtarioSegDTOToEntity(PaActUbiEtarioSegDTO paActUbiEtarioSegDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtarioSeg a una lista de DTO
	 * @param listaPaActUbicacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtarioSegDTO mapeados
	 */
	List<PaActUbiEtarioSegDTO> paActUbiEtarioSegEntitiesToDTO(List<PaActUbiEtarioSeg> listaPaActUbicacion);

	/**
	 * Metodo que mapea una lista de PaActUbiEtarioSegDTO a entidades de tipo PaActUbiEtarioSeg
	 * @param listaPaActUbicacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtarioSeg> paActUbiEtarioSegDTOToEntities(List<PaActUbiEtarioSegDTO> listaPaActUbicacionDTO);
	
	
	
}
