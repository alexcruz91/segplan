package co.gov.sdp.spdd.data.dao.interfaces.ip;

import java.util.List;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.ip.PotNivel;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de service repo que esta relacionado al Pot Nivel que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Bryan Muños
 * @version 1.0 05/05/2020
 */
public interface IPotNivelServiceRepo extends IOperacionesBasicasFacade<PotNivel, Long> {

    /**
     * Metodo que permite obtener todos los niveles de una rama pot
     * @param idRamaPot Long identificador de la rama
     * @return una lista de niveles de la rama de un pot con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PotNivel> obtenerPotNivelPorIdRamaPot(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener todos los niveles de una rama pot ordenados de forma descendiente por el numero del nivel
     * @param idRamaPot Long identificador de la rama pot
     * @return una lista de niveles de la rama de un pot con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PotNivel> obtenerPotNivelPorIdRamaPotDesc(Long idRamaPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener los sub niveles de un nivel de un nivel pot
     * @param idNivelPot Long identificador del nivel padre
     * @return una lista de niveles de un nivel padre de un pot con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PotNivel> obtenerPotNivelPorIdNivelPadre(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que permite obtener los sub niveles de un nivel de un nivel pot ordenados de forma descendiente por el numero de nive
     * @param idNivelPot Long identificador del nivel padre
     * @return una lista de niveles de un nivel padre de un pot con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    List<PotNivel> obtenerPotNivelPorIdNivelPadreDesc(Long idNivelPot) throws SpddExceptions;

    /**
     * Metodo que Permite obtener todos los PotNivel que no tienen padre pero pertenecientes a una rama en especifico
     * @param idRamaPot Long que representa la rama de la cual se quieren obtener todos los potNivel
     * @return lista de niveles de un nivel padre de un pot con la informacion correspondiente
     */
    List<PotNivel> obtenerTodosPotNivelYIdRamaPotConIdNivelPadreNULL(Long idRamaPot);

    /**
     * Metodo que permite obetener todos los niveles vacios asociados a una rama pot para realizar la validación de la estructura pot
     * @param idRamaPot Long que representa la rama de la cual se quieren obtener los niveles vacios
     * @return una lista de niveles vacíos de una rama con la informacion correspondiente
     */
    List<PotNivel> obtenerTodosNivelesVaciosPorRama(Long idRamaPot);

    /**
     * Metodo que permite obtener todos los niveles obraProyecto a una rama pot para realizar la validación si se puede abrir
     * @param idRamaPot Long que representa la rama de la cual se quieren obtener los niveles obra proyecto
     * @return una lista de niveles obra/proyecto de una rama con la informacion correspondiente
     */
    List<PotNivel> obtenerTodosNivelesObraProyectoPorRama(Long idRamaPot);
}
