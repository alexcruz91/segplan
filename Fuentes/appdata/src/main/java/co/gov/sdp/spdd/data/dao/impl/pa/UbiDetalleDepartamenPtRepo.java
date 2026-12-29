package co.gov.sdp.spdd.data.dao.impl.pa;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO;
import co.gov.sdp.spdd.data.dao.interfaces.pa.IUbiDetalleDepartamenPtRepo;
import co.gov.sdp.spdd.data.irepositorio.afs.IUbiDetalleDepartamenPtRepoI;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPt;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad UbiDetalleDepartamenPt
 *
 * @author Alexander Chiran
 * @version 1.0 19/02/2021
 */
@Service
public class UbiDetalleDepartamenPtRepo extends OperacionesBasicasFacade<UbiDetalleDepartamenPt, Long> implements IUbiDetalleDepartamenPtRepo, Serializable  {

	private static final long serialVersionUID = 1L;
	@Autowired
	private IUbiDetalleDepartamenPtRepoI ubiDetalleDepartamenPtRepoI;
	
	@Override
	public CrudRepository<UbiDetalleDepartamenPt, Long> getRepo() {
		// TODO Auto-generated method stub
		return ubiDetalleDepartamenPtRepoI;
	}

	@Override
	public void eliminarByidUbicPtTx(Long idUbicPtTx) {
		ubiDetalleDepartamenPtRepoI.eliminarByidUbicPtTx(idUbicPtTx);
		
	}

	@Override
	public List<UbiDetalleDepartamenDTO> obtenerListaUbiDetalleDepartamentoByidUbicPtTx(Long idUbicPtTx) {
		return ubiDetalleDepartamenPtRepoI.obtenerListaUbiDetalleDepartamentoByidUbicPtTx(idUbicPtTx);
	}

	@Override
	public List<UbiDetalleDepartamenPt> obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(Long idUbicPtTx) {
		return ubiDetalleDepartamenPtRepoI.obtenerListaUbiDetalleDepartamentoByIdUbicPtTx(idUbicPtTx);
	}
}
