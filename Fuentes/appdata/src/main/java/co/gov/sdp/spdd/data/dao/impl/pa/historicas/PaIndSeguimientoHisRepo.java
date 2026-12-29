package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaIndSeguimientoHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaIndSeguimientoHisRepo;
import co.gov.sdp.spdd.data.model.pa.historicas.PaIndSeguimientoHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaIndSeguimientoHis
 *
 * @author Freddy Sabogal
 * @version 1.0 20/01/2022
 */
@Service
public class PaIndSeguimientoHisRepo extends OperacionesBasicasFacade<PaIndSeguimientoHis, Long>
		implements IPaIndSeguimientoHisServiceRepo, Serializable {

	@Autowired
	IPaIndSeguimientoHisRepo iPaIndSeguimientoRepo;

	@Override
	public CrudRepository<PaIndSeguimientoHis, Long> getRepo() {
		return iPaIndSeguimientoRepo;
	}

	@Override
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdPaIndicadorHis(Long idPaIndicador)
			throws SpddExceptions {
		return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdPaIndicadorHis(idPaIndicador);
	}

	@Override
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMpIndicadorHis(Long idMpIndicador)
			throws SpddExceptions {
		return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdMpIndicadorHis(idMpIndicador);
	}

	@Override
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMpIndicadorFechaHis(Long idMpIndicador, String fecha) throws SpddExceptions {
		return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdMpIndicadorFechaHis(idMpIndicador, fecha);
	}

	@Override
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdMetaProductoHis(Long idMetaProducto)
			throws SpddExceptions {
		return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdMetaProductoHis(idMetaProducto);
	}

	@Override
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(Long idPaIndicador,
			Long vigencia, Long idPlanValidacionAnterior) {
		
		return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIdPaIndicadoryVigenciaHis(idPaIndicador, vigencia);
	}

	@Override
	public List<PaIndSeguimientoHis> obtenerPaIndSeguimientoPorIdIndicadorHis(Long idIndicador) {
		return iPaIndSeguimientoRepo.obtenerPaIndSeguimientoPorIdIndicadorHis(idIndicador);
	}

	@Override
	public List<PaIndSeguimientoHis> obtenerTodosPaIndSeguimientoPorIndicadorHastaVigenciaHis(Long idPaIndicador, Long vigencia) {
		return iPaIndSeguimientoRepo.obtenerTodosPaIndSeguimientoPorIndicadorHastaVigenciaHis(idPaIndicador, vigencia);
	}

	@Override
	public void eliminarPorIdYVersion(Long idSegInd, Long idPlanAperturaAnterior) {
		iPaIndSeguimientoRepo.eliminarPorIdYVersion(idSegInd, idPlanAperturaAnterior);
	}
}
