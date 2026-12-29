package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvFinanciaDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAnualiza;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFinancia;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvAnualiza y BpBpProyInvAnualizaDTO
 * @author eleal@sumset.com
 * @version 1.0 06/06/20
 */
@Mapper
public interface BpProyInvAnualizaMapper extends Serializable {
	
	/**
     * Metodo que mapea una entidad a un dto
     * @param bpProyInvAnualiza Objeto de tipo BpProyInvAnualiza con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
	@Mapping(source = "idPryAnualiza", target = "idPryAnualiza")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "monto", target = "monto")
	@Mapping(source = "idFuente.idFuente", target = "idFuente")
	@Mapping(source = "idFuente.idLsFuente.argumento", target = "stringFuenteLsFuente")
	BpProyInvAnualizaDTO bpProyInvAnualizEntityToDTO(BpProyInvAnualiza bpProyInvAnualiza);
	
   /**
     * Metodo que mapea un dto a una entidad
     * @param bpProyInvAnualizaDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
	@Mapping(source = "idPryAnualiza", target = "idPryAnualiza")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "monto", target = "monto")
	@Mapping(source = "idFuente", target = "idFuente.idFuente")
	BpProyInvAnualiza bpProyInvAnualizaDTOToEntity(BpProyInvAnualizaDTO bpProyInvAnualizaDTO);
	
   /**
     * Metodo que mapea una lista de entidades a una lista de DTO
     * @param listaBpProyInvFinancia lista entidades que se desea mapear a DTO
     * @return una lista de DTO correspondiente.
     */
    List<BpProyInvAnualizaDTO> bpProyInvAnualizaEntitiesToDTO(List<BpProyInvAnualiza> listaBpProyInvFinancia);

    /**
     * Metodo que mapea una lista de DTO a una lista de entidades
     * @param listaBpProyInvFinanciaDTO lista dto que se desea mapear a entidad
     * @return una lista de entidades correspondiente.
     */
    List<BpProyInvAnualiza> bpProyInvAnualizafDTOToEntities(List<BpProyInvAnualizaDTO> listaBpProyInvFinanciaDTO);

	
	
}
