package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ip.PddCompromisoEspecificoDTO;
import co.gov.sdp.spdd.data.model.ip.PddCompromisoEspecifico;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddCompromisoEspecifico y PddCompromisoEspecificoDTO
 * @author Juan David
 * @version 1.0 10/03/20
 */
@Mapper(uses = {PddCompromisoMapper.class})
public interface PddCompromisoEspecificoMapper extends Serializable {
	
    /**
     * Metodo que permite mapear la entidad PddCompromisoEspecifico a un dto
     * @param pddCompromisoEspecifico Objeto de tipo PddCompromisoEspecifico con la entidad que se desea mapear
     * @return un objeto de tipo PddCompromisoEspecificoDTO mapeado
     */
    @Mapping(source = "idEspecifico", target = "idEspecifico")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "idCompromiso.idCompromiso", target = "idCompromiso")
    @Mapping(source = "idCompromiso.idEstrategico.idCompromiso", target = "idCompromisoEstrategico")
    @Mapping(source = "idCompromiso.idEstrategico.idLsEstrategico.idArgumento", target = "idLsCompromisoEstrategico")
    @Mapping(source = "idCompromiso.idEstrategico.idLsEstrategico.resultado", target = "nombreCompromisoEstrategico")
    @Mapping(source = "idCompromiso.idEstrategico.idLsTematica.idArgumento", target = "idTematica")
    @Mapping(source = "idCompromiso.idEstrategico.idLsTematica.resultado", target = "nombreTematica")
    PddCompromisoEspecificoDTO pddCompromisoEspecificoEntityToDTO(PddCompromisoEspecifico pddCompromisoEspecifico);

    /**
     * Metodo que permite Mapear un PddCompromisoEspecificoDTO a una entidad
     * @param pddCompromisoEspecificoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idEspecifico", target = "idEspecifico")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "idCompromiso", target = "idCompromiso.idCompromiso")
    PddCompromisoEspecifico pddCompromisoEspecificoDTOToEntity(PddCompromisoEspecificoDTO pddCompromisoEspecificoDTO);

    /**
     * Metodo que mapea una lista de entidades PddCompromisoEspecifico a una lista de DTO
     * @param pddCompromisosEspecificos lista que se desea mapear a un DTO
     * @return una lista de objetos PddCompromisoEspecificoDTO mapeados
     */
    List<PddCompromisoEspecificoDTO> pddCompromisoEspecificoEntitiesToDTO(List<PddCompromisoEspecifico> pddCompromisosEspecificos);

    /**
     * Metodo que mapea una lista de PddCompromisoEspecificoDTO a entidades de tipo PddCompromisoEspecifico
     * @param pddCompromisosEspecificosDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PddCompromisoEspecifico> pddCompromisosEspecificosDTOToEntities(List<PddCompromisoEspecificoDTO> pddCompromisosEspecificosDTO);


}
