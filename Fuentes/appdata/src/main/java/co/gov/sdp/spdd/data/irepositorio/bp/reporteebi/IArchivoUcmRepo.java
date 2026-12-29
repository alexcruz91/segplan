package co.gov.sdp.spdd.data.irepositorio.bp.reporteebi;

import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Interface de repo que esta relacionado a Archivo Ucm que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Alexander Chiran
 * @version 1.0 16/05/21
 */
@Repository
public interface IArchivoUcmRepo extends CrudRepository<ArchivoUcm, Long> {

	/**
	 * Metodo que permite consultar archivos UCM a enviar
	 * @param estadosEnvio Lista String que indica los estados del archivo Ucm
	 * @return una lista de tipo ArchivoUcm
	 */
	@Query("select a from ArchivoUcm a where a.estadoEnvio IN(:estadosEnvio)")
	Optional<List<ArchivoUcm>> consultarArchivoUcmFichaEbi(@Param("estadosEnvio") List<String> estadosEnvio);
        /**
	 * Metodo que permite consultar archivos UCM
	 * @param idProyectoInversion Long que indica identificador unico del proyecto de inversion
	 * @return una lista de tipo ArchivoUcm
	 */
        @Query("select a from ArchivoUcm a where a.idProyInversion = :idProyectoInversion")
	List<ArchivoUcm> consultarArchivoUcmFichaEbiPorIdProy(@Param("idProyectoInversion")long idProyectoInversion);

}
