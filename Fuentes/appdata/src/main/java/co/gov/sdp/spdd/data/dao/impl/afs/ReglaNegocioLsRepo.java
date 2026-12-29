package co.gov.sdp.spdd.data.dao.impl.afs;

import java.io.Serializable;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.afs.IReglaNegocioLsServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IReglaNegocioLsRepo;
import co.gov.sdp.spdd.data.model.afs.ReglaNegocioLs;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene los metodos y servicios de repositorio para
 * la Regla de Negocio Ls
 *
 * @author Nicolas Zuluaga
 * @version 1.0 09/09/2020
 */
@Transactional
@Service
public class ReglaNegocioLsRepo extends OperacionesBasicasFacade<ReglaNegocioLs, String> implements IReglaNegocioLsServiceRepo, Serializable {

	@Autowired
	IReglaNegocioLsRepo reglaNegocioLsRepository;
	
	@Override
	public CrudRepository<ReglaNegocioLs, String> getRepo() {
		return reglaNegocioLsRepository;
	}
	
	@Override
	public ReglaNegocioLs obtenerPorLlave(String llave) {
		return reglaNegocioLsRepository.obtenerPorLlave(llave);
	}

	@Override
	public ReglaNegocioLs obtenerPorValor(Long valor) {
		return reglaNegocioLsRepository.obtenerPorValor(valor);
	}

	

}
