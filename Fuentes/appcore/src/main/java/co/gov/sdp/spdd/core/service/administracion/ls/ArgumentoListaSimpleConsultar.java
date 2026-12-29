package co.gov.sdp.spdd.core.service.administracion.ls;

import co.gov.sdp.nhspdd.common.dto.ArgumentoListaSimpleDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.ReglaNegocioLsDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.core.iservice.administracion.ls.IArgumentoListaSimpleConsultar;
import co.gov.sdp.spdd.core.reports.ReportsComponent;
import co.gov.sdp.spdd.data.irepositorio.afs.IArgumentoListaSimpleRepo;
import co.gov.sdp.spdd.data.mapper.ArgumentoListaSimpleMapper;
import co.gov.sdp.spdd.data.model.afs.ArgumentoListaSimple;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeAFS;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que implementa todos los metodos asociados con consultar un argumento
 * lista simple
 *
 * @author Raul Londono Murillo
 * @version 1.0 27/11/2019
 */
@Service
public class ArgumentoListaSimpleConsultar implements IArgumentoListaSimpleConsultar {

    /**
     * Objeto que permite traer consultas especificas de argumento lista simple
     */
    @Autowired
    IArgumentoListaSimpleRepo argumentoListaSimpleRepo;
    /**
     * Objeto que permite mapear un dto a una entidad y viceversa
     */
    @Autowired
    ArgumentoListaSimpleMapper argumentoListaSimpleMapper;

    @Autowired
    SPDDLogger spddLogger;

    @Autowired
    ISessionFacadeAFS sessionFacadeAfs;

    @Autowired
    ReportsComponent reportesComponent;

    @Override
    public GenericoDTO obtenerTodos(Long id) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<ArgumentoListaSimple> argumentoListaSimple = argumentoListaSimpleRepo.obtenerArgumentoPorLista(id);
        List<ArgumentoListaSimpleDTO> listaRespuesta = argumentoListaSimpleMapper
                .argumentoListaSimpleEntitiesToDTO(argumentoListaSimple);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_ARGUMENTO_LISTA_SIMPLE, PaqueteMensajeEnum.MENSAJES, null));

        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPorNombre(String nombre) throws SpddExceptions {
        GenericoDTO respuesta = new GenericoDTO();
        List<ArgumentoListaSimple> argumentoListaSimple = argumentoListaSimpleRepo.obtenerArgumentoPorNombre(nombre);
        List<ArgumentoListaSimpleDTO> listaRespuesta = argumentoListaSimpleMapper
                .argumentoListaSimpleEntitiesToDTO(argumentoListaSimple);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setListaArgumento(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_ARGUMENTO_LISTA_SIMPLE_POR_NOMBRE,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }


    @Override
    public GenericoDTO consultarLineaInversionIniciativas() throws SQLException {
        GenericoDTO respuesta = new GenericoDTO();
        List<ArgumentoListaSimpleDTO> listaRespuesta = new ArrayList<>();
        ArgumentoListaSimpleDTO objParametrizacionListasBasicasModel;
        String execRPC = "SELECT * FROM  V_LINEA_INVERSION ";
        ResultSet rset;
        try (Connection conn = reportesComponent.conexionBD().getConnection(); Statement pStmt = conn.createStatement()) {
            rset = pStmt.executeQuery(execRPC);

            while (rset.next()) {
                objParametrizacionListasBasicasModel = new ArgumentoListaSimpleDTO();
                objParametrizacionListasBasicasModel.setIdArgumento(rset.getLong("ID_LINEA_INVERSION"));
                objParametrizacionListasBasicasModel.setResultado(rset.getString("DESCRIPCION"));
                listaRespuesta.add(objParametrizacionListasBasicasModel);
            }
            rset.close();
        } catch (SQLException ex) {
            ex.printStackTrace();
            throw ex;
        }


        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setListaArgumento(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_ARGUMENTO_LISTA_SIMPLE_POR_NOMBRE,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO obtenerPorFiltro(ArgumentoListaSimpleDTO peticion) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAfs.consultarArgumentoListaSimplePorFiltro(peticion);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_TODOS_LISTA_SIMPLE,
                PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public GenericoDTO consultarArgumentoPorIdPlanDesarrollo(Long idPlan) throws SpddExceptions {
        GenericoDTO respuesta = sessionFacadeAfs.consultarArgumentoPorIdPdd(idPlan);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_ARGUMENTO_LISTA_SIMPLE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public ReglaNegocioLsDTO consultarReglaNegocioLsPorLlave(String llave) throws SpddExceptions {
        ReglaNegocioLsDTO respuesta = sessionFacadeAfs.consultarReglaNegocioLsPorLlave(llave);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_ARGUMENTO_LISTA_SIMPLE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public ReglaNegocioLsDTO consultarReglaNegocioLsPorValor(Long valor) throws SpddExceptions {
        ReglaNegocioLsDTO respuesta = sessionFacadeAfs.consultarReglaNegocioLsPorValor(valor);
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(NHSPDDMensajes.obtenerMensaje(
                NHSPDDConstantes.MENSAJE_OBTENER_TODOS_ARGUMENTO_LISTA_SIMPLE, PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

}
