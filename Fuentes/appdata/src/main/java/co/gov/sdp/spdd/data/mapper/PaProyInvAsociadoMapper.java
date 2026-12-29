package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.spdd.data.model.pa.PaProyInvAsociado;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaProyInvAsociado y PaProyInvAsociadoDTO
 * @author Nicolas Zuluaga
 * @version 1.0 24/08/20
 */
@Mapper
public interface PaProyInvAsociadoMapper extends Serializable{

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaProyInvAsociado target, PaProyInvAsociadoDTO source) {
		if(source.getIdPlanLocal()==null) {
			target.setIdPlanLocal(null);
		}
		if(source.getIdPlanDesarrollo()==null) {
			target.setIdPlanDesarrollo(null);
		}
		if(source.getPonderacion()==null) {
			target.setPonderacion(null);
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaProyInvAsociado a un dto
	 * @param paProyInvAsociado Objeto de tipo PaProyInvAsociado con la entidad que se desea mapear
	 * @return un objeto de tipo PaProyInvAsociadoDTO mapeado
     */
	@Mapping(source = "idPaProyInv", target = "idPaProyInv")
	@Mapping(source = "version", target = "version")
	@Mapping(source = "versionSeguimiento", target = "versionSeguimiento")
	@Mapping(source = "ponderacion", target = "ponderacion")

	@Mapping(source = "codigo", target = "codigoProyInv")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	PaProyInvAsociadoDTO paProyInvAsociadoEntityToDTO(PaProyInvAsociado paProyInvAsociado);
	
    /**
	 * Metodo que permite Mapear un PaProyInvAsociadoDTO a una entidad
	 * @param paProyInvAsociadoDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
     */
	@Mapping(source = "idPaProyInv", target = "idPaProyInv")
	@Mapping(source = "version", target = "version")
	@Mapping(source = "versionSeguimiento", target = "versionSeguimiento")
	@Mapping(source = "ponderacion", target = "ponderacion")

	@Mapping(source = "codigoProyInv", target = "codigo")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "sumPond", target = "sumPond")
	@Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
	@Mapping(source = "idPlanLocal", target = "idPlanLocal.idPlanLocal")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	PaProyInvAsociado paProyInvAsociadoDTOToEntity(PaProyInvAsociadoDTO paProyInvAsociadoDTO);
	
    /**
	 * Metodo que mapea una lista de entidades PaProyInvAsociado a una lista de DTO
	 * @param listaPaProyInvAsociado lista que se desea mapear a un DTO
	 * @return una lista de objetos PaProyInvAsociadoDTO mapeados
     */
    List<PaProyInvAsociadoDTO> paProyInvAsociadoEntitiesToDTO(List<PaProyInvAsociado> listaPaProyInvAsociado);

    /**
	 * Metodo que mapea una lista de PaProyInvAsociadoDTO a entidades de tipo PaProyInvAsociado
	 * @param listaPaProyInvAsociadoDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
     */
    List<PaProyInvAsociado> paProyInvAsociadoDTOToEntities(List<PaProyInvAsociadoDTO> listaPaProyInvAsociadoDTO);

}
