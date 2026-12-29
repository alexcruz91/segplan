package co.gov.sdp.spdd.data.irepositorio.bp;

import javax.transaction.Transactional;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.view.VistaBpProyectoInversion;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Vista Bp Proyecto Inversion de la BD
 * @author Bryan Munoz
 * @version 1.0 20/04/2020
 */
@Transactional
@Repository
public interface IVistaBpProyectoInversionRepo extends CrudRepository<VistaBpProyectoInversion, Long> {

}
