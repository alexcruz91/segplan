package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IUbiDetalleDepartamenPlRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUbiDetalleDepartamenPlRepoI;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPl;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad UbiDetalleDepartamenPl
 *
 * @author Alezander Chiran
 * @version 1.0 19/02/2021
 */
@Service
public class UbiDetalleDepartamenPlRepo extends OperacionesBasicasFacade<UbiDetalleDepartamenPl, Long>  implements IUbiDetalleDepartamenPlRepo, Serializable {

	private static final long serialVersionUID = 1L;
	
	@Autowired
	private IUbiDetalleDepartamenPlRepoI ubiDetalleDepartamenPgRepo;
	
	@Override
	public CrudRepository<UbiDetalleDepartamenPl, Long> getRepo() {
		// TODO Auto-generated method stub
		return ubiDetalleDepartamenPgRepo;
	}

	@Override
	public void eliminarByidUbicPlTx(Long idUbicPlTx) {
		ubiDetalleDepartamenPgRepo.eliminarByidUbicPlTx(idUbicPlTx);		
	}

	@Override
	public List<UbiDetalleDepartamenDTO> obtenerListaUbiDetalleDepartamentoByidUbicPlTx(Long idUbicPlTx) {
		return ubiDetalleDepartamenPgRepo.obtenerListaUbiDetalleDepartamentoByidUbicPlTx(idUbicPlTx);
	}

	@Override
	public List<UbiDetalleDepartamenPl> obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(Long idUbicPlTx) {
		return ubiDetalleDepartamenPgRepo.obtenerListaUbiDetalleDepartamentoByIdUbicPlTx(idUbicPlTx);
	}
}
