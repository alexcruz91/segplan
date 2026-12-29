package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaAfsPlanAperturaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaAfsPlanAperturaRepo;
import co.gov.sdp.spdd.data.model.pa.PaAfsPlanApertura;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad PaAfsPlanApertura
 *
 * @author Nicolas Zuluaga
 * @version 1.0 15/10/2020
 */
@Service
public class PaAfsPlanAperturaRepo extends OperacionesBasicasFacade<PaAfsPlanApertura, Long>
		implements IPaAfsPlanAperturaServiceRepo, Serializable {

	@Autowired
	IPaAfsPlanAperturaRepo IPaAfsPlanAperturaRepository;
	
	@Override
	public CrudRepository<PaAfsPlanApertura, Long> getRepo() {
	
		return IPaAfsPlanAperturaRepository;
	}

	@Override
	public PaAfsPlanApertura obtenerPorVigencia(Long vigencia, Long idPlanificacion) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<PaAfsPlanApertura> obtenerPorPlanificacion(Long idPlanificacion) throws SpddExceptions {		
		return IPaAfsPlanAperturaRepository.obtenerPorPlanificacion(idPlanificacion);
	}
	
	
	@Override
	public PaAfsPlanApertura obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad, Long idPlanificacion) throws SpddExceptions{
		return IPaAfsPlanAperturaRepository.obtenerPorCodigoEntidadYPlanificacion(codigoEntidad, idPlanificacion);
	}

	@Override
	public List<PaAfsPlanApertura> obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(String codigoEntidad, Long idPlanificacion) throws SpddExceptions {
		return IPaAfsPlanAperturaRepository.obtenerVersionPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(codigoEntidad, idPlanificacion);
	}

	@Override
	public List<PaAfsPlanApertura> obtenerPorEntidad(String codigoEntidad) throws SpddExceptions {
		return IPaAfsPlanAperturaRepository.obtenerPorEntidad(codigoEntidad);
	}

	@Override
	public List<PaAfsPlanApertura> obtenerPorIdTemaIdPlanificacion(Long idTema, Long idPlanificacion) throws SpddExceptions{
		return IPaAfsPlanAperturaRepository.obtenerPorIdTemaIdPlanificacion(idTema, idPlanificacion);
	}

	@Override
	public List<PaAfsPlanApertura> obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(
			String codigoEntidad, String reglaProceso, Long anio) throws SpddExceptions {
		return IPaAfsPlanAperturaRepository.obtenerPaAfsPlanAperturaVigentePorCodigoEntidadVigenciaYProceso(
				codigoEntidad, reglaProceso, anio);
	}
}
