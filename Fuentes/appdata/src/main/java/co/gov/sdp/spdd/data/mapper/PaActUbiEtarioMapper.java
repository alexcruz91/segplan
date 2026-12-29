package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.List;

import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.pa.PaActUbiEtario;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtario y PaActUbiEtarioDTO
 * @author Nicolas Zuluaga
 * @version 1.0 18/08/20
 */
@Mapper
public interface PaActUbiEtarioMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEtario a un dto
	 * @param paActUbiEtario Objeto de tipo PaActUbiEtario con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtarioDTO mapeado
	 */
	@Mapping(source = "idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idPoblacion.idPoblacion", target = "idPoblacion")
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idPoblacion.idLsEtario.resultado", target = "resultadoGrupoEtario")
	@Mapping(source = "idPoblacion.idLsEtario.argumento", target = "argumentoGrupoEtario")
	@Mapping(source = "idPoblacion.idLsEtario.idArgumento", target = "idArgumento")
	@Mapping(source = "idPoblacion.numero", target = "magnitudFichaEBI")
	@Mapping(source = "idPoblacion.idLsEtario.idArgumento", target = "idLsEtario")
	
	PaActUbiEtarioDTO PaActUbiEtarioEntityToDTO(PaActUbiEtario paActUbiEtario);

	/**
	 * Metodo que permite Mapear un PaActUbiEtarioDTO a una entidad
	 * @param paActUbiEtarioDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idPoblacion", target = "idPoblacion.idPoblacion")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	
	PaActUbiEtario paActUbiEtarioDTOToEntity(PaActUbiEtarioDTO paActUbiEtarioDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtario a una lista de DTO
	 * @param listaPaActUbicacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtarioDTO mapeados
	 */
	List<PaActUbiEtarioDTO> paActUbiEtarioEntitiesToDTO(List<PaActUbiEtario> listaPaActUbicacion);

	/**
	 * Metodo que mapea una lista de PaActUbiEtarioDTO a entidades de tipo PaActUbiEtario
	 * @param listaPaActUbicacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtario> paActUbiEtarioDTOToEntities(List<PaActUbiEtarioDTO> listaPaActUbicacionDTO);
	
	
	
}
