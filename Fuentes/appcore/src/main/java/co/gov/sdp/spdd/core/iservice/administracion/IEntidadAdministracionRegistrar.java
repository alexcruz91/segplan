package co.gov.sdp.spdd.core.iservice.administracion;

import co.gov.sdp.nhspdd.common.dto.AuditoriaLoginLogout;
import co.gov.sdp.nhspdd.common.dto.EntidadDTO;
import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.UsuarioEntidadDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import com.fasterxml.jackson.core.JsonProcessingException;

/**
 * Interfaz para implementar todos las funcionalidades de registro para el
 * modulo de administracion
 *
 * @author Raul Londono Murillo
 * @version 1.0 03/08/2020
 */
public interface IEntidadAdministracionRegistrar {

    /**
     * Metodo para crear entidades
     *
     * @param peticion Objeto DTO con los datos para crear la entidad
     * @return Objeto DTO informando la creacion exitosa de la entidad, sino un
     * objeto vacio con el mensaje de error correspondiente
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    EntidadDTO crearEntidad(EntidadDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Metodo para asignar entidades a un usuario
     *
     * @param peticion Objeto DTO con los datos para asignar la entidad al
     *                 usuario correspondiente
     * @return Objeto DTO informando la asignacion exitosa de la entidad al
     * usuario, sino un objeto vacio con el mensaje de error correspondiente
     * @throws SpddExceptions          excepcion general de Segplan
     * @throws JsonProcessingException excepción al momento de que se invalide el JSON enviado
     */
    UsuarioEntidadDTO asignarUsuarioEntidad(UsuarioEntidadDTO peticion) throws SpddExceptions, JsonProcessingException;

    /**
     * Registra la auditoria al momento de iniciar sesion
     *
     * @param auditoriaLoginLogout DTO a registrar
     * @return respuesta obtenida del proceso
     * @throws JsonProcessingException excepcion procesamiento json
     */
    GenericoDTO registrarAuditoriaLogin(AuditoriaLoginLogout auditoriaLoginLogout) throws JsonProcessingException;
}
