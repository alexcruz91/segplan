/**
 *
 * @author Nicolas Zuluaga
 * @version 1.0 17/02/2021
 */
package co.gov.sdp.spdd.core.pa.service.pacarguemasivo;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.dto.CarguePlanoDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.core.pa.iservice.pacarguemasivo.IPaCargueMasivoConsultarService;
import org.springframework.stereotype.Service;

/**
 * Clase contiene los metodos y servicio para la consulta de Cargue masivo de archivo PA
 */
@Service
public class PaCargueMasivoConsultarService implements IPaCargueMasivoConsultarService {

    @Override
    public GenericoDTO obtenerCargueMasivoTodos() throws SpddExceptions {
        return null;
    }

    @Override
    public GenericoDTO obtenerPaginado(ArchivoProcesadoDTO peticion) throws SpddExceptions {
        return null;
    }

    @Override
    public CarguePlanoDTO consultarRegistrosCargadosDeArchivoPlano(ArchivoProcesadoDTO archivo) throws SpddExceptions {
        return null;
    }

}
