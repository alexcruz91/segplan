package co.gov.sdp.spdd.data.batch.fichaebibatch.item;

import org.springframework.batch.item.ItemProcessor;

import co.gov.sdp.spdd.data.model.bp.BpEbiProyInv;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;

/**
 * Clase que contiene los metodos y servicios para la getion de procesos
 * en el modulo de Bp Ebi Proyecto Inversion Item
 *
 * @author eleal@sumset.com
 * @version 1.0 19/08/2020
 */
public class BpEbiProyInvItemProcessor implements ItemProcessor<BpProyectoInversion, BpEbiProyInv> {

    @Override
    public BpEbiProyInv process(BpProyectoInversion item) throws Exception {

//		BpEbiProyInv bpEbiProyInv = new BpEbiProyInv(null, item.getCodigo(), item.getNombre(), item.getCodigoBpin(),
//				item.getNombreBpin(), item.getNombrePoai(), item.getAntecedente(), item.getSituacion(), 
//				item.getDescripcionUniverso(), item.getCuantificacion(), item.getDescripcion(), item.getObjetivo(), 
//				item.getObservacion(), item.getNombreGerente(), item.getCorreo(), item.getTelefono(), item.getCargo(), 
//				item.getArea(), item.getFechaResponsable(), item.getObseracionReg(), item.getVersion(), item.getAporteCiudadano(),
//				item.getBloqueo(), item.getFechaEstado(), item.getFechaVersion(), item.getIdArchUcm(), item.getPeso(), item.getEnfoqueGenero(), 
//				item.getVigenciasFuturas(), item.getActualizado(), item.getPestana(), item.getUsuarioInscripcion(), item.getIdLsUnidad(), 
//				item.getIdLsSectorAl(), item.getIdLsEstado(), item.getIdLsEtapa(), item.getIdProyInversion(), item.getCodigoEntidad(), 
//				item.getIdPlanDesarrollo(), item.getIdPlanLocal());
        return null;
    }

}
