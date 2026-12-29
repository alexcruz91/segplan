package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import javax.management.openmbean.InvalidOpenTypeException;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaAfsPlanValidacionServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaAfsPlanValidacionRepo;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanValidacion;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaAfsPlanValidacion
 *
 * @author Nicolas Zuluaga
 * @version 1.0 13/11/2020
 */
@Service
public class PaAfsPlanValidacionRepo extends OperacionesBasicasFacade<PaAfsPlanValidacion, Long>
		implements IPaAfsPlanValidacionServiceRepo, Serializable {

	@Autowired
	IPaAfsPlanValidacionRepo iPaAfsPlanValidacionRepository;

	@Override
	public CrudRepository<PaAfsPlanValidacion, Long> getRepo() {

		return iPaAfsPlanValidacionRepository;
	}

	@Override
	public PaAfsPlanValidacion obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion,
			String codigoEntidad) {

		return iPaAfsPlanValidacionRepository.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacion(idPlanificacion,
				codigoEntidad);
	}

	@Override
	public List<PaAfsPlanValidacion> obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(Long idPlanificacion, String codigoEntidad) {
		return iPaAfsPlanValidacionRepository.obtenerVersionPaAfsValidacionPorCodigoEntidadYIdPlanificacion(idPlanificacion,
				codigoEntidad);
	}

	@Override
	public List<PaAfsPlanValidacion> obtenerPorIdPlanificacion(Long idPlanificacion) {
		return iPaAfsPlanValidacionRepository.obtenerPorIdPlanificacion(idPlanificacion);
	}

	@Override
	public List<PaAfsPlanValidacion> obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions {
		return iPaAfsPlanValidacionRepository.obtenerPorIdTemaIdPlanificacion(idTema, idPlanificacion);
	}

	@Override
	public PaAfsPlanValidacion obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
			Long idPlanificacion, String codigoEntidad) throws SpddExceptions {
		return iPaAfsPlanValidacionRepository.obtenerPaAfsValidacionPorCodigoEntidadYIdPlanificacionConInformacionPA(
				idPlanificacion, codigoEntidad);
	}
}
