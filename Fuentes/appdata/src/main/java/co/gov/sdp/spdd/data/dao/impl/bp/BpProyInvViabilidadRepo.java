package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvViabilidadServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvViabilidadRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvViabilidad;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad BpProyInvViabilidad
 *
 * @author eleal@sumset.com
 * @version 1.0 21/07/2020
 */
@Service
public class BpProyInvViabilidadRepo extends OperacionesBasicasFacade<BpProyInvViabilidad, Long> implements IBpProyInvViabilidadServiceRepo, Serializable {

    /**
     * Inyeccion de IBpProyInvViabilidadRepo
     */
    @Autowired
    IBpProyInvViabilidadRepo bpProyInvViabilidadRepository;

    @Override
    public CrudRepository<BpProyInvViabilidad, Long> getRepo() {
        return bpProyInvViabilidadRepository;
    }

    @Override
    public BpProyInvViabilidad obtenerPorIdProyInversion(Long idProyInversion) {
        return bpProyInvViabilidadRepository.obtenerPorIdProyInversion(idProyInversion);
    }

    @Override
    public BpProyInvViabilidad obtenerPorIdProyInversionCabeza(Long idProyInversion) {

        return bpProyInvViabilidadRepository.obtenerPorIdProyInversionCabeza(idProyInversion);
    }


}
