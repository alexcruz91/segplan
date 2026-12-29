package co.gov.sdp.spdd.data.irepositorio.ip;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.HisVPddEntidadPotAnualiza;

/**
 * Interface de Entidad Pot Anualiza repo que esta relacionado que llama la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en operaciones DML
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Repository
public interface IHisVPddEntidadPotAnualizaRepo extends CrudRepository<HisVPddEntidadPotAnualiza, Long> {

}
