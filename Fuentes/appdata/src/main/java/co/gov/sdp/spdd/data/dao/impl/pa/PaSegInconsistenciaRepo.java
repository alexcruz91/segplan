package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IBuzonNotificaInconsistServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaSegInconsistenciaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IBuzonNotificaInconsistRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaSegInconsistenciaRepo;
import co.gov.sdp.spdd.data.model.pa.BuzonNotificaInconsist;
import co.gov.sdp.spdd.data.model.pa.PaSegInconsistencia;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BuzonNotificaInconsist
 * 
 * @author Freddy Sabogal
 * @version 1.0 29/04/2022
 *
 */
@Service
public class PaSegInconsistenciaRepo extends OperacionesBasicasFacade<PaSegInconsistencia, Long>
		implements IPaSegInconsistenciaServiceRepo, Serializable {

	@Autowired
	IPaSegInconsistenciaRepo iPaSegInconsistenciaRepo;

	@PersistenceContext
	transient EntityManager em;

	@Override
	public CrudRepository<PaSegInconsistencia, Long> getRepo() {
		return iPaSegInconsistenciaRepo;
	}

	@Override
	public List<Long> consultarInconsistenciasSegAActualizar(String modulo, String subModulo, Long tipo, Long bloqueante, Long consecutivo, String descripcion, Long vigencia, String codigoEntidad, Long estadoActiva) {
		return iPaSegInconsistenciaRepo.consultarInconsistenciasSegAActualizar(modulo, subModulo, tipo, bloqueante, consecutivo, descripcion, vigencia, codigoEntidad, estadoActiva);
	}
}
