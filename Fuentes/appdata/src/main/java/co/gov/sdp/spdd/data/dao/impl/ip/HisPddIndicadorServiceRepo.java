package co.gov.sdp.spdd.data.dao.impl.ip;

import co.gov.sdp.spdd.data.dao.interfaces.ip.IHisPddIndicadorServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IHisPddIndicadorRepo;
import co.gov.sdp.spdd.data.model.ip.HisPddIndicador;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.io.Serializable;

/**
 * Clase que contiene la implementacion de los metodos a partir de la inyeccion
 * de Repository de la entidad HisPddIndicador
 *
 * @author Laura Ceballos
 * @version 1.0 14/02/2023
 */
@Service
public class HisPddIndicadorServiceRepo extends OperacionesBasicasFacade<HisPddIndicador, Long> implements IHisPddIndicadorServiceRepo, Serializable {

    private static final long serialVersionUID = 1L;

    @Autowired
    private transient IHisPddIndicadorRepo iHisPddIndicadorRepo;

    @Override
    public void actualizarPonderacionHisPddIndicador(Long idIndicador, Float ponderacion, String anioVigente) {
        iHisPddIndicadorRepo.actualizarPonderacionHisPddIndicador(idIndicador, ponderacion, anioVigente);
    }

    @Override
    public void eliminarRegistrosHistoricos(long idMetaProdInd) {
        iHisPddIndicadorRepo.eliminarRegistrosHistoricos(idMetaProdInd);
    }

    @Override
    public void agregarRegistrosHistoricosIndicadorMetaProducto(Long idMetaProdInd, Float ponderacion) {
        iHisPddIndicadorRepo.agregarRegistrosHistoricosIndicadorMetaProducto(idMetaProdInd, ponderacion);
    }

    @Override
    public CrudRepository<HisPddIndicador, Long> getRepo() {
        return iHisPddIndicadorRepo;
    }
}
