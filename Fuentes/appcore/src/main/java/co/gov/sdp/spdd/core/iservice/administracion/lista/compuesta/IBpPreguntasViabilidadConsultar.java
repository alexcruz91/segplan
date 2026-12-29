package co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.bp.BpPreguntasViabilidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;

/**
 * Interfaz que contiene los servicios y metodos para Consultar Preguntas Viabilidad IBp
 *
 * @author Nicolas Zuluaga
 * @version 1.0 03/08/2020
 */
public interface IBpPreguntasViabilidadConsultar {

    /**
     * Metodo que permite consultar Bp Preguntas Viabilidad Por Filtro
     *
     * @param peticion objeto de tipo BpPreguntasViabilidadDTO que contiene la informacion para filtrar la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    GenericoDTO consultarBpPreguntasViabilidadPorFiltro(BpPreguntasViabilidadDTO peticion) throws SpddExceptions;
}
