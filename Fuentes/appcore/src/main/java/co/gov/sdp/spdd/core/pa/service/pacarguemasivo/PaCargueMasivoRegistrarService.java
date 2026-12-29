/**
 *
 */
package co.gov.sdp.spdd.core.pa.service.pacarguemasivo;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.*;
import co.gov.sdp.spdd.core.controller.carga.ArchivoProcesadoCargaController;
import co.gov.sdp.spdd.core.pa.iservice.pacarguemasivo.IPaCargueMasivoRegistrarService;
import co.gov.sdp.spdd.core.service.carga.ArchivoProcesadoCargaRegistrar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IArchivoProcesadoServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.pa.*;
import co.gov.sdp.spdd.data.mapper.ArchivoProcesadoMapper;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadeAFS;
import co.gov.sdp.spdd.data.sesionfacade.impl.SessionFacadePA;
import co.gov.sdp.spdd.util.AuditoriaUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Clase contiene los metodos y servicio para el registro de Cargue masivo archivo PA
 *
 * @author Nicolas Zuluaga
 * @version 1.0 18/02/2021
 */
@Service
public class PaCargueMasivoRegistrarService implements IPaCargueMasivoRegistrarService {

    /**
     * Objeto para realizar las operaciones CRUD de archivos procesados
     */
    @Autowired
    IArchivoProcesadoServiceRepo archivoProcesadoServiceRepo;

    /**
     * Objeto para realizar las operaciones CRUD de informacion presupuestal
     */
    @Autowired
    IPaActUbiEtarioServiceRepo paActUbiEtarioServiceRepo;

    /**
     *
     */
    @Autowired
    IPaActUbiEtarioAnualServiceRepo paActUbiEtarioAnualServiceRepo;

    /**
     *
     */
    @Autowired
    IPaActUbiDesagregacionServiceRepo paActUbiDesagregacionServiceRepo;

    /**
     *
     */
    @Autowired
    IPaActUbiSegPobServiceRepo paActUbiSegPobServiceRepo;

    /**
     *
     */
    @Autowired
    IPaActUbiSegCondServiceRepo paActUbiSegCondServiceRepo;

    /**
     *
     */
    @Autowired
    IPaActUbiSegMagServiceRepo paActUbiSegMagServiceRepo;

    /**
     *
     */
    @Autowired
    IPaActUbiSegMagVigServiceRepo paActUbiSegMagVigServiceRepo;

    /**
     *
     */
    @Autowired
    SessionFacadeAFS sessionFacadeAFS;

    /**
     *
     */
    @Autowired
    SessionFacadePA sessionFacadePA;

    /**
     * Objeto que permite el mapeo de componente de gestion
     */
    @Autowired
    ArchivoProcesadoMapper archivoProcesadoMapper;

    /**
     *
     */
    @Autowired
    GestionarArchivos gestionarArchivos;

    /**
     *
     */
    @Autowired
    SPDDLogger spddLogger;

    /**
     *
     */
    @Autowired
    AuditoriaUtil auditoria;

    @Override
    public CarguePlanoDTO cargarArchivoProcesado(InputStream archivo, CargaAchivoDTO peticion) throws IOException, SpddExceptions, DataAccessException {
        ArchivoProcesadoDTO archivoProcesadoDTO = new ArchivoProcesadoDTO();
        CarguePlanoDTO respuesta = new CarguePlanoDTO();
        List<RegistroArchivoDTO> listaRegistroArchivoDTO = new ArrayList<>();
        HashMap<String, String> camposAdicionales = new HashMap<>();
        StringBuilder detalleArchivo = new StringBuilder();
        ConfiguracionCargueArchivoDTO configCargueArchivoDTO = new ConfiguracionCargueArchivoDTO();
        configCargueArchivoDTO.setIdLsTema(peticion.getTema());
        configCargueArchivoDTO.setIdLsModulo(peticion.getModulo());
        boolean archivoConErrores = false;
        boolean archivoConErrorEnEstructura = false;
        String error;

        ConfiguracionCargueArchivoDTO resArchivoDTO = sessionFacadeAFS.buscarIdLsModuloYIdLsTema(configCargueArchivoDTO);

        int totalRegistros = 0;
        int totalRegistrosConError = 0;
        int totalRegistrosActualizados = 0;
        int totalRegistrosInsertados = 0;
        int totalRegistrosConErrorDeEstructructura = 0;

        if (resArchivoDTO != null && resArchivoDTO.getIdConfigCargue() != null) {
            List<FilesDTO> archivoLeido = gestionarArchivos.leerArchivo(archivo, NHSPDDConstantes.CARACTER_PUNTOYCOMA);

            totalRegistros = archivoLeido.size();
            TablasDTO tablaDTO = gestionarArchivos.xmlStringToDTO(resArchivoDTO.getConfiguracion());
            List<FilesDTO> result = gestionarArchivos.comparaArchivosXML(archivoLeido, tablaDTO.getColumnas());

            /*Consulta JOIN*/
            int flagQueryJoin = 0;
            int resultados = 0;
            List<String> lstQueryJoin = obtenerCamposQueryJoin(result, tablaDTO.getColumnas());

            if (lstQueryJoin.size() == 1) {
                flagQueryJoin += 1;
                String sqlBuscar = armarQueryJoin(lstQueryJoin);
                resultados = sessionFacadeAFS.buscarSql(sqlBuscar);
                flagQueryJoin = resultados > 0 ? flagQueryJoin + 1 : flagQueryJoin;
            }

            if (flagQueryJoin == 0 || flagQueryJoin == 2) {

                validarLlavesForaneas(result, tablaDTO.getColumnas());

                int resultQuery = 0;
                int resultInsert = 0;

                archivoProcesadoDTO.setDetalle(NHSPDDConstantes.DESCRIPCION_NA);
                archivoProcesadoDTO.setCodigoUsuario(peticion.getUsuario());
                archivoProcesadoDTO.setNombreArchivo(peticion.getNombreArchivo());
                archivoProcesadoDTO = guardarArchivoProcesado(archivoProcesadoDTO, resArchivoDTO.getIdConfigCargue().longValue());

                if (archivoProcesadoDTO != null && archivoProcesadoDTO.getIdArchivo() > 0) {
                    for (FilesDTO filesDTO : result) {
                        RegistroArchivoDTO registroArchivoDTO = new RegistroArchivoDTO();
                        error = NHSPDDConstantes.DESCRIPCION_NA;
                        if (!filesDTO.isTieneError()) {
                            resultQuery = sessionFacadeAFS.buscarSql(armarSqlBuscarValidacion(filesDTO.getErroresPorCampoDTO(), tablaDTO.getNombreTabla()));
                            String strSql = resultQuery > 0 ? armarUpdateSql(filesDTO.getErroresPorCampoDTO(), tablaDTO.getNombreTabla(), archivoProcesadoDTO.getIdArchivo()) : armarInsertSQL(filesDTO.getErroresPorCampoDTO(), tablaDTO.getNombreTabla(), archivoProcesadoDTO.getIdArchivo());
                            resultInsert = ejecutarJDBCTemplateSQL(strSql);

                            if (resultInsert > 0) {
                                if (resultQuery > 0) {
                                    totalRegistrosActualizados += 1;
                                } else {
                                    totalRegistrosInsertados += 1;
                                }
                                camposAdicionales = filesDTO.getMapCampos();
                                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_LINEA_ARCHIVO_PLANO, PaqueteMensajeEnum.MENSAJES, null), NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);
                            } else {
                                totalRegistrosConError += 1;
                                archivoConErrores = true;
                                camposAdicionales = filesDTO.getMapCampos();
                                error = NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA_SQL, PaqueteMensajeEnum.ERRORES, null);

                                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_LINEA_ARCHIVO, PaqueteMensajeEnum.ERRORES, null), NHSPDDConstantes.SEVERIDAD_FATAL, ArchivoProcesadoCargaRegistrar.class);
                            }
                        } else {
                            if (filesDTO.getDescripcionErrorFila().contains(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_REGISTRO_ESTRUCTURA_INCORRECTA_ARCHIVO_PLANO, PaqueteMensajeEnum.ERRORES))) {
                                totalRegistrosConErrorDeEstructructura += 1;
                            }
                            totalRegistrosConError += 1;
                            archivoConErrores = true;

                            if (filesDTO.getMapCampos() != null) {
                                camposAdicionales = filesDTO.getMapCampos();
                            }
                            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_LINEA_ARCHIVO_PLANO, PaqueteMensajeEnum.ERRORES, null), NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
                        }
                        camposAdicionales.put(NHSPDDConstantes.CARGUE_ARCHIVO_NUMLINEA, String.valueOf(filesDTO.getNumLinea()));
                        error = error.equals(NHSPDDConstantes.DESCRIPCION_NA) ? filesDTO.getDescripcionErrorFila() : error;
                        camposAdicionales.put(NHSPDDConstantes.CARGUE_ARCHIVO_ERROR, error);
                        String msgError = "";

                        if (filesDTO.isTieneError() || resultInsert < 0) {
                            msgError = NHSPDDConstantes.CARGUE_ARCHIVO_CON_ERROR;
                        } else if (resultQuery > 0) {
                            msgError = NHSPDDConstantes.CARGUE_ARCHIVO_ACTUALIZADO;
                        } else {
                            msgError = NHSPDDConstantes.CARGUE_ARCHIVO_INSERTADO;
                        }
                        camposAdicionales.put(NHSPDDConstantes.CARGUE_ARCHIVO_RESULTADO_CARGUE, msgError.toUpperCase());
                        registroArchivoDTO.setMapCampos(filesDTO.getMapCampos());
                        listaRegistroArchivoDTO.add(registroArchivoDTO);

                        if (!filesDTO.getDescripcionErrorFila().equals("")) {
                            detalleArchivo.append(filesDTO.getDescripcionErrorFila()).append("\n");
                        }
                    }
                    String detalleArchivoAux = String.format("Total registros del archivo: %d \n" + "Total registros con error: %d \n" + "Total registros encontrados o actualizados: %d \n" + "Total registros insetados: %d \n", totalRegistros, totalRegistrosConError, totalRegistrosActualizados, totalRegistrosInsertados);
                    if (detalleArchivo.toString().equals("")) {
                        if (totalRegistros == 0) {
                            archivoConErrores = true;

                            if (totalRegistros == totalRegistrosConErrorDeEstructructura) {
                                archivoConErrorEnEstructura = true;
                            }
                        } else {
                            detalleArchivo = new StringBuilder(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO, PaqueteMensajeEnum.MENSAJES, null));
                            detalleArchivo = new StringBuilder(String.format("%s%n%s", detalleArchivo.toString(), detalleArchivoAux));
                        }
                    } else {
                        if (totalRegistros == totalRegistrosConErrorDeEstructructura) {
                            detalleArchivo = new StringBuilder(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_ESTRUCTURA_ARCHIVO_PLANO, PaqueteMensajeEnum.ERRORES, null));
                            archivoConErrorEnEstructura = true;
                        }
                        detalleArchivo = new StringBuilder(String.format("%s%s", detalleArchivoAux, detalleArchivo.toString()));
                    }
                    if (!archivoConErrorEnEstructura) {
                        archivoProcesadoDTO.setDetalle(detalleArchivo.toString());
                        ArchivoProcesadoDTO original = sessionFacadeAFS.consultarArchivoProcesadoPorId(archivoProcesadoDTO.getIdArchivo());
                        ArchivoProcesadoDTO modificado = guardarArchivoProcesado(archivoProcesadoDTO, resArchivoDTO.getIdConfigCargue().longValue());
                        auditoria.crearAuditoria(original.toString(), auditoria.obtenerDiferencias(original, modificado), NHSPDDConstantes.TRANSACCION_CREAR_AFS, "CARGAR_ARCHIVOS_PLANOS");
                    } else {
                        eliminarArchivoProcesado(archivoProcesadoDTO.getIdArchivo());
                    }
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);

                    if (archivoConErrores) {
                        if (totalRegistros == totalRegistrosConErrorDeEstructructura) {
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_ESTRUCTURA_ARCHIVO_PLANO, PaqueteMensajeEnum.ERRORES, null));

                            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_ESTRUCTURA_ARCHIVO_PLANO, PaqueteMensajeEnum.ERRORES, null), NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);

                            NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_ESTRUCTURA_ARCHIVO_PLANO, PaqueteMensajeEnum.ERRORES, null);
                        } else {
                            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_CON_ERROR_EN_LINEAS, PaqueteMensajeEnum.MENSAJES, null));

                            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_CON_ERROR_EN_LINEAS, PaqueteMensajeEnum.MENSAJES, null), NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);
                        }
                    } else {
                        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_LEER_ARCHIVO_PLANO, PaqueteMensajeEnum.MENSAJES, null));
                        spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_EXITO_LEER_ARCHIVO_PLANO, PaqueteMensajeEnum.MENSAJES, null), NHSPDDConstantes.SEVERIDAD_INFO, ArchivoProcesadoCargaRegistrar.class);
                    }
                } else {
                    respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                    respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_ARCHIVO_DB, PaqueteMensajeEnum.ERRORES, null));
                    spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_GUARDAR_ARCHIVO_DB, PaqueteMensajeEnum.ERRORES, null), NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
                }
            } else {
                respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
                respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUES_MASIVOS_ERROR_QUERYJOIN_NO_EXISTE, PaqueteMensajeEnum.ERRORES, null));
                spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUES_MASIVOS_ERROR_QUERYJOIN_NO_EXISTE, PaqueteMensajeEnum.ERRORES, null), NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
            }
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_NO_EXISTE_XML, PaqueteMensajeEnum.ERRORES, null));
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_NO_EXISTE_XML, PaqueteMensajeEnum.ERRORES, null), NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
        }
        respuesta.setTotalRegistros(totalRegistros);
        respuesta.setTotalRegistrosActualizados(totalRegistrosActualizados);
        respuesta.setTotalRegistrosConError(totalRegistrosConError);
        respuesta.setTotalRegistrosInsertados(totalRegistrosInsertados);

        if (totalRegistros == totalRegistrosConErrorDeEstructructura) {
            List<RegistroArchivoDTO> listaRegistroArchivoDTOAux = new ArrayList<>();
            listaRegistroArchivoDTOAux.add(new RegistroArchivoDTO());
            respuesta.setListaRegistroArchivoDTO(listaRegistroArchivoDTOAux);
        } else {
            respuesta.setListaRegistroArchivoDTO(listaRegistroArchivoDTO);
        }
        return respuesta;
    }

    /**
     * Método para crear la consulta que retorna el campo ID_PA_UBICACION
     *
     * @param filtro list que contiene los filtros para el cargue
     * @return String con la consulta armada para ser ejecutada.
     */
    private String armarQueryJoin(List<String> filtro) {
        String result = "";
        if (filtro.size() < 6) {
            result = NHSPDDConstantes.DESCRIPCION_NA;
        } else {
            result = "SELECT UBI.ID_PA_UBICACION " + "FROM SPDD_BP_PROYECTO_INVERSION PROY " + "INNER JOIN SPDD_PDD PDD ON PDD.ID_PLAN_DESARROLLO = PROY.ID_PLAN_DESARROLLO " + "INNER JOIN SPDD_BP_PROY_INV_ESPECIF PROYESP ON PROYESP.ID_PROY_INVERSION = PROY.ID_PROY_INVERSION " + "INNER JOIN SPDD_BP_PROY_INV_META_PLAN PROY_METAPLAN ON PROY_METAPLAN.ID_PROY_OBJ_ESPECIF = PROYESP.ID_PROY_OBJ_ESPECIF " + "INNER JOIN SPDD_BP_PROY_INV_PRODUCTO PROY_PROD ON PROY_PROD.ID_PROY_META_PLAN = PROY_METAPLAN.ID_PROY_META_PLAN " + "INNER JOIN SPDD_BP_PROY_INV_ACTIVIDAD PROY_ACTI ON PROY_ACTI.ID_PRODUCTO = PROY_PROD.ID_PRODUCTO " + "INNER JOIN SPDD_PA_ACTIVIDAD_ASOCIADA ACT_ASO ON ACT_ASO.ID_ACTIVIDAD = PROY_ACTI.ID_ACTIVIDAD " + "INNER JOIN SPDD_PA_ACT_UBICACION UBI ON UBI.ID_PA_ACTIVIDAD = ACT_ASO.ID_PA_ACTIVIDAD " + "WHERE PROY.CODIGO = " + filtro.get(0) + " AND PROY_ACTI.CONSECUTIVO = " + filtro.get(1) + " AND PROY.ID_PLAN_DESARROLLO = " + filtro.get(2) + " AND PROY.CODIGO_ENTIDAD = " + filtro.get(3) + " AND (PDD.YEAR_INICIO>= " + filtro.get(4) + " OR PDD.YEAR_FINAL<= " + filtro.get(4) + ")" + " AND UBI.ID_PA_UBICACION = " + filtro.get(5);
        }
        return result;
    }

    /**
     * Metodo que permite armar e insertar un SQL
     *
     * @param lstCampos   List que contiene los campos
     * @param nombreTabla String que contiene el nombre de la tabla
     * @param idArchivo   Long que contiene el id del archivo
     * @return String que contiene el sql armado
     */
    private String armarInsertSQL(List<ErroresPorCampoDTO> lstCampos, String nombreTabla, Long idArchivo) {
        String result = "INSERT INTO " + nombreTabla;
        StringBuilder fields = new StringBuilder("(");
        StringBuilder values = new StringBuilder("VALUES(");

        for (int i = 0; i < lstCampos.size(); i++) {
            if (lstCampos.get(i).getTipoDato().equals("CHAR") || lstCampos.get(i).getTipoDato().equals("URL")) {
                values.append("'").append(lstCampos.get(i).getValorCampo()).append("'");
            } else if (lstCampos.get(i).getTipoDato().equals("DATE")) {
                values.append(NHSPDDConstantes.SQL_TO_DATE).append(lstCampos.get(i).getValorCampo()).append("','").append(NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY).append("')");
            } else {
                values.append(lstCampos.get(i).getValorCampo());
            }

            if (i == lstCampos.size() - 1) {
                fields.append(lstCampos.get(i).getNombreCampo()).append(", ID_ARCHIVO)");
                values.append(", ").append(idArchivo).append(")");
            } else {
                fields.append(lstCampos.get(i).getNombreCampo()).append(", ");
                values.append(", ");
            }
        }
        result = result + " " + fields + " " + values;
        return result;
    }

    /**
     * Metodo que permite armar un sql y buscar la llave foranea
     *
     * @param nombreTabla nombre de la tabla en la bd
     * @param nombreLlave nombre de la llave foranea
     * @param valor       valor a asignar a la llave
     * @return String que contiene el sql armado con la llave foranea
     */
    private String armarSQLBuscarForanea(String nombreTabla, String nombreLlave, String valor) {
        return NHSPDDConstantes.SQL_SELECT_FROM + nombreTabla + NHSPDDConstantes.SQL_WHERE + nombreLlave + " = " + valor;
    }

    /**
     * Metodo que permite armar Sql y Buscar la Validacion
     *
     * @param lstCampos   lista de campos para armar el sql
     * @param nombreTabla nombre de la tabla en la bd
     * @return String que contiene el sql armado
     */
    private String armarSqlBuscarValidacion(List<ErroresPorCampoDTO> lstCampos, String nombreTabla) {
        String result = NHSPDDConstantes.SQL_SELECT_FROM + nombreTabla + NHSPDDConstantes.SQL_WHERE;
        StringBuilder camposValidarSQL = new StringBuilder();
        String valorCampo = "";

        List<ErroresPorCampoDTO> camposValidar = lstCampos.stream().filter(ErroresPorCampoDTO::isEsValidacion).collect(Collectors.toList());

        if (!camposValidar.isEmpty()) {

            for (int i = 0; i < camposValidar.size(); i++) {
                if (camposValidar.get(i).getTipoDato().equals("CHAR") || camposValidar.get(i).getTipoDato().equals("URL")) {
                    valorCampo = "'" + camposValidar.get(i).getValorCampo() + "'";
                } else if (camposValidar.get(i).getTipoDato().equals("DATE")) {
                    valorCampo = NHSPDDConstantes.SQL_TO_DATE + camposValidar.get(i).getValorCampo() + "','" + NHSPDDConstantes.FORMAT_DATE_SHORT_WITH_SLASH_DMY + "')";
                } else {
                    valorCampo = camposValidar.get(i).getValorCampo();
                }
                camposValidarSQL.append(i == camposValidar.size() - 1 ? camposValidar.get(i).getNombreCampo() + " = " + valorCampo : camposValidar.get(i).getNombreCampo() + " = " + valorCampo + " AND ");
            }
        }
        return result + camposValidarSQL;
    }

    /**
     * Metodo que permite armar un sql de actualizacion
     *
     * @param lstCampos   lista de campos para armar el sql
     * @param nombreTabla nombre de la tabla en la bd
     * @param idArchivo   Long que contiene el id del archivo
     * @return String que contiene el sql armado
     */
    private String armarUpdateSql(List<ErroresPorCampoDTO> lstCampos, String nombreTabla, Long idArchivo) {
        return armarInsertSQL(lstCampos, nombreTabla, idArchivo);
    }

    /**
     * Metodo que permite ejecutar JDBC Template SQL
     *
     * @param strSql String que contiene el sql
     * @return valor numerico que representa el resultado de la consulta
     */
    private int ejecutarJDBCTemplateSQL(String strSql) {
        try {
            return sessionFacadeAFS.guardarSql(strSql);
        } catch (DataAccessException | SpddExceptions e) {

            return -1;
        }
    }

    /**
     * metodo que permite eliminar Archivo Procesado
     *
     * @param idArchivo Long que contiene el id del archivo a eliminar
     */
    private void eliminarArchivoProcesado(Long idArchivo) {
        ArchivoProcesadoDTO archivoProcesado;
        try {
            archivoProcesado = sessionFacadeAFS.consultarArchivoProcesadoPorId(idArchivo);

            if (archivoProcesado != null && archivoProcesado.getIdArchivo() != null) {
                sessionFacadeAFS.eliminarArchivoProcesado(archivoProcesado.getIdArchivo());
            }
        } catch (SpddExceptions e) {
            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_EXCEPCION_GENERICA, ""), NHSPDDConstantes.SEVERIDAD_FATAL, ArchivoProcesadoCargaController.class);
        }
    }

    /**
     * Metodo que permite guardar Archivo Procesado
     *
     * @param archivoProcesadoDTO objeto de tipo ArchivoProcesadoDTO que contiene el archivo procesado
     * @param idConfigCargue      Long que contiene el id de la configuracion para el cargue
     * @return un objeto de tipo archivoProcesadoDTO que contiene el cargue
     */
    private ArchivoProcesadoDTO guardarArchivoProcesado(ArchivoProcesadoDTO archivoProcesadoDTO, Long idConfigCargue) {
        try {
            archivoProcesadoDTO.setEstado("1");
            archivoProcesadoDTO.setIdConfigCargue(idConfigCargue);
            archivoProcesadoDTO = sessionFacadeAFS.guardarArchivoProcesado(archivoProcesadoDTO);
        } catch (SpddExceptions e) {
            archivoProcesadoDTO.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            archivoProcesadoDTO.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_ERROR_VALIDACION, PaqueteMensajeEnum.ERRORES, ""));
        }
        return archivoProcesadoDTO;
    }

    /**
     * Metodo que permite validar Llaves Foraneas
     *
     * @param result      Lista de campos
     * @param lstColumnas lista de columnas
     */
    private void validarLlavesForaneas(List<FilesDTO> result, List<ColumnasDTO> lstColumnas) {
        result.stream().filter(fileDTOAux -> !fileDTOAux.isTieneError()).collect(Collectors.toList()).forEach(fileDTOAux -> {
            int i = 0;
            for (String lineaAux : fileDTOAux.getLinea()) {
                final int numero = i + 1;
                ColumnasDTO columnasDTOAux = lstColumnas.stream().filter(item -> item.getPosicion() == numero).collect(Collectors.toList()).get(0);

                if (Boolean.TRUE.equals(columnasDTOAux.getEsLlaveForanea())) {
                    String sqlBuscar = armarSQLBuscarForanea(columnasDTOAux.getNombreTablaDeLlaveForanea(), columnasDTOAux.getNombreCampoLlavePrincipalDeTablaForanea(), lineaAux);
                    int resultados;
                    try {
                        resultados = sessionFacadeAFS.buscarSql(sqlBuscar);
                        if (resultados == 0) {
                            fileDTOAux.setTieneError(true);
                            if (fileDTOAux.getDescripcionErrorFila().equals("")) {
                                fileDTOAux.setDescripcionErrorFila(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_NO_EXISTE_LLAVE_FORANEA, PaqueteMensajeEnum.MENSAJES), columnasDTOAux.getNombreCampo()));
                            } else {
                                fileDTOAux.setDescripcionErrorFila(fileDTOAux.getDescripcionErrorFila() + NHSPDDConstantes.CARACTER_PUNTOYCOMA + String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_NO_EXISTE_LLAVE_FORANEA, PaqueteMensajeEnum.MENSAJES), columnasDTOAux.getNombreCampo()));
                            }
                        }
                    } catch (DataAccessException | SpddExceptions e) {
                        if (fileDTOAux.getDescripcionErrorFila().equals("")) {
                            fileDTOAux.setDescripcionErrorFila(String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_NOMBRETABLAFORANEA_Y_NOMBRELLAVEPRINCIPALDETABLAFORANEA, PaqueteMensajeEnum.MENSAJES), columnasDTOAux.getNombreTablaDeLlaveForanea(), columnasDTOAux.getNombreCampoLlavePrincipalDeTablaForanea()));
                        } else {
                            fileDTOAux.setDescripcionErrorFila(fileDTOAux.getDescripcionErrorFila() + NHSPDDConstantes.CARACTER_PUNTOYCOMA + String.format(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_VALIDACION_NOMBRETABLAFORANEA_Y_NOMBRELLAVEPRINCIPALDETABLAFORANEA, PaqueteMensajeEnum.MENSAJES), columnasDTOAux.getNombreTablaDeLlaveForanea(), columnasDTOAux.getNombreCampoLlavePrincipalDeTablaForanea()));
                        }
                    }
                }
                i++;
            }
        });
    }

    /**
     * Metodo que permite obtener Campos Query Join
     *
     * @param result      Lista de campos
     * @param lstColumnas lista de columnas
     * @return List que contiene el join construido
     */
    private List<String> obtenerCamposQueryJoin(List<FilesDTO> result, List<ColumnasDTO> lstColumnas) {
        List<String> lstQueryJoin = new ArrayList<>();
        result.stream().filter(fileDTOAux -> !fileDTOAux.isTieneError()).collect(Collectors.toList()).forEach(fileDTOAux -> {
            int i = 0;
            for (String lineaAux : fileDTOAux.getLinea()) {
                final int numero = i + 1;
                ColumnasDTO columnasDTOAux = lstColumnas.stream().filter(item -> item.getPosicion() == numero).collect(Collectors.toList()).get(0);

                if (columnasDTOAux.getNombreTablaDeLlaveForanea().equals("QUERY_JOIN")) {
                    lstQueryJoin.add(lineaAux);
                }
                i++;
            }
        });
        return lstQueryJoin;
    }
}
