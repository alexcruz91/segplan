package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IUbiDetalleLocalidadPgRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUbiDetalleLocalidadPgRepoI;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleLocalidadPg;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad UbiDetalleLocalidadPg
 *
 * @author Alezander Chiran
 * @version 1.0 19/02/2021
 */
@Service
public class UbiDetalleLocalidadPgRepo extends OperacionesBasicasFacade<UbiDetalleLocalidadPg, Long> implements IUbiDetalleLocalidadPgRepo, Serializable  {

	private static final long serialVersionUID = 1L;
	@Autowired
	private IUbiDetalleLocalidadPgRepoI ubiDetalleLocalidadPgRepoI;

	@Override
	public CrudRepository<UbiDetalleLocalidadPg, Long> getRepo() {
		// TODO Auto-generated method stub
		return ubiDetalleLocalidadPgRepoI;
	}

	@Override
	public void eliminarByidUbicPgTx(Long idUbicPgTx) {
		ubiDetalleLocalidadPgRepoI.eliminarByidUbicPgTx(idUbicPgTx);
		
	}

	@Override
	public List<UbiDetalleLocalidadDTO> obtenerListaUbiDetalleLocalidadByIdUbicPgTx(Long idUbicPgTx) {
		return ubiDetalleLocalidadPgRepoI.obtenerListaUbiDetalleLocalidadByIdUbicPgTx(idUbicPgTx);
	}

	@Override
	public List<UbiDetalleLocalidadPg> obtenerListaUbiDetalleLocalidadPGByIdUbicPgTx(Long idUbicPgTx) {
		return ubiDetalleLocalidadPgRepoI.obtenerListaUbiDetalleLocalidadPGByIdUbicPgTx(idUbicPgTx);
	}
}
