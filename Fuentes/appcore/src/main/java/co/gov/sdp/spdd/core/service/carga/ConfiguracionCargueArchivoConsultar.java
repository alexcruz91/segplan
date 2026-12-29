
package co.gov.sdp.spdd.core.service.carga;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.ConfiguracionCargueArchivoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.core.iservice.carga.IConfiguracionCargueArchivoConsultar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;

/**
 * Clase tiene todos los metodos de consulta para la configuracion d
 * el archivo para elcargue
 *
 * @author Alexander Leal
 * @version 1.0 18/02/2020
 */
@Service
public class ConfiguracionCargueArchivoConsultar implements IConfiguracionCargueArchivoConsultar {

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Override
    public ConfiguracionCargueArchivoDTO consultarConfigCargueArchivoProcesado(Long id) throws SpddExceptions {
        return sessionFacadeAFS.consultarConfigCargueArchivoProcesado(id);
    }

}
