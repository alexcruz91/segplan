package co.gov.sdp.spdd.core.service.ip.administracionppi;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.PddNivelAtributoDTO;
import co.gov.sdp.nhspdd.common.dto.ip.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.sesionfacade.interfaces.ISessionFacadeIP;
import co.gov.sdp.spdd.util.TipoReferenciaConversion;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

/**
 * Clase que implementa los metodos y servicios asociados al modulo de administracion PPI
 *
 * @author eleal@sumset.com
 * @version 1.0 16/09/2020
 */
@Service
public class AdministacionPPIServices extends TipoReferenciaConversion implements IAdministraciosPPIService {

    @Autowired
    ISessionFacadeIP sessionFacadeIP;

    @Autowired
    ObjectMapper mapper;

    @Override
    public void registraTablasPPI(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO) throws SpddExceptions {
        PddMpEntidadDTO pddMpEntidadDTO = sessionFacadeIP
                .obtenerMpEntidadPorId(pddMpEntidadAnualizarDTO.getIdMpEntidad());
        PddMetaProductoDTO pddMetaProductoDTO = sessionFacadeIP
                .consultarPddMetaProductoPorId(pddMpEntidadDTO.getIdMetaProducto());
        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(pddMetaProductoDTO.getIdMetaResultado());
        if (pddMetaResultadoDTO.getIdProyEstrategico() != null) {
            PddNivelAtributoDTO aux = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTO.getIdProyEstrategico());
            boolean validar = true;
            while (validar) {
                if (aux.getIdAtributoPadre() == null)
                    validar = false;

                if (pddMpEntidadAnualizarDTO.getVigencia1() != null && pddMpEntidadAnualizarDTO.getMagnitud1() != null
                        && pddMpEntidadAnualizarDTO.getValor1() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia1());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor1()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia1());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor1());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                    PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTO = sessionFacadeIP.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia1(),
                            pddMpEntidadDTO.getCodigoEntidad());
                    if (pddNivelAtribEntPpiDTO != null) {
                        pddNivelAtribEntPpiDTO.setMonto(pddNivelAtribEntPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor1()));
                        sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTO);
                    } else {
                        PddNivelAtribEntPpiDTO res = new PddNivelAtribEntPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia1());
                        res.setCodigoEntidad(pddMpEntidadDTO.getCodigoEntidad());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor1());
                        sessionFacadeIP.guardarNivelAtribEntPpi(res);
                    }
                }
                if (pddMpEntidadAnualizarDTO.getVigencia2() != null && pddMpEntidadAnualizarDTO.getMagnitud2() != null
                        && pddMpEntidadAnualizarDTO.getValor2() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia2());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor2()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia2());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor2());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                    PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTO = sessionFacadeIP.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia2(),
                            pddMpEntidadDTO.getCodigoEntidad());
                    if (pddNivelAtribEntPpiDTO != null) {
                        pddNivelAtribEntPpiDTO.setMonto(pddNivelAtribEntPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor2()));
                        sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTO);
                    } else {
                        PddNivelAtribEntPpiDTO res = new PddNivelAtribEntPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia2());
                        res.setCodigoEntidad(pddMpEntidadDTO.getCodigoEntidad());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor2());
                        sessionFacadeIP.guardarNivelAtribEntPpi(res);
                    }
                }

                if (pddMpEntidadAnualizarDTO.getVigencia3() != null && pddMpEntidadAnualizarDTO.getMagnitud3() != null
                        && pddMpEntidadAnualizarDTO.getValor3() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia3());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor3()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia3());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor3());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                    PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTO = sessionFacadeIP.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia3(),
                            pddMpEntidadDTO.getCodigoEntidad());
                    if (pddNivelAtribEntPpiDTO != null) {
                        pddNivelAtribEntPpiDTO.setMonto(pddNivelAtribEntPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor3()));
                        sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTO);
                    } else {
                        PddNivelAtribEntPpiDTO res = new PddNivelAtribEntPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia3());
                        res.setCodigoEntidad(pddMpEntidadDTO.getCodigoEntidad());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor3());
                        sessionFacadeIP.guardarNivelAtribEntPpi(res);
                    }
                }

                if (pddMpEntidadAnualizarDTO.getVigencia4() != null && pddMpEntidadAnualizarDTO.getMagnitud4() != null
                        && pddMpEntidadAnualizarDTO.getValor4() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia4());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor4()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia4());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor4());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                    PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTO = sessionFacadeIP.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia4(),
                            pddMpEntidadDTO.getCodigoEntidad());
                    if (pddNivelAtribEntPpiDTO != null) {
                        pddNivelAtribEntPpiDTO.setMonto(pddNivelAtribEntPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor4()));
                        sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTO);
                    } else {
                        PddNivelAtribEntPpiDTO res = new PddNivelAtribEntPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia4());
                        res.setCodigoEntidad(pddMpEntidadDTO.getCodigoEntidad());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor4());
                        sessionFacadeIP.guardarNivelAtribEntPpi(res);
                    }
                }

                if (pddMpEntidadAnualizarDTO.getVigencia5() != null && pddMpEntidadAnualizarDTO.getMagnitud5() != null
                        && pddMpEntidadAnualizarDTO.getValor5() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia5());
                    if (pddNivelAtribPpiDTO != null) {
                        pddNivelAtribPpiDTO
                                .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor5()));
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia5());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor5());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                    PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTO = sessionFacadeIP.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(aux.getIdAtributo(), pddMpEntidadAnualizarDTO.getVigencia5(),
                            pddMpEntidadDTO.getCodigoEntidad());
                    if (pddNivelAtribEntPpiDTO != null) {
                        pddNivelAtribEntPpiDTO.setMonto(pddNivelAtribEntPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor5()));
                        sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTO);
                    } else {
                        PddNivelAtribEntPpiDTO res = new PddNivelAtribEntPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia5());
                        res.setCodigoEntidad(pddMpEntidadDTO.getCodigoEntidad());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor5());
                        sessionFacadeIP.guardarNivelAtribEntPpi(res);
                    }
                }
                if (validar)
                    aux = sessionFacadeIP.consultarPddNivelAtributoPorId(aux.getIdAtributoPadre());


            }
        }
    }

    @Override
    public void actualizarTablasPPi(PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO,
                                    PddMpEntidadAnualizarDTO indicador) throws SpddExceptions, JsonProcessingException {
        PddMpEntidadDTO pddMpEntidadDTO = sessionFacadeIP
                .obtenerMpEntidadPorId(pddMpEntidadAnualizarDTO.getIdMpEntidad());
        PddMetaProductoDTO pddMetaProductoDTO = sessionFacadeIP
                .consultarPddMetaProductoPorId(pddMpEntidadDTO.getIdMetaProducto());
        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(pddMetaProductoDTO.getIdMetaResultado());

        if (pddMetaResultadoDTO.getIdProyEstrategico() != null) {
            PddNivelAtributoDTO aux = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTO.getIdProyEstrategico());
            boolean auxiliar = true;
            while (auxiliar) {
                if (aux.getIdAtributoPadre() == null)
                    auxiliar = false;

                if (pddMpEntidadAnualizarDTO.getMagnitud() != null && pddMpEntidadAnualizarDTO.getValor() != null
                        && pddMpEntidadAnualizarDTO.getVigencia() != null) {

                    PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                    pddMpEntidadAnualizarDTO.getVigencia());
                    if (pddNivelAtribPpiDTO != null) {

                        if (indicador != null && indicador.getValor() != null) {
                            pddNivelAtribPpiDTO.setMonto(pddNivelAtribPpiDTO.getMonto()
                                    .add(pddMpEntidadAnualizarDTO.getValor().subtract(indicador.getValor())));
                        } else {
                            pddNivelAtribPpiDTO
                                    .setMonto(pddNivelAtribPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor()));
                        }
                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                    } else {
                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                        res.setIdAtributo(aux.getIdAtributo());
                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia());
                        res.setMonto(pddMpEntidadAnualizarDTO.getValor());
                        sessionFacadeIP.guardarNivelAtribPpi(res);
                    }
                    PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTO = sessionFacadeIP.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(aux.getIdAtributo(),
                            pddMpEntidadAnualizarDTO.getVigencia(), pddMpEntidadDTO.getCodigoEntidad());
                    if (pddNivelAtribEntPpiDTO != null && indicador != null && indicador.getValor() != null) {
                        pddNivelAtribEntPpiDTO.setMonto(pddNivelAtribEntPpiDTO.getMonto().add(pddMpEntidadAnualizarDTO.getValor().subtract(indicador.getValor())));
                        sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTO);
                    }
                }
                if (auxiliar)
                    aux = sessionFacadeIP.consultarPddNivelAtributoPorId(aux.getIdAtributoPadre());
            }
        }

    }

    @Override
    public void eliminarDatosTablasPPi(PddMpEntidadAnualizarDTO peticion) throws SpddExceptions {
        PddMpEntidadDTO pddMpEntidadDTO = sessionFacadeIP
                .obtenerMpEntidadPorId(peticion.getIdMpEntidad());
        PddMetaProductoDTO pddMetaProductoDTO = sessionFacadeIP
                .consultarPddMetaProductoPorId(pddMpEntidadDTO.getIdMetaProducto());
        PddMetaResultadoDTO pddMetaResultadoDTO = sessionFacadeIP
                .consultarPddMetaResultadoPorId(pddMetaProductoDTO.getIdMetaResultado());
        if (pddMetaResultadoDTO.getIdProyEstrategico() != null) {
            PddNivelAtributoDTO aux = sessionFacadeIP
                    .consultarPddNivelAtributoPorId(pddMetaResultadoDTO.getIdProyEstrategico());
            boolean auxiliar = true;
            while (auxiliar) {
                if (aux.getIdAtributoPadre() == null)
                    auxiliar = false;
                PddNivelAtribPpiDTO pddNivelAtribPpiDTO = sessionFacadeIP
                        .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(aux.getIdAtributo(),
                                peticion.getVigencia());
                if (pddNivelAtribPpiDTO != null) {
                    BigDecimal monto = peticion.getValor();
                    pddNivelAtribPpiDTO.setMonto(pddNivelAtribPpiDTO.getMonto().subtract(monto));
                    sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTO);
                }
                PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTO = sessionFacadeIP.obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(aux.getIdAtributo(),
                        peticion.getVigencia(), pddMpEntidadDTO.getCodigoEntidad());
                if (pddNivelAtribEntPpiDTO != null) {
                    BigDecimal monto = peticion.getValor();
                    pddNivelAtribEntPpiDTO.setMonto(pddNivelAtribEntPpiDTO.getMonto().subtract(monto));
                    sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTO);
                }
                if (auxiliar)
                    aux = sessionFacadeIP.consultarPddNivelAtributoPorId(aux.getIdAtributoPadre());
            }
        }

    }

    @Override
    public void modificarMetaResultado(PddMetaResultadoDTO peticion, PddMetaResultadoDTO anterior) throws SpddExceptions {
        PddMetaProductoDTO metaProductoDTO = new PddMetaProductoDTO();
        metaProductoDTO.setIdMetaResultado(anterior.getIdMetaResultado());
        GenericoDTO listaMpGenerico = sessionFacadeIP.consultarMetaProductoPorMR(metaProductoDTO);
        List<PddMetaProductoDTO> listaMp = mapper.convertValue(listaMpGenerico.getLstObjectsDTO(), typeReferenceListaPddMetaProductoDTO);
        if (!listaMp.isEmpty()) {
            for (PddMetaProductoDTO pddMetaProductoDTO : listaMp) {
                PddMpEntidadDTO pddMpEntidadDTO = new PddMpEntidadDTO();
                pddMpEntidadDTO.setIdMetaProducto(pddMetaProductoDTO.getIdMetaProducto());
                GenericoDTO listaMpEntidadGenerico = sessionFacadeIP.consultarTodosMpEntidades(pddMpEntidadDTO);
                List<PddMpEntidadDTO> listaMpEntidad = mapper.convertValue(listaMpEntidadGenerico.getLstObjectsDTO(),
                        typeReferenceListPddMpEntidadDTO);
                if (!listaMpEntidad.isEmpty()) {
                    for (PddMpEntidadDTO pddEntidadDTO2 : listaMpEntidad) {
                        GenericoDTO listaMpEntidadAnualizarGenerico = sessionFacadeIP.
                                consultarTodosPddMpEntidadAnualizarPorIdMpEntidad(pddEntidadDTO2.getIdMpEntidad());
                        List<PddMpEntidadAnualizarDTO> listaPddMpEntidadAnualizar = mapper.convertValue(listaMpEntidadAnualizarGenerico.getLstObjectsDTO(),
                                typeReferenceListPddMpEntidadAnualizarDTO);
                        if (!listaPddMpEntidadAnualizar.isEmpty()) {
                            for (PddMpEntidadAnualizarDTO pddMpEntidadAnualizarDTO : listaPddMpEntidadAnualizar) {
                                PddNivelAtributoDTO nivelAnterior = sessionFacadeIP.consultarPddNivelAtributoPorId(anterior.getIdProyEstrategico());
                                PddNivelAtributoDTO nivelNuevo = sessionFacadeIP.consultarPddNivelAtributoPorId(peticion.getIdProyEstrategico());
                                boolean auxiliar = true;
                                while (auxiliar) {
                                    if (nivelAnterior.getIdAtributoPadre() == null || nivelNuevo.getIdAtributoPadre() == null)
                                        auxiliar = false;
                                    PddNivelAtribPpiDTO pddNivelAtribPpiDTOAnterior = sessionFacadeIP
                                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(nivelAnterior.getIdAtributo(),
                                                    pddMpEntidadAnualizarDTO.getVigencia());
                                    if (pddNivelAtribPpiDTOAnterior != null) {
                                        pddNivelAtribPpiDTOAnterior.setMonto(pddNivelAtribPpiDTOAnterior.getMonto().
                                                subtract(pddMpEntidadAnualizarDTO.getValor()));
                                        PddNivelAtribPpiDTO respuestaPddNivelAtribPpiDTOAux = sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTOAnterior);

                                        if (respuestaPddNivelAtribPpiDTOAux != null && respuestaPddNivelAtribPpiDTOAux.getIdNivelPpi() != null && respuestaPddNivelAtribPpiDTOAux.getMonto() != null && respuestaPddNivelAtribPpiDTOAux.getMonto().equals(new BigDecimal(0))) {
                                            sessionFacadeIP.eliminarPddNivelAtribPpi(respuestaPddNivelAtribPpiDTOAux.getIdNivelPpi());

                                        }
                                    }


                                    PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTOAnterior = sessionFacadeIP.
                                            obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(nivelAnterior.getIdAtributo(),
                                                    pddMpEntidadAnualizarDTO.getVigencia(), pddEntidadDTO2.getCodigoEntidad());
                                    if (pddNivelAtribEntPpiDTOAnterior != null) {
                                        pddNivelAtribEntPpiDTOAnterior.setMonto(pddNivelAtribEntPpiDTOAnterior.getMonto()
                                                .subtract(pddMpEntidadAnualizarDTO.getValor()));
                                        PddNivelAtribEntPpiDTO respuestaPddNivelAtribEntPpiDTOAux = sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTOAnterior);

                                        if (respuestaPddNivelAtribEntPpiDTOAux != null && respuestaPddNivelAtribEntPpiDTOAux.getIdNivelEntPpi() != null && respuestaPddNivelAtribEntPpiDTOAux.getMonto() != null && respuestaPddNivelAtribEntPpiDTOAux.getMonto().equals(new BigDecimal(0))) {
                                            sessionFacadeIP.eliminarPddNivelAtribEntPpi(respuestaPddNivelAtribEntPpiDTOAux.getIdNivelEntPpi());
                                        }
                                    }


                                    PddNivelAtribEntPpiDTO pddNivelAtribEntPpiDTONuevo = sessionFacadeIP.
                                            obtenerPddNivelAtribEntPpiPorIdAtributoVigenciaYCodigoEntidad(nivelNuevo.getIdAtributo(),
                                                    pddMpEntidadAnualizarDTO.getVigencia(), pddEntidadDTO2.getCodigoEntidad());
                                    if (pddNivelAtribEntPpiDTONuevo == null) {
                                        PddNivelAtribEntPpiDTO res = new PddNivelAtribEntPpiDTO();
                                        res.setIdAtributo(nivelNuevo.getIdAtributo());
                                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia());
                                        res.setCodigoEntidad(pddEntidadDTO2.getCodigoEntidad());
                                        res.setMonto(pddMpEntidadAnualizarDTO.getValor());
                                        sessionFacadeIP.guardarNivelAtribEntPpi(res);
                                    } else {
                                        pddNivelAtribEntPpiDTONuevo.setMonto(pddNivelAtribEntPpiDTONuevo.getMonto()
                                                .add(pddMpEntidadAnualizarDTO.getValor()));
                                        sessionFacadeIP.guardarNivelAtribEntPpi(pddNivelAtribEntPpiDTONuevo);
                                    }
                                    PddNivelAtribPpiDTO pddNivelAtribPpiDTONuevo = sessionFacadeIP
                                            .obtenerPddNivelAtribPpiPorIdAtributoYVigencia(nivelNuevo.getIdAtributo(),
                                                    pddMpEntidadAnualizarDTO.getVigencia());
                                    if (pddNivelAtribPpiDTONuevo == null) {
                                        PddNivelAtribPpiDTO res = new PddNivelAtribPpiDTO();
                                        res.setIdAtributo(nivelNuevo.getIdAtributo());
                                        res.setVigencia(pddMpEntidadAnualizarDTO.getVigencia());

                                        res.setMonto(pddMpEntidadAnualizarDTO.getValor());
                                        sessionFacadeIP.guardarNivelAtribPpi(res);
                                    } else {
                                        pddNivelAtribPpiDTONuevo.setMonto(pddNivelAtribPpiDTONuevo.getMonto()
                                                .add(pddMpEntidadAnualizarDTO.getValor()));
                                        sessionFacadeIP.guardarNivelAtribPpi(pddNivelAtribPpiDTONuevo);
                                    }
                                    if (auxiliar) {
                                        nivelAnterior = sessionFacadeIP.consultarPddNivelAtributoPorId(nivelAnterior.getIdAtributoPadre());
                                        nivelNuevo = sessionFacadeIP.consultarPddNivelAtributoPorId(nivelNuevo.getIdAtributoPadre());
                                    }
                                }
                            }
                        }
                    }

                }
            }
        }
    }


}
