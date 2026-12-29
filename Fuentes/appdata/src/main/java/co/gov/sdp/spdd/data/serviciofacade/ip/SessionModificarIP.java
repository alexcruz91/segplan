package co.gov.sdp.spdd.data.serviciofacade.ip;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddAjusteConcejoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.PddArmonizacionProyDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el Facade para el servicio Modificar del modulo IP
 *
 * @author Alexander Leal
 * @version 1.0 26/02/2020
 */
@Component
public class SessionModificarIP extends SessionIP implements Serializable {
    /**
     * Metodo que permite modificar Pdd Ajuste Concejo
     *
     * @param pddAjusteConsejoDTO objeto de tipo PddAjusteConcejoDTO que contiene la informacion a modificar
     * @return un objeto de tipo PddAjusteConcejoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddAjusteConcejoDTO modificarPddAjusteConcejo(PddAjusteConcejoDTO pddAjusteConsejoDTO)
            throws SpddExceptions {
        return pddAjusteConcejoMapper.pddAjusteConsejoEntityToDTO(pddAjusteConcejoServiceRepo
                .guardar(pddAjusteConcejoMapper.pddAjusteConsejoDTOToEntity(pddAjusteConsejoDTO)));
    }

    /**
     * permite cambiar la continuidad de un PddARmonizacionProy, si continua (1) o no continua (0) y tambien agregar
     * para ese mismo la justificación de lo anterior
     *
     * @param peticion objeto de tipo PddArmonizacionProyDTO con los datos a modificar
     * @return un objeto de tipo PddArmonizacionProyDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public PddArmonizacionProyDTO modificarContinuidadYJustificacionPddArmonizacionProy(PddArmonizacionProyDTO peticion) throws SpddExceptions {
        return pddArmonizacionProyMapper.pddArmonizacionProyEntityToDTO(
                pddArmonizacionProyServiceRepo.guardar(
                        pddArmonizacionProyMapper.pddArmonizacionProyDTOToEntity(peticion)
                )
        );
    }

    /**
     * permite actualizar una lista de PDD
     *
     * @param peticion Objeto de tipo PddDTO que contiene la informacion para guardar
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    public GenericoDTO guardarListaPdd(List<PddDTO> peticion) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<PddDTO> lista = pddMapper.pddEntitiesToDTO(
                pddServiceRepo
                        .modificarListaPdd(pddMapper.pddDTOToEntities(peticion)));
        respuesta.setLstObjectsDTO(new ArrayList<>(lista));
        return respuesta;
    }

    /**
     * Metodo que permite actualizar el historico del meta producto
     *
     * @param idMetaProducto identificador del meta producto
     * @param ponderacion    dato actualizado de la ponderación
     * @param anioVigente    dato año vigente
     * @throws SpddExceptions excepcion general de Segplan
     */

    public void actualizarPonderacionHisPddMetaProducto(
            Long idMetaProducto, Float ponderacion, String anioVigente) throws SpddExceptions {
        iHisPddMetaProductoServiceRepo.actualizarPonderacionHisPddMetaProducto(idMetaProducto, ponderacion, anioVigente);
    }

}
