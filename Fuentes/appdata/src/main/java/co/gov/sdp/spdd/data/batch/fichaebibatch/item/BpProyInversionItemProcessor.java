package co.gov.sdp.spdd.data.batch.fichaebibatch.item;

import org.springframework.batch.item.ItemProcessor;

import co.gov.sdp.spdd.data.model.bp.BpEbiProyInv;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;

/**
 * Clase que representa el ejecutor de procesos de los proyecto de inversion. El origen de los datos proviene de
 * la clase BpProyectoInversion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 20/08/2020
 */
public class BpProyInversionItemProcessor implements ItemProcessor<BpProyectoInversion, BpProyectoInversion> {

	@Override
	public BpProyectoInversion process(BpProyectoInversion item) throws Exception {
		
		
		
//		BpEbiProyInv bpEbiProyInv = new BpEbiProyInv();
//		bpEbiProyInv.setCodigo(item.getCodigo());
//		bpEbiProyInv.setNombre(item.getNombre());
//		bpEbiProyInv.setCodigoBpin(item.getCodigoBpin());
//		bpEbiProyInv.setNombreBpin(item.getNombreBpin());
//		bpEbiProyInv.setNombrePoai(item.getNombrePoai());
//		bpEbiProyInv.setAntecedente(item.getAntecedente());
//		bpEbiProyInv.setSituacion(item.getSituacion());
//		bpEbiProyInv.setDescripcionUniverso(item.getDescripcionUniverso());
//		bpEbiProyInv.setCuantificacion(item.getCuantificacion());
//		bpEbiProyInv.setDescripcion(item.getDescripcion());
//		bpEbiProyInv.setObjetivo(item.getObjetivo());
//		bpEbiProyInv.setObservacion(item.getObservacion());
//		bpEbiProyInv.setNombreGerente(item.getNombreGerente());
//		bpEbiProyInv.setCorreo(item.getCorreo());
//		bpEbiProyInv.setTelefono(item.getTelefono());
//		bpEbiProyInv.setCargo(item.getCargo());
//		bpEbiProyInv.setArea(item.getArea());
//		bpEbiProyInv.setFechaResponsable(item.getFechaResponsable());
//		bpEbiProyInv.setObseracionReg(item.getObseracionReg());
//		bpEbiProyInv.setVersion(item.getVersion());
//		bpEbiProyInv.setAporteCiudadano(item.getAporteCiudadano());
//		bpEbiProyInv.setBloqueo(item.getBloqueo());
//		bpEbiProyInv.setFechaEstado(item.getFechaEstado());
//		bpEbiProyInv.setFechaVersion(item.getFechaVersion());
//		bpEbiProyInv.setIdArchUcm(item.getIdArchUcm());
//		bpEbiProyInv.setPeso(item.getPeso());
//		bpEbiProyInv.setEnfoqueGenero(item.getEnfoqueGenero());
//		bpEbiProyInv.setVigFuturas(item.getVigenciasFuturas());
//		bpEbiProyInv.setActualizado(1L);
//		bpEbiProyInv.setPestana("2,3,4,5,6,7,8,9,10,11");
//		bpEbiProyInv.setUsuarioInscripcion(item.getUsuarioInscripcion());
//		bpEbiProyInv.setIdLsUnidad(item.getIdLsUnidad());
//		bpEbiProyInv.setIdLsSectorAl(item.getIdLsSectorAl());
//		bpEbiProyInv.setIdLsEstado(item.getIdLsEstado());
//		bpEbiProyInv.setIdLsEtapa(item.getIdLsEtapa());
//		bpEbiProyInv.setIdProyInversion(item);
		
//		BpEbiProyInv bpEbiProyInv = new BpEbiProyInv(null, item.getCodigo(), item.getNombre(), item.getCodigoBpin(),
//				item.getNombreBpin(), item.getNombrePoai(), item.getAntecedente(), item.getSituacion(), 
//				item.getDescripcionUniverso(), item.getCuantificacion(), item.getDescripcion(), item.getObjetivo(), 
//				item.getObservacion(), item.getNombreGerente(), item.getCorreo(), item.getTelefono(), item.getCargo(), 
//				item.getArea(), item.getFechaResponsable(), item.getObseracionReg(), item.getVersion(), item.getAporteCiudadano(),
//				item.getBloqueo(), item.getFechaEstado(), item.getFechaVersion(), item.getIdArchUcm(), item.getPeso(), item.getEnfoqueGenero(), 
//				item.getVigenciasFuturas(), 1L, "2,3,4,5,6,7,8,9,10,11", item.getUsuarioInscripcion(), item.getIdLsUnidad(), 
//				item.getIdLsSectorAl(), item.getIdLsEstado(), item.getIdLsEtapa(), item, item.getCodigoEntidad(), 
//				item.getIdPlanDesarrollo(), item.getIdPlanLocal());
//		return bpEbiProyInv;
		
		
		item.setIdProyInversion(null);
		item.setVersion(item.getVersion()+1);
		item.setActualizado(1L);
		item.setPestana("2,3,4,5,6,7,8,9,10,11");
		item.setNombre(item.getNombre()+"Spring Batch");
		
		return item;
	}

}
