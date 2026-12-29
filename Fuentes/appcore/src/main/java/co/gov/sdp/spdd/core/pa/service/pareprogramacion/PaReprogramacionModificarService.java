package co.gov.sdp.spdd.core.pa.service.pareprogramacion;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.*;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import org.apache.commons.lang3.SerializationUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaActividadDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndSeguimientoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorAnualizaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaIndicadorDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.core.pa.iservice.pareprogramacion.IPAReprogramacionModificarService;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;

/**
 * Clase que permite la comunicacion entre el appdata y appcore del modulo PA
 * capitulo de reprogramacion. Permite que el controlador pueda utilizar los
 * servicios de modificar
 *
 * @author eleal@sumset.com
 * @version 1.0 13/01/2021
 */
@Service
public class PaReprogramacionModificarService extends TipoReferenciaConversion
        implements IPAReprogramacionModificarService {

    /**
     * Inyeccion del SessionFacade del modulo PA
     */
    @Autowired
    ISessionFacadePA sessionFacadePA;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public PaIndicadorDTO modificarPaIndicadorReprogramacion(PaIndicadorDTO peticion) throws SpddExceptions, JsonProcessingException {

        PaProyInvAsociadoDTO proyecto = new PaProyInvAsociadoDTO();
        proyecto.setIdPlanDesarrollo(peticion.getIdPlanDesarrollo());
        proyecto.setCodigoEntidad(peticion.getCodigoEntidad());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            PaIndicadorDTO respuesta = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());
            PaIndicadorDTO peticionOriginal = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());

            GenericoDTO listaPaIndSeguimientoGenerica = sessionFacadePA
                    .obtenerTodosPaIndSeguimientoPorIdPaIndicador(peticion.getIdPaIndicador());
            List<PaIndSeguimientoDTO> listaPaIndSeguimiento = objectMapper
                    .convertValue(listaPaIndSeguimientoGenerica.getLstObjectsDTO(), typeReferenceListPaIndSeguimientoDTO);

            ReglaNegocioLsDTO reglaFinalizadoCumplimiento = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_FINALIZADO_CUMPLIMIENTO);
            ReglaNegocioLsDTO reglaFinalizado = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_FINALIZADO);
            ReglaNegocioLsDTO reglaSuspendido = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(NHSPDDConstantes.REGLA_LS_INDICADOR_ESTADO_PA_SUSPENDIDO);

            if (peticion.getIdLsEstadoPa() != null) {
                if (peticion.getIdLsEstadoPa().equals(reglaFinalizadoCumplimiento.getValor()) && listaPaIndSeguimiento != null && !listaPaIndSeguimiento.isEmpty()) {
                    boolean cumple100Porciento = false;
                    for (PaIndSeguimientoDTO paIndSeguimientoDTO : listaPaIndSeguimiento) {
                        if (paIndSeguimientoDTO.getAvanceEjec() != null && paIndSeguimientoDTO.getAvanceEjec().doubleValue() == 100) {
                            cumple100Porciento = true;
                            break;
                        }
                    }
                    if (!cumple100Porciento) {
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                                NHSPDDConstantes.MENSAJE_MODIFICAR_PA_INDICADOR_SEGUIMIENTO_DIFERENTE_100_PORCIENTO,
                                PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                        return respuesta;
                    }
                } else if (peticion.getIdLsEstadoPa().equals(reglaFinalizadoCumplimiento.getValor()) && (listaPaIndSeguimiento == null || listaPaIndSeguimiento.isEmpty())) {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                            NHSPDDConstantes.MENSAJE_MODIFICAR_PA_INDICADOR_SEGUIMIENTO_DIFERENTE_100_PORCIENTO,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    return respuesta;
                } else if (peticion.getIdLsEstadoPa().equals(reglaFinalizado.getValor())) {
                    GenericoDTO genericoAnualiza = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
                    List<PaIndicadorAnualizaDTO> anualizaciones = objectMapper.convertValue(genericoAnualiza.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
                    respuesta.setObservaciones(peticion.getObservaciones());
                    if (anualizaciones != null && !anualizaciones.isEmpty()) {
                        anualizaciones.forEach(anualizacion -> {
                            try {
                                int anioSistema = LocalDate.now().getYear();
                                if (anualizacion.getVigencia() > Long.parseLong(String.valueOf(anioSistema))) {
                                    sessionFacadePA.eliminarPaIndicadorAnualiza(anualizacion.getIdAnualizaInd());
                                }else if(anualizacion.getVigencia().equals(Long.parseLong(String.valueOf(anioSistema)))){
                                    List<PaIndSeguimientoDTO> lista = sessionFacadePA.obtenePaIndSeguimientoPorIdPaIndicadoryVigencia(anualizacion.getIdPaIndicador(), anualizacion.getVigencia());
                                    if(lista == null || lista.isEmpty()){
                                        sessionFacadePA.eliminarPaIndicadorAnualiza(anualizacion.getIdAnualizaInd());
                                    }
                                }
                            } catch (SpddExceptions e) {
                                e.printStackTrace();
                            }
                        });
                    }

                }else if(peticion.getIdLsEstadoPa().equals(reglaSuspendido.getValor())){
                    GenericoDTO genericoAnualiza = sessionFacadePA.obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
                    List<PaIndicadorAnualizaDTO> anualizaciones = objectMapper.convertValue(genericoAnualiza.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
                    respuesta.setObservaciones(peticion.getObservaciones());
                    if (anualizaciones != null && !anualizaciones.isEmpty()) {
                        anualizaciones.forEach(anualizacion -> {
                            try {
                                int anioSistema = LocalDate.now().getYear();
                                if (anualizacion.getVigencia() > Long.parseLong(String.valueOf(anioSistema))) {
                                    sessionFacadePA.eliminarPaIndicadorAnualiza(anualizacion.getIdAnualizaInd());
                                }
                            } catch (SpddExceptions e) {
                                e.printStackTrace();
                            }
                        });
                    }
                }
            }
            if (respuesta.getIdPaIndicador() != null) {
                respuesta.setMagnitud(peticion.getMagnitud());
                if (peticion.getIdLsTipoAnualiza() != null) {
                    respuesta.setIdLsTipoAnualiza(peticion.getIdLsTipoAnualiza());
                    if (peticion.getIdLsEstadoPa() != null) {
                        respuesta.setIdLsEstadoPa(peticion.getIdLsEstadoPa());
                    }
                }
                if (peticion.getYearLB() != null) {
                    respuesta.setYearLB(peticion.getYearLB());
                }
                GenericoDTO listaPaIndicadorAnualizaGenerica = sessionFacadePA
                        .obtenerTodosPaIndicadorAnualizaPorIdPaIndicador(peticion.getIdPaIndicador());
                List<PaIndicadorAnualizaDTO> listaPaIndicadorAnualiza = objectMapper.convertValue(
                        listaPaIndicadorAnualizaGenerica.getLstObjectsDTO(), typeReferenceListPaIndicadorAnualizaDTO);
                boolean auxMensajeAnualizacion = true;
                if (!listaPaIndicadorAnualiza.isEmpty())
                    auxMensajeAnualizacion = false;

                respuesta = sessionFacadePA.guardarPaIndicador(respuesta);
                if (respuesta.getIdPaIndicador() != null) {
                    if (auxMensajeAnualizacion)
                        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    else
                        respuesta.setCodigoRespuesta(201);
                    respuesta.setMsgRespuesta(
                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CREAR_PA_INDICADOR_CORRECTO,
                                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                    PaIndicadorDTO peticionModificada = sessionFacadePA.obtenerPaIndicadorPorId(peticion.getIdPaIndicador());

                    //3 Mayo
                    auditoria.crearAuditoria(peticionOriginal.toString(), auditoria.obtenerDiferencias(peticionOriginal,peticionModificada),
                            NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA, NHSPDDConstantes.EVENTO_PA_MODI_INDICADOR);

                } else {
                    respuesta = new PaIndicadorDTO();
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ASOCIACION_EXISTENTE,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
                }

            } else {
                respuesta = new PaIndicadorDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ENTIDAD_NO_ENCONTRADO,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
            }

            return respuesta;
        } else {
            PaIndicadorDTO respuesta = new PaIndicadorDTO();
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                    PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

            return respuesta;
        }


    }

    @Override
    public PaCronogramaTareaDTO modificarCronogramaTarea(PaCronogramaTareaDTO peticion)
            throws SpddExceptions, JsonProcessingException {
        PaCronogramaTareaDTO peticionOriginal = sessionFacadePA.consultarCronogramaTareaPorId(peticion.getIdTarea());
        PaCronogramaTareaDTO peticionOriginal2 = SerializationUtils.clone(peticionOriginal);
        List<PaCronogramaTareaActividadDTO> actividadesOriginales = sessionFacadePA.consultarCronogramaTareaActividadPorTarea(peticion.getIdTarea());
        if (actividadesOriginales != null) {
            AtomicReference<String> idsActividades = new AtomicReference<>("");
            actividadesOriginales.forEach(actividad -> idsActividades.updateAndGet(v -> v + actividad.getIdActividad()));
            peticionOriginal.setIdActividadesTarea(idsActividades.get());
        }
        PaCronogramaTareaDTO respuesta = new PaCronogramaTareaDTO();
        PaProyInvAsociadoDTO proyecto = sessionFacadePA.obtenerProyectoInversionAsociadoPorIdProyInv(peticion.getIdProyectoInversion());
        proyecto.setTipoPlanAccion(peticion.getTipoPlanAccion());
        boolean fechaValida = validarFechaPlanAccion(proyecto);

        if (fechaValida) {
            PaCronogramaDTO paCronogramaDto = sessionFacadePA
                    .ConsultarCronogramaPorProyectoInversion(peticion.getIdProyectoInversion(), peticion.getVigencia());

            if (paCronogramaDto != null) {
                peticion.setIdPaCronograma(paCronogramaDto.getIdPaCronograma());
                respuesta = sessionFacadePA.registrarCronogramaTarea(peticion);
            } else {
                PaCronogramaDTO paCronogramaRegistroDto = registrarPaCronograma(peticion.getIdProyectoInversion(),
                        peticion.getVigencia(), peticion.getSumPonderacion());
                peticion.setIdPaCronograma(paCronogramaRegistroDto.getIdPaCronograma());
                respuesta = sessionFacadePA.registrarCronogramaTarea(peticion);
            }

            if (respuesta != null && respuesta.getIdPaCronograma() != null) {
                respuesta.setIdActividadesTarea(peticion.getIdActividadesTarea());
                modificarCronogramaTareaAct(respuesta);
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_MODIFICAR_CRONOGRAMA_TAREA,
                        PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));

                String concatenador = "";
                StringBuilder builder = new StringBuilder("");
                PaCronogramaTareaDTO aux = peticionOriginal;
                while (aux.getIdTareaPadre() != null) {
                    builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));
                    aux = sessionFacadePA.consultarCronogramaTareaPorId(aux.getIdTareaPadre());
                    concatenador = NHSPDDConstantes.CARACTER_PUNTO;
                }

                if (builder.toString().equals("")) {
                    peticionOriginal.setStringCodigo(aux.getCodigoTarea().toString());
                } else {
                    String codigoNuevo = "";
                    builder.append(String.format("%s%s", concatenador, aux.getCodigoTarea().toString()));

                    String[] arreglo = builder.toString().split("\\.");
                    if (arreglo.length > 2) {
                        codigoNuevo = arreglo[2] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[1]
                                + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                    } else {
                        codigoNuevo = arreglo[1] + NHSPDDConstantes.CARACTER_PUNTO + arreglo[0];
                    }
                    peticionOriginal.setStringCodigo(codigoNuevo);
                }

                respuesta.setStringCodigo(peticionOriginal.getStringCodigo());

                PaCronogramaTareaDTO peticionModificada = sessionFacadePA.consultarCronogramaTareaPorId(peticion.getIdTarea());

                //3 Mayo
                auditoria.crearAuditoria(peticionOriginal2.toString(), auditoria.obtenerDiferencias(peticionOriginal2, peticionModificada), NHSPDDConstantes.TRANSACCION_ACTUALIZAR_PA,
                        NHSPDDConstantes.EVENTO_PA_ACTUALIZAR_CRONOGRAMA_TAREA);

            } else {
                respuesta = new PaCronogramaTareaDTO();
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(
                        NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_MODIFICAR_CRONOGRAMA_TAREA,
                                PaqueteMensajeEnum.ERRORES, peticion.getLenguaje()));
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.CODIGO_ERROR_PLAN_ACCION);
            respuesta.setMsgRespuesta(
                    NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_TIEMPO_PLAN_ACCION,
                            PaqueteMensajeEnum.MENSAJES, peticion.getLenguaje()));
        }

        return respuesta;
    }

    /**
     * Metodo para registrar un cronograma de tarea
     *
     * @param idProyectoIversion Long que contiene el id del Proyecto Iversion para filtrar la consulta
     * @param vigencia           Long que contiene la vigencia para filtrar la consulta
     * @param sumPond            Long que contiene la suma del Ponderado para filtrar la consulta
     * @return objeto de tipo PaCronogramaDTO que contiene una respuesta de exito
     * @throws SpddExceptions excepcion general de Segplan
     */
    private PaCronogramaDTO registrarPaCronograma(Long idProyectoIversion, Long vigencia, Long sumPond)
            throws SpddExceptions {
        PaCronogramaDTO peticion = new PaCronogramaDTO();
        peticion.setIdProyInversion(idProyectoIversion);
        peticion.setVigencia(vigencia);
        if (sumPond == null)
            peticion.setSumPond(0L);
        else
            peticion.setSumPond(sumPond);

        return sessionFacadePA.registrarCronograma(peticion);
    }

    /**
     * Metodo para registrar un cronograma de tarea act
     *
     * @param paCronogramaTareaDTO DTO que se desea mapear a entidad
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void modificarCronogramaTareaAct(PaCronogramaTareaDTO paCronogramaTareaDTO) throws SpddExceptions {

        List<PaCronogramaTareaActividadDTO> listaRegistradas = sessionFacadePA
                .consultarCronogramaTareaActividadPorTarea(paCronogramaTareaDTO.getIdTarea());
        for (PaCronogramaTareaActividadDTO listaRe : listaRegistradas) {
            sessionFacadePA.eliminarCronogramaTareaAct(listaRe.getIdPaTareaActividad());
        }
        if (paCronogramaTareaDTO.getIdActividadesTarea() != null) {
            String[] idActividad = paCronogramaTareaDTO.getIdActividadesTarea().split(",");
            for (int i = 0; i < idActividad.length; i++) {
                PaCronogramaTareaActividadDTO paCronogramaTareaActividadDTO = new PaCronogramaTareaActividadDTO();
                paCronogramaTareaActividadDTO.setIdActividad(Long.valueOf(idActividad[i]));
                paCronogramaTareaActividadDTO.setIdTarea(paCronogramaTareaDTO.getIdTarea());
                sessionFacadePA.registrarCronogramaTareaAct(paCronogramaTareaActividadDTO);
            }
        }
    }

    /**
     * Método que realiza la validación de la planificación vigente para saber si está en los tiempos de ingreso al módulo
     *
     * @param peticion petición a analizar
     * @return true si es válido, false si no es válido
     * @throws SpddExceptions excepcion de BD
     */
    private boolean validarFechaPlanAccion(PaProyInvAsociadoDTO peticion) throws SpddExceptions {
        boolean esValido = false;
        ReglaNegocioLsDTO tipoPlanAccion = sessionFacadeAFS.consultarReglaNegocioLsPorLlave(peticion.getTipoPlanAccion());
        GenericoDTO genericoDTO = sessionFacadePA.obtenerPaAfsPlanificacionPorIdPddYIdLsProceso(peticion.getIdPlanDesarrollo(), tipoPlanAccion.getValor());
        if (genericoDTO.getLstObjectsDTO() != null && !genericoDTO.getLstObjectsDTO().isEmpty()) {
            for (Object objectDto : genericoDTO.getLstObjectsDTO()) {
                PaAfsPlanificacionDTO planificacionDTO = (PaAfsPlanificacionDTO) objectDto;
                PaAfsPlanAperturaDTO paAfsPlanAperturaDTO = sessionFacadePA.obtenerPaAfsPlanAperturaPorCodigoEntidadYPlanificacion(peticion.getCodigoEntidad(), planificacionDTO.getIdPlanificacion());
                if (paAfsPlanAperturaDTO.getIdPlanificacion() != null) {
                    ZoneId zonaHoraria = ZoneId.of(NHSPDDConstantes.ZONA_HORARIA);
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern(NHSPDDConstantes.DATE_AND_TIME_FORMAT_WITH_MINUTES);
                    ZonedDateTime fechaFin = ZonedDateTime.parse(planificacionDTO.getFechaFinalEal() + " " + planificacionDTO.getHoraFinalEal(), formatter.withZone(zonaHoraria));
                    ZonedDateTime zonedDateTime = ZonedDateTime.of(LocalDateTime.now(), zonaHoraria);
                    if (fechaFin.isAfter(zonedDateTime)) {
                        esValido = true;
                    }
                }
            }
        }

        return esValido;
    }


}
