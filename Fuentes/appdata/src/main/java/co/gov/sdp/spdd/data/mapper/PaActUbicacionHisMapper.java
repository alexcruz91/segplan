package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbicacionHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbicacionHis;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActUbicacionHis y PaActUbicacionHisDTO
 * @author eleal@sumset.com
 * @version 1.0 15/01/21
 */
@Mapper
public interface PaActUbicacionHisMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaActUbicacionHis a un dto
	 * @param paActUbicacionHis Objeto de tipo PaActUbicacionHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaActUbicacionHisDTO mapeado
	 */
	@Mapping(source = "idPaUbicacion.idPaUbicacion", target = "idPaUbicacion")
	@Mapping(source = "codTematica.idTematica", target = "codTematica")
	@Mapping(source = "codLimit", target = "codLimit")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "idPaActividad.idPaActividad.idPaActividad", target = "idPaActividad")
	@Mapping(source = "idMetaPlan.idMetaProducto", target = "idMetaPlan")
	@Mapping(source = "idMetaPlan.complemento", target = "metaPlanComp")
	@Mapping(source = "idMetaPlan.idLsVerbo.resultado", target = "metaPlanVerbo")
	@Mapping(source = "idMetaPlan.magnitud", target = "metaPlanMagnitud")
	@Mapping(source = "idMetaPlan.idLsUnidadMedida.resultado", target = "metaPlanUnidadMedida")
	@Mapping(source = "idPaActividad.idLsPoblacion.idArgumento",target ="idLsPoblacion")
	@Mapping(source = "idPaActividad.idLsTipoProgr.idArgumento",target ="idLsTipoProgr")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "direccion", target = "direccion")
	@Mapping(source = "idUbicCopia", target = "idUbicCopia")
	@Mapping(source = "idPaUbicacion.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	@Mapping(source = "aplicaTema", target = "aplicaTema")
	@Mapping(source = "estado",target = "estado")
	@Mapping(source = "usuario",target = "usuario")
	@Mapping(source = "idValidacion",target = "idValidacion")
	@Mapping(source = "idPaActividad.idLsTipoAnua.idArgumento", target = "idLsTipoAnua")
	PaActUbicacionHisDTO paActUbicacionHisEntityToDTO(PaActUbicacionHis paActUbicacionHis);

	/**
	 * Metodo que permite Mapear un PaActUbicacionHisDTO a una entidad
	 * @param paActUbicacionHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaUbicacion", target = "idPaUbicacion.idPaUbicacion")
	@Mapping(source = "codTematica", target = "codTematica.idTematica")
	@Mapping(source = "codLimit", target = "codLimit")
	@Mapping(source = "denominacion", target = "denominacion")
	@Mapping(source = "idPaActividad", target = "idPaActividad.idPaActividad.idPaActividad")
	@Mapping(source = "idMetaPlan", target = "idMetaPlan.idMetaProducto")
	@Mapping(source = "nombre", target = "nombre")
	@Mapping(source = "direccion", target = "direccion")
	@Mapping(source = "idUbicCopia", target = "idUbicCopia")
	@Mapping(source = "version", target = "idPaUbicacion.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	@Mapping(source = "idValidacion", target = "idValidacion")
	PaActUbicacionHis paActUbicacionHisDTOToEntity(PaActUbicacionHisDTO paActUbicacionHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaActUbicacionHis a una lista de DTO
	 * @param listaPaActUbicacionHis lista que se desea mapear a un DTO
	 * @return una lista de objetos PaActUbicacionHisDTO mapeados
	 */
	List<PaActUbicacionHisDTO> paActUbicacionHisEntitiesToDTO(List<PaActUbicacionHis> listaPaActUbicacionHis);

	/**
	 * Metodo que mapea una lista de PaActUbicacionHisDTO a entidades de tipo PaActUbicacionHis
	 * @param listaPaActUbicacionHisDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaActUbicacionHis> paActUbicacionHisDTOToEntities(List<PaActUbicacionHisDTO> listaPaActUbicacionHisDTO);

}
