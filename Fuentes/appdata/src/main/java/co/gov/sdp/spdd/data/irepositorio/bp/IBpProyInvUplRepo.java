package co.gov.sdp.spdd.data.irepositorio.bp;

import co.gov.sdp.spdd.data.model.bp.BpProyInvUpl;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
@Transactional
public interface IBpProyInvUplRepo extends CrudRepository<BpProyInvUpl, Long> {
    /**
     * Metodo que permite eliminar de la BD todos los BpProyInvUpl asociados a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion asociado a los BpProyInvUpl
     */
    void deleteByIdProyInversion_IdProyInversion(Long idProyInversion);

    /**
     * Metodo que permite obtener una lista de BpProyInvUpl relacionado a un proyecto de inversion
     *
     * @param idProyInversion Long que representa el identificador del proyecto de inversion asociado a los BpProyInvUpl
     * @return una lista BpProyInvUpl con la informacion correspondiente
     */
    List<BpProyInvUpl> findByIdProyInversion_IdProyInversion(Long idProyInversion);

}