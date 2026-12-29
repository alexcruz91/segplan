package co.gov.sdp.spdd.data.irepositorio.bp.reporteebi;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoSDH;

/**
 * Interface de repo que esta relacionado a Archivo Sdh que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 25/05/21
 */
@Repository
public interface IArchivoSdhRepo  extends CrudRepository<ArchivoSDH, Long> {

}
