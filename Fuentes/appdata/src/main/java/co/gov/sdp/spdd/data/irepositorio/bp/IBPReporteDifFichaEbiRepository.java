package co.gov.sdp.spdd.data.irepositorio.bp;

import javax.transaction.Transactional;

import org.springframework.stereotype.Repository;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Bp Reporte Dif Ficha Ebi de la BD
 * @author Alexander Chiran
 * @version 1.0 08/05/21
 */
@Transactional
@Repository
public interface IBPReporteDifFichaEbiRepository {

}
