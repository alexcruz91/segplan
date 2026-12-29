package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiTransvDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaAfsPlanAperturaDTO;
import co.gov.sdp.spdd.data.model.pa.PaActUbiTransv;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanApertura;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaAfsPlanApertura y PaAfsPlanAperturaDTO
 * @author eleal@sumset.com
 * @version 1.0 27/07/20
 */
@Mapper
public interface PaAfsPlanAperturaMapper extends Serializable {

	/**
	 * Metodo que permite mapear la entidad PaAfsPlanApertura a un dto
	 * @param paAfsPlanApertura Objeto de tipo PaAfsPlanApertura con la entidad que se desea mapear
	 * @return un objeto de tipo PaAfsPlanAperturaDTO mapeado
	 */
	@Mapping(source = "idApertura", target = "idApertura")
	@Mapping(source = "idPlanificacion.idPlanificacion", target = "idPlanificacion")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "idPlanificacion.vigencia", target = "vigenciaPlanificacion")
	@Mapping(source = "idPlanificacion.vigencia", target = "vigencia")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "idPlanificacion.fechaReporte", target = "fechaFormatInconsistencias", dateFormat = "yyyy-MM-dd")
	@Mapping(source = "idPlanificacion.fechaReporte", target = "fechaFormatReportes", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "idPlanificacion.idLsProceso.idArgumento", target = "idLsProceso")
	@Mapping(source = "fecha", target = "fechaCierre")
	@Mapping(source = "idPlanificacion.idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PaAfsPlanAperturaDTO paAfsPlanAperturaEntityToDTO(PaAfsPlanApertura paAfsPlanApertura);

	/**
	 * Metodo que permite Mapear un PaAfsPlanAperturaDTO a una entidad
	 * @param paAfsPlanAperturaDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idApertura", target = "idApertura")
	@Mapping(source = "idPlanificacion", target = "idPlanificacion.idPlanificacion")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "estado", target = "estado")
	@Mapping(source = "fecha", target = "fecha", dateFormat = "dd/MM/yyyy")
	PaAfsPlanApertura paAfsPlanAperturaDTOToEntity(PaAfsPlanAperturaDTO paAfsPlanAperturaDTO);

	/**
	 * Metodo que mapea una lista de entidades PaAfsPlanApertura a una lista de DTO
	 * @param paAfsPlanApertura lista que se desea mapear a un DTO
	 * @return una lista de objetos PaAfsPlanAperturaDTO mapeados
	 */
	List<PaAfsPlanAperturaDTO> paAfsPlanAperturaEntitiesToDTO(List<PaAfsPlanApertura> paAfsPlanApertura);

	/**
	 * Metodo que mapea una lista de PaAfsPlanAperturaDTO a entidades de tipo PaAfsPlanApertura
	 * @param paAfsPlanAperturaDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaAfsPlanApertura> paAfsPlanAperturaDTOToEntities(List<PaAfsPlanAperturaDTO> paAfsPlanAperturaDTO);

}
