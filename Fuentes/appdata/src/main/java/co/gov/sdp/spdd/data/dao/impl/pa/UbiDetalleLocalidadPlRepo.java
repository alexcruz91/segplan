package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleLocalidadDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IUbiDetalleLocalidadPlRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUbiDetalleLocalidadPlRepoI;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleLocalidadPl;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad UbiDetalleLocalidadPl
 *
 * @author Alezander Chiran
 * @version 1.0 19/02/2021
 */
@Service
public class UbiDetalleLocalidadPlRepo extends OperacionesBasicasFacade<UbiDetalleLocalidadPl, Long> implements  IUbiDetalleLocalidadPlRepo, Serializable{

	private static final long serialVersionUID = 1L;
	@Autowired
	private IUbiDetalleLocalidadPlRepoI ubiDetalleLocalidadPlRepoI;
	
	@Override
	public CrudRepository<UbiDetalleLocalidadPl, Long> getRepo() {
		return ubiDetalleLocalidadPlRepoI;
	}

	@Override
	public void eliminarByidUbicPlTx(Long idUbicPlTx) {
		ubiDetalleLocalidadPlRepoI.eliminarByidUbicPlTx(idUbicPlTx);
		
	}

	@Override
	public List<UbiDetalleLocalidadDTO> obtenerListaUbiDetalleLocalidadByidUbicPlTx(Long idUbicPlTx) {		
		return ubiDetalleLocalidadPlRepoI.obtenerListaUbiDetalleLocalidadByidUbicPlTx(idUbicPlTx);
	}

	@Override
	public List<UbiDetalleLocalidadPl> obtenerListaUbiDetalleLocalidadPLByidUbicPlTx(Long idUbicPlTx) {
		return ubiDetalleLocalidadPlRepoI.obtenerListaUbiDetalleLocalidadPLByidUbicPlTx(idUbicPlTx);
	}
}
