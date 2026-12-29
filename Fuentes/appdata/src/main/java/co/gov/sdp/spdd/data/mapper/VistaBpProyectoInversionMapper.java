package co.gov.sdp.spdd.data.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import co.gov.sdp.nhspdd.common.dto.bp.BpProyectoInversionDTO;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import co.gov.sdp.spdd.data.model.view.VistaBpProyectoInversion;

/**
 * Interface mapper de la Clase que se encarga del mapeo de objetos entre VistaBpProyectoInversion y VistaBpProyectoInversionDTO
 * @author Bryan Munoz
 * @version 1.0 20/04/20
 */
@Mapper(uses = { ArgumentoListaSimpleMapper.class })
public interface VistaBpProyectoInversionMapper {

	/**
     * Metodo que permite mapear la entidad VistaBpProyectoInversion a un dto
     * @param bpProyectoInversion Objeto de tipo VistaBpProyectoInversion con la entidad que se desea mapear
     * @return un objeto de tipo BpProyectoInversionDTO mapeado
     */
    @Mapping(source = "idProyInversion", target = "idProyInversion")
    @Mapping(source = "codigo", target = "codigoProyecto")
    @Mapping(source = "nombre", target = "nombreProyecto")
    @Mapping(source = "codigoBpin", target = "codigoBpin")
    @Mapping(source = "codigoEntidad.codigoEntidad", target = "codigoEntidad")
    @Mapping(source = "codigoEntidad.idLsClasificacion.idArgumento", target = "idLsClasificacionEntidad")
    @Mapping(source = "codigoEntidad.idLsClasificacion.resultado", target = "stringEntidad")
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
    @Mapping(source = "fechaResponsable", target = "fechaResponsable",dateFormat = "dd-MM-yyyy")
    @Mapping(source = "obseracionReg", target = "obseracionReg")
    @Mapping(source = "version", target = "version")
    @Mapping(source = "aporteCiudadano", target = "aporteCiudadano")
    @Mapping(source = "bloqueo", target = "bloqueo")
    @Mapping(source = "idLsEstado.idArgumento", target = "idLsEstado")
    @Mapping(source = "idLsEstado.resultado", target = "stringLsEstado")
    @Mapping(source = "fechaEstado", target = "fechaEstado",dateFormat = "dd-MM-yyyy")
    @Mapping(source = "fechaVersion", target = "fechaVersion",dateFormat = "dd-MM-yyyy")
    @Mapping(source = "idArchUcm", target = "idArchUcm")
    @Mapping(source = "peso", target = "peso")
    @Mapping(source = "enfoqueGenero", target = "enfoqueGenero")
    @Mapping(source = "idLsTipo.idArgumento", target = "idLsTipo")
    @Mapping(source = "idLsTipo.resultado", target = "stringLsTipo")
    @Mapping(source = "idPlanLocal.idPlanLocal", target = "idPlanLocal")
    @Mapping(source = "idPlanLocal.nombrePlan", target = "stringPlanLocal")
    BpProyectoInversionDTO bpProyectoInversionEntityToDTO(VistaBpProyectoInversion bpProyectoInversion);

    /**
     * Metodo que mapea una lista de entidades VistaBpProyectoInversion a una lista de DTO
     * @param bpProyectosInversion lista que se desea mapear a un DTO
     * @return una lista de objetos BpProyectoInversionDTO mapeados
     */
    List<BpProyectoInversionDTO> bpProyectosInversionEntitiesToDTO(List<VistaBpProyectoInversion> bpProyectosInversion);


    
}
