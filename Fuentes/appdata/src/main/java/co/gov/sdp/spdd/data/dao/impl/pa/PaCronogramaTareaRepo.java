package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.PaCronoTareaActSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaCronogramaTareaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaCronogramaTareaRepo;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaCronogramaTarea
 *
 * @author eleal@sumset.com
 * @version 1.0 21/10/2020
 */
@Service
public class PaCronogramaTareaRepo extends OperacionesBasicasFacade<PaCronogramaTarea, Long>
		implements IPaCronogramaTareaServiceRepo, Serializable {

	@Autowired
	IPaCronogramaTareaRepo IPaCronogramaTareaRepository;

	@Override
	public List<PaCronogramaTarea> obtenerPonderacionDeTareasPorProyectoInversion(Long idProyInversion) {
		return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasPorProyectoInversion(idProyInversion);
	}

	@Override
	public List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(Long idProyInversion) {
		return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasPorProyectoInversionSeguimiento(idProyInversion);
	}

	@Override
	public CrudRepository<PaCronogramaTarea, Long> getRepo() {
		return IPaCronogramaTareaRepository;
	}

	@Override
	public List<PaCronogramaTarea> obtenerPonderacionDeTareasPorProyectoInversionVigencia(Long idProyInversion,
			Long vigencia) {
		return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasPorProyectoInversionVigencia(idProyInversion);
	}

	@Override
	public List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(Long idProyInversion, Long vigencia) {
		return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasPorProyectoInversionVigenciaSeguimiento(idProyInversion, vigencia);
	}

	@Override
	public List<PaCronogramaTarea> obtenerPonderacionDeTareasDesagregar(Long idProyInversion, 
			Long vigencia, Long idTipoTarea, Long idLsEstadoTarea){
		return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasDesagregar(idProyInversion,
				idTipoTarea, idLsEstadoTarea);
	}

	@Override
	public List<PaCronogramaTareaSeg> obtenerPonderacionDeTareasDesagregarSeguimiento(Long idProyInversion, Long vigencia, Long idTipoTarea, Long idLsEstadoTarea) {
		return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasDesagregarSeguimiento(idProyInversion,
				idTipoTarea, idLsEstadoTarea, vigencia);
	}

	@Override
	public List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTarea(Long idPaCronogramaTarea) {
		return IPaCronogramaTareaRepository.consultarCronogramaTareaActividadPorTarea(idPaCronogramaTarea);
	}

	@Override
	public List<PaCronoTareaActSeg> consultarCronogramaTareaActividadPorTareaSeguimiento(Long idPaCronogramaTarea) {
		return IPaCronogramaTareaRepository.consultarCronogramaTareaActividadPorTareaSeguimiento(idPaCronogramaTarea);
	}

	@Override
	public List<PaCronogramaTarea> consultarTareaPorTareaPadre(Long idTareaPadre) {
		return IPaCronogramaTareaRepository.consultarTareaPorTareaPadre(idTareaPadre);
	}

	@Override
	public PaCronogramaTarea consultarCronogramaTareaPorId(Long idPaCronogramaTarea) {
		return IPaCronogramaTareaRepository.consultarCronogramaTareaPorId(idPaCronogramaTarea);
	}

	@Override
	public PaCronogramaTareaSeg consultarCronogramaTareaSegPorId(Long idPaCronogramaTarea) {
		return IPaCronogramaTareaRepository.consultarCronogramaTareaSegPorId(idPaCronogramaTarea);
	}

	@Override
	public List<PaCronogramaTarea> listarTareasDePrimerNivel(Long idProyInversion) {
		
		return IPaCronogramaTareaRepository.listarTareasDePrimerNivel(idProyInversion);
	}

	@Override
	public List<PaCronogramaTarea> obtenerPonderacionDeTareasDesagregarSinVigencia(Long idProyInversion, Long idTipoTarea, Long idLsEstadoTarea) {
		return IPaCronogramaTareaRepository.obtenerPonderacionDeTareasDesagregarSinVigencia(idProyInversion, idTipoTarea, idLsEstadoTarea);
	}
}
