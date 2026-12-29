package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IUbiDetalleDepartamenPgRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUbiDetalleDepartamenPgRepoI;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad UbiDetalleDepartamenPg
 *
 * @author Alezander Chiran
 * @version 1.0 19/02/2021
 */
@Service
public class UbiDetalleDepartamenPgRepo extends OperacionesBasicasFacade<UbiDetalleDepartamenPg, Long> implements IUbiDetalleDepartamenPgRepo, Serializable {

	@Autowired
	private IUbiDetalleDepartamenPgRepoI ubiDetalleDepartamenPgRepoI;

	private static final long serialVersionUID = 1L;

	@Override
	public CrudRepository<UbiDetalleDepartamenPg, Long> getRepo() {
		return ubiDetalleDepartamenPgRepoI;
	}

	@Override
	public void eliminarByidUbicPgTx(Long idUbicPgTx) {
		ubiDetalleDepartamenPgRepoI.eliminarByidUbicPgTx(idUbicPgTx);		
	}

	@Override
	public List<UbiDetalleDepartamenDTO> obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(Long idUbicPgTx) {
		return ubiDetalleDepartamenPgRepoI.obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(idUbicPgTx);
	}

	@Override
	public List<UbiDetalleDepartamenPg> obtenerListaUbiDetalleDepartamentoPGByIdUbicPgTx(Long idUbicPgTx) {
		return ubiDetalleDepartamenPgRepoI.obtenerListaUbiDetalleDepartamentoPGByIdUbicPgTx(idUbicPgTx);
	}

	@Override
	public List<Object[]> obtenerUbiDetalleDepartamentos() {
		return ubiDetalleDepartamenPgRepoI.obtenerUbiDetalleDepartamentos();
	}

	@Override
	public List<Object[]> obtenerUbiDetalleCiudades(String codDepartamento) {
		return ubiDetalleDepartamenPgRepoI.obtenerUbiDetalleCiudades(codDepartamento);
	}

}
