package co.gov.sdp.spdd.data.dao.impl.ip;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.ip.IPddTechoHaciendaServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddTechoHaciendaRepo;
import co.gov.sdp.spdd.data.model.ip.PddTechoHacienda;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * del repositorio de la entidad Pdd Techo Hacienda
 *
 * @author eleal@sumset.com
 * @version 1.0 05/07/2020
 */
@Service
public class PddTechoHaciendaRepo extends OperacionesBasicasFacade<PddTechoHacienda, Long>
        implements IPddTechoHaciendaServiceRepo, Serializable {

    @Autowired
    IPddTechoHaciendaRepo PddTechoHaciendaRepo;

    @Override
    public CrudRepository<PddTechoHacienda, Long> getRepo() {
        return PddTechoHaciendaRepo;
    }

    @Override
    public List<PddTechoHacienda> obtenerTechoHaciendaPorPD(Long idPlanDesarrollo) throws SpddExceptions {
        return PddTechoHaciendaRepo.obtenerTechoHaciendaPorPD(idPlanDesarrollo);
    }

    @Override
    public PddTechoHacienda validarTechoHaciendaPorPddEntidadYVigencia(Long idPlanDesarrollo, String codigoEntidad,
                                                                       String vigencia) throws SpddExceptions {
        return PddTechoHaciendaRepo.validarTechoHaciendaPorPddEntidadYVigencia(idPlanDesarrollo, codigoEntidad,
                vigencia);
    }

    @Override
    public List<PddTechoHacienda> validarAsociacionesTechoHacienda(Long idPlanDesarrollo) throws SpddExceptions {
        return PddTechoHaciendaRepo.validarAsociacionesTechoHacienda(idPlanDesarrollo);
    }

}
