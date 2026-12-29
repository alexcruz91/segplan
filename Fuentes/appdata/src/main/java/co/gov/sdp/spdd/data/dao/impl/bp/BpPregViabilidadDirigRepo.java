package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpPregViabilidadDirigServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpPregViabilidadDirigRepo;
import co.gov.sdp.spdd.data.model.bp.BpPregViabilidadDirig;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Preguntas Viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 01/08/2020
 */
@Service
public class BpPregViabilidadDirigRepo extends OperacionesBasicasFacade<BpPregViabilidadDirig, Long> implements IBpPregViabilidadDirigServiceRepo,Serializable {

	@Autowired
	IBpPregViabilidadDirigRepo bpPregViabilidadDirigRepo;
	
	@Override
	public CrudRepository<BpPregViabilidadDirig, Long> getRepo() {
		return bpPregViabilidadDirigRepo;
	}

	@Override
	public BpPregViabilidadDirig obtenerPorPreguntaYIdLsDirigido(String pregunta, Long idLsDirigido) {
		return bpPregViabilidadDirigRepo.obtenerPorPreguntaYIdLsDirigido(pregunta, idLsDirigido);
	}

	@Override
	public BpPregViabilidadDirig obtenerPoridPreguntaYIdLsDirigido(Long idPreguntaViab, Long idLsDirigido) {
		return bpPregViabilidadDirigRepo.obtenerPoridPreguntaYIdLsDirigido(idPreguntaViab, idLsDirigido);
	}

	@Override
	public List<BpPregViabilidadDirig> obtenerTodosPoridPregunta(Long idPreguntaViab) {
		return bpPregViabilidadDirigRepo.obtenerTodosPoridPregunta(idPreguntaViab);
	}

	@Override
	public List<BpPregViabilidadDirig> obtenerTodosPorIdLsDirigido(Long idLsDirigido) {
		return bpPregViabilidadDirigRepo.obtenerTodosPorIdLsDirigido(idLsDirigido);
	}

	@Override
	public void eliminarTodosPorIdPregunta(Long idPreguntaViab) {
		List<BpPregViabilidadDirig> lista = bpPregViabilidadDirigRepo.obtenerTodosPoridPregunta(idPreguntaViab);
		
		if (lista != null && !lista.isEmpty())
		{
			bpPregViabilidadDirigRepo.deleteAll(lista);
		}
		
	}

}
