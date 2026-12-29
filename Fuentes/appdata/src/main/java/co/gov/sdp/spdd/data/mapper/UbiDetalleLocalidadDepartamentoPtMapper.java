package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO;
import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPt;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleLocalidadPt;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre UbiDetalleLocalidadDepartamentoPt
 * y UbiDetalleLocalidadDepartamentoPtDTO
 * @author Alexander Chiran
 * @version 1.0 19/02/21
 */
@Mapper
public interface UbiDetalleLocalidadDepartamentoPtMapper extends Serializable  {

	/**
	 * Metodo que permite mapear la entidad UbiDetalleLocalidadPt a un dto
	 * @param ubiDetalleLocalidadPg Objeto de tipo UbiDetalleLocalidadPt con la entidad que se desea mapear
	 * @return un objeto de tipo UbiDetalleLocalidadDTO mapeado
	 */
		@Mapping(source = "codLocalidad", target = "codLocalidad")
		@Mapping(source = "nomLocalidad", target = "nomLocalidad")
		@Mapping(source = "codUPZ", target = "codUPZ")
		@Mapping(source = "nomUPZ", target = "nomUPZ")	
		@Mapping(source = "codBarrio", target = "codBarrio")
		@Mapping(source = "nomBarrio", target = "nomBarrio")
		@Mapping(source = "codUPR", target = "codUPR")
		@Mapping(source = "nomUPR", target = "nomUPR")
		@Mapping(source = "codVereda", target = "codVereda")
		@Mapping(source = "nomVereda", target = "nomVereda")
		@Mapping(source = "direccion", target = "direccion")
		public UbiDetalleLocalidadDTO entityToDto(UbiDetalleLocalidadPt ubiDetalleLocalidadPg);

	/**
	 * Metodo que permite Mapear un UbiDetalleLocalidadDTO a una entidad
	 * @param ubiDetalleLocalidadDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
		@Mapping(source = "codLocalidad", target = "codLocalidad")
		@Mapping(source = "nomLocalidad", target = "nomLocalidad")
		@Mapping(source = "codUPZ", target = "codUPZ")
		@Mapping(source = "nomUPZ", target = "nomUPZ")	
		@Mapping(source = "codBarrio", target = "codBarrio")
		@Mapping(source = "nomBarrio", target = "nomBarrio")
		@Mapping(source = "codUPR", target = "codUPR")
		@Mapping(source = "nomUPR", target = "nomUPR")
		@Mapping(source = "codVereda", target = "codVereda")
		@Mapping(source = "nomVereda", target = "nomVereda")
		@Mapping(source = "direccion", target = "direccion")
		public UbiDetalleLocalidadPt dtoToEntity(UbiDetalleLocalidadDTO ubiDetalleLocalidadDTO);

	/**
	 * Metodo que permite mapear la entidad UbiDetalleDepartamenPt a un dto
	 * @param ubiDetalleDepartamenPg Objeto de tipo UbiDetalleDepartamenPt con la entidad que se desea mapear
	 * @return un objeto de tipo UbiDetalleDepartamenDTO mapeado
	 */
		@Mapping(source = "codDepartamento", target = "codDepartamento")
		@Mapping(source = "nomDepartamento", target = "nomDepartamento")
		@Mapping(source = "codMunicipio", target = "codMunicipio")
		@Mapping(source = "nomMunicipio", target = "nomMunicipio")
		@Mapping(source = "direccion", target = "direccion")
		public UbiDetalleDepartamenDTO entityToDto(UbiDetalleDepartamenPt ubiDetalleDepartamenPg);

	/**
	 * Metodo que permite Mapear un UbiDetalleDepartamenDTO a una entidad
	 * @param ubiDetalleDepartamenDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
		@Mapping(source = "codDepartamento", target = "codDepartamento")
		@Mapping(source = "nomDepartamento", target = "nomDepartamento")
		@Mapping(source = "codMunicipio", target = "codMunicipio")
		@Mapping(source = "nomMunicipio", target = "nomMunicipio")
		@Mapping(source = "direccion", target = "direccion")
		public UbiDetalleDepartamenPt dtoToEntity(UbiDetalleDepartamenDTO ubiDetalleDepartamenDTO);

}
