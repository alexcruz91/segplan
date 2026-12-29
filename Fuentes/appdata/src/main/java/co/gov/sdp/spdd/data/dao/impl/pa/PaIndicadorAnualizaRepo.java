package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorAnualizaSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IpaIndicadorAnualizaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaIndicadorAnualizaRepo;
import co.gov.sdp.spdd.data.model.pa.PaIndicadorAnualiza;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaIndicadorAnualiza
 *
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/2020
 */
@Service
public class PaIndicadorAnualizaRepo extends OperacionesBasicasFacade<PaIndicadorAnualiza, Long>
		implements IpaIndicadorAnualizaServiceRepo, Serializable {

	@Autowired
	IPaIndicadorAnualizaRepo iPaIndicadorAnualizaRepo;

	@Override
	public CrudRepository<PaIndicadorAnualiza, Long> getRepo() {
		return iPaIndicadorAnualizaRepo;
	}

	@Override
	public List<PaIndicadorAnualiza> obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador)
			throws SpddExceptions {
		return iPaIndicadorAnualizaRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
	}

	@Override
	public List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(Long idPaIndicador) throws SpddExceptions {
		return iPaIndicadorAnualizaRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(idPaIndicador);
	}

	@Override
	public PaIndicadorAnualiza obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
		return iPaIndicadorAnualizaRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(idPaIndicador, vigencia);
	}

	@Override
	public List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
		return iPaIndicadorAnualizaRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaList(idPaIndicador);
	}

	@Override
	public List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicadorYVersion(Long idPaIndicador, Long version) throws SpddExceptions {
		return iPaIndicadorAnualizaRepo.obtenerPaIndSeguimientoPorIdIndicadorYVersion(idPaIndicador, version);
	}
}
