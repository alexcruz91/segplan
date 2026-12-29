package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvCompAppDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvCompApp;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvCompApp y BpProyInvCompAppDTO
 * @author eleal@sumset.com
 * @version 1.0 27/07/20
 */
@Mapper
public interface BpProyInvCompAppMapper extends Serializable{

	/**
     * Metodo que mapea una entidad a un dto
     * @param bpProyInvCompApp Objeto de tipo BpProyInvCompApp con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
	@Mapping(source = "idCompApp", target = "idCompApp")
	@Mapping(source = "capex", target = "capex")
	@Mapping(source = "opex", target = "opex")
	@Mapping(source = "plazoInicial", target = "plazoInicial")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	BpProyInvCompAppDTO bpProyInvCompaPPEntityToDTO(BpProyInvCompApp bpProyInvCompApp);

	/**
     * Metodo que mapea un dto a una entidad
     * @param bpProyInvCompAppDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
	@Mapping(source = "idCompApp", target = "idCompApp")
	@Mapping(source = "capex", target = "capex")
	@Mapping(source = "opex", target = "opex")
	@Mapping(source = "plazoInicial", target = "plazoInicial")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	BpProyInvCompApp bpProyInvCompaPPDTOToEntity(BpProyInvCompAppDTO bpProyInvCompAppDTO);

	
	/**
     * Metodo que mapea una lista de entidades a una lista de DTO
     * @param listaBpProyInvCompApp lista entidades que se desea mapear a DTO
     * @return una lista de DTO correspondiente.
     */
    List<BpProyInvCompAppDTO> bpProyInvCompAppEntitiesToDTO(List<BpProyInvCompApp> listaBpProyInvCompApp);

    /**
     * Metodo que mapea una lista de DTO a una lista de entidades
     * @param listaBpProyInvCompAppDTO lista dto que se desea mapear a entidad
     * @return una lista de entidades correspondiente.
     */
    List<BpProyInvCompApp> bpProyInvCompAppDTOToEntities(List<BpProyInvCompAppDTO> listaBpProyInvCompAppDTO);
	
}
