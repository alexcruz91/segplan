package co.gov.sdp.spdd.data.dao.impl.pa.historicas;

import co.gov.sdp.nhspdd.common.dto.GenericoDTO;
import co.gov.sdp.nhspdd.common.dto.pa.PaActUbiSegCondHisDTO;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.nhspdd.common.util.NHSPDDMensajes;
import co.gov.sdp.nhspdd.common.util.PaqueteMensajeEnum;
import co.gov.sdp.spdd.data.dao.interfaces.pa.historicas.IPaActUbiSegCondHisServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.pa.historicas.IPaActUbiSegCondHisRepo;
import co.gov.sdp.spdd.data.mapper.PaActUbiSegCondHisMapper;
import co.gov.sdp.spdd.data.model.pa.historicas.PaActUbiSegCondHis;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repositorio de la entidad ActUbiSegCondHis
 *
 * @author Freddy Sabogal
 * @version 1.0 03/01/2022
 */
@Service
public class PaActUbiSegCondHisRepo extends OperacionesBasicasFacade<PaActUbiSegCondHis, Long>
        implements IPaActUbiSegCondHisServiceRepo, Serializable {

    @Autowired
    IPaActUbiSegCondHisRepo PaActUbiSegCondHisRepository;

    // Mapper de informacion presupuestal
    @Autowired
    PaActUbiSegCondHisMapper PaActUbiSegCondHisMapper;


    @Override
    public GenericoDTO consultarTodosPaActUbiSegCondPorIdSegPobHis(Long idSegPob, Long idPlanValidacionAnterior) {
        GenericoDTO respuesta = new GenericoDTO();
        List<PaActUbiSegCondHis> lista = PaActUbiSegCondHisRepository.consultarTodosPaActUbiSegCondPorIdSegPobHis(idSegPob, idPlanValidacionAnterior);
        List<PaActUbiSegCondHisDTO> listaRespuesta = PaActUbiSegCondHisMapper.paActUbiSegCondHisEntitiesToDTO(lista);
        respuesta.setLstObjectsDTO(new ArrayList<>(listaRespuesta));
        respuesta.setCodigoRespuesta(NHSPDDConstantes.RESPUESTA_EXITOSA);
        respuesta.setMsgRespuesta(
                NHSPDDMensajes.obtenerMensaje(NHSPDDConstantes.MENSAJE_OBTENER_INFORMACION_PRESUPUESTAL_PLAN_DESARROLLO,
                        PaqueteMensajeEnum.MENSAJES, null));
        return respuesta;
    }

    @Override
    public CrudRepository<PaActUbiSegCondHis, Long> getRepo() {
        return PaActUbiSegCondHisRepository;
    }


    //*********************Fernando Manjarres Reportes PA Corpodesarrollo*********************
    @PersistenceContext
    transient EntityManager em;
}
