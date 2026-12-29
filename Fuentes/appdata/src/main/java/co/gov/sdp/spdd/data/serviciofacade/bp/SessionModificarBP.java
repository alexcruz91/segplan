package co.gov.sdp.spdd.data.serviciofacade.bp;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.model.bp.BpProyInvAnualiza;
import co.gov.sdp.spdd.data.model.bp.BpProyectoInversion;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el Facade para el servicio Modificar del modulo BP
 *
 * @author Bryan Munoz
 * @version 1.0 01/04/20
 */
@Component
public class SessionModificarBP extends SessionBP implements Serializable {

    /**
     * Metodo que permite modificar un BpProyInvPoblacion
     *
     * @param peticion Objeto de tipo BpProyInvPoblacionDTO con los datos a modificar
     * @return un objeto de tipo BpProyInvPoblacionDTO con el objeto modificado
     */
    public BpProyInvPoblacionDTO modificarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) {

        return bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(bpProyInvPoblacionServiceRepo
                .guardar(bpProyInvPoblacionMapper.bpProyInvPoblacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite modificar un BpProyInvFinancia
     *
     * @param peticion Objeto de tipo BpProyInvFinanciaDTO a modificar
     * @return un objeto de tipo BpProyInvFinanciaDTO con el objeto modificado
     */
    public BpProyInvFinanciaDTO modificarTodosProyInvAnualizaDelProyInvFinancia(BpProyInvFinanciaDTO peticion) {

        List<BpProyInvAnualiza> listAnualiza = bpProyInvAnualizaServiceRepo
                .obtenerPorIdTodosProyInvAnualizacion(peticion.getIdFuente());

        BpProyInvFinanciaDTO respuesta = peticion;

        if (!listAnualiza.isEmpty()) {

            for (BpProyInvAnualiza anualiza : listAnualiza) {

                if (anualiza.getVigencia().equals(peticion.getVigencia1())) {

                    anualiza.setMonto(new BigDecimal(peticion.getMontoAnio1()));
                }
                if (anualiza.getVigencia().equals(peticion.getVigencia2())) {

                    anualiza.setMonto(new BigDecimal(peticion.getMontoAnio2()));
                }
                if (anualiza.getVigencia().equals(peticion.getVigencia3())) {

                    anualiza.setMonto(new BigDecimal(peticion.getMontoAnio3()));
                }
                if (anualiza.getVigencia().equals(peticion.getVigencia4())) {

                    anualiza.setMonto(new BigDecimal(peticion.getMontoAnio4()));
                }
                if (anualiza.getVigencia().equals(peticion.getVigencia5())) {

                    anualiza.setMonto(new BigDecimal(peticion.getMontoAnio5()));
                }

                bpProyInvAnualizaServiceRepo.guardar(anualiza);

            }
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_BP_PROY_INV_ANUALIZA,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_TIEMPO_EXCEDIDO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_NO_SE_ENCUENTRA_LA_ENTIDAD,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

        }
        return respuesta;
    }

    /**
     * Metodo que permite modificar un BpProyectoInversion
     *
     * @param peticion Objeto de tipo BpProyectoInversionDTO a modificar
     * @return un objeto de tipo BpProyectoInversionDTO con el objeto modificado
     */
    public BpProyectoInversionDTO modificarEnfoqueGeneroBpProyectoInversion(BpProyectoInversionDTO peticion) {

        return bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(bpProyectoInversionServiceRepo
                .guardar(bpProyectoInversionMapper.bpProyectoInversionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite modificar al responsable de un Proyecto de inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO que contiene la informacion necesaria
     * @return un objeto de tipo BpProyectoInversionDTO con el objeto modificado
     */
    public BpProyectoInversionDTO modificarResponsableDelProyecto(BpProyectoInversionDTO peticion) {

        BpProyectoInversionDTO respuesta = new BpProyectoInversionDTO();

        BpProyectoInversion bpProyectoInversion = bpProyectoInversionServiceRepo
                .guardar(bpProyectoInversionMapper.bpProyectoInversionDTOToEntity(peticion));

        return bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(bpProyectoInversion);

    }

    /**
     * Metodo que permite modificar la variable vigencias futuras del proyecto de inversion
     *
     * @param peticion objeto de tipo BpProyectoInversionDTO con la informacion a registrar
     * @return un objeto de tipo BpProyectoInversionDTO con el objeto modificado
     * @throws SpddExceptions excepcion general de segplan
     */
    public BpProyectoInversionDTO modificarTieneVigenciasFuturasElProyectoInv(BpProyectoInversionDTO peticion) throws SpddExceptions {

        BpProyectoInversionDTO bpProyectoInversionDTO = peticion;

        BpProyectoInversion bpProyectoInversion = bpProyectoInversionServiceRepo
                .guardar(bpProyectoInversionMapper.bpProyectoInversionDTOToEntity(peticion));

        return bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(bpProyectoInversion);
    }

    public BpProyInvFileFormulaDTO modificarBpProyInvFileFormula(BpProyInvFileFormulaDTO peticion) {

        return bpProyInvFileFormulaMapper.bpProyInvFileFormulaEntityToDTO(bpProyInvFileFormulaServiceRepo
                .guardar(bpProyInvFileFormulaMapper.bpProyInvFileFormulaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite actualizar una lista de proyectos
     *
     * @param lista List que contiene BpProyectoInversionDTO
     * @return un objeto de tipo GenericoDTO con la informacion correspondiente
     */
    public GenericoDTO actualizarTodosBpProyectoInversion(List<BpProyectoInversionDTO> lista) {
        GenericoDTO respuesta = new GenericoDTO();
        List<BpProyectoInversionDTO> listaAux = bpProyectoInversionMapper.bpProyectosInversionEntitiesToDTO(
                bpProyectoInversionServiceRepo.actualizarTodosBpProyectoInversion(
                        bpProyectoInversionMapper.bpProyectosInversionDTOToEntities(lista)
                )
        );
        respuesta.setLstObjectsDTO(new ArrayList<>(listaAux));
        return respuesta;
    }

    /**
     * Metodo que permite actualizar un BpProyInvProducto
     *
     * @param bpProyInvProductoDTO Objeto de tipo BpProyInvProductoDTO a modificar
     * @return un objeto de tipo BpProyInvProductoDTO con el objeto modificado
     */
    public BpProyInvProductoDTO modificarBpProyInvProducto(BpProyInvProductoDTO bpProyInvProductoDTO) {
        return bpProyInvProductoMapper.bpProyInvProductoEntityToDTO(bpProyInvProductoServiceRepo
                .guardar(bpProyInvProductoMapper.bpProyInvProductoDTOToEntity(bpProyInvProductoDTO)));
    }

    /**
     * Metodo que permite actualizar un BpProyInvMetaPlan
     *
     * @param bpProyInvMetaPlanDTO Objeto de tipo BpProyInvMetaPlanDTO a modificar
     * @return un objeto de tipo BpProyInvMetaPlanDTO con el objeto modificado
     */
    public BpProyInvMetaPlanDTO modificarBpProyInvMetaPlan(BpProyInvMetaPlanDTO bpProyInvMetaPlanDTO) {
        return bpProyInvMetaPlanMapper.bpProyInvMetaPlanEntityToDTO(bpProyInvMetaPlanServiceRepo
                .guardar(bpProyInvMetaPlanMapper.bpProyInvMetaPlanDTOToEntity(bpProyInvMetaPlanDTO)));
    }

    /**
     * Metodo que permite actualizar un BpProyInvMpInd
     *
     * @param bpProyInvIndDTO Objeto de tipo BpProyInvMpIndDTO a modificar
     * @return un objeto de tipo BpProyInvMpIndDTO con el objeto modificado
     */
    public BpProyInvMpIndDTO modificarBpProyInvMpInd(BpProyInvMpIndDTO bpProyInvIndDTO) {
        return bpProyInvMpIndMapper.bpProyInvMpIndEntityToDTO(bpProyInvMpIndServiceRepo
                .guardar(bpProyInvMpIndMapper.bpProyInvMpIndDTOToEntity(bpProyInvIndDTO)));
    }
}
