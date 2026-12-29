package co.gov.sdp.spdd.core.icontroller.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que controla los metodos de preguntas viabilidad
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/08/2020
 */
public interface IBpPreguntasViabilidadController {


    /**
     * Metodo que permite consultar un BpPreguntaViablidad por filtros
     *
     * @param peticion objeto de tipo BpPreguntasViabilidadDTO con la informacion a filtrar
     * @return un objeto de tipo GenericoDTO con la informacion obtenida
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpPreguntasViabilidadPorFiltro(BpPreguntasViabilidadDTO peticion) throws SpddExceptions;

    /**
     * Metodo que permite guardar un BpPreguntaViablidad en la BD
     *
     * @param peticion objeto de tipo BpPreguntasViabilidadDTO con la informacion a guardar
     * @return un objeto de tipo BpPreguntasViabilidadDTO con la informacion guardada
     */
    BpPreguntasViabilidadDTO registrarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO peticion);

    /**
     * Metodo que permite modficar un BpPreguntaViablidad en la BD
     *
     * @param bpPreguntasViabilidadDTO objeto de tipo BpPreguntasViabilidadDTO con la informacion a modificar
     * @return un objeto de tipo BpPreguntasViabilidadDTO con la informacion modificada
     */
    BpPreguntasViabilidadDTO modificarBpPreguntasViabilidadDTO(BpPreguntasViabilidadDTO bpPreguntasViabilidadDTO);
}
