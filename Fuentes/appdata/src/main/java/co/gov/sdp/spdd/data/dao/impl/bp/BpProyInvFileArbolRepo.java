package co.gov.sdp.spdd.data.dao.impl.bp;

import java.io.Serializable;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.dao.interfaces.bp.IBpProyInvFileArbolServiceRepo;
import co.gov.sdp.spdd.data.irepositorio.bp.IBpProyInvFileArbolRepo;
import co.gov.sdp.spdd.data.model.bp.BpProyInvFileArbol;
import co.gov.sdp.spdd.data.operacionesbasicas.impl.OperacionesBasicasFacade;

/**
 * Clase que contiene la implemenatcion de los metodos a partir de la inyeccion
 * de Repository de la entidad Bp Proy Inv File Arbol
 *
 * @author eleal@sumset.com
 * @version 1.0 16/06/2020
 */
@Service
public class BpProyInvFileArbolRepo extends OperacionesBasicasFacade<BpProyInvFileArbol, Long> implements IBpProyInvFileArbolServiceRepo, Serializable {

    private static final long serialVersionUID = 1L;
    @Autowired
    IBpProyInvFileArbolRepo bpProyInvFileArbolRepo;

    @Override
    public List<BpProyInvFileArbol> obtenerArchivosPorIdProyectoInversion(Long idProyecto) {

        return bpProyInvFileArbolRepo.obtenerArchivosPorIdProyectoInversion(idProyecto);
    }


    @Override
    public BpProyInvFileArbol obtenerUltimoArchivoPorIdProyectoInversion(Long idProyInversion) throws SpddExceptions {
        return bpProyInvFileArbolRepo.obtenerUltimoArchivoPorIdProyectoInversion(idProyInversion);
    }

    @Override
    public CrudRepository<BpProyInvFileArbol, Long> getRepo() {

        return bpProyInvFileArbolRepo;
    }


}
