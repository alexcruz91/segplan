package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.ip.PdlDTO;
import co.gov.sdp.spdd.data.model.ip.Pdl;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre Pdl y PdlDTO
 *
 * @author Jose Alvaro
 * @version 1.0 05/03/20
 */
@Mapper
public interface PdlMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     *
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
    @AfterMapping
    default void afterMapping(@MappingTarget PdlDTO target, Pdl source) {

        if(source.getConsecutivo() == null){
            target.setNombreConcatenado(source.getNombrePlan());
        }else{
            target.setNombreConcatenado(source.getConsecutivo()+" - " + source.getNombrePlan());
        }
    }

    /**
     * Metodo que permite mapear la entidad Pdl a un dto
     *
     * @param pdl Objeto de tipo Pdl con la entidad que se desea mapear
     * @return un objeto de tipo PdlDTO mapeado
     */
    @Mapping(source = "idPlanLocal", target = "idPlanLocal")
    @Mapping(source = "nombrePlan", target = "nombrePlan")
    @Mapping(source = "urlPlan", target = "urlPlan")
    @Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
    @Mapping(source = "fechaActo", target = "fechaActo", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "yearInicio", target = "yearInicio")
    @Mapping(source = "nombreAlcaldeLocal", target = "nombreAlcaldeLocal")
    @Mapping(source = "correoAlcaldeLocal", target = "correoAlcaldeLocal")
    @Mapping(source = "yearFinal", target = "yearFinal")
    @Mapping(source = "idLsAdoptado.idArgumento", target = "idLsAdoptado")
    @Mapping(source = "idLsEstadoPlan.idArgumento", target = "idLsEstadoPlan")
    @Mapping(source = "idLsEstadoPlan.resultado", target = "estadoPlan")
    @Mapping(source = "idLsEstadoPlan.argumento", target = "argumentoEstadoPlan")
    @Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
    @Mapping(source = "idPlanDesarrollo.nombrePlan", target = "stringPlanDesarrollo")
    @Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "vigencia", target = "vigencia")
    @Mapping(source = "consecutivo", target = "consecutivo")
    @Mapping(source = "copiaEstructura", target = "copiaEstructura")
    PdlDTO pdlEntityToDTO(Pdl pdl);

    /**
     * Metodo que permite Mapear un PdlDTO a una entidad
     *
     * @param pdlDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idPlanLocal", target = "idPlanLocal")
    @Mapping(source = "nombrePlan", target = "nombrePlan")
    @Mapping(source = "urlPlan", target = "urlPlan")
    @Mapping(source = "actoAdministrativo", target = "actoAdministrativo")
    @Mapping(source = "fechaActo", target = "fechaActo", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "yearInicio", target = "yearInicio")
    @Mapping(source = "nombreAlcaldeLocal", target = "nombreAlcaldeLocal")
    @Mapping(source = "correoAlcaldeLocal", target = "correoAlcaldeLocal")
    @Mapping(source = "yearFinal", target = "yearFinal")
    @Mapping(source = "idLsAdoptado", target = "idLsAdoptado.idArgumento")
    @Mapping(source = "idLsEstadoPlan", target = "idLsEstadoPlan.idArgumento")
    @Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
    @Mapping(source = "consecutivo", target = "consecutivo")
    @Mapping(source = "copiaEstructura", target = "copiaEstructura")
    Pdl pdlDTOToEntity(PdlDTO pdlDTO);

    /**
     * Metodo que mapea una lista de entidades Pdl a una lista de DTO
     *
     * @param pdl lista que se desea mapear a un DTO
     * @return una lista de objetos PdlDTO mapeados
     */
    List<PdlDTO> pdlEntitiesToDTO(List<Pdl> pdl);

    /**
     * Metodo que mapea una lista de PdlDTO a entidades de tipo Pdl
     *
     * @param pdlDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<Pdl> pdlDTOToEntities(List<PdlDTO> pdlDTO);

}
