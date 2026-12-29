package co.gov.sdp.spdd.core.service.carga;

import co.gov.sdp.nhspdd.common.dto.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.*;
import co.gov.sdp.spdd.core.iservice.carga.IArchivoProcesadoCargaConsultar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IArchivoProcesadoServiceRepo;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IEntidadServiceRepo;
import co.gov.sdp.spdd.data.mapper.ArchivoProcesadoMapper;
import co.gov.sdp.spdd.data.model.afs.ArchivoProcesado;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Esta clase implementa todos los metodos de consulta de archivoProcesado
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class ArchivoProcesadoCargaConsultar implements IArchivoProcesadoCargaConsultar {

    /**
     * Objeto que me trae consultar especificas de la entidad
     */
    @Autowired
    IArchivoProcesadoServiceRepo archivoProcesadoServiceRepo;

    /**
     * Objeto que permite el mapeo de componente de gestion
     */
    @Autowired
    ArchivoProcesadoMapper archivoProcesadoMapper;

    /**
     * Objeto que contiene metodos de consultas especificas de entidadServiceRepo
     */
    @Autowired
    IEntidadServiceRepo entidadServiceRepo;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ISessionFacadeAFS sessionFacadeAFS;

    @Autowired
    GestionarArchivos gestionarArchivos;

    @Autowired
    ObjectMapper objectMapper;

    @Override
    public GenericoDTO obtenerArchivosProcesadosTodos() throws SpddExceptions {

        GenericoDTO respuesta = new GenericoDTO();

        List<ArchivoProcesado> lista = archivoProcesadoServiceRepo.obtenerTodos();

        List<ArchivoProcesadoDTO> listaRespuesta = archivoProcesadoMapper.ArchivoProcesadoEntitiesToDTO(lista);

        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(200);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ARCHIVOS_PLANOS_CARGADOS_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPaginado(ArchivoProcesadoDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAFS.consultarArchivoProcesadoPorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_ARCHIVOS_PLANOS_CARGADOS_CORRECTO, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public CarguePlanoDTO consultarRegistrosCargadosDeArchivoPlano(ArchivoProcesadoDTO peticion) throws SpddExceptions {
        CarguePlanoDTO respuesta = new CarguePlanoDTO();
        ConfiguracionCargueArchivoDTO configCargueArchivoDTO = new ConfiguracionCargueArchivoDTO();
        configCargueArchivoDTO.setIdLsTema(peticion.getIdLsTema());
        configCargueArchivoDTO.setIdLsModulo(peticion.getIdLsModulo());
        ConfiguracionCargueArchivoDTO resArchivoDTO = sessionFacadeAFS.buscarIdLsModuloYIdLsTema(configCargueArchivoDTO);

        if (resArchivoDTO != null && resArchivoDTO.getIdConfigCargue() != null) {

            TablasDTO tablaDTO = gestionarArchivos.xmlStringToDTO(resArchivoDTO.getConfiguracion());

            respuesta = cargarRegistrosDeArchivo(peticion.getIdArchivo(), tablaDTO);
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_CORRECTAMENTE, PaqueteMensajeEnum.MENSAJES, null));
        } else {
            respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);
            respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_NO_EXISTE_XML, PaqueteMensajeEnum.ERRORES, null));

            spddLogger.mensajeLogger(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_CARGUE_ARCHIVO_ERROR_NO_EXISTE_XML, PaqueteMensajeEnum.ERRORES, null), NHSPDDConstantes.SEVERIDAD_ERROR, ArchivoProcesadoCargaRegistrar.class);
        }

        return respuesta;
    }

    /**
     * Metodo que permite hacer el cargue de los registros cargados desde un archivo por medio del id y la estructura del
     * archivo XML represntado en el objeto TablasDTO
     *
     * @param idArchivo Long que representa el identificador del archivo al cual se le van a buscar los registros
     * @param tablaDTO  objeto de tipo TablasDTO con la estructura del archivo XML
     * @return un objeto tipo CarguePlano con la informacion correspondiente
     * @throws SpddExceptions excepcion general de Segplan
     */
    private CarguePlanoDTO cargarRegistrosDeArchivo(Long idArchivo, TablasDTO tablaDTO) throws SpddExceptions {
        CarguePlanoDTO respuesta = new CarguePlanoDTO();

        List<RegistroArchivoDTO> listaRegistroArchivoDTO = new ArrayList<>();
        LinkedHashMap<String, String> mapaValores = new LinkedHashMap<>();

        String query = armarSQLBuscarRegistrosDeArchivo(tablaDTO.getNombreTabla(), idArchivo);
        List<Map<String, Object>> resultados = sessionFacadeAFS.ejecutarBuscarSql(query);

        if (resultados.isEmpty()) {
            for (ColumnasDTO columnaDTOAux : tablaDTO.getColumnas()) {
                mapaValores.put(columnaDTOAux.getNombreCampo(), "");
            }
            RegistroArchivoDTO registroArchivoDTOAux = new RegistroArchivoDTO();
            registroArchivoDTOAux.setMapCampos(mapaValores);
            listaRegistroArchivoDTO.add(registroArchivoDTOAux);
        } else {
            for (Map<String, Object> resultadoAux : resultados) {
                mapaValores = new LinkedHashMap<>();

                for (ColumnasDTO columnaDTOAux : tablaDTO.getColumnas()) {
                    // RCOSTA - 19216
                    if (resultadoAux.get(columnaDTOAux.getNombreCampo()) == null) {
                        mapaValores.put(columnaDTOAux.getNombreCampo(), "");
                    } else {
                        String valorCampo = resultadoAux.get(columnaDTOAux.getNombreCampo()).toString();
                        if (columnaDTOAux.getTipoDato() != null && columnaDTOAux.getTipoDato().equalsIgnoreCase("DATE") && !valorCampo.isEmpty()) {
                            valorCampo = valorCampo.substring(0, 11);
                        }
                        mapaValores.put(columnaDTOAux.getNombreCampo(), valorCampo);
                    }
                    //------------------------------------------------------------
                }
                RegistroArchivoDTO registroArchivoDTOAux = new RegistroArchivoDTO();
                registroArchivoDTOAux.setMapCampos(mapaValores);
                listaRegistroArchivoDTO.add(registroArchivoDTOAux);
            }
        }

        respuesta.setListaRegistroArchivoDTO(listaRegistroArchivoDTO);
        return respuesta;

    }

    /**
     * Metodo que se encarga de armar la QUERY o SQL para buscar los registros cargados de un archivo segun la tabla
     *
     * @param nombreTabla String que representa el nombre de la tabla donde se van a buscar los registros cargados desde un archivo
     * @param idArchivo   Long que representa el id del archivo del cual se van a buscar los registros
     * @return un string que contiene el sql de registro
     */
    private String armarSQLBuscarRegistrosDeArchivo(String nombreTabla, Long idArchivo) {

        return NHSPDDConstantes.SQL_SELECT_FROM + nombreTabla + " WHERE ID_ARCHIVO =" + idArchivo.toString();
    }

}
