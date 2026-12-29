package co.gov.sdp.spdd.data.mapper;

import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorHisDTO;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndicadorHis;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.mapstruct.*;

import java.io.Serializable;
import java.util.List;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PaIndicadorHis y PaIndicadorHisDTO
 * @author Freddy Sabogal
 * @version 1.0 27/12/21
 */
@Mapper
public interface PaIndicadorHisMapper extends Serializable {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PaIndicadorHis target, PaIndicadorHisDTO source) {
		if (source.getIdLsTipoAnualiza() == null)
			target.setIdLsTipoAnualiza(null);
	}

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
	 * la variable estado.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@BeforeMapping
	default void BeforeMapping(@MappingTarget PaIndicadorHisDTO target, PaIndicadorHis source) {
		
		if (source.getMagnitud() != null)
		{
			target.setMagnitudString(appDataUtil.formateadorDecimales(source.getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PaIndicadorHis a un dto
	 * @param paIndicadorHis Objeto de tipo PaIndicadorHis con la entidad que se desea mapear
	 * @return un objeto de tipo PaIndicadorHisDTO mapeado
	 */
	@Mapping(source = "idPaIndicador.idPaIndicador", target = "idPaIndicador")
	@Mapping(source = "idMpIndEntidad.idMpIndEntidad", target = "idMpIndEntidad")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsEstadoPa.idArgumento", target = "idLsEstadoPa")
	@Mapping(source = "idLsTipoAnualiza.idArgumento", target = "idLsTipoAnualiza")
	@Mapping(source = "idLsEstadoPa.resultado", target = "resultadoLsEstadoPa")
	@Mapping(source = "idLsTipoAnualiza.resultado", target = "resultadoLsTipoAnualiza")
	@Mapping(source = "fechaLB", target = "fechaLB", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "yearLB", target = "yearLB")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idMetaProducto.idMetaProducto", target = "idMetaProducto")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idMetaProdInd", target = "idMetaProdInd")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.idIndicador", target = "idIndicador")
	//@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.codIndicador", target = "codIndicador")
    @Mapping(source = "idMpIndEntidad.idMetaProdInd.idLsAgregacionMpIndicador.resultado", target = "stringLsTipoAgregacionMpIndicador")
    @Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.nombre", target = "nombreIndicador")
    @Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.descripcion", target = "descripcionIndicador")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.lineaBase", target = "lineaBaseIndicador")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.lineaBaseDesc", target = "descripcionLineaBaseIndicador")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.magnitudLb", target = "magnitudLbIndicador")
	@Mapping(source = "idMpIndEntidad.idMetaProdInd.idIndicador.yearLineaBase", target = "yearLineaBase")
	@Mapping(source = "fechaModificada", target = "fechaModificada")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "idPaIndicador.version", target = "version")
	@Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "resultadoLsEtapa")
	//@Mapping(source = "idMpIndEntidad.idMetaProdInd.fechaCreacionPddMpIndicador", target = "fechaCreacionMpIndicador")
	PaIndicadorHisDTO paIndicadorHisEntityToDTO(PaIndicadorHis paIndicadorHis);

	/**
	 * Metodo que permite Mapear un PaIndicadorHisDTO a una entidad
	 * @param paIndicadorHisDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idPaIndicador", target = "idPaIndicador.idPaIndicador")
	@Mapping(source = "idMpIndEntidad", target = "idMpIndEntidad.idMpIndEntidad")
	@Mapping(source = "vigencia", target = "vigencia")
	@Mapping(source = "magnitud", target = "magnitud")
	@Mapping(source = "idLsEstadoPa", target = "idLsEstadoPa.idArgumento")
	@Mapping(source = "idLsTipoAnualiza", target = "idLsTipoAnualiza.idArgumento")
	@Mapping(source = "fechaLB", target = "fechaLB", dateFormat = "dd/MM/yyyy")
	@Mapping(source = "yearLB", target = "yearLB")
	@Mapping(source = "idValidacion", target = "idValidacion")
	@Mapping(source = "fechaModificada", target = "fechaModificada")
	@Mapping(source = "observaciones", target = "observaciones")
	@Mapping(source = "version", target = "idPaIndicador.version")
	@Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
	PaIndicadorHis paIndicadorHisDTOToEntity(PaIndicadorHisDTO paIndicadorHisDTO);

	/**
	 * Metodo que mapea una lista de entidades PaIndicadorHis a una lista de DTO
	 * @param listaPaIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos PaIndicadorHisDTO mapeados
	 */
	List<PaIndicadorHisDTO> paIndicadorHisEntitiesToDTO(List<PaIndicadorHis> listaPaIndicador);

	/**
	 * Metodo que mapea una lista de PaIndicadorHisDTO a entidades de tipo PaIndicadorHis
	 * @param listaPaIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PaIndicadorHis> paIndicadorHisDTOToEntities(List<PaIndicadorHisDTO> listaPaIndicadorDTO);

}
