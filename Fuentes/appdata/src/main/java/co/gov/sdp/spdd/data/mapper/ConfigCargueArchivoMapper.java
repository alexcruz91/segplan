package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionCargueArchivoDTO;
import co.gov.sdp.spdd.data.model.afs.ConfigCargueArchivo;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre ConfigCargueArchivo y ConfigCargueArchivoDTO
 * @author Alexander Leal
 * @version 1.0 18/02/20
 */
@Mapper
public interface ConfigCargueArchivoMapper extends Serializable {

    /**
     * Metodo que permite mapear la entidad ConfigCargueArchivo a un dto
     * @param configCargueArchivo Objeto de tipo CompromisoEstrategico con la entidad que se desea mapear
     * @return un objeto de tipo ConfiguracionCargueArchivoDTO mapeado
     */
	@Mapping(source = "idConfigCargue", target = "idConfigCargue")
    @Mapping(source = "configuracion", target = "configuracion")
    @Mapping(source = "idLsTema.idArgumento", target = "idLsTema")
	@Mapping(source = "idLsTema.argumento", target = "nombreTema")
    @Mapping(source = "idLsModulo.idArgumento", target = "idLsModulo")
	ConfiguracionCargueArchivoDTO configuracionCargueEntityToDTO(ConfigCargueArchivo configCargueArchivo);

    /**
     * Metodo que permite Mapear un ConfiguracionCargueArchivoDTO a una entidad
     * @param configuracionCargueArchivoDTO objeto DTO que se desea Mapear
     * @return entidad mapear a partir de un DTO
     */
    @Mapping(source = "idConfigCargue", target = "idConfigCargue")
    @Mapping(source = "configuracion", target = "configuracion")
    @Mapping(source = "idLsTema", target = "idLsTema.idArgumento")
    @Mapping(source = "idLsModulo", target = "idLsModulo.idArgumento")
    ConfigCargueArchivo configCargueArchivoDTOToEntity(ConfiguracionCargueArchivoDTO configuracionCargueArchivoDTO);

    /**
     * Metodo que mapea una lista de ConfiguracionCargueArchivoDTO a entidades de tipo ConfigCargueArchivo
     * @param configuracionCargueArchivoDTO lista que se desea mapear a una lista de entidades
     * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<ConfigCargueArchivo> configCargueArchivoDTOToEntities(List<ConfiguracionCargueArchivoDTO> configuracionCargueArchivoDTO);

    /**
     * Metodo que mapea una lista de entidades ConfigCargueArchivo a una lista de DTO
     * @param configCargueArchivo lista que se desea mapear a un DTO
     * @return una lista de objetos ConfiguracionCargueArchivoDTO mapeados
     */
    List<ConfiguracionCargueArchivoDTO> configCargueArchivoEntitiesToDTO(List<ConfigCargueArchivo> configCargueArchivo);

}
