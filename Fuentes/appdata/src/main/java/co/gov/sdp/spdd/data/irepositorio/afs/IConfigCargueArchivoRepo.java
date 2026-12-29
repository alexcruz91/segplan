package co.gov.sdp.spdd.data.irepositorio.afs;

import co.gov.sdp.spdd.data.model.afs.ConfigCargueArchivo;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.io.Serializable;

/**
 * Interface de repo que esta relacionado a Config Cargue Archivo que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 *
 * @author Alexander Leal
 * @version 1.0 18/02/20
 */
@Transactional
@Repository
public interface IConfigCargueArchivoRepo extends CrudRepository<ConfigCargueArchivo, Long>, Serializable {

    /**
     * Metodo que permite obtener archivoprocesado con el idArchivo
     *
     * @param id Long que representa el id del archivo procesado
     * @return un objeto de tipo ConfigCargueArchivo con la informacion correspondiente
     */
    @Query("SELECT cca FROM ConfigCargueArchivo cca JOIN ArchivoProcesado ap ON cca.idConfigCargue = ap.idConfigCargue WHERE ap.idArchivo = :id")
    public ConfigCargueArchivo obtenerConfigCargueArchivo(@Param("id") Long id);

    /**
     * Metodo que permite obtener archivoprocesado con el idLsModulo y idLsTema
     *
     * @param idLsModulo Long que representa el idArgumento del archivo procesado
     * @param idLsTema   ID tema a filtrar
     * @return un objeto de tipo ConfigCargueArchivo con la informacion correspondiente
     */
    @Query("SELECT cca FROM ConfigCargueArchivo cca WHERE cca.idLsModulo.idArgumento = :idLsModulo AND cca.idLsTema.idArgumento = :idLsTema")
    public ConfigCargueArchivo buscarPorIdLsModuloAndIdLsTema(
            @Param("idLsModulo") Long idLsModulo, @Param("idLsTema") Long idLsTema);

}
