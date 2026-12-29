package co.gov.sdp.spdd.data.irepositorio.ip;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import co.gov.sdp.spdd.data.model.ip.PotNivel;

/**
 * Interface que contiene los metodos basicos de CrudRepository y otros para
 * hacer transacciones relacionadas con la tabla Pot Nivel de la BD
 * @author Bryan Munoz
 * @version 1.0 05/05/20
 */
public interface IPotNivelRepo extends CrudRepository<PotNivel, Long> {

	/**
	 * Metodo que permite obtener todos los niveles de una rama pot
	 * @param idRamaPot Long identificador de la rama
	 * @return una lista de niveles de la rama de un pot con la informacion correspondiente
	 */
	@Query("select p from PotNivel p where p.idRamaPot.idRamaPot=:idRamaPot order by p.numeroNivel asc")
	public List<PotNivel> obtenerPotNivelPorIdRamaPot(@Param("idRamaPot") Long idRamaPot);

	/**
	 * Metodo que permite obtener todos los niveles de una rama pot ordenados de forma descendiente por el numero del nivel
	 * @param idRamaPot Long identificador de la rama pot
	 * @return una lista de niveles de la rama de un pot con la informacion correspondiente
	 */
	@Query("select p from PotNivel p where p.idRamaPot.idRamaPot=:idRamaPot order by p.numeroNivel desc")
	public List<PotNivel> obtenerPotNivelPorIdRamaPotDesc(@Param("idRamaPot") Long idRamaPot);
	
	/**
	 * Metodo que permite obtener todos los Subniveles que puede tener un NivelPot
	 * @param idNivelPot Long que representa el identificador del nivel padre
	 * @return una lista de PotNivel con la informacion correspondiente.
	 */
	@Query("select p from PotNivel p where p.idNivelPadre.idNivelPot=:idNivelPadre order by p.numeroNivel asc")
	public List<PotNivel> obtenerPotNivelPorIdNivelPadre(@Param("idNivelPadre") Long idNivelPot);

	/**
	 * Metodo que permite obtener los sub niveles de un nivel de un nivel pot ordenados de forma descendiente por el numero de nive
	 * @param idNivelPot Long identificador del nivel padre
	 * @return una lista de niveles de un nivel padre de un pot con la informacion correspondiente
	 */
	@Query("select p from PotNivel p where p.idNivelPadre.idNivelPot=:idNivelPadre order by p.numeroNivel desc")
	public List<PotNivel> obtenerPotNivelPorIdNivelPadreDesc(@Param("idNivelPadre") Long idNivelPot);
	
	/**
	 * Metodo que permite obtener todos los PotNivel que no tienen padre pero pertenecientes a una rama en especifico
	 * @param idRamaPot Long que representa la rama de la cual se quieren obtener todos los potNivel
	 * @return una lista de niveles de un nivel padre de un pot con la informacion correspondiente
	 */
	@Query("select p from PotNivel p where p.idNivelPadre.idNivelPot is NULL AND p.idRamaPot.idRamaPot=:idRamaPot order by p.numeroNivel asc")
	public List<PotNivel> obtenerTodosPotNivelYIdRamaPotConIdNivelPadreNULL(@Param("idRamaPot") Long idRamaPot);

	/**
	 * Metodo que permite obetener todos los niveles vacios asociados a una rama pot para realizar la validación de la estructura pot
	 * @param idRamaPot Long que representa la rama de la cual se quieren obtener los niveles vacios
	 * @return una lista de niveles vacíos de una rama con la informacion correspondiente
	 */
	@Query("select p from PotNivel p where p.descripcion is NULL AND p.idRamaPot.idRamaPot=:idRamaPot order by p.numeroNivel asc")
	public List<PotNivel> obtenerTodosNivelesVaciosPorRama(@Param("idRamaPot") Long idRamaPot);

	/**
	 * Metodo que permite obtener todos los niveles obraProyecto a una rama pot para realizar la validación si se puede abrir
	 * @param idRamaPot Long que representa la rama de la cual se quieren obtener los niveles obra proyecto
	 * @return una lista de niveles obra/proyecto de una rama con la informacion correspondiente
	 */
	@Query("select p from PotNivel p where p.idRamaPot.idRamaPot=:idRamaPot and p.esObra=1")
	public List<PotNivel> obtenerTodosNivelesObraProyectoPorRama(@Param("idRamaPot") Long idRamaPot);
	
}
