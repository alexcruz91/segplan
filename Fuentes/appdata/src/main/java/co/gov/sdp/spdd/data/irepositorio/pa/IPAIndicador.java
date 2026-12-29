package co.gov.sdp.spdd.data.irepositorio.pa;

import org.springframework.data.repository.CrudRepository;

import co.gov.sdp.spdd.data.model.pa.PaIndicador;

/**
 * Interface que esta relacionado al Pa Indicador que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados
 * @author eleal@sumset.com
 * @version 1.0 16/10/20
 */
public interface IPAIndicador extends CrudRepository<PaIndicador, Long> {

}
