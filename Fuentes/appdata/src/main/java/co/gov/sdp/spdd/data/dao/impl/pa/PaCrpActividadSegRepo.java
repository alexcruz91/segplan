package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaCrpActividadSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaCrpActividadSegRepo;
import co.gov.sdp.spdd.data.model.pa.PaCrpActividadSeg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaCrpActividadSeg
 *
 * @author eleal@sumset.com
 * @version 1.0 04/09/2020
 */
@Service
public class PaCrpActividadSegRepo extends OperacionesBasicasFacade<PaCrpActividadSeg, Long>
		implements IPaCrpActividadSegServiceRepo, Serializable {

	@Autowired
	IPaCrpActividadSegRepo paCrpActividadSegRepo;

	@Override
	public CrudRepository<PaCrpActividadSeg, Long> getRepo() {
		return paCrpActividadSegRepo;
	}

	@Override
	public List<PaCrpActividadSeg> obtenerTodosPorIdPaCrpActividadSeg(Long idPaActividad) throws SpddExceptions {
		return paCrpActividadSegRepo.obtenerTodosPorIdPaCrpActividadSeg(idPaActividad);
	}

	@Override
	public PaCrpActividadSeg obtenerTodosPorIdPaCrpActividadIdCrp(Long idPaActividad, Long idCrp) throws SpddExceptions {
		return paCrpActividadSegRepo.obtenerTodosPorIdPaCrpActividIdCrp(idPaActividad, idCrp);
	}

}
