package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IpaIndicadorAnualizaSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaIndicadorAnualizaSegRepo;
import co.gov.sdp.spdd.data.model.pa.PaIndSeguimiento;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaIndicadorAnualizaSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaIndicadorAnualizaSeg
 *
 * @author Freddy Sabogal
 * @version 1.0 18/03/2022
 */
@Service
public class PaIndicadorAnualizaSegRepo extends OperacionesBasicasFacade<PaIndicadorAnualizaSeg, Long>
		implements IpaIndicadorAnualizaSegServiceRepo, Serializable {

	@Autowired
	IPaIndicadorAnualizaSegRepo iPaIndicadorAnualizaSegRepo;

	@Override
	public CrudRepository<PaIndicadorAnualizaSeg, Long> getRepo() {
		return iPaIndicadorAnualizaSegRepo;
	}

	@Override
	public List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(Long idPaIndicador)
			throws SpddExceptions {
		return iPaIndicadorAnualizaSegRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(idPaIndicador);
	}

	@Override
	public List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(Long idPaIndicador) throws SpddExceptions {
		return iPaIndicadorAnualizaSegRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimiento(idPaIndicador);
	}

	@Override
	public PaIndicadorAnualizaSeg obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
		return iPaIndicadorAnualizaSegRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigencia(idPaIndicador, vigencia);
	}

	@Override
	public List<PaIndicadorAnualizaSeg> obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorSeguimientoYVigencia(Long idPaIndicador, Long vigencia) throws SpddExceptions {
		return iPaIndicadorAnualizaSegRepo.obtenerTodosPaIndicadorAnualizaPorIdPaIndicadorYVigenciaList(idPaIndicador, vigencia);
	}

	@Override
	public List<PaIndSeguimiento> obtenerPaIndSeguimientoPorIdIndicadorYFechaReporte(Long idPaIndicador, String fechaReporte) throws SpddExceptions {
		return iPaIndicadorAnualizaSegRepo.obtenerPaIndSeguimientoPorIdIndicadorYFechaReporte(idPaIndicador, fechaReporte);
	}

	@Override
	public void eliminarPorIdYVersion(Long idAnualizaInd, Long version) throws SpddExceptions {
		iPaIndicadorAnualizaSegRepo.eliminarPorIdYVersion(idAnualizaInd, version);
	}

	@Override
	public PaIndicadorAnualizaSeg obtenerTodosPaIndicadorAnualizaPorId(Long idAnualizaInd) throws SpddExceptions {
		return iPaIndicadorAnualizaSegRepo.obtenerTodosPaIndicadorAnualizaPorId(idAnualizaInd);
	}
}
