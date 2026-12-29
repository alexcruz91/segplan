package co.gov.sdp.spdd.data.irepositorio.afs;

import java.io.Serializable;

import javax.transaction.Transactional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.afs.ArchivoProcesado;

/**
 * Interface de repo que esta relacionado a Archivo Procesado que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Raul Londono Murillo
 * @version 1.0 27/11/19
 */
@Transactional
@Repository
public interface IArchivoProcesadoRepo extends CrudRepository<ArchivoProcesado, Long>, Serializable {

}
