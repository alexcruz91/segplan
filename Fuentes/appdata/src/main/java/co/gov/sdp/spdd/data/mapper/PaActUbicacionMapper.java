package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbicacion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbicacion y PaActUbicacionDTO
 * @author Nicolas Zuluaga
 * @version 1.0 13/08/20
 */
@Mapper
public interface PaActUbicacionMapper {

	/**
	 * Metodo que permite mapear la entidad PaActUbicacion a un dto
	 * @param paActUbicacion Objeto de tipo PaActUbicacion con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbicacionDTO mapeado
	 */
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "codTematica.idTematica", target = "codTematica")
	@Mapping(source = "codLimit", target = "codLimit")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "idPaActividad.idPaActividad", target = "idPaActividad")
	@Mapping(source = "idMetaPlan.idMetaProducto", target = "idMetaPlan")
	@Mapping(source = "idMetaPlan.complemento", target = "metaPlanComp")
	@Mapping(source = "idMetaPlan.idLsVerbo.resultado", target = "metaPlanVerbo")
	@Mapping(source = "idMetaPlan.magnitud", target = "metaPlanMagnitud")
	@Mapping(source = "idMetaPlan.idLsUnidadMedida.resultado", target = "metaPlanUnidadMedida")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "direccion", target = "direccion")
	@Mapping(source = "idUbicacionCopia", target = "idUbicacionCopia")
	@Mapping(source = "idPaActividad.idLsPoblacion.idArgumento",target ="idLsPoblacion")
	@Mapping(source = "idPaActividad.idLsTipoProgr.idArgumento",target ="idLsTipoProgr")
	@Mapping(source = "estado",target = "estado")
	@Mapping(source = "usuario",target = "usuario")
	@Mapping(source = "aplicaTema", target = "aplicaTema")
	@Mapping(source = "idPaActividad.idLsTipoAnua.idArgumento", target = "idLsTipoAnua")
	@Mapping(source = "idPaActividad.idLsEstado.idArgumento", target = "idLsEstadoActividad")
	PaActUbicacionDTO paActUbicacionEntityToDTO(PaActUbicacion paActUbicacion);

	/**
	 * Metodo que permite Mapear un PaActUbicacionDTO a una entidad
	 * @param paActUbicacionDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "codTematica", target = "codTematica.idTematica")
	@Mapping(source = "codLimit", target = "codLimit")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "idPaActividad", target = "idPaActividad.idPaActividad")
	@Mapping(source = "idMetaPlan", target = "idMetaPlan.idMetaProducto")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "direccion", target = "direccion")
	@Mapping(source = "idUbicacionCopia", target = "idUbicacionCopia")
	@Mapping(source = "aplicaTema", target = "aplicaTema")
	@Mapping(source = "estado",target = "estado")
	@Mapping(source = "usuario",target = "usuario")
	PaActUbicacion paActUbicacionDTOToEntity(PaActUbicacionDTO paActUbicacionDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbicacion a una lista de DTO
	 * @param listaPaActUbicacion lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbicacionDTO mapeados
	 */
	List<PaActUbicacionDTO> paActUbicacionEntitiesToDTO(List<PaActUbicacion> listaPaActUbicacion);

	/**
	 * Metodo que mapea una lista de PaActUbicacionDTO a entidades de tipo PaActUbicacion
	 * @param listaPaActUbicacionDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbicacion> paActUbicacionDTOToEntities(List<PaActUbicacionDTO> listaPaActUbicacionDTO);

}
