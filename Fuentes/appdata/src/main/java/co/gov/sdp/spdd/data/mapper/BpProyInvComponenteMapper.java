package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyInvComponenteDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaProductoDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyInvComponente;
import co.gov.sdp.spdd.data.model.ip.PddMetaProducto;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyInvComponente y BpProyInvComponenteDTO
 * @author eleal@sumset.com
 * @version 1.0 23/06/20
 */
@Mapper
public interface BpProyInvComponenteMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget BpProyInvComponenteDTO target, BpProyInvComponente source) {
		
		if(target.getMagnitudActividad() != null) {
			target.setMagnitudActividad(appDataUtil.formateadorDecimalesToBigDecimal(target.getMagnitudActividad()));
			
			target.setMagnitudStringActividad(appDataUtil.formateadorDecimales(target.getMagnitudActividad()));
		}
	}

	/**
     * Metodo que mapea una entidad a un dto
     * @param bpProyInvComponente Objeto de tipo BpProyInvComponente con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
	@Mapping(source = "idComponenteInv", target = "idComponenteInv")
	@Mapping(source = "idLsInsumo.idArgumento", target = "idLsInsumo")
	@Mapping(source = "idLsInsumo.resultado", target = "stringIdLsInsumo")
	@Mapping(source = "idProducto.idProducto", target = "idProducto")
	@Mapping(source = "idProducto.idLsDenominacion.resultado", target = "stringIdProducto")
	@Mapping(source = "idActividad.idActividad", target = "idActividad")
	@Mapping(source = "idActividad.descripcion", target = "stringIdActividad")
	@Mapping(source = "idActividad.proceso", target = "procesoActividad")
	@Mapping(source = "idActividad.magnitud", target = "magnitudActividad")
	@Mapping(source = "idActividad.idLsUnidadMedida.resultado", target = "stringLsUnidadMedidaActividad")
	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
	@Mapping(source = "guardado",target = "guardado")
	BpProyInvComponenteDTO bpProyInvComponenteEntityToDTO(BpProyInvComponente bpProyInvComponente);
	
   /**
     * Metodo que mapea un dto a una entidad
     * @param bpProyInvComponenteDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
	@Mapping(source = "idComponenteInv", target = "idComponenteInv")
	@Mapping(source = "idLsInsumo", target = "idLsInsumo.idArgumento")
	@Mapping(source = "stringIdLsInsumo", target = "idLsInsumo.resultado")
	@Mapping(source = "idProducto", target = "idProducto.idProducto")
	@Mapping(source = "stringIdProducto", target = "idProducto.idLsDenominacion.resultado")
	@Mapping(source = "idActividad", target = "idActividad.idActividad")
	@Mapping(source = "stringIdActividad", target = "idActividad.descripcion")
	@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "guardado",target = "guardado")
	BpProyInvComponente bpProyInvPoblacionDTOToEntity(BpProyInvComponenteDTO bpProyInvComponenteDTO);
	
   /**
     * Metodo que mapea una lista de entidades a una lista de DTO
     * @param listaBpProyInvComponente lista entidades que se desea mapear a DTO
     * @return una lista de DTO correspondiente.
     */
    List<BpProyInvComponenteDTO> bpProyInvComponenteEntitiesToDTO(List<BpProyInvComponente> listaBpProyInvComponente);

    /**
     * Metodo que mapea una lista de DTO a una lista de entidades
     * @param listaBpProyInvComponenteDTO lista dto que se desea mapear a entidad
     * @return una lista de entidades correspondiente.
     */
    List<BpProyInvComponente> bpProyInvComponenteDTOToEntities(List<BpProyInvComponenteDTO> listaBpProyInvComponenteDTO);
}
