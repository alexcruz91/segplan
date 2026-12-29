package co.gov.sdp.spdd.data.irepositorio.pa;

import java.io.Serializable;
import java.util.List;

import javax.transaction.Transactional;

import co.gov.sdp.spdd.data.model.pa.BuzonNotificaInconsist;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.pa.PaInconsistencia;

/**
 * Interface repo que esta relacionado al Buzon Notifica Inconsist que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author Freddy Sabogal
 * @version 1.0 02/05/22
 */
@Transactional
@Repository
public interface IBuzonNotificaInconsistRepo extends PagingAndSortingRepository<BuzonNotificaInconsist, Long>, Serializable {

}
