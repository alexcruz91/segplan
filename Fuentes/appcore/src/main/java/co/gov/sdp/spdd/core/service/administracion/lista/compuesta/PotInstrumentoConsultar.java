package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.IPotInstrumentoConsultar;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;

/**
 * Clase que implementa los metodos asociados con consultar Pot Instrumento
 *
 * @author Raul Londono Murillo
 * @version 1.0 07/02/2020
 */
@Service
public class PotInstrumentoConsultar implements IPotInstrumentoConsultar {
	
	@Autowired
	ISessionFacadeAFS sessionFacadeAFS;

	@Override
	public GenericoDTO obtenerPotInstrumento() throws SpddExceptions {
		GenericoDTO respuesta = sessionFacadeAFS.consultarPotInstrumento();
		respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
		respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
				NHSPDDConstantes.MENSAJE_OBTENER_TODOS_POT_INSTRUMENTO, PaqueteMensajeEnum.MENSAJES, null));
		return respuesta;
	}

}
