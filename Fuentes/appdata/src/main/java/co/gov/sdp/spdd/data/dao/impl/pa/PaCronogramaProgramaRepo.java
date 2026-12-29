package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaProgramSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaCronogramaProgramaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaCronogramaProgramaRepo;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaPrograma;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaCronogramaPrograma
 *
 * @author eleal@sumset.com
 * @version 1.0 06/12/2020
 */
@Service
public class PaCronogramaProgramaRepo extends OperacionesBasicasFacade<PaCronogramaPrograma, Long> implements IPaCronogramaProgramaServiceRepo, Serializable {

	@Autowired
	IPaCronogramaProgramaRepo paCronogramaProgramaRepository;
	
	@Override
	public CrudRepository<PaCronogramaPrograma, Long> getRepo() {
		return paCronogramaProgramaRepository;
	}
	
	@Override
	public List<PaCronogramaPrograma> obtenerTodosPorIdTarea(Long idTarea) {
		return paCronogramaProgramaRepository.obtenerTodosPorIdTarea(idTarea);
	}

	@Override
	public List<PaCronogramaPrograma> obtenerTodosPorIdTareaYVigencia(Long idTarea, Long vigencia) {
		return paCronogramaProgramaRepository.obtenerTodosPorIdTareaYVigencia(idTarea, vigencia);
	}

	@Override
	public List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigencia(Long idTarea, Long vigencia) {
		return paCronogramaProgramaRepository.obtenerTodosSegPorIdTareaYVigencia(idTarea, vigencia);
	}

	@Override
	public PaCronogramaPrograma obtenerPorIdTareaYVigenciaYMes(Long idTarea, Long vigencia, Long mes) {
		return paCronogramaProgramaRepository.obtenerPorIdTareaYVigenciaYMes(idTarea, vigencia, mes);
	}

	@Override
	public List<PaCronogramaProgramSeg> obtenerTodosSegPorIdTareaYVigenciaPosterior(Long idTarea, Long vigencia) {
		return paCronogramaProgramaRepository.obtenerTodosSegPorIdTareaYVigenciaPosterior(idTarea, vigencia);
	}

	@Override
	public Long obtenerCantidadProgramacionesPorTarea(Long idTarea) {
		return paCronogramaProgramaRepository.obtenerCantidadProgramacionesPorTarea(idTarea);
	}
}
