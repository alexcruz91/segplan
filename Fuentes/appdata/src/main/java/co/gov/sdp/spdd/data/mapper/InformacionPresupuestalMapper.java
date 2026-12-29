package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import co.gov.sdp.spdd.data.model.ip.PddPrbValoracion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre InformacionPresupuestal y InformacionPresupuestalDTO
 * @author Raul Londono
 * @version 1.0 27/11/19
 */
@Mapper(uses = { ArchivoProcesadoMapper.class, EntidadMapper.class, PddMapper.class, PddNivelAtributoMapper.class })
public interface InformacionPresupuestalMapper extends Serializable {
	
	// Despues de mapiar de un DTO a Entity
	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget InformacionPresupuestal target, InformacionPresupuestalDTO source)
	{
		if (source.getIdArchivo() == null)
			target.setIdArchivo(null);
		if (source.getCodigoN3() == null)
			target.setCodigoN3(null);
		if (source.getCodigoDistrital() == null)
			target.setCodigoDistrital(null);
	}
	
	// Despues de mapiar de un Entity a DTO
	/**
	 * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget InformacionPresupuestalDTO target, InformacionPresupuestal source)
	{
		String formatoDeseado = "##,###,###,###,###,###,###.00";
		DecimalFormat formateador = new DecimalFormat(formatoDeseado,DecimalFormatSymbols.getInstance(Locale.GERMANY));
		
		if(source.getApropiacionDefinitiva() != null) {
			target.setApropiacionDefinitivaString(String.format("$%s", formateador.format(source.getApropiacionDefinitiva())));
		}else {
			target.setApropiacionDefinitivaString("");
		}
		
		if(source.getEjecucionVigencia() != null) {
			target.setEjecucionVigenciaString(String.format("$%s", formateador.format(source.getEjecucionVigencia())));	
		}else {
			target.setEjecucionVigenciaString("");	
		}
		
		if(source.getGirosVigencia() != null) {
			target.setGirosVigenciaString(String.format("$%s", formateador.format(source.getGirosVigencia())));	
		}else {
			target.setGirosVigenciaString("");	
		}
		
		if(source.getRecursosSuspendidos() != null) {
			target.setRecursosSuspendidosString(String.format("$%s", formateador.format(source.getRecursosSuspendidos())));
		}else {
			target.setRecursosSuspendidosString("");	
		}		
		
		if(source.getConstitucionReserva() != null) {
			target.setConstitucionReservaString(String.format("$%s", formateador.format(source.getConstitucionReserva())));
		}else {
			target.setConstitucionReservaString("");	
		}
		
		if(source.getApropiacionReserva() != null) {
			target.setApropiacionReservaString(String.format("$%s", formateador.format(source.getApropiacionReserva())));
		}else {
			target.setApropiacionReservaString("");	
		}
		
		if(source.getEjecucionGiroReservas() != null) {
			target.setEjecucionGiroReservasString(String.format("$%s", formateador.format(source.getEjecucionGiroReservas())));
		}else {
			target.setEjecucionGiroReservasString("");
		}
		
	}
	
	/**
	 * Metodo que permite mapear la entidad InformacionPresupuestal a un dto
	 * @param informacionPresupuestal Objeto de tipo InformacionPresupuestal con la entidad que se desea mapear
	 * @return un objeto de tipo InformacionPresupuestalDTO mapeado
	 */
	@Mapping(source = "idInfoPresupuestal", target = "idInfoPresupuestal")
	@Mapping(source = "year", target = "year")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "codigoDistrital.codigoEntidad", target = "codigoDistrital")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
//	@Mapping(source = "idProyInversion.idProyInversion", target = "idProyInversion")
//	@Mapping(source = "idProyInversion.codigo", target = "codigoProyecto")
//	@Mapping(source = "idProyInversion.nombre", target = "nombreProyecto")
	@Mapping(source = "ejecucionVigencia", target = "ejecucionVigencia")
	@Mapping(source = "girosVigencia", target = "girosVigencia")
	@Mapping(source = "recursosSuspendidos", target = "recursosSuspendidos")
	@Mapping(source = "constitucionReserva", target = "constitucionReserva")
	@Mapping(source = "apropiacionReserva", target = "apropiacionReserva")
	@Mapping(source = "apropiacionDefinitiva", target = "apropiacionDefinitiva")
	@Mapping(source = "ejecucionGiroReservas", target = "ejecucionGiroReservas")
	@Mapping(source = "codigoInterno", target = "codigoInterno")
	@Mapping(source = "origen", target = "origen")
	@Mapping(source = "idArchivo.idArchivo", target = "idArchivo")
	@Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrollo")
	@Mapping(source = "codigoClasifPresupuestal", target = "codigoClasificacionPresupuestal")
	@Mapping(source = "codigoN3.idAtributo", target = "codigoN3")
	@Mapping(source = "girosVigencia", target = "girosVigenciaString")
	@Mapping(source = "unidadEjecutora", target = "unidadEjecutora")
	InformacionPresupuestalDTO informacionPresupuestalEntityToDTO(InformacionPresupuestal informacionPresupuestal);

	/**
	 * Metodo que permite Mapear un InformacionPresupuestalDTO a una entidad
	 * @param informacionPresupuestalDTO objeto DTO que se desea Mapear
	 * @return entidad mapear a partir de un DTO
	 */
	@Mapping(source = "idInfoPresupuestal", target = "idInfoPresupuestal")
	@Mapping(source = "year", target = "year")
	@Mapping(source = "mes", target = "mes")
	@Mapping(source = "codigoDistrital", target = "codigoDistrital.codigoEntidad")
	@Mapping(source = "codigoProyecto", target = "codigoProyecto")
	//@Mapping(source = "idProyInversion", target = "idProyInversion.idProyInversion")
	@Mapping(source = "ejecucionVigencia", target = "ejecucionVigencia")
	@Mapping(source = "girosVigencia", target = "girosVigencia")
	@Mapping(source = "recursosSuspendidos", target = "recursosSuspendidos")
	@Mapping(source = "constitucionReserva", target = "constitucionReserva")
	@Mapping(source = "apropiacionReserva", target = "apropiacionReserva")
	@Mapping(source = "apropiacionDefinitiva", target = "apropiacionDefinitiva")
	@Mapping(source = "ejecucionGiroReservas", target = "ejecucionGiroReservas")
	@Mapping(source = "codigoInterno", target = "codigoInterno")
	@Mapping(source = "origen", target = "origen")
	@Mapping(source = "idArchivo", target = "idArchivo.idArchivo")
	@Mapping(source = "idPlanDesarrollo", target = "idPlanDesarrollo.idPlanDesarrollo")
	@Mapping(source = "codigoClasificacionPresupuestal", target = "codigoClasifPresupuestal")
	@Mapping(source = "codigoN3", target = "codigoN3.idAtributo")
	@Mapping(source = "unidadEjecutora", target = "unidadEjecutora")
	InformacionPresupuestal informacionPresupuestalDTOToEntity(InformacionPresupuestalDTO informacionPresupuestalDTO);

	/**
	 * Metodo que mapea una lista de entidades InformacionPresupuestal a una lista de DTO
	 * @param informacionesPresupuestales lista que se desea mapear a un DTO
	 * @return una lista de objetos InformacionPresupuestalDTO mapeados
	 */
	List<InformacionPresupuestalDTO> informacionPresupuestalEntitiesToDTO(
			List<InformacionPresupuestal> informacionesPresupuestales);

	/**
	 * Metodo que mapea una lista de InformacionPresupuestalDTO a entidades de tipo InformacionPresupuestal
	 * @param informacionesPresupuestalesDTO lista que se desea mapear a una lista de entidades
	 * @return una lista de entidades mapeados a partir de la lista de un dto
	 */
	List<InformacionPresupuestal> informacionPresupuestalDTOToEntities(
			List<InformacionPresupuestalDTO> informacionesPresupuestalesDTO);
}
