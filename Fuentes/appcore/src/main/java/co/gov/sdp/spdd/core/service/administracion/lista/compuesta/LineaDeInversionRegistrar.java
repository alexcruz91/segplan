package co.gov.sdp.spdd.core.service.administracion.lista.compuesta;

import co.gov.sdp.nhspdd.common.dto.LineaDeInversionDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.lista.compuesta.ILineaDeInversionRegistrar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.ILineaDeInversionServiceRepo;
import co.gov.sdp.spdd.data.mapper.LineaDeInversionMapper;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Clase que implementa los metodos asociados con registrar
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class LineaDeInversionRegistrar implements ILineaDeInversionRegistrar {

    /**
     * Objeto que permite realizar las operaciones basicas de bd
     */
    @Autowired
    ILineaDeInversionServiceRepo lineaDeInversionServiceRepo;

    /**
     * Objeto que permite realizar los mapeos de dto a entidad y viceversa
     */
    @Autowired
    LineaDeInversionMapper lineaDeInversionMapper;

    /**
     *
     */
    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Logger
     */
    @Autowired
    SPDDLogger spddLogger;

    /**
     * Auditoria
     */
    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public LineaDeInversionDTO registrarLineaDeInversion(LineaDeInversionDTO peticion) throws SpddExceptions, JsonProcessingException {
        LineaDeInversionDTO respuesta = new LineaDeInversionDTO();
        LineaDeInversionDTO original = new LineaDeInversionDTO();
        String[] split = peticion.getSectorMultiple().split(";");
        for (int i = 0; i < split.length; i++) {
            if (!split[i].equals("")) {
                peticion.setIdLsSector(Long.parseLong(split[i]));
                respuesta = sessionFacadeAFS.guardarLineaDeInversion(peticion);
                original = SerializationUtils.clone(respuesta);
                if (respuesta.getIdLineaInversion() != null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_LISTA_COMPUESTA_EXITOSO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    //3 Mayo
                    auditoria.crearAuditoria(peticion.toString(), auditoria.obtenerDiferencias(peticion,original), NHSPDDConstantes.TRANSACCION_CREAR_AFS, NHSPDDConstantes.EVENTO_CREAR_LINEA_INVERSION);
                } else {
                    respuesta = new LineaDeInversionDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }
            }
        }
        return respuesta;
    }

}
