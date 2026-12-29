package co.gov.sdp.spdd.data.dao.impl.pa;

import co.gov.sdp.spdd.data.dao.interfaces.pa.IBuzonNotificaInconsistServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.IBuzonNotificaInconsistRepo;
import co.gov.sdp.spdd.data.model.pa.BuzonNotificaInconsist;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.io.Serializable;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad BuzonNotificaInconsist
 *
 * @author Freddy Sabogal
 * @version 1.0 02/05/2022
 */
@Service
public class BuzonNotificaInconsistRepo extends OperacionesBasicasFacade<BuzonNotificaInconsist, Long>
        implements IBuzonNotificaInconsistServiceRepo, Serializable {

    @Autowired
    IBuzonNotificaInconsistRepo buzonNotificaInconsistRepo;

    @PersistenceContext
    transient EntityManager em;

    @Override
    public CrudRepository<BuzonNotificaInconsist, Long> getRepo() {
        return buzonNotificaInconsistRepo;
    }
}
