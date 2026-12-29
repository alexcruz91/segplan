package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaCronogramaTareaSegServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaCronogramaTareaSegRepo;
import co.gov.sdp.spdd.data.model.pa.PaCronoTareaActSeg;
import co.gov.sdp.spdd.data.model.pa.seguimiento.PaCronogramaTareaSeg;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IPaCronogramaTareaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IPaCronogramaTareaRepo;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTarea;
import co.gov.sdp.spdd.data.model.pa.PaCronogramaTareaAct;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad  PaCronogramaTarea
 *
 * @author Freddy Sabogal
 * @version 1.0 05/11/2021
 */
@Service
public class PaCronogramaTareaSegRepo extends OperacionesBasicasFacade<PaCronogramaTareaSeg, Long>
		implements IPaCronogramaTareaSegServiceRepo, Serializable {

	@Autowired
	IPaCronogramaTareaSegRepo iPaCronogramaTareaSegRepo;

	@Override
	public CrudRepository<PaCronogramaTareaSeg, Long> getRepo() {
		return iPaCronogramaTareaSegRepo;
	}

	@Override
	public Long obtenerMaxVersionPorIdTarea(Long idTarea) {
		return iPaCronogramaTareaSegRepo.obtenerMaxVersionPorIdTarea(idTarea);
	}

	@Override
	public Long obtenerMaxVersionCronogramaPorIdCronograma(Long idPaCronograma) {
		return iPaCronogramaTareaSegRepo.obtenerMaxVersionCronogramaPorIdCronograma(idPaCronograma);
	}
}
