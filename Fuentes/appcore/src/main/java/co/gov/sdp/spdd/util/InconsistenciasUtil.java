package co.gov.sdp.spdd.util;

import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaCronogramaTareaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaInconsistenciaDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaProyInvAsociadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeBP;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadePA;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene los metodos y servicios para las utilidades de Inconsistencias
 *
 * @author eleal@sumset.com
 * @version 1.0 15/01/2021
 */
@Component
public class InconsistenciasUtil extends TipoReferenciaConversion {

    @Autowired
    private ISessionFacadePA sessionFacadePA;

    @Autowired
    private ISessionFacadeBP sessionFacadeBP;

    @Autowired
    private ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    private ObjectMapper objectMapper;

    private static final String CONST_UBICACION_INVERSION = "Ubicación de la inversión";
    private static final String CONST_CRONOGRAMA = "Cronograma de Tareas";

    private static final String CONST_TAREAS = "Tareas";

    /**
     * Metodo que permite registrar Inconsistencias de las Actividades Sin Ubicacion
     *
     * @param momento  Long que contiene el momento para filtrar el registro
     * @param vigencia Long que contiene la vigencia para filtrar el registro
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void registrarInconsistenciasActividadesSinUbicacion(Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        List<Long> idsProyInversion = sessionFacadeBP.consultarInconsistenciasGruposEtarios();
        idsProyInversion.stream().forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_UBICACION_INVERSION);
            inconsistencia.setSubModulo("Ubicaciones");
            inconsistencia.setBloqueante(1L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_ADPSUDLI);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_UBICACION_INVERSION));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {
                e.printStackTrace();
            }
        });
    }

    /**
     * Metodo que permite registrar Inconsistencias Grupos Etarios
     *
     * @param momento  Long que contiene el momento para filtrar la consulta
     * @param vigencia Long que representa la vigencia de la desagregacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void registrarInconsistenciasGruposEtarios(Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        List<Long> idsProyInversion = sessionFacadeBP.consultarInconsistenciasGruposEtarios();
        idsProyInversion.forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_UBICACION_INVERSION);
            inconsistencia.setSubModulo("Población");
            inconsistencia.setBloqueante(0L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PDICGEDEBDPSPEPDA);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_UBICACION_INVERSION));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });
    }

    /**
     * Metodo que permite registrar Inconsistencia Actividades Sin Registrar En Pa
     *
     * @param momento  Long que contiene el momento para filtrar la consulta
     * @param vigencia Long que representa la vigencia de la desagregacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void registrarInconsistenciaActividadesSinRegistrarEnPa(Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        List<Long> idsProyInversion = sessionFacadeBP.consultarProyectosDeInversionConActividadesAsociadas();
        idsProyInversion.forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_UBICACION_INVERSION);
            inconsistencia.setSubModulo("Actividades");
            inconsistencia.setBloqueante(1L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_AVEBDPSPEPDA);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_UBICACION_INVERSION));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });
    }

    /**
     * Metodo que permite registrar Inconsistencias Politicas Publicas
     *
     * @param momento  Long que contiene el momento para filtrar la consulta
     * @param vigencia Long que representa la vigencia de la desagregacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void registrarInconsistenciasPoliticasPublicas(Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        List<Long> idsProyInversion = sessionFacadeBP.consultarIncosistenciasPoliticasPublicas();
        idsProyInversion.forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_UBICACION_INVERSION);
            inconsistencia.setSubModulo("Politicas Públicas");
            inconsistencia.setBloqueante(1L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PDICPPEBDPSPEPDAA);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_UBICACION_INVERSION));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });
    }

    /**
     * Metodo que permite registrar Inconsistencias Grupos Etnicos
     *
     * @param momento  Long que contiene el momento para filtrar la consulta
     * @param vigencia Long que representa la vigencia de la desagregacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void registrarInconsistenciasGruposEtnicos(Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        List<Long> idsProyInversion = sessionFacadeBP.consultarInconsistenciaGruposEtnicos();
        idsProyInversion.forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_UBICACION_INVERSION);
            inconsistencia.setSubModulo("Población");
            inconsistencia.setBloqueante(1L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PDICGSCSDEBDPSPEPDA);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_UBICACION_INVERSION));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });
    }

    /**
     * Metodo que permite registrar Inconsistencias Proyecto Con Ponderacion
     *
     * @param idPlanDesarrollo Long que representa el identificador del plan de desarrollo distrital al cual esta relacionado
     * @param momento          Long que contiene el momento para filtrar la consulta
     * @param vigencia         Long que representa la vigencia de la desagregacion para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void registrarInconsistenciasProyectoConPonderacion(Long idPlanDesarrollo, Long momento, Long vigencia) throws SpddExceptions {
        GenericoDTO listaEntidadesGenerico = sessionFacadeAFS.consultarEntidadTodos();
        List<EntidadDTO> listaEntidades = objectMapper.convertValue(listaEntidadesGenerico.getLstObjectsDTO(), typeReferenceListEntidadDTO);
        for (EntidadDTO entidad : listaEntidades) {
            List<Long> listaProyectos = new ArrayList<>();
            PaProyInvAsociadoDTO peticion = new PaProyInvAsociadoDTO();

            peticion.setCodigoEntidad(entidad.getCodigoEntidad());
            peticion.setIdPlanDesarrollo(idPlanDesarrollo);
            GenericoDTO listaDto = sessionFacadePA.consultarTodosPaProyInvAsociadofiltrardo(peticion);
            List<PaProyInvAsociadoDTO> listaProyInvAsociadoDTOs = objectMapper.convertValue(listaDto.getLstObjectsDTO(), typeReferenceListPaProyInvAsociadoDTO);
            Double ponTotal = (double) 0;
            for (PaProyInvAsociadoDTO proyecto : listaProyInvAsociadoDTOs) {
                if (proyecto.getPonderacion() != null) {
                    ponTotal += proyecto.getPonderacion();
                    listaProyectos.add(proyecto.getIdProyInversion());
                }
            }
            if (ponTotal < 100.0) {
                registraInconsistenciasEntidadPonderacionMenor(listaProyectos, vigencia, momento);
            }
        }

    }

    /**
     * Metodo que permite registrar Inconsistencias Entidad Ponderacion Menor
     *
     * @param listaProyectos List que contiene la lista de productos para el registro
     * @param momento        Long que contiene el momento para filtrar la consulta
     * @param vigencia       Long que contiene la vigencia para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    private void registraInconsistenciasEntidadPonderacionMenor(List<Long> listaProyectos, Long vigencia, Long momento) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();

        listaProyectos.forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_UBICACION_INVERSION);
            inconsistencia.setSubModulo("Proyectos");
            inconsistencia.setBloqueante(1L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PCSDPEIA100);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_UBICACION_INVERSION));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });

    }

    /**
     * Metodo que permite registrar Inconsistencias de Proyecto Con Ponderacion Menor A 100
     *
     * @param idPlan   Long que representa el identificador del plan de
     *                 desarrollo por el cual se piensa buscar o filtrar
     * @param momento  Long que contiene el momento para filtrar la consulta
     * @param vigencia Long que contiene la vigencia para filtrar la consulta
     * @throws SpddExceptions excepcion general de Segplan
     */
    public void registrarInconsistenciasProyectoConPonderacionMenorA100(Long idPlan, Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        PaProyInvAsociadoDTO peticion = new PaProyInvAsociadoDTO();

        peticion.setIdPlanDesarrollo(idPlan);
        GenericoDTO listaDto = sessionFacadePA.consultarTodosPaProyInvAsociadofiltrardo(peticion);
        List<PaProyInvAsociadoDTO> listaProyInvAsociadoDTOs = objectMapper.convertValue(listaDto.getLstObjectsDTO(), typeReferenceListPaProyInvAsociadoDTO);

        for (PaProyInvAsociadoDTO paProyInvAsociadoDTO : listaProyInvAsociadoDTOs) {
            if (paProyInvAsociadoDTO.getSumPond() < 100) {
                PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
                inconsistencia.setModulo(CONST_UBICACION_INVERSION);
                inconsistencia.setSubModulo("Proyectos");
                inconsistencia.setBloqueante(1L);
                inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_PCPDACSEIA100);
                inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
                inconsistencia.setMomento(momento);
                inconsistencia.setVigencia(vigencia);
                inconsistencia.setIdProyInversion(paProyInvAsociadoDTO.getIdProyInversion());
                inconsistencia.setTipo(0L);
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_UBICACION_INVERSION));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            }
        }
    }

    /**
     * Funcion utilizada para generar un reporte bajo la nomenclatura de 02Cus046
     *
     * @param vigencia vigencia a filtrar
     * @param momento  momento a filtrar
     * @throws SpddExceptions excepcion general
     */
    public void generarInconsistencia02Cus46(Long vigencia, Long momento) throws SpddExceptions {
        GenericoDTO generico = sessionFacadePA.obtenerCronogramasPorVigencia(vigencia);
        ReglaNegocioLsDTO noDesagrega = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("PA_TIPO_CRONOGRAMA_DESAGREGA");
        List<PaCronogramaDTO> listaCronogramas = objectMapper.convertValue(generico.getLstObjectsDTO(), new TypeReference<List<PaCronogramaDTO>>() {
        });
        for (PaCronogramaDTO paCronogramaDTO : listaCronogramas) {
            BigDecimal pondeTotalNivel1 = new BigDecimal(0);
            GenericoDTO listaTareas = sessionFacadePA.listarTareasDePrimerNivelPorProyectoDeInversion(paCronogramaDTO.getIdProyInversion());
            List<PaCronogramaTareaDTO> listaTareasPrimerNivel = objectMapper.convertValue(listaTareas.getLstObjectsDTO(), new TypeReference<List<PaCronogramaTareaDTO>>() {
            });
            for (PaCronogramaTareaDTO tareaPrimerNivel : listaTareasPrimerNivel) {

                BigDecimal pondeTotalNivel2 = new BigDecimal(0);
                BigDecimal pondeTotalNivel3 = new BigDecimal(0);
                if (tareaPrimerNivel.getIdLsTipoTarea().equals(noDesagrega.getValor().toString()) && tareaPrimerNivel.getPonderacion() != null) {
                    pondeTotalNivel1 = pondeTotalNivel1.add(tareaPrimerNivel.getPonderacion());
                    GenericoDTO listTareasSegundoNivelGen = sessionFacadePA.consultarTareaPorTareaPadre(tareaPrimerNivel.getIdTarea());
                    List<PaCronogramaTareaDTO> listaTareasSegundoNivel = objectMapper.convertValue(listTareasSegundoNivelGen.getLstObjectsDTO(), new TypeReference<List<PaCronogramaTareaDTO>>() {
                    });
                    for (PaCronogramaTareaDTO tareaSegundoNivel : listaTareasSegundoNivel) {
                        if (tareaSegundoNivel.getIdLsTipoTarea().equals(noDesagrega.getValor().toString()) && tareaSegundoNivel.getPonderacion() != null) {
                            pondeTotalNivel2 = pondeTotalNivel2.add(tareaSegundoNivel.getPonderacion());
                            GenericoDTO listTareasTercelNivelGen = sessionFacadePA.consultarTareaPorTareaPadre(tareaSegundoNivel.getIdTarea());
                            List<PaCronogramaTareaDTO> listaTareasTercerNivel = objectMapper.convertValue(listTareasTercelNivelGen.getLstObjectsDTO(), new TypeReference<List<PaCronogramaTareaDTO>>() {
                            });
                            for (PaCronogramaTareaDTO tareaTercerNivel : listaTareasTercerNivel) {
                                if (tareaTercerNivel.getPonderacion() != null) {
                                    pondeTotalNivel3 = pondeTotalNivel3.add(tareaTercerNivel.getPonderacion());
                                }
                            }
                            if (pondeTotalNivel3.compareTo(new BigDecimal(100)) != 0) {
                                registraInconsistencia02Cus046(vigencia, momento, paCronogramaDTO.getIdProyInversion());

                            }
                            pondeTotalNivel3 = new BigDecimal(0);
                        }
                    }
                    if (pondeTotalNivel2.compareTo(new BigDecimal(100)) != 0) {
                        registraInconsistencia02Cus046(vigencia, momento, paCronogramaDTO.getIdProyInversion());

                    }
                    new BigDecimal(0);
                }
            }
            if (pondeTotalNivel1.compareTo(new BigDecimal(100)) != 0) {
                registraInconsistencia02Cus046(vigencia, momento, paCronogramaDTO.getIdProyInversion());

            }
            new BigDecimal(0);
        }
    }

    /**
     * Funcion utilizada para generar un reporte bajo la nomenclatura de 04Cus046
     *
     * @param momento  momento a mostrar
     * @param vigencia vigencia a mostrar
     * @throws SpddExceptions excepcion general
     */
    public void generarInconsistencia04Cus046(Long momento, Long vigencia) throws SpddExceptions {
        GenericoDTO generico = sessionFacadePA.obtenerCronogramasPorVigencia(vigencia);
        ReglaNegocioLsDTO noDesagrega = sessionFacadeAFS.consultarReglaNegocioLsPorLlave("PA_TIPO_CRONOGRAMA_DESAGREGA");
        List<PaCronogramaDTO> listaCronogramas = objectMapper.convertValue(generico.getLstObjectsDTO(), new TypeReference<List<PaCronogramaDTO>>() {
        });
        for (PaCronogramaDTO paCronogramaDTO : listaCronogramas) {

            GenericoDTO listaTareas = sessionFacadePA.listarTareasDePrimerNivelPorProyectoDeInversion(paCronogramaDTO.getIdProyInversion());
            List<PaCronogramaTareaDTO> listaTareasPrimerNivel = objectMapper.convertValue(listaTareas.getLstObjectsDTO(), new TypeReference<List<PaCronogramaTareaDTO>>() {
            });
            for (PaCronogramaTareaDTO tareaPrimerNivel : listaTareasPrimerNivel) {
                BigDecimal pondeTotal = new BigDecimal(0);

                if (tareaPrimerNivel.getIdLsTipoTarea().equals(noDesagrega.getValor().toString()) && tareaPrimerNivel.getPonderacion() != null) {
                    pondeTotal = pondeTotal.add(tareaPrimerNivel.getPonderacion());
                    GenericoDTO listTareasSegundoNivelGen = sessionFacadePA.consultarTareaPorTareaPadre(tareaPrimerNivel.getIdTarea());
                    List<PaCronogramaTareaDTO> listaTareasSegundoNivel = objectMapper.convertValue(listTareasSegundoNivelGen.getLstObjectsDTO(), new TypeReference<List<PaCronogramaTareaDTO>>() {
                    });
                    for (PaCronogramaTareaDTO tareaSegundoNivel : listaTareasSegundoNivel) {
                        if (tareaSegundoNivel.getIdLsTipoTarea().equals(noDesagrega.getValor().toString()) && tareaSegundoNivel.getPonderacion() != null) {
                            pondeTotal = pondeTotal.add(tareaSegundoNivel.getPonderacion());
                            GenericoDTO listTareasTercelNivelGen = sessionFacadePA.consultarTareaPorTareaPadre(tareaSegundoNivel.getIdTarea());
                            List<PaCronogramaTareaDTO> listaTareasTercerNivel = objectMapper.convertValue(listTareasTercelNivelGen.getLstObjectsDTO(), new TypeReference<List<PaCronogramaTareaDTO>>() {
                            });
                            for (PaCronogramaTareaDTO tareaTercerNivel : listaTareasTercerNivel) {
                                if (tareaTercerNivel.getPonderacion() != null) {
                                    pondeTotal = pondeTotal.add(tareaSegundoNivel.getPonderacion());
                                }
                            }
                            if (pondeTotal.compareTo(new BigDecimal(100)) != 0) {
                                registrarInconsistencia04Cus46(vigencia, momento, paCronogramaDTO.getIdProyInversion());
                            }
                            pondeTotal = new BigDecimal(0);
                        }
                    }

                }
            }

        }
    }

    /**
     * Funcion utilizada para generar un reporte bajo la nomenclatura de 04Cus046
     *
     * @param vigencia        vigencia a mostrar
     * @param momento         momento a mostrar
     * @param idProyInversion id proyecto a filtrar
     * @throws SpddExceptions excepcion general
     */

    private void registrarInconsistencia04Cus46(Long vigencia, Long momento, Long idProyInversion) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
        inconsistencia.setModulo(CONST_CRONOGRAMA);
        inconsistencia.setSubModulo(CONST_TAREAS);
        inconsistencia.setBloqueante(1L);
        inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_4_CUS046);
        inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
        inconsistencia.setMomento(momento);
        inconsistencia.setVigencia(vigencia);
        inconsistencia.setIdProyInversion(idProyInversion);
        inconsistencia.setTipo(0L);
        if (!consultarInconsitenciaExistente(inconsistencia)) {
            inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_CRONOGRAMA));
            sessionFacadePA.guardarPaInconsistencia(inconsistencia);
        }

    }

    /**
     * Funcion utilizada para generar un reporte bajo la nomenclatura de 02Cus046
     *
     * @param vigencia        vigencia a mostrar
     * @param momento         momento a mostrar
     * @param idProyInversion ID proyecto a filtrar
     * @throws SpddExceptions excepcion general
     */

    private void registraInconsistencia02Cus046(Long vigencia, Long momento, Long idProyInversion) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
        inconsistencia.setModulo(CONST_CRONOGRAMA);
        inconsistencia.setSubModulo(CONST_TAREAS);
        inconsistencia.setBloqueante(1L);
        inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_2_CUS046);
        inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
        inconsistencia.setMomento(momento);
        inconsistencia.setVigencia(vigencia);
        inconsistencia.setIdProyInversion(idProyInversion);
        inconsistencia.setTipo(0L);
        if (!consultarInconsitenciaExistente(inconsistencia)) {
            inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_CRONOGRAMA));
            sessionFacadePA.guardarPaInconsistencia(inconsistencia);
        }

    }

    /**
     * Funcion utilizada para generar un reporte bajo la nomenclatura de 01Cus046
     *
     * @param momento  momento a mostrar
     * @param vigencia vigencia a mostrar
     * @throws SpddExceptions excepcion general
     */
    public void registrarInconsistencias01Cus046(Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        List<Long> idsProyInversion = sessionFacadeBP.consultarInconsistencia01Cus046();
        idsProyInversion.forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_CRONOGRAMA);
            inconsistencia.setSubModulo(CONST_TAREAS);
            inconsistencia.setBloqueante(1L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_1_CUS046);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_CRONOGRAMA));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });
    }

    /**
     * Funcion utilizada para generar un reporte bajo la nomenclatura de 03Cus046
     *
     * @param momento  momento a mostrar
     * @param vigencia vigencia a mostrar
     * @throws SpddExceptions excepcion general
     */
    public void registrarInconsistencias03Cus046(Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        List<Long> idsProyInversion = sessionFacadeBP.consultarInconsistencia03Cus046();
        idsProyInversion.forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_CRONOGRAMA);
            inconsistencia.setSubModulo(CONST_TAREAS);
            inconsistencia.setBloqueante(1L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_3_CUS046);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_CRONOGRAMA));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });
    }

    /**
     * Funcion utilizada para generar un reporte bajo la nomenclatura de 06Cus046
     *
     * @param momento  momento a mostrar
     * @param vigencia vigencia a mostrar
     * @throws SpddExceptions excepcion general
     */

    public void registrarInconsistencias06Cus046(Long momento, Long vigencia) throws SpddExceptions {
        ReglaNegocioLsDTO estadoCerrado = reglaActiva();
        List<Long> idsProyInversion = sessionFacadeBP.consultarInconsistencia03Cus046();
        idsProyInversion.forEach(id -> {
            PaInconsistenciaDTO inconsistencia = new PaInconsistenciaDTO();
            inconsistencia.setModulo(CONST_CRONOGRAMA);
            inconsistencia.setSubModulo(CONST_TAREAS);
            inconsistencia.setBloqueante(1L);
            inconsistencia.setDescripcion(NHSPDDConstantes.INCONSISTENCIAS_PA_REPORTE_6_CUS046);
            inconsistencia.setIdLsEstadoInc(estadoCerrado.getValor());
            inconsistencia.setMomento(momento);
            inconsistencia.setVigencia(vigencia);
            inconsistencia.setIdProyInversion(id);
            inconsistencia.setTipo(0L);
            try {
                if (!consultarInconsitenciaExistente(inconsistencia)) {
                    inconsistencia.setConsecutivo(consultarConsecutivoPorModulo(CONST_CRONOGRAMA));
                    sessionFacadePA.guardarPaInconsistencia(inconsistencia);
                }
            } catch (SpddExceptions e) {

                e.printStackTrace();
            }
        });
    }

    /**
     * Funcion que permite consultar Inconsitencia Existente
     *
     * @param peticion objeto de tipo PaInconsistenciaDTO que contiene el filtro para la consulta
     * @return un objeto de tipo GenericoDTO que contiene la informacion filtrada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public boolean consultarInconsitenciaExistente(PaInconsistenciaDTO peticion) throws SpddExceptions {
        GenericoDTO listaInconsitencias = sessionFacadePA.consultarTodasPaInconsistenciafiltrardo(peticion);
        return !listaInconsitencias.getLstObjectsDTO().isEmpty();
    }

    /**
     * Funcion que permite consultar Consecutivo Por Modulo
     *
     * @param modulo String que contiene el modulo para  filtrar la consulta
     * @return Long que contiene el consecutivo filtrado
     * @throws SpddExceptions excepcion general de Segplan
     */
    public Long consultarConsecutivoPorModulo(String modulo) throws SpddExceptions {
        PaInconsistenciaDTO inconsistenciaDTO = new PaInconsistenciaDTO();
        inconsistenciaDTO.setModulo(modulo);
        inconsistenciaDTO.setColumnaOrdenar("consecutivo");
        inconsistenciaDTO.setTipoOrden("desc");
        GenericoDTO listaInconsitencias = sessionFacadePA.consultarTodasPaInconsistenciafiltrardo(inconsistenciaDTO);
        if (listaInconsitencias.getLstObjectsDTO().isEmpty()) {
            return 1L;
        } else {
            PaInconsistenciaDTO pa = (PaInconsistenciaDTO) listaInconsitencias.getLstObjectsDTO().get(0);
            return pa.getConsecutivo() + 1L;
        }
    }

    /**
     * Funcion que contiene la regla Activa
     *
     * @return objeto de tipo ReglaNegocioLsDTO que contiene la regla activa solicitada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public ReglaNegocioLsDTO reglaActiva() throws SpddExceptions {
        return sessionFacadeAFS.consultarReglaNegocioLsPorLlave("PA_INCONSISTENCIA_ACTIVA");
    }
}
