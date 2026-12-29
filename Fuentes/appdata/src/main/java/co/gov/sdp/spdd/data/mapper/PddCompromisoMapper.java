package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoDTO;
import co.gov.sdp.spdd.data.model.ip.PddCompromiso;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddCompromiso y PddCompromisoDTO
 * @author Juan David
 * @version 1.0 16/03/20
 */
@Mapper(uses = {CompromisoEstrategicoMapper.class,PddMapper.class,ArgumentoListaSimpleMapper.class})
public interface PddCompromisoMapper extends Serializable {
	
    /**
     * Metodo que permite mapear la entidad PddCompromiso a un dto
     * @param pddCompromiso Objeto de tipo PddCompromiso con la entidad que se desea mapear
     * @return un objeto de tipo PddCompromisoDTO mapeado
     */
    @Mapping(source = "idCompromiso", target = "idCompromiso")
    @Mapping(source = "idEstrategico.idCompromiso", target = "idEstrategico")
    @Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
    @Mapping(source = "idPlanDesarrollo.nombrePlan", target = "nombrePlan")
    @Mapping(source = "idEstrategico.idLsTematica.idArgumento", target = "idTematica")
    @Mapping(source = "idEstrategico.idLsTematica.resultado", target = "nombreTematica")
    @Mapping(source = "idEstrategico.idLsEstrategico.idArgumento", target = "idLsEstrategico")
    @Mapping(source = "idEstrategico.idLsEstrategico.resultado", target = "nombreCompromisoEstrategico")
    PddCompromisoDTO pddCompromisoEntityToDTO(PddCompromiso pddCompromiso);

    /**
     * Metodo que permite Mapear un PddCompromisoDTO a una entidad
     * @param pddCompromisoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idCompromiso", target = "idCompromiso")
    @Mapping(source = "idEstrategico", target = "idEstrategico.idCompromiso")
    @Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")    
    PddCompromiso pddCompromisoDTOToEntity(PddCompromisoDTO pddCompromisoDTO);

    /**
     * Metodo que mapea una lista de entidades PddCompromiso a una lista de DTO
     * @param pddCompromisos lista que se desea mapear a un DTO
     * @return una lista de objetos PddCompromisoDTO mapeados
     */
    List<PddCompromisoDTO> pddCompromisosEntitiesToDTO(List<PddCompromiso> pddCompromisos);

    /**
     * Metodo que mapea una lista de PddCompromisoDTO a entidades de tipo PddCompromiso
     * @param pddCompromisoDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddCompromiso> pddCompromisosDTOToEntities(List<PddCompromisoDTO> pddCompromisoDTO);


}
