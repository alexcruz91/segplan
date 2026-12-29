package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvEspecifDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFinanciaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvEspecif;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFinancia;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvFinancia y BpProyInvFinanciaDTO
 * @author eleal@sumset.com
 * @version 1.0 06/06/20
 */
@Mapper
public interface BpProyInvFinanciaMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad BpProyInvFinancia a un dto
	 * @param bpProyInvFinancia Objeto de tipo BpProyInvFinancia con la entidad que se desea mapear
	 * @return un objeto de tipo BpProyInvFinanciaDTO mapeado
     */
	@Mapping(source = "idFuente", target = "idFuente")
	@Mapping(source = "idLsFuente.idArgumento", target = "idLsFuente")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idLsFuente.resultado", target = "stringLsFuente")
	@Mapping(source = "idProyInversion.nombre", target = "stringProyInversion")
	BpProyInvFinanciaDTO bpProyInvFinanciaEntityToDTO(BpProyInvFinancia bpProyInvFinancia);
	
   /**
	* Metodo que permite Mapear un BpProyInvFinanciaDTO a una entidad
	* @param bpProyInvFinanciaDTO objeto DTO que se desea Mapear
	* @return entidad mapear a partir de un DTO
	*/
	@Mapping(source = "idFuente", target = "idFuente")
	@Mapping(source = "idLsFuente", target = "idLsFuente.idArgumento")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	BpProyInvFinancia bpProyInvFinanciaDTOToEntity(BpProyInvFinanciaDTO bpProyInvFinanciaDTO);
	
   /**
	* Metodo que mapea una lista de entidades BpProyInvFinancia a una lista de DTO
	* @param listaBpProyInvFinancia lista que se desea mapear a un DTO
	* @return una lista de objetos BpProyInvFinanciaDTO mapeados
	*/
    List<BpProyInvFinanciaDTO> bpProyInvFinanciaEntitiesToDTO(List<BpProyInvFinancia> listaBpProyInvFinancia);

    /**
	 * Metodo que mapea una lista de BpProyInvFinanciaDTO a entidades de tipo BpProyInvFinancia
	 * @param listaBpProyInvFinanciaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<BpProyInvFinancia> bpProyInvFinanciaDTOToEntities(List<BpProyInvFinanciaDTO> listaBpProyInvFinanciaDTO);

}
