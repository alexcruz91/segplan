package co.gov.sdp.spdd.data.serviciofacade.ip;

import co.gov.sdp.nhspdd.common.dto.PddDTO;
import co.gov.sdp.nhspdd.common.util.SPDDLogger;
import co.gov.sdp.spdd.data.dao.interfaces.ip.*;
import co.gov.sdp.spdd.data.irepositorio.ip.IPddMpAnualizarRepo;
import co.gov.sdp.spdd.data.mapper.*;
import co.gov.sdp.spdd.data.utils.AppDataUtil;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
/**
 * Clase de validacion SessionIP
 *
 * @author bryanmunoz
 * @version 1.0 05/05/20
 */
class SessionIPTest {

    @Mock
    AppDataUtil appDataUtil;

    @Mock
    SPDDLogger spddLogger;

    /*-------------------------------------------REPOS-------------------------------*/
    /**
     * Inyeccion del Repo de la entidad CompromisoEstrategico
     */
    @Mock
    ICompromisoEstrategicoServiceRepo compromisoEstrategicoServiceRepo;

    /**
     * Inyeccion del Repo de la entidad HisVPddCompromiso
     */
    @Mock
    IHisVPddCompromisoServiceRepo hisVPddCompromisoServiceRepo;

    /**
     * Inyeccion del repo de la entidad PddCompetenciaAsociada
     */
    @Mock
    IPddCompetenciaAsociadaServiceRepo pddCompetenciaAsociadaServiceRepo;

    /**
     * Inyeccion del repo de la entidad PddCompromisoEspecifico
     */
    @Mock
    IPddCompromisoEspecificoServiceRepo pddCompromisoEspecificoServiceRepo;

    /**
     * Inyeccion de la repo de la entidad PddCompromiso
     */
    @Mock
    IPddCompromisoServiceRepo pddCompromisoServiceRepo;

    /**
     * Inyeccion del repo de la entidad HisVPddCompromiso
     */
    @Mock
    IPddMetaServiceRepo pddMetaServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddMetaResultado
     */
    @Mock
    IPddMetaResultadoServiceRepo pddMetaResultadoServiceRepo;

    /**
     * Inyeccion del repo de la entidad pdd
     */
    @Mock
    IPddServiceRepo pddServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddNivel
     */
    @Mock
    IPddNivelServiceRepo pddNivelServiceRepo;

    /**
     * Inyeccion del repo de la entidad PddPrbValoracion
     */
    @Mock
    IPddPrbValoracionServiceRepo pddPrbValoracionServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddObrasConcretas
     */
    @Mock
    IObraConcretaServiceRepo pddObraConcretaServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddProblematica
     */
    @Mock
    IPddProblematicaServiceRepo pddProblematicaServiceRepo;

    /**
     * Inyeccion del repo de la entidad pdl
     */
    @Mock
    IPdlServiceRepo pdlServiceRepo;

    @Mock
    IPddNivelAtributoServiceRepo pddNivelAtributoServiceRepo;

    @Mock
    IPotServiceRepo potServiceRepo;

    @Mock
    IPotNivelServiceRepo potNivelServiceRepo;

    @Mock
    IPotObraServiceRepo potObraServiceRepo;

    @Mock
    IPotObraEntidadServiceRepo potObraEntidadServiceRepo;

    @Mock
    IPotInstrumentoServiceRepo potInstrumentoServiceRepo;

    @Mock
    IPdlNivelAtributoServiceRepo pdlNivelAtributoServiceRepo;

    /*-------------------------------------------MAPPERS-------------------------------*/

    /**
     * Inyeccion del repo de la entidad pddPrbPoblacion
     */
    @Mock
    IPddPrbPoblacionServiceRepo poblacionServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddIndicador
     */
    @Mock
    IPddIndicadorServiceRepo pddIndicadorServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddPrbIndicador
     */
    @Mock
    IPddPrbIndicadorServiceRepo pddPrbIndicadorServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddMpAnualizar
     */
    @Mock
    IPddMpAnualizarRepo pddMpAnualizarServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddMpIndicador
     */
    @Mock
    IPddMpIndicadorServiceRepo pddMpIndicadorServiceRepo;

    /**
     * Inyeccion del repo de la entidad pddMetaProducto
     */
    @Mock
    IPddMetaProductoServiceRepo pddMetaProductoServiceRepo;

    /**
     * Inyeccion del repo de la entidad pdlNivel
     */
    @Mock
    IPdlNivelServiceRepo pdlNivelServiceRepo;

    /**
     * Inyeccion del mapper de la entidad CompromisoEstrategico
     */
    @Mock
    CompromisoEstrategicoMapper compromisoEstrategicoMapper;

    /**
     * Inyeccion del mapper de la entidad hisVPddCompromiso
     */
    @Mock
    HisVPddCompromisoMapper hisVPddCompromisoMapper;

    /**
     * Inyeccion del mapper de la entidad PddCompetenciaAsociada
     */
    @Mock
    PddCompetenciaAsociadaMapper pddCompetenciaAsociadaMapper;

    /**
     * Inyeccion del mapper de la entidad PddCompromiso
     */
    @Mock
    PddCompromisoMapper pddCompromisoMapper;

    /**
     * Inyeccion del mapper de la entidad pddCompromisoEspecifico
     */
    @Mock
    PddCompromisoEspecificoMapper pddCompromisoEspecifocMapper;

    /**
     * Inyeccion del mapper de la entidad pdd
     */
    @Mock
    PddMapper pddMapper;

    /**
     * Inyeccion del mapper de la entidad pddNivel
     */
    @Mock
    PddNivelMapper pddNivelMapper;

    /**
     * Inyeccion del mapper de la entidad pddMeta
     */
    @Mock
    PddMetaMapper pddMetaMapper;

    /**
     * Inyeccion del mapper de la entidad PddMetaRasultado
     */
    @Mock
    PddMetaResultadoMapper pddMetaResultadoMapper;

    /**
     * Inyeccion del mapper de la entidad pddObraConcreta
     */
    @Mock
    PddObraConcretaMapper pddObraConcretamapper;

    /**
     * Inyeccion del mapper de la entidad pddPrbValoracion
     */
    @Mock
    PddPrbValoracionMapper pddPrbValoracionMapper;

    /**
     * Inyeccion del mapper de la entidad pddProblematica
     */
    @Mock
    PddProblematicaMapper pddProblematicaMapper;

    /**
     * Inyeccion del mapper de la entidad pdl
     */
    @Mock
    PdlMapper pdlMapper;

    /**
     * Inyeccion del mapper de la entidad pdlNivel
     */
    @Mock
    PdlNivelMapper pdlNivelMapper;

    /**
     * Inyeccion del mapper de la entidad poblacion
     */
    @Mock
    PddPrbPoblacionMapper poblacionMapper;

    /**
     * Inyeccion del mapper de la entidad pddPrbIndicador
     */
    @Mock
    PddPrbIndicadorMapper pddPrbIndicadorMapper;

    /**
     * Inyeccion del mapper de la entidad pddIndicador
     */
    @Mock
    PddIndicadorMapper pddIndicadorMapper;

    @Mock
    PotMapper potMapper;

    @Mock
    PddMpIndicadorMapper pddMpIndicadorMapper;

    @Mock
    PotRamaMapper potRamaMapper;

    @Mock
    IPotRamaServiceRepo potRamaServiceRepo;

    @Mock
    PddNivelAtributoMapper pddNivelAtributoMapper;

    @Mock
    PotObraMapper potObraMapper;

    @Mock
    PddMRIndicadorMapper pddMRIndicadorMapper;

    @Mock
    IPddMRIndicadorServiceRepo pddMRIndicadorServiceRepo;

    @Mock
    PddMetaProductoMapper pddMetaProductoMapper;

    @Mock
    PotNivelMapper potNivelMapper;

    @Mock
    PotObraEntidadMapper potObraEntidadMapper;

    @Mock
    PotInstrumentoMapper potInstrumentoMapper;

    @Mock
    PdlNivelAtributoMapper pdlNivelAtributoMapper;

    @Mock
    PddMpEntidadMapper pddMpEntidadMapper;

    @Mock
    IPddMpEntidadServiceRepo pddMpEntidadServiceRepo;

    @Mock
    IPddRangoPonderacionServiceRepo pddRangoPonderacionServiceRepo;

    @Mock
    PddRangoPonderacionMapper pddRangoPonderacionMapper;

    @Mock
    IPddMpIndicadorEntidadServiceRepo pddMpIndicadorEntidadServiceRepo;

    @Mock
    PddMpIndicadorEntidadMapper pddMpIndicadorEntidad;

    @Mock
    IPddPoliticaPublicaServiceRepo pddPoliticaPublicaServiceRepo;

    @Mock
    PddPoliticaPublicaMapper PddPoliticaPublicaMapper;

    @Mock
    PddMpAnualizarMapper pddMpAnualizarMapper;

    @Mock
    IPddMpAnualizarServiceRepo pddMpAnualizarServiceRepo1;

    @Mock
    IPddMpAnualizarServiceRepo pddMpAnualizarServiceRepoR;

    @Mock
    IPddMpEntidadAnualizarServiceRepo pddMpEntidadAnualizarServiceRepo;

    @Mock
    PddMpEntidadAnualizarMapper pddMpEntidadAnualizarMapper;

    /**
     * Metodo de validacion para intanciar todos los objetos
     */
    @Test
    void funciona() {
        PddDTO pddDTO = new PddDTO();
        pddDTO.setIdPlanDesarrollo(1L);
        Assertions.assertNotNull(pddDTO);
    }
}
