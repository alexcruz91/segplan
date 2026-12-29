package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ParametroGeneralDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.ParametroGeneral;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ParametroGeneral y ParametroGeneralDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper
public interface ParametroGeneralMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ParametroGeneral a un dto
     * @param parametroGeneral Objeto de tipo ParametroGeneral con la entidad que se desea mapear
     * @return un objeto de tipo ParametroGeneralDTO mapeado
     */
    @Mapping(source = "codigoParametro", target = "codigoParametro")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "argumento", target = NHSPDDConstantes.ARGUMENTO)
    @Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "fechaModificacion", target = "fechaModificacion", dateFormat = "yyyy-MM-dd")
    ParametroGeneralDTO parametroEntityToDTO(ParametroGeneral parametroGeneral);

    /**
     * Metodo que permite Mapear un ParametroGeneralDTO a una entidad
     * @param parametroGeneralDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "codigoParametro", target = "codigoParametro")
    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "argumento", target = NHSPDDConstantes.ARGUMENTO)
    @Mapping(source = "fechaCreacion", target = "fechaCreacion", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "fechaModificacion", target = "fechaModificacion", dateFormat = "yyyy-MM-dd")
    ParametroGeneral parametroDTOToEntity(ParametroGeneralDTO parametroGeneralDTO);

    /**
     * Metodo que mapea una lista de entidades ParametroGeneral a una lista de DTO
     * @param parametrosGenerales lista que se desea mapear a un DTO
     * @return una lista de objetos ParametroGeneralDTO mapeados
     */
    List<ParametroGeneralDTO> parametroGeneralEntitiesToDTO(List<ParametroGeneral> parametrosGenerales);

    /**
     * Metodo que mapea una lista de ParametroGeneralDTO a entidades de tipo ParametroGeneral
     * @param parametrosGeneralesDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ParametroGeneral> parametroGeneralDTOToEntities(List<ParametroGeneralDTO> parametrosGeneralesDTO);
}
