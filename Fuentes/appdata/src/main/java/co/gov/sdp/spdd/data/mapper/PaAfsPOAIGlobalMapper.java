package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPOAIGlobalDTO;
import co.gov.sdp.spdd.data.model.pa.PaAfsPOAIGlobal;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaAfsPOAIGlobal y PaAfsPOAIGlobalDTO
 *
 * @author Nicolas Zuluaga
 * @version 1.0 24/11/20
 */
@Mapper
public interface PaAfsPOAIGlobalMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     *
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
    @AfterMapping
    default void afterMapping(@MappingTarget PaAfsPOAIGlobalDTO target, PaAfsPOAIGlobal source) {
        if(source.getIdPaPOAI().getIdPlanDesarrollo() != null){
            target.setNombrePlanDesarrollo(source.getIdPaPOAI().getIdPlanDesarrollo().getIdPlanDesarrollo() + " - " + source.getIdPaPOAI().getIdPlanDesarrollo().getNombrePlan());
        }
    }

    /**
     * Metodo que permite mapear la entidad PaAfsPOAIGlobal a un dto
     *
     * @param paAfsPOAIGlobal Objeto de tipo PaAfsPOAIGlobal con la entidad que se desea mapear
     * @return un objeto de tipo PaAfsPOAIGlobalDTO mapeado
     */
    @Mapping(source = "idPOAIGlobal", target = "idPOAIGlobal")
    @Mapping(source = "cuotaPOAI", target = "cuotaPOAI")
    @Mapping(source = "idPaPOAI.idPaPOAI", target = "idPaPOAI")
    @Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "idPaPOAI.vigencia", target = "vigencia")
    @Mapping(source = "idPaPOAI.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
    @Mapping(source = "idPaPOAI.idPlanDesarrollo.nombrePlan", target = "nombrePlanDesarrollo")
    @Mapping(source = "idPaPOAI.idLsEstadoPOAI.idArgumento", target = "estadoCuotaGlobal")
    PaAfsPOAIGlobalDTO paAfsPOAIGlobalEntityToDTO(PaAfsPOAIGlobal paAfsPOAIGlobal);

    /**
     * Metodo que permite Mapear un PaAfsPOAIGlobalDTO a una entidad
     *
     * @param paAfsPOAIGlobalDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idPOAIGlobal", target = "idPOAIGlobal")
    @Mapping(source = "cuotaPOAI", target = "cuotaPOAI")
    @Mapping(source = "idPaPOAI", target = "idPaPOAI.idPaPOAI")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
    PaAfsPOAIGlobal paAfsPOAIGlobalDTOToEntity(PaAfsPOAIGlobalDTO paAfsPOAIGlobalDTO);

    /**
     * Metodo que mapea una lista de entidades PaAfsPOAIGlobal a una lista de DTO
     *
     * @param listapaAfsPOAIGlobal lista que se desea mapear a un DTO
     * @return una lista de objetos PaAfsPOAIGlobalDTO mapeados
     */
    List<PaAfsPOAIGlobalDTO> paAfsPOAIGlobalEntitiesToDTO(List<PaAfsPOAIGlobal> listapaAfsPOAIGlobal);

    /**
     * Metodo que mapea una lista de PaAfsPOAIGlobalDTO a entidades de tipo PaAfsPOAIGlobal
     *
     * @param listapaAfsPOAIGlobalDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaAfsPOAIGlobal> paAfsPOAIGlobalDTOToEntities(List<PaAfsPOAIGlobalDTO> listapaAfsPOAIGlobalDTO);

}
