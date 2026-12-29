package co.gov.sdp.spdd.core.service.presupuesto;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.iservice.presupuesto.IInformacionPresupuestalPresupuestoRegistrar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IArchivoProcesadoServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IInformacionPresupuestalServiceRepo;
import co.gov.sdp.spdd.data.mapper.InformacionPresupuestalMapper;
import co.gov.sdp.spdd.data.model.afs.ArchivoProcesado;
import co.gov.sdp.spdd.data.model.afs.InformacionPresupuestal;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * Implementacion de las funcionalidades de registrar para el modulo de
 * presupuesto
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class InformacionPresupuestalPresupuestoRegistrar implements IInformacionPresupuestalPresupuestoRegistrar {

    // Servicio Repositorio de informacion presupuestal
    @Autowired
    IInformacionPresupuestalServiceRepo informacionPresupuestalServiceRepo;

    // Servicio Repositorio de archivo procesado
    @Autowired
    IArchivoProcesadoServiceRepo archivoProcesadoServiceRepo;

    // Mapper de informacion presupuestal
    @Autowired
    InformacionPresupuestalMapper informacionPresupuestalMapper;

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    /**
     * Auditoria
     */
    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public InformacionPresupuestalDTO crearInformacionPresupuestal(InformacionPresupuestalDTO peticion) throws SpddExceptions, JsonProcessingException {
        InformacionPresupuestalDTO respuesta = new InformacionPresupuestalDTO();
        InformacionPresupuestalDTO original = new InformacionPresupuestalDTO();

        ParametroGeneralDTO parametroGeneralDTO = sessionFacadeAFS.consultarParametroGeneralPorNombre(NHSPDDConstantes.PARAMETRO_GENERAL_ANIO_VIGENTE);

        if (parametroGeneralDTO.getCodigoParametro() != null) {

            if (peticion.getYear() != Long.parseLong(parametroGeneralDTO.getArgumento())) {

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.AFS_CREAR_INFORMACION_PRESUPUESTAL_ANIO_INCORRECTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }

        } else {

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.AFS_PARAMETRO_NO_ENCONTRADO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            return respuesta;

        }

        InformacionPresupuestal informacionPresupuestalAux = informacionPresupuestalServiceRepo.validarUnicidadParaRegistrosPorPantalla(peticion.getIdPlanDesarrollo(), peticion.getCodigoDistrital(), peticion.getCodigoProyecto(), peticion.getCodigoInterno(), peticion.getMes(), peticion.getYear());

        if (informacionPresupuestalAux == null) {
            ArchivoProcesado archivoProcesado;
            if (peticion.getIdArchivo() != null) {
                archivoProcesado = archivoProcesadoServiceRepo.obtener(peticion.getIdArchivo());
            } else {
                archivoProcesado = new ArchivoProcesado();
            }

            if (peticion.getIdArchivo() != null && (archivoProcesado == null || archivoProcesado.getIdArchivo() == null)) {

                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ARCHIVO_PROCESADO_NO_ENCONTRADO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }
            PddDTO pddSeleccionado = sessionFacadeIP.consultarPddVigente();

            if (pddSeleccionado.getIdPlanDesarrollo() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_PDD_VIGENTE_INEXISTENTE,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }

            peticion.setIdPlanDesarrollo(pddSeleccionado.getIdPlanDesarrollo());

            ReglaNegocioLsDTO reglaNegocioPddCantidadNiveles2 = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_PDD_CANTIDAD_NIVELES_2);

            if (pddSeleccionado.getIdLsNiveles().equals(reglaNegocioPddCantidadNiveles2.getValor())) {
                if (peticion.getCodigoN1Aux() == null || peticion.getCodigoN2Aux() == null ||
                        "".equals(peticion.getCodigoN1Aux()) || "".equals(peticion.getCodigoN2Aux())) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELES,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }
            } else {
                if (peticion.getCodigoN1Aux() == null || peticion.getCodigoN2Aux() == null || peticion.getCodigoN3Aux() == null ||
                        "".equals(peticion.getCodigoN1Aux()) || "".equals(peticion.getCodigoN2Aux()) || "".equals(peticion.getCodigoN3Aux())) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELES,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }
            }

            Long codigoNivel1 = Long.parseLong(peticion.getCodigoN1Aux());
            PddNivelAtributoDTO pddNivelAtributo1 = sessionFacadeIP.consultarPddNivelAtributoPorNumeroDePrimerNivelDeIdPlanDesarrollo(codigoNivel1, pddSeleccionado.getIdPlanDesarrollo());
            if (pddNivelAtributo1.getIdAtributo() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELE_1,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }

            Long codigoNivel2 = Long.parseLong(peticion.getCodigoN2Aux());
            PddNivelAtributoDTO pddNivelAtributo2 = sessionFacadeIP.consultarPddNivelAtributoPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(codigoNivel2, 2L, pddNivelAtributo1.getIdAtributo());
            if (pddNivelAtributo2.getIdAtributo() == null) {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELE_2,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                return respuesta;
            }

            if (!pddSeleccionado.getIdLsNiveles().equals(reglaNegocioPddCantidadNiveles2.getValor())) {
                Long codigoNivel3 = Long.parseLong(peticion.getCodigoN3Aux());
                PddNivelAtributoDTO pddNivelAtributo3 = sessionFacadeIP.consultarPddNivelAtributoPorNumeroYCodigoNumeroDePddNivelYPddAtributoPadre(codigoNivel3, 3L, pddNivelAtributo2.getIdAtributo());
                if (pddNivelAtributo3.getIdAtributo() == null) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_INCORRECTO_SIN_NIVELE_3,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                    return respuesta;
                }

                peticion.setCodigoN3(pddNivelAtributo3.getIdAtributo());
            } else {
                peticion.setCodigoN3(pddNivelAtributo2.getIdAtributo());
            }

            InformacionPresupuestal informacionPresupuestal = informacionPresupuestalMapper
                    .informacionPresupuestalDTOToEntity(peticion);

            informacionPresupuestalServiceRepo.guardar(informacionPresupuestal);

            respuesta = informacionPresupuestalMapper.informacionPresupuestalEntityToDTO(informacionPresupuestal);

            original = SerializationUtils.clone(respuesta);

            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_INFORMACION_PRESUPUESTAL_CORRECTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            //5 Mayo
            auditoria.crearAuditoria(original.toString(), "", NHSPDDConstantes.TRANSACCION_CREAR_AFS, NHSPDDConstantes.EVENTO_AGREGAR_INFO_PRESUPUESTAL);
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    @Override
    public void guardarInfoPresupuestal(InformacionPresupuestal informacionPresupuestal) {
        informacionPresupuestalServiceRepo.guardarInfoPresupuestal(informacionPresupuestal);
    }

    @Override
    public void adicionarInformacionPresupuestalSdh(InformacionPresupuestal informacionPresupuestalDTO, StringBuilder entidadesErrores) {
        informacionPresupuestalServiceRepo.adicionarInformacionPresupuestalSdh(informacionPresupuestalDTO, entidadesErrores);
    }

}
