package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiEtarioHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiEtarioHis;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbiEtarioHis y PaActUbiEtarioHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaActUbiEtarioHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbiEtarioHis a un dto
	 * @param paActUbiEtarioHis Objeto de tipo PaActUbiEtarioHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbiEtarioHisDTO mapeado
	 */
	@Mapping(source = "idUbiEtario.idUbiEtario", target = "idUbiEtario")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idPoblacion.idPoblacion", target = "idPoblacion")
	@Mapping(source = "idPaUbicacion.idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "idPoblacion.idLsEtario.resultado", target = "resultadoGrupoEtario")
	@Mapping(source = "idPoblacion.idLsEtario.argumento", target = "argumentoGrupoEtario")
	@Mapping(source = "idPoblacion.idLsEtario.idArgumento", target = "idArgumento")
	@Mapping(source = "idPoblacion.numero", target = "magnitudFichaEBI")
	@Mapping(source = "idPoblacion.idLsEtario.idArgumento", target = "idLsEtario")
	@Mapping(source = "idUbiEtario.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiEtarioHisDTO PaActUbiEtarioHisEntityToDTO(PaActUbiEtarioHis paActUbiEtarioHis);

	/**
	 * Metodo que permite Mapear un PaActUbiEtarioHisDTO a una entidad
	 * @param paActUbiEtarioDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idUbiEtario", target = "idUbiEtario.idUbiEtario")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idPoblacion", target = "idPoblacion.idPoblacion")
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion.idPaUbicacion")
	@Mapping(source = "version", target = "idPaUbicacion.idPaUbicacion.version")
	@Mapping(source = "version", target = "idUbiEtario.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbiEtarioHis paActUbiEtarioHisDTOToEntity(PaActUbiEtarioHisDTO paActUbiEtarioDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbiEtarioHis a una lista de DTO
	 * @param listaPaActUbicacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbiEtarioHisDTO mapeados
	 */
	List<PaActUbiEtarioHisDTO> paActUbiEtarioHisEntitiesToDTO(List<PaActUbiEtarioHis> listaPaActUbicacion);

	/**
	 * Metodo que mapea una lista de PaActUbiEtarioHisDTO a entidades de tipo PaActUbiEtarioHis
	 * @param listaPaActUbicacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbiEtarioHis> paActUbiEtarioHisDTOToEntities(List<PaActUbiEtarioHisDTO> listaPaActUbicacionDTO);
	
	
	
}
