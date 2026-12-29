package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvActividadDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvActividad;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvActividad y BpProyInvActividadDTO
 * @author eleal@sumset.com
 * @version 1.0 01/06/20
 */
@Mapper
public interface BpProyInvActividadMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget BpProyInvActividadDTO target, BpProyInvActividad source) {
		
		if (source.getMagnitud() != null)
		{
			target.setMagnitud(appDataUtil.formateadorDecimalesToBigDecimal(source.getMagnitud()));
			
			target.setMagnitudString(appDataUtil.formateadorDecimales(source.getMagnitud()));
		}
		else
		{
			target.setMagnitudString("");
		}
	}

   /**
     * Metodo que mapea una entidad a un dto
     * @param bpProyInvActividad Objeto de tipo BpProyInvActividad con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
	@Mapping(source = "idActividad", target = "idActividad")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "proceso", target = "proceso")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "lineaBase", target = "lineaBase")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
	@Mapping(source = "idLsEstado.resultado", target = "stringLsEstado")
	@Mapping(source = "idLsUnidadMedida.idArgumento", target = "idLsUnidadMedida")
	@Mapping(source = "idLsUnidadMedida.resultado", target = "stringLsUnidadMedida")
	@Mapping(source = "idProducto.idProducto", target = "idProducto")
	@Mapping(source = "idProducto.idProyMetaPlan.idProyObjEspecif.idProyObjEspecif", target = "idProyObjEspecif")
	@Mapping(source = "idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "idProducto.idProyMetaPlan.idProyMetaPlan", target = "idProyMetaPlan")
	@Mapping(source = "idProducto.idLsDenominacion.resultado", target = "stringProducto")
	@Mapping(source = "idProducto.idProyMetaPlan.idMetaProducto.complemento", target = "stringMetaPlan")
	@Mapping(source = "idProducto.idProyMetaPlan.idMetaProducto.idLsVerbo.resultado", target = "stringLsVerboMetaPlan")
	@Mapping(source = "idProducto.idProyMetaPlan.idMetaProducto.magnitud", target = "magnitudMetaPlan")
	@Mapping(source = "idProducto.idProyMetaPlan.idMetaProducto.idLsUnidadMedida.resultado", target = "stringLsUnidadMedidaMetaPlan")
	@Mapping(source = "idProducto.idProyMetaPlan.idMetaProducto.idMetaProducto", target = "idMetaPlan")
	@Mapping(source = "idProducto.idProyMetaPlan.idProyObjEspecif.especifico", target = "stringEspecifico")
	@Mapping(source = "idProducto.idProyMetaPlan.idProyObjEspecif.idProyInversion.objetivo", target = "stringGeneral")
	@Mapping(source = "idActividadPadre", target = "idActividadPadre")
	BpProyInvActividadDTO bpProyInvActividadEntityToDTO(BpProyInvActividad bpProyInvActividad);
	
   /**
     * Metodo que mapea un dto a una entidad
     * @param bpProyInvActividadDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
	@Mapping(source = "idActividad", target = "idActividad")
	@Mapping(source = "consecutivo", target = "consecutivo")
	@Mapping(source = "proceso", target = "proceso")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "descripcion", target = "descripcion")
	@Mapping(source = "lineaBase", target = "lineaBase")
	@Mapping(source = "justificacion", target = "justificacion")
	@Mapping(source = "idLsEstado", target = "idLsEstado.idArgumento")
	@Mapping(source = "idLsUnidadMedida", target = "idLsUnidadMedida.idArgumento")
	@Mapping(source = "idProducto", target = "idProducto.idProducto")
	@Mapping(source = "idActividadPadre", target = "idActividadPadre")
	BpProyInvActividad bpProyInvActividadDTOToEntity(BpProyInvActividadDTO bpProyInvActividadDTO);
	
   /**
     * Metodo que mapea una lista de entidades a una lista de DTO
     * @param listaBpProyInvActividad lista entidades que se desea mapear a DTO
     * @return lista de DTO correspondiente.
     */
    List<BpProyInvActividadDTO> bpProyInvActividadEntitiesToDTO(List<BpProyInvActividad> listaBpProyInvActividad);

    /**
     * Metodo que mapea una lista de DTO a una lista de entidades
     * @param listaBpProyInvActividadDTO lista dto que se desea mapear a entidad
     * @return lista de entidades correspondiente.
     */
    List<BpProyInvActividad> bpProyInvActividadDTOToEntities(List<BpProyInvActividadDTO> listaBpProyInvActividadDTO);
}
