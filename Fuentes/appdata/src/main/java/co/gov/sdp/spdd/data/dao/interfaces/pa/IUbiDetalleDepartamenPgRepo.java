package co.gov.sdp.spdd.data.dao.interfaces.pa;

import java.io.Serializable;
import java.util.List;

import co.gov.sdp.nhspdd.common.dto.pa.UbiDetalleDepartamenDTO;
import co.gov.sdp.spdd.data.model.pa.UbiDetalleDepartamenPg;
import co.gov.sdp.spdd.data.operacionesbasicas.interfaces.IOperacionesBasicasFacade;

/**
 * Interface de repo que esta relacionado a Ubi Detalle Departamen Pg que contiene la declaracion
 * de metodos para ser implementados y por consiguiente ser utilizados en el facade
 * @author Alexander Chiran
 * @version 1.0 19/02/2021
 */
public interface IUbiDetalleDepartamenPgRepo extends IOperacionesBasicasFacade<UbiDetalleDepartamenPg, Long>, Serializable {

    /**
     * Metodo que Permite eliminar la informacion de detalles ubicacion departamento y presentar lista
     * @param idUbicPgTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
     */
    void eliminarByidUbicPgTx(Long idUbicPgTx);

    /**
     * Metodo que obtiene el detalle de departamentos de una ubicacion PG
     * @param idUbicPgTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
     * @return una lista de tipo UbiDetalleDepartamenDTO que contiene los departamentos obtenidos
     */
    List<UbiDetalleDepartamenDTO> obtenerListaUbiDetalleDepartamentoByIdUbicPgTx(Long idUbicPgTx);

    /**
     * Metodo que obtiene el detalle de departamento asociado a una ubicacion PG
     * @param idUbicPgTx Long que representa el identificador a filtrar de la relación entre el detalle y la ubicacion
     * @return una lista de tipo UbiDetalleDepartamenPg que contiene los departamentos obtenidos
     */
    List<UbiDetalleDepartamenPg> obtenerListaUbiDetalleDepartamentoPGByIdUbicPgTx(Long idUbicPgTx);

    /**
     * Metodo que permite obtener Ubi Detalle Departamentos
     * @return un objeto de tipo Object[] que contiene la informacion filtrada
     */
    List<Object[]> obtenerUbiDetalleDepartamentos();

    /**
     * Metodo que permite obtener Ubi Detalle Ciudades
     * @param codDepartamento String que contiene el codigo del departamento para filtrar la consulta
     * @return un objeto de tipo Object[] que contiene la informacion filtrada
     */
    List<Object[]> obtenerUbiDetalleCiudades(String codDepartamento);

}
