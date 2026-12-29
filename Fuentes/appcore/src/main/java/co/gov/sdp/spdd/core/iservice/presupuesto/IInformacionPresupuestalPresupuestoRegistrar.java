package co.gov.sdp.spdd.core.iservice.presupuesto;

import co.gov.sdp.nhspdd.common.dto.InformacionPresupuestalDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interfaz para implementar todos las funcionalidades de modificicacion para el
 * modulo de presupuesto
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
public interface IInformacionPresupuestalPresupuestoRegistrar {

    /**
     * Metodo para crear informacion presupuestal
     *
     * @param peticion Objeto DTO con los datos para crear la informacion
     *                 presupuestal
     * @return Objeto DTO informando la creacion exitosa de la informacion
     * presupuestal, sino un objeto vacio con el mensaje de error
     * correspondiente
     * @throws SpddExceptions          excepcion general
     * @throws JsonProcessingException excepcion al validar JSON
     */
    InformacionPresupuestalDTO crearInformacionPresupuestal(InformacionPresupuestalDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Guarda la lista de infomación presupuestal
     *
     * @param informacionPresupuestalDTO DTO con datos a guardar
     */
    void guardarInfoPresupuestal(InformacionPresupuestal informacionPresupuestalDTO);

    /**
     * Guarda la información presupuestal que viene del servicio de SDH
     *
     * @param informacionPresupuestalDTO DTO con datos a adicionar
     * @param entidadesErrores String concatenado de las entidades con errores
     */
    void adicionarInformacionPresupuestalSdh(InformacionPresupuestal informacionPresupuestalDTO, StringBuilder entidadesErrores);
}
