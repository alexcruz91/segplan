package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IUbiDetalleLocalidadPtRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUbiDetalleLocalidadPtRepoI;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleLocalidadPt;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad UbiDetalleLocalidadPt
 *
 * @author Alezander Chiran
 * @version 1.0 19/02/2021
 */
@Service
public class UbiDetalleLocalidadPtRepo extends OperacionesBasicasFacade<UbiDetalleLocalidadPt, Long> implements IUbiDetalleLocalidadPtRepo, Serializable  {

	private static final long serialVersionUID = 1L;
	@Autowired
	private IUbiDetalleLocalidadPtRepoI ubiDetalleLocalidadPtRepoI;

	@Override
	public CrudRepository<UbiDetalleLocalidadPt, Long> getRepo() {
		return ubiDetalleLocalidadPtRepoI;
	}

	@Override
	public void eliminarByidUbicPtTx(Long idUbicPtTx) {
		ubiDetalleLocalidadPtRepoI.eliminarByidUbicPtTx(idUbicPtTx);		
	}

	@Override
	public List<UbiDetalleLocalidadDTO> obtenerListaUbiDetalleLocalidadByidUbicPtTx(Long idUbicPtTx) {
		return ubiDetalleLocalidadPtRepoI.obtenerListaUbiDetalleLocalidadByidUbicPtTx(idUbicPtTx);
	}

	@Override
	public List<UbiDetalleLocalidadPt> obtenerListaUbiDetalleLocalidadPTByidUbicPtTx(Long idUbicPtTx) {
		return ubiDetalleLocalidadPtRepoI.obtenerListaUbiDetalleLocalidadPTByidUbicPtTx(idUbicPtTx);
	}
}
