package co.gov.sdp.spdd.data.mapper;

import java.io.Serializable;
import java.util.List;

import org.mapstruct.AfterMapping;
import org.mapstruct.BeforeMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddIndicadorDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddPrbValoracionDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.ip.PddIndicador;
import co.gov.sdp.spdd.data.model.ip.PddPrbValoracion;
import co.gov.sdp.spdd.data.utils.AppDataUtil;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre BpProyectoInversion y BpProyectoInversionDTO
 * @author Bryan Munoz
 * @version 1.0 01/04/20
 */
@Mapper
public interface BpProyectoInversionMapper extends Serializable {
	
	/**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
	 * @param target objeto al cual se le va asignar el valor
	 * @param source objeto que se tiene como referencia para hacer las condiciones
	 */
	@AfterMapping
	default void afterMapping(@MappingTarget BpProyectoInversionDTO target,BpProyectoInversion source) {
        target.setStringPlanDesarrolloDistrital(source.getIdPlanDesarrollo().getIdPlanDesarrollo() + " - " + source.getIdPlanDesarrollo().getNombrePlan());
	}

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@AfterMapping
	default void afterMapping(@MappingTarget BpProyectoInversion target,BpProyectoInversionDTO source)
	{
		if(source.getIdLsUnidad() == null)
		{
			target.setIdLsUnidad(null);
		}
		if(source.getIdPlanDesarrolloDistrital() == null)
		{
			target.setIdPlanDesarrollo(null);
		}
		if(source.getIdLsSectorAl() == null)
		{
			target.setIdLsSectorAl(null);
		}
		if (source.getIdPlanLocal() == null)
		{
			target.setIdPlanLocal(null);
		}
	}

    /**
     * Metodo que permite realizar la asignacion de valores a variables segun alguna condicion.
     * En este caso se asigna un valor a la variable stringMomento dependiendo del valor que tenga
     * la variable estado.
     * @param target objeto al cual se le va asignar el valor
     * @param source objeto que se tiene como referencia para hacer las condiciones
     */
	@BeforeMapping
	default void beforeMapping(@MappingTarget BpProyectoInversion target, BpProyectoInversionDTO source) {

		AppDataUtil appDataUtil = new AppDataUtil();
		if (source.getFechaResponsable() != null && source.getFechaResponsable() != "") {
			source.setFechaResponsable(appDataUtil.normalizarFechas(source.getFechaResponsable()));
		}
		
		if (source.getFechaEstado() != null && source.getFechaEstado() != "") {
			source.setFechaEstado(appDataUtil.normalizarFechas(source.getFechaEstado()));
		}
		
		if (source.getFechaVersion() != null && source.getFechaVersion() != "") {
			source.setFechaVersion(appDataUtil.normalizarFechas(source.getFechaVersion()));
		}
	}
	
	/**
     * Metodo que mapea una entidad a un dto
     * @param bpProyectoInversion Objeto de tipo BpProyectoInversion con la entidad que se desea mapear a dto
     * @return dto mapeado a partir de la entidad
     */
    @Mapping(source = "idProyInversion", target = "idProyInversion")
    @Mapping(source = "codigo", target = "codigoProyecto")
    @Mapping(source = "nombre", target = "nombreProyecto")
    @Mapping(source = "codigoBpin", target = "codigoBpin")
    @Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "codigoEntidad.idLsClasificacion.idArgumento", target = "idLsClasificacionEntidad")
    @Mapping(source = "codigoEntidad.idLsClasificacion.resultado", target = "stringEntidad")
    @Mapping(source = "codigoEntidad.idLsClasificacion.argumento", target = "argumentoLsClasificacionEntidad")
    @Mapping(source = "codigoEntidad.idBancoProyecto.idBancoProyecto", target = "idBancoProyecto")
    @Mapping(source = "codigoEntidad.idBancoProyecto.nombre", target = "stringBancoProyecto")
    @Mapping(source = "nombreBpin", target = "nombreBpin")
    @Mapping(source = "idLsEtapa.idArgumento", target = "idLsEtapa")
	@Mapping(source = "idLsEtapa.resultado", target = "stringLsEtapa")
    @Mapping(source = "nombrePoai", target = "nombrePoai")
    @Mapping(source = "idPlanDesarrollo.idPlanDesarrollo", target = "idPlanDesarrolloDistrital")
    @Mapping(source = "idPlanDesarrollo.nombrePlan", target = "stringPlanDesarrolloDistrital")
    @Mapping(source = "idLsSectorAl.idArgumento", target = "idLsSectorAl")
    @Mapping(source = "idLsSectorAl.resultado", target = "stringLsSectorAl")
	@Mapping(source = "antecedente", target = "antecedente")
    @Mapping(source = "situacion", target = "situacion")
    @Mapping(source = "descripcionUniverso", target = "descripcionUniverso")
    @Mapping(source = "cuantificacion", target = "cuantificacion")
    @Mapping(source = "idLsUnidad.idArgumento", target = "idLsUnidad")
	@Mapping(source = "idLsUnidad.resultado", target = "stringLsUnidad")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "objetivo", target = "objetivo")
    @Mapping(source = "observacion", target = "observacion")
    @Mapping(source = "nombreGerente", target = "nombreGerente")
    @Mapping(source = "correo", target = "correo")
    @Mapping(source = "telefono", target = "telefono")
    @Mapping(source = "cargo", target = "cargo")
    @Mapping(source = "area", target = "area")
    @Mapping(source = "fechaResponsable", target = "fechaResponsable",dateFormat =  NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
    @Mapping(source = "obseracionReg", target = "obseracionReg")
    @Mapping(source = "version", target = "version")
    @Mapping(source = "aporteCiudadano", target = "aporteCiudadano")
    @Mapping(source = "bloqueo", target = "bloqueo")
    @Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
    @Mapping(source = "idLsEstado.resultado", target = "stringLsEstado")
    @Mapping(source = "idLsEstado.argumento", target = "argEstadoProy")
    @Mapping(source = "fechaEstado", target = "fechaEstado",dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
    @Mapping(source = "fechaVersion", target = "fechaVersion",dateFormat = NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
    @Mapping(source = "idArchUcm", target = "idArchUcm")
    @Mapping(source = "peso", target = "peso")
    @Mapping(source = "enfoqueGenero", target = "enfoqueGenero")
    @Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
    @Mapping(source = "idPlanLocal.nombrePlan", target = "stringPlanLocal")
    @Mapping(source = "vigenciasFuturas",target ="vigenciasFuturas")
    @Mapping(source = "actualizado",target ="actualizado")
    @Mapping(source = "pestana",target ="pestana")
    @Mapping(source = "usuarioInscripcion",target ="usuarioInscripcion")
    @Mapping(source = "aplicaPot",target ="aplicaPot")
    @Mapping(source = "aplicaPmr",target ="aplicaPmr")
	@Mapping(target = "stringstipoProy", ignore = true)
    @Mapping(target = "stringSector", ignore = true)
    BpProyectoInversionDTO bpProyectoInversionEntityToDTO(BpProyectoInversion bpProyectoInversion);

    /**
     * Metodo que mapea un dto a una entidad
     * @param bpProyectoInversionDTO dto que se desea mapear a entidad
     * @return la entidad mapeada a partir del dto
     */
    @Mapping(source = "idProyInversion", target = "idProyInversion")
    @Mapping(source = "codigoProyecto", target = "codigo")
    @Mapping(source = "nombreProyecto", target = "nombre")
    @Mapping(source = "codigoBpin", target = "codigoBpin")
    @Mapping(source = "codigoEntidad", target = "codigoEntidad.codigoEntidad")
    @Mapping(source = "nombreBpin", target = "nombreBpin")
    @Mapping(source = "idLsEtapa", target = "idLsEtapa.idArgumento")
    @Mapping(source = "nombrePoai", target = "nombrePoai")
    @Mapping(source = "antecedente", target = "antecedente")
    @Mapping(source = "situacion", target = "situacion")
    @Mapping(source = "descripcionUniverso", target = "descripcionUniverso")
    @Mapping(source = "cuantificacion", target = "cuantificacion")
    @Mapping(source = "idLsUnidad", target = "idLsUnidad.idArgumento")
    @Mapping(source = "descripcion", target = "descripcion")
    @Mapping(source = "objetivo", target = "objetivo")
    @Mapping(source = "observacion", target = "observacion")
    @Mapping(source = "nombreGerente", target = "nombreGerente")
    @Mapping(source = "correo", target = "correo")
    @Mapping(source = "telefono", target = "telefono")
    @Mapping(source = "cargo", target = "cargo")
    @Mapping(source = "area", target = "area")
    @Mapping(source = "fechaResponsable", target = "fechaResponsable",dateFormat =  NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
    @Mapping(source = "obseracionReg", target = "obseracionReg")
    @Mapping(source = "version", target = "version")
    @Mapping(source = "aporteCiudadano", target = "aporteCiudadano")
    @Mapping(source = "bloqueo", target = "bloqueo")
    @Mapping(source = "idLsEstado", target = "idLsEstado.idArgumento")
    @Mapping(source = "fechaEstado", target = "fechaEstado",dateFormat =  NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
    @Mapping(source = "fechaVersion", target = "fechaVersion",dateFormat =  NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY)
    @Mapping(source = "idArchUcm", target = "idArchUcm")
    @Mapping(source = "peso", target = "peso")
    @Mapping(source = "enfoqueGenero", target = "enfoqueGenero")
    @Mapping(source = "idPlanDesarrolloDistrital", target = "idPlanDesarrollo.idPlanDesarrollo")
    @Mapping(source = "idLsSectorAl", target = "idLsSectorAl.idArgumento")
    @Mapping(source = "idPlanLocal", target = "idPlanLocal.idPlanLocal")
    @Mapping(source = "vigenciasFuturas",target ="vigenciasFuturas")
    @Mapping(source = "actualizado",target ="actualizado")
    @Mapping(source = "pestana",target ="pestana")
    @Mapping(source = "usuarioInscripcion",target ="usuarioInscripcion")
    @Mapping(source = "aplicaPot",target ="aplicaPot")
    @Mapping(source = "aplicaPmr",target ="aplicaPmr")
    BpProyectoInversion bpProyectoInversionDTOToEntity(BpProyectoInversionDTO bpProyectoInversionDTO);

    /**
     * Metodo que mapea una lista de entidades a una lista tipo dto
     * @param bpProyectosInversion lista de entidades que se desea mapear a dto
     * @return la lista dto mapeada a partir de la lista
     */
    List<BpProyectoInversionDTO> bpProyectosInversionEntitiesToDTO(List<BpProyectoInversion> bpProyectosInversion);

    /**
     * Metodo que mapea una lista DTO a una lista de entidades
     * @param bpProyectosInversionDTO lista dto que se desea mapear a entidad
     * @return una lista de entidades correspondiente.
     */
    List<BpProyectoInversion> bpProyectosInversionDTOToEntities(List<BpProyectoInversionDTO> bpProyectosInversionDTO);

}
