package co.gov.sdp.spdd.data.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.PaActividadAsociadaGeoDTO;
import co.gov.sdp.spdd.data.model.pa.PaActividadAsociada;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaActividadAsociadaGeo y PaActividadAsociadaGeoDTO
 * @author Juan Sebastian
 * @version 1.0 09/11/20
 */
@Mapper
public interface PaActividadAsociadaGeoMapper {
		
	/**
	 * Metodo que permite mapear la entidad PaActividadAsociada a un dto
	 * @param paActividadAsociada Objeto de tipo PaActividadAsociada con la entidad que se desea mapear
	 * @return un objeto de tipo PaActividadAsociadaGeoDTO mapeado
	 */
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.nombre", target = "nombreProyecto")
	@Mapping(source = "idActividad.descripcion", target = "nombreActividad")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.version", target = "versionFichaEBI")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigoEntidad.codigoEntidad", target = "codigoEntidad")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.nombrePlan", target = "nombrePlan")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idPlanDesarrollo.idPlanDesarrollo", target = "codigoPlan")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.codigo", target = "codigoProyecto")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idMetaProducto.idMetaProducto", target = "codigoMeta")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idMetaProducto.complemento", target = "metaPlanComp")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idMetaProducto.idLsVerbo.resultado", target = "metaPlanVerbo")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idMetaProducto.magnitud", target = "metaPlanMagnitud")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idMetaProducto.idLsUnidadMedida.resultado", target = "metaPlanUnidadMedida")
	@Mapping(source = "idActividad.idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idLsTipoAnua.resultado", target = "tipoAnualizacion")
	PaActividadAsociadaGeoDTO paActividadAsociadaEntityToDTO(PaActividadAsociada paActividadAsociada);
}
