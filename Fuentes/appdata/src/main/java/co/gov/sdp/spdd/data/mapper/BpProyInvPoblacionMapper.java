package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvPoblacionDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvProductoDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvPoblacion;
import co.gov.sdp.spdd.data.model.bp.BpProyInvProducto;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvPoblacion y BpProyInvPoblacionDTO
 * @author eleal@sumset.com
 * @version 1.0 06/06/20
 */
@Mapper
public interface BpProyInvPoblacionMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad BpProyInvPoblacion a un dto
	 * @param bpProyInvPoblacion Objeto de tipo BpProyInvPoblacion con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvPoblacionDTO mapeado
     */
	@Mapping(source = "idPoblacion", target = "idPoblacion")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "numero", target = "numeroString")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEtario.idArgumento", target = "idLsEtario")
	@Mapping(source = "idLsEtario.resultado", target = "stringLsEtario")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
	@Mapping(source = "idLsEtario.argumento", target = "argumentoLsEtario")
	@Mapping(source = "idPoblacionPadre", target = "idPoblacionPadre")
	BpProyInvPoblacionDTO bpProyInvPoblacionEntityToDTO(BpProyInvPoblacion bpProyInvPoblacion);
	
    /**
	 * Metodo que permite Mapear un BpProyInvPoblacionDTO a una entidad
	 * @param bpProyInvPoblacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idPoblacion", target = "idPoblacion")
	@Mapping(source = "numero", target = "numero")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "idLsEtario", target = "idLsEtario.idArgumento")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "idPoblacionPadre", target = "idPoblacionPadre")
	BpProyInvPoblacion bpProyInvPoblacionDTOToEntity(BpProyInvPoblacionDTO bpProyInvPoblacionDTO);
	
    /**
	 * Metodo que mapea una lista de entidades BpProyInvPoblacion a una lista de DTO
	 * @param listaBpProyInvPoblacion lista que se desea mapear a un DTO
	 * @return una lista de objetos BpProyInvPoblacionDTO mapeados
     */
    List<BpProyInvPoblacionDTO> bpProyInvPoblacionEntitiesToDTO(List<BpProyInvPoblacion> listaBpProyInvPoblacion);

    /**
	 * Metodo que mapea una lista de BpProyInvPoblacionDTO a entidades de tipo BpProyInvPoblacion
	 * @param listaBpProyInvPoblacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvPoblacion> bpProyInvPoblacionDTOToEntities(List<BpProyInvPoblacionDTO> listaBpProyInvPoblacionDTO);
}
