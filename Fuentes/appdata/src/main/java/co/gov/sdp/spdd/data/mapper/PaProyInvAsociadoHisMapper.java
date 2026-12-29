package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaProyInvAsociadoHis;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaProyInvAsociadoHis y PaProyInvAsociadoHisDTO
 * @author Freddy Sabogal
 * @version 1.0 01/09/22
 */
@Mapper
public interface PaProyInvAsociadoHisMapper extends Serializable {

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
    @AfterMapping
    default void afterMapping(@MappingTarget PaProyInvAsociadoHis target, PaProyInvAsociadoHisDTO source) {
        if (source.getIdPlanLocal() == null) {
            target.setIdPlanLocal(null);
        }
        if (source.getIdPlanDesarrollo() == null) {
            target.setIdPlanDesarrollo(null);
        }
        if (source.getPonderacion() == null) {
            target.setPonderacion(null);
        }
    }


    /**
     * Metodo que permite mapear la entidad PaProyInvAsociadoHis a un dto
     * @param paProyInvAsociadoHis Objeto de tipo PaProyInvAsociadoHis con la entidad que se desea mapear
     * @return un objeto de tipo PaProyInvAsociadoHisDTO mapeado
     */
    @Mapping(source = "idPaProyInv.idPaProyInv", target = "idPaProyInv")
    @Mapping(source = "idPaProyInv.apertura", target = "apertura")
    @Mapping(source = "version", target = "version")
    @Mapping(source = "versionSeguimiento", target = "versionSeguimiento")
    @Mapping(source = "ponderacion", target = "ponderacion")
    @Mapping(source = "codigo", target = "codigoProyInv")
    @Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
    @Mapping(source = "sumPond", target = "sumPond")
    @Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
    @Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
    PaProyInvAsociadoHisDTO paProyInvAsociadoEntityHisToDTO(PaProyInvAsociadoHis paProyInvAsociadoHis);

    /**
     * Metodo que permite Mapear un PaProyInvAsociadoHisDTO a una entidad
     * @param paProyInvAsociadoHisDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idPaProyInv", target = "idPaProyInv.idPaProyInv")
    @Mapping(source = "apertura", target = "idPaProyInv.apertura")
    @Mapping(source = "version", target = "version")
    @Mapping(source = "versionSeguimiento", target = "versionSeguimiento")
    @Mapping(source = "ponderacion", target = "ponderacion")
    @Mapping(source = "codigoProyInv", target = "codigo")
    @Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
    @Mapping(source = "sumPond", target = "sumPond")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
    @Mapping(source = "idPlanLocal", target = "idPlanLocal.idPlanLocal")
    @Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
    PaProyInvAsociadoHis paProyInvAsociadoHisDTOToEntity(PaProyInvAsociadoHisDTO paProyInvAsociadoHisDTO);

    /**
     * Metodo que mapea una lista de entidades PaProyInvAsociadoHis a una lista de DTO
     * @param listaPaProyInvAsociadoHis lista que se desea mapear a un DTO
     * @return una lista de objetos PaPOAIVUbicacionDTO mapeados
     */
    List<PaProyInvAsociadoHisDTO> paProyInvAsociadoHisEntitiesToDTO(List<PaProyInvAsociadoHis> listaPaProyInvAsociadoHis);

    /**
     * Metodo que mapea una lista de PaProyInvAsociadoHisDTO a entidades de tipo PaProyInvAsociadoHis
     * @param listaPaProyInvAsociadoHisDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaProyInvAsociadoHis> paProyInvAsociadoHisDTOToEntities(List<PaProyInvAsociadoHisDTO> listaPaProyInvAsociadoHisDTO);

}
