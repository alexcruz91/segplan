package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaCronogramaTareaActServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaCronogramaTareaActRepo;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaCronogramaTareaAct
 *
 * @author eleal@sumset.com
 * @version 1.0 26/11/2020
 */
@Service
public class PaCronogramaTareaActRepo extends OperacionesBasicasFacade<PaCronogramaTareaAct, Long> implements IPaCronogramaTareaActServiceRepo, Serializable {
	@Autowired
	IPaCronogramaTareaActRepo iPaCronogramaTareaActRepository;
	@Override
	public List<PaCronogramaTareaAct> consultarCronogramaTareaActividadPorTarea(Long idPaCronogramaTarea) {
		return iPaCronogramaTareaActRepository.consultarCronogramaTareaActividadPorTarea(idPaCronogramaTarea);
	}

	@Override
	public CrudRepository<PaCronogramaTareaAct, Long> getRepo() {
		return iPaCronogramaTareaActRepository;
	}


}
