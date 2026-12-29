package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.gov.sdp.spdd.data.model.ip.HisVPddNivelAtributo;

/**
 * Interface de Nivel Atributo repo que esta relacionado que llama la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en operaciones DML
 * @author eleal@sumset.com
 * @version 1.0 05/07/20
 */
@Repository
public interface IHisVPddNivelAtributoRepo extends CrudRepository<HisVPddNivelAtributo, Long> {

    /**
     * Metodo de peticion que permite obtener todos los Aportes Ciudadanos relacionados a un pddNivelAtributo
     * @param idPddNivel Long que contiene el id del plan de desarrollo nivel para filtrar la consulta
     * @param version    String que contiene la version para filtrar la consulta
     * @return una lista con todos los niveles de atributo filtrados
     */
	@Query("SELECT hispddna FROM HisVPddNivelAtributo hispddna WHERE hispddna.idPddNivel.idPddNivel=:pddNivel AND hispddna.version.version=:version ORDER BY hispddna.numero ASC")
    public List<HisVPddNivelAtributo> obtenerTodosPorIdPddNivel(@Param("pddNivel") Long idPddNivel, @Param("version") String version);
}
