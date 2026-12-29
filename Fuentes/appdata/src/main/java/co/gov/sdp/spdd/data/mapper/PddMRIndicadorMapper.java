package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.ip.PddMRIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMetaResultadoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddMrPdlDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.ip.PddMRIndicador;
import co.gov.sdp.spdd.data.model.ip.PddMetaResultado;
import co.gov.sdp.spdd.data.model.ip.PddMrPdl;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre PddMRIndicador y PddMRIndicadorDTO
 * @author Bryan Munoz
 * @version 1.0 24/04/20
 */
@Mapper
public interface PddMRIndicadorMapper {
	
	AppDataUtil appDataUtil = new AppDataUtil();

	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget PddMRIndicadorDTO target,PddMRIndicador source) {

		if(target != null && target.getLineaBase() != null)
		{
			if (target.getLineaBase().equals(0L) ) {
				target.setStringLineaBase("No");
			} else {
				target.setStringLineaBase("Si");
			}

		}
		
		if(target != null && target.getFuenteExterna() != null)
		{
			if (target.getFuenteExterna().equals(0L) ) {
				target.setStringFuenteExterna("No");
			} else {
				target.setStringFuenteExterna("Si");
			}
		}
		
		if (source.getIdIndicador().getMagnitud() != null)
		{
			target.setMagnitudString(appDataUtil.formateadorDecimales(source.getIdIndicador().getMagnitud()));
		}
	}

	/**
	 * Metodo que permite mapear la entidad PddMRIndicador a un dto
	 * @param pddMRIndicador Objeto de tipo PddMRIndicador con la entidad que se desea mapear
	 * @return un objeto de tipo PddMRIndicadorDTO mapeado
	 */
	@Mapping(source = "idIndProxy", target = "idIndProxy")
	@Mapping(source = "idIndicador.idIndicador", target = "idIndicador")
	@Mapping(source = "idMetaResultado.idMetaResultado", target = "idMetaResultado")
	@Mapping(source = "idMetaResultado.idIndicador.idIndicador", target = "indicadorMetaResultado")
	@Mapping(source = "idIndicador.magnitud", target = "magnitud")
	@Mapping(source = "idIndicador.magnitud", target = "magnitudString")	
	@Mapping(source = "idIndicador.nombre", target = "denominacion")
	@Mapping(source = "idIndicador.periodicidad", target = "periodicidad")
	@Mapping(source = "idIndicador.fuente", target = "fuente")
	@Mapping(source = "idIndicador.fuenteExterna", target = "fuenteExterna")
	@Mapping(source = "idIndicador.idLsEstado.resultado", target = "estado")
	@Mapping(source = "idIndicador.lineaBase", target = "lineaBase")
	@Mapping(source = "idIndicador.magnitudLb", target = "magnitudLb")
	@Mapping(source = "idIndicador.magnitudLb", target = "magnitudLbString")
	@Mapping(source = "idIndicador.lineaBaseDesc", target = "lineaBaseDesc")
	@Mapping(source = "idIndicador.idArchivo.idArchivo", target="idArchivo")
	@Mapping(source = "idIndicador.fechaCreacion", target = "fechaCreacion", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	@Mapping(source = "fechaCreacionPddMrIndicador", target = "fechaCreacionPddMrIndicador", dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
	PddMRIndicadorDTO mRIndicadorEntityToDTO(PddMRIndicador pddMRIndicador);

	/**
	 * Metodo que permite Mapear un PddMRIndicadorDTO a una entidad
	 * @param pddMRIndicadorDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idIndProxy", target = "idIndProxy")
	@Mapping(source = "idIndicador", target = "idIndicador.idIndicador")
	@Mapping(source = "idMetaResultado", target = "idMetaResultado.idMetaResultado")
	@Mapping(source = "fechaCreacionPddMrIndicador", target = "fechaCreacionPddMrIndicador", dateFormat = "yyyy/mm/dd")
	PddMRIndicador mRIndicadorDTOToEntity(PddMRIndicadorDTO pddMRIndicadorDTO);

	/**
	 * Metodo que mapea una lista de entidades PddMRIndicador a una lista de DTO
	 * @param listaIndicador lista que se desea mapear a un DTO
	 * @return una lista de objetos PddMRIndicadorDTO mapeados
	 */
	List<PddMRIndicadorDTO> mRIndicadorEntitiesToDTO(List<PddMRIndicador> listaIndicador);

	/**
	 * Metodo que mapea una lista de PddMRIndicadorDTO a entidades de tipo PddMRIndicador
	 * @param listaIndicadorDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<PddMRIndicador> mRIndicadorDTOToEntities(List<PddMRIndicadorDTO> listaIndicadorDTO);

}
