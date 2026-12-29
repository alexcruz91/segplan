package co.gov.sdp.spdd.data.serviciofacade.bp;

import co.gov.sdp.nhspdd.common.dto.GestionArchivoUcmDTO;
import co.gov.sdp.nhspdd.common.dto.bp.*;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoSDH;
import co.gov.sdp.spdd.data.model.bp.reporteebi.ArchivoUcm;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.util.List;

/**
 * Clase que representa el Facade para el servicio Registrar del modulo BP
 *
 * @author Bryan Munoz
 * @version 1.0 01/04/20
 */
@Component
public class SessionRegistroBP extends SessionBP implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Metodo que permite guardar la informacion basica de un proyecto de inversion.
     * Este guardar corresponde a la informacion que existe en el TAB-Identificacion del proyecto
     *
     * @param bpProyectoInversionDTO Objeto de tipo BpProyectoInversionDTO que contiene la informacion para guardar
     * @return un objeto de tipo BpProyectoInversionDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyectoInversionDTO guardarProyectoInversionTABIndentificacionProyecto(
            BpProyectoInversionDTO bpProyectoInversionDTO) throws SpddExceptions {

        return bpProyectoInversionMapper.bpProyectoInversionEntityToDTO(bpProyectoInversionServiceRepo
                .guardar(bpProyectoInversionMapper.bpProyectoInversionDTOToEntity(bpProyectoInversionDTO)));
    }

    /**
     * Metodo que permite guardar la informacion basica de un tipo de proyecto de inversion.
     * Este guardar corresponde a la informacion que existe en el TAB-Identificacion del proyecto.
     *
     * @param bpProyInvTipoDTO Objeto de tipo BpProyInvTipoDTO que contiene la informacion para guardar
     * @return un objeto de tipo BpProyInvTipoDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvTipoDTO guardarProyInvTipo(BpProyInvTipoDTO bpProyInvTipoDTO) throws SpddExceptions {
        return bpProyInvTipoMapper.bpProyInvTipoEntityToDTO(
                bpProyInvTipoServiceRepo.guardar(bpProyInvTipoMapper.bpProyInvTipoDTOToEntity(bpProyInvTipoDTO)));
    }

    /**
     * Metodo que agrega un grupo etario segun la iniciativa ciudadana
     *
     * @param peticion Objeto de tipo dto con los datos a almacenar
     * @return el dto con un id generado por la BD
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpIniciativaEtarioDTO guardarGrupoEtario(BpIniciativaEtarioDTO peticion) throws SpddExceptions {
        return bpIniciativaEtarioMapper.etarioEntityToDTO(
                bpIniciativaEtarioServiceRepo.guardar(bpIniciativaEtarioMapper.etarioDTOToEntity(peticion)));
    }

    /**
     * Metodo que agrega una ubicacion segun la iniciativa ciudadana
     *
     * @param peticion Objeto de tipo dto con los datos a almacenar
     * @return el dto con un id generado por la BD
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpIniciativaUbicacionDTO guardarUbicacion(BpIniciativaUbicacionDTO peticion) throws SpddExceptions {
        return bpIniciativaUbicacionMapper.iniciativaUbicacionEntityToDTO(bpIniciativaUbicacionServiceRepo
                .guardar(bpIniciativaUbicacionMapper.iniciativaUbicacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que agrega una ubicacion segun la iniciativa condicion
     *
     * @param peticion Objeto de tipo dto con los datos a almacenar
     * @return el dto con un id generado por la BD
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpIniciativaCondicionDTO guardarCondicionIniciativa(BpIniciativaCondicionDTO peticion)
            throws SpddExceptions {
        return bpIniciativaCondicionMapper.iniciativaCondicionEntityToDTO(bpIniciativaCondicionServiceRepo
                .guardar(bpIniciativaCondicionMapper.iniciativaCondicionDTOToEntity(peticion)));
    }

    /**
     * Metodo que almacena una iniciativa ciudadana
     *
     * @param peticion Objeto de tipo dto con los datos a almacenar
     * @return el dto con un id generado por la BD
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpIniciativaCiudadanaDTO guardarIniciativaCiudadana(BpIniciativaCiudadanaDTO peticion)
            throws SpddExceptions {
        return iniciativaCiudadanaMapper.bpIniciativaCiudadanaEntityToDTO(iniciativaCiudadanaServiceRepo
                .guardar(iniciativaCiudadanaMapper.bpIniciativaCiudadanaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar la informacion de un BpProyInvAporte la cual indica la realacion entre un
     * BpProyectoInversion y BpAporteCiudadano
     *
     * @param bpProyInvAporteDTO Objeto de tipo BpProyInvAporteDTO que contiene la informacion para guardar
     * @return un objeto de tipo BpProyInvAporteDTO con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvAporteDTO guardarBpProyInvAporte(BpProyInvAporteDTO bpProyInvAporteDTO) throws SpddExceptions {
        return bpProyInvAporteMapper.bpProyInvAporteEntityToDTO(bpProyInvAporteServiceRepo
                .guardar(bpProyInvAporteMapper.bpProyInvAporteDTOToEntity(bpProyInvAporteDTO)));
    }

    /**
     * Metodo que permite guardar la informacion de un BpAporteCiudadano en BD
     *
     * @param bpAporteCiudadanoDTO objeto de tipo BpAporteCiudadanoDTO con la informacion para guardar en BD
     * @return un objeto de tipo BpAporteCiudadanoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpAporteCiudadanoDTO guardarBPAporteCiudadano(BpAporteCiudadanoDTO bpAporteCiudadanoDTO)
            throws SpddExceptions {
        return bpAporteCiudadanoMapper.bpAporteCiudadanoEntityToDTO(bpAporteCiudadanoServiceRepo
                .guardar(bpAporteCiudadanoMapper.bpAporteCiudadanoDTOToEntity(bpAporteCiudadanoDTO)));
    }

    /**
     * Metodo que permite guardar la informacion de un BpProyInvIniciativa en BD
     *
     * @param bpProyInvIniciativaDTO objeto de tipo BpProyInvIniciativaDTO con la informacin para guardar en BD
     * @return un objeto de tipo BpProyInvIniciativaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvIniciativaDTO guardarBpProyInvIniciativa(BpProyInvIniciativaDTO bpProyInvIniciativaDTO)
            throws SpddExceptions {
        return bpProyInvIniciativaMapper.bpProyInvIniciativaEntityToDTO(bpProyInvIniciativaServiceRepo
                .guardar(bpProyInvIniciativaMapper.bpProyInvIniciativaDTOToEntity(bpProyInvIniciativaDTO)));
    }

    /**
     * Metodo que permite guardar la informacion de un BpProyInvLocaliza en BD
     *
     * @param BpProyInvLocalizaDTO objeto de tipo BpProyInvLocalizaDTO con la informacion para guardar en BD
     * @return un objeto de tipo BpProyInvLocalizaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvLocalizaDTO guardarBPProyectoInvLocaliza(BpProyInvLocalizaDTO BpProyInvLocalizaDTO)
            throws SpddExceptions {
        return bpProyInvLocalizaMapper.BpProyInvLocalizaEntityToDTO(bpProyInvLocalizaServiceRepo
                .guardar(bpProyInvLocalizaMapper.BpProyInvLocalizaDTOToEntity(BpProyInvLocalizaDTO)));
    }

    /**
     * Metodo que permite guardar una BpProyInvEspecif en BD
     *
     * @param peticion objeto de tipo BpProyInvEspecifDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvEspecifDTO guardarBpProyInvEspecif(BpProyInvEspecifDTO peticion) throws SpddExceptions {
        return bpProyInvEspecifMapper.bpProyInvEspecifEntityToDTO(
                bpProyInvEspecifServiceRepo.guardar(bpProyInvEspecifMapper.bpProyInvEspecifDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar una BpProyInvMetaPlan en BD
     *
     * @param peticion objeto de tipo BpProyInvMetaPlanDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvEspecifDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvMetaPlanDTO guardarBpProyInvMetaPlan(BpProyInvMetaPlanDTO peticion) throws SpddExceptions {
        return bpProyInvMetaPlanMapper.bpProyInvMetaPlanEntityToDTO(
                bpProyInvMetaPlanServiceRepo.guardar(bpProyInvMetaPlanMapper.bpProyInvMetaPlanDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar una BpProyInvProducto en BD
     *
     * @param peticion objeto de tipo BpProyInvProductoDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvProductoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvProductoDTO guardarBpProyInvProducto(BpProyInvProductoDTO peticion) throws SpddExceptions {
        return bpProyInvProductoMapper.bpProyInvProductoEntityToDTO(
                bpProyInvProductoServiceRepo.guardar(bpProyInvProductoMapper.bpProyInvProductoDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar una BpProyInvActividad en BD
     *
     * @param peticion objeto de tipo BpProyInvActividadDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvActividadDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvActividadDTO guardarBpProyInvActividad(BpProyInvActividadDTO peticion) throws SpddExceptions {
        return bpProyInvActividadMapper.bpProyInvActividadEntityToDTO(bpProyInvActividadServiceRepo
                .guardar(bpProyInvActividadMapper.bpProyInvActividadDTOToEntity(peticion)));

    }

    /**
     * Metodo que permite guardar un BpProyInvFinancia en BD
     *
     * @param peticion objeto de tipo BpProyInvFinanciaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvFinanciaDTO con la informacion a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFinanciaDTO registrarBpProyInvFinancia(BpProyInvFinanciaDTO peticion) throws SpddExceptions {
        return bpProyInvFinanciaMapper.bpProyInvFinanciaEntityToDTO(
                bpProyInvFinanciaServiceRepo.guardar(bpProyInvFinanciaMapper.bpProyInvFinanciaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un BpProyInvAnualiza en BD
     *
     * @param peticion objeto de tipo BpProyInvAnualizaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvAnualizaDTO con la informacion a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvAnualizaDTO registrarBpProyInvAnualiza(BpProyInvAnualizaDTO peticion) throws SpddExceptions {
        return bpProyInvAnualizaMapper.bpProyInvAnualizEntityToDTO(
                bpProyInvAnualizaServiceRepo.guardar(bpProyInvAnualizaMapper.bpProyInvAnualizaDTOToEntity(peticion)));

    }

    /**
     * Metodo que permite guardar un BpProyInvPoblacion en la Bd
     *
     * @param peticion objeto de tipo BpProyInvPoblacionDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPoblacionDTO con la informacion a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPoblacionDTO guardarBpProyInvPoblacion(BpProyInvPoblacionDTO peticion) throws SpddExceptions {
        return bpProyInvPoblacionMapper.bpProyInvPoblacionEntityToDTO(bpProyInvPoblacionServiceRepo
                .guardar(bpProyInvPoblacionMapper.bpProyInvPoblacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un BpProyInvEtnico en la Bd
     *
     * @param peticion objeto de tipo BpProyInvEtnicoDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvEtnicoDTO con la informacion a guardar
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvEtnicoDTO guardarBpProyInvEtnico(BpProyInvEtnicoDTO peticion) throws SpddExceptions {
        return bpProyInvEtnicoMapper.bpProyInvEtnicoEntityToDTO(
                bpProyInvEtnicoServiceRepo.guardar(bpProyInvEtnicoMapper.bpProyInvEtnicoDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un BpProyInvPolitica en la BD
     *
     * @param bpProyInvPoliticaDTO objeto de tipo BpProyInvPoliticaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPoliticaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPoliticaDTO guardarBpProyInvPolitica(BpProyInvPoliticaDTO bpProyInvPoliticaDTO)
            throws SpddExceptions {
        return bpProyInvPoliticaMapper.bpProyInvPoliticaEntityToDTO(bpProyInvPoliticaServiceRepo
                .guardar(bpProyInvPoliticaMapper.bpProyInvPoliticaDTOToEntity(bpProyInvPoliticaDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvLinea en la BD
     *
     * @param bpProyInvLineaDTO objeto de tipo BpProyInvLineaDTO con la informacion a guardar
     * @return un objeto de tipo bpProyInvLineaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvLineaDTO guardarBpProyInvLinea(BpProyInvLineaDTO bpProyInvLineaDTO) throws SpddExceptions {
        return bpProyInvLineaMapper.bpProyInvLineaEntityToDTO(
                bpProyInvLineaServiceRepo.guardar(bpProyInvLineaMapper.bpProyInvLineaDTOToEntity(bpProyInvLineaDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvFileArbol en la BD
     *
     * @param bpProyInvFileArbolDTO objeto de tipo BpProyInvFileArbolDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvFileArbolDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFileArbolDTO guardarBpProyInvFileArbol(BpProyInvFileArbolDTO bpProyInvFileArbolDTO)
            throws SpddExceptions {
        return bpProyInvFileArbolMapper.bpProyInvFileArbolEntityToDTO(bpProyectoInvFileArbolServiceRepo
                .guardar(bpProyInvFileArbolMapper.bpProyInvFileArbolDTOToEntity(bpProyInvFileArbolDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvPrm en la BD
     *
     * @param bpProyInvPrmDTO objeto de tipo BpProyInvPmrDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPmrDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPmrDTO guardarBpProyInvPmr(BpProyInvPmrDTO bpProyInvPrmDTO) throws SpddExceptions {
        return bpProyInvPmrMapper.bpProyInvPmrEntityToDTO(
                bpProyInvPmrServiceRepo.guardar(bpProyInvPmrMapper.bpProyInvPmrDTOToEntity(bpProyInvPrmDTO)));

    }

    /**
     * Metodo que permite guardar un BpProyInvObraPot en la BD
     *
     * @param bpProyInvObraPotDTO objeto de tipo BpProyInvObraPotDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvObraPotDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvObraPotDTO guardarBpProyInvObraPot(BpProyInvObraPotDTO bpProyInvObraPotDTO) throws SpddExceptions {
        return bpProyInvObraPotMapper.bpProyInvObraPotEntityToDTO(bpProyInvObraPotServiceRepo
                .guardar(bpProyInvObraPotMapper.bpProyInvObraPotDTOToEntity(bpProyInvObraPotDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvComponente en la BD
     *
     * @param peticion objeto de tipo BpProyInvComponenteDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvComponenteDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvComponenteDTO guardarBpProyInvComponente(BpProyInvComponenteDTO peticion) throws SpddExceptions {
        return bpProyInvComponenteMapper.bpProyInvComponenteEntityToDTO(bpProyInvComponenteServiceRepo
                .guardar(bpProyInvComponenteMapper.bpProyInvPoblacionDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un BpProyInvAtribPdd en la Bd
     *
     * @param bpProyInvAtribPddDTO objeto de tipo BpProyInvAtribPddDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvAtribPddDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvAtribPddDTO guardarBpProyInvAtribPdd(BpProyInvAtribPddDTO bpProyInvAtribPddDTO)
            throws SpddExceptions {
        return bpProyInvAtribPddMapper.bpProyInvAtribPddEntityToDTO(bpProyInvAtribPddServiceRepo
                .guardar(bpProyInvAtribPddMapper.bpProyInvAtribPddDTOToEntity(bpProyInvAtribPddDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvAtribPdl en la Bd
     *
     * @param bpProyInvAtribPdlDTO objeto de tipo BpProyInvAtribPdlDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvAtribPdlDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvAtribPdlDTO guardarBpProyInvAtribPdl(BpProyInvAtribPdlDTO bpProyInvAtribPdlDTO)
            throws SpddExceptions {
        return bpProyInvAtribPdlMapper.bpProyInvAtribPdlEntityToDTO(bpProyInvAtribPdlServiceRepo
                .guardar(bpProyInvAtribPdlMapper.bpProyInvAtribPdlDTOToEntity(bpProyInvAtribPdlDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvFlujo en la Bd
     *
     * @param bpProyInvFlujoDTO objeto de tipo BpProyInvFlujoDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvFlujoDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFlujoDTO guardarBpProyInvFlujo(BpProyInvFlujoDTO bpProyInvFlujoDTO) throws SpddExceptions {
        return bpProyInvFlujoMapper.bpProyInvFlujoEntityToDTO(bpProyInvFlujoServiceRepo
                .guardar(bpProyInvFlujoMapper.bpProyInvPoblacionDTOToEntity(bpProyInvFlujoDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvPosterior en la BD
     *
     * @param bpProyInvPosteriorDTO objeto con la informacion a guardar
     * @return un objeto de tipo BpProyInvPosteriorDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPosteriorDTO guardarBpProyInvPosterior(BpProyInvPosteriorDTO bpProyInvPosteriorDTO)
            throws SpddExceptions {
        return bpProyInvPosteriorMapper.bpProyInvPosteriorEntityToDTO(bpProyInvPosteriorServiceRepo
                .guardar(bpProyInvPosteriorMapper.bpProyInvPosteriorDTOToEntity(bpProyInvPosteriorDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvFutura en la BD
     *
     * @param bpProyInvFuturaDTO objeto con la informacion a guardar
     * @return un objeto de tipo BpProyInvFuturaDTO objeto con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFuturaDTO guardarBpProyInvFutura(BpProyInvFuturaDTO bpProyInvFuturaDTO) throws SpddExceptions {
        return bpProyInvFuturaMapper.bpProyInvFuturaEntityToDTO(bpProyInvFuturaServiceRepo
                .guardar(bpProyInvFuturaMapper.bpProyInvFuturaDTOToEntity(bpProyInvFuturaDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvMpInd en la BD
     *
     * @param bpProyInvMpIndDTO objeto de tipo BpProyInvMpIndDTO con la iformacion a guardar.
     * @return un objeto de tipo BpProyInvMpIndDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvMpIndDTO guardarBpProyInvMpIndDTO(BpProyInvMpIndDTO bpProyInvMpIndDTO) throws SpddExceptions {
        return bpProyInvMpIndMapper.bpProyInvMpIndEntityToDTO(
                bpProyInvMpIndServiceRepo.guardar(bpProyInvMpIndMapper.bpProyInvMpIndDTOToEntity(bpProyInvMpIndDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvFileFormula en la BD
     *
     * @param peticion objeto de tipo BpProyInvFileFormulaDTO con la iformacion a guardar.
     * @return un objeto de tipo BpProyInvFileFormulaDTO con la informacion guardada
     */
    public BpProyInvFileFormulaDTO guardarBpPrroyInvFileFormula(BpProyInvFileFormulaDTO peticion) {
        return bpProyInvFileFormulaMapper.bpProyInvFileFormulaEntityToDTO(bpProyInvFileFormulaServiceRepo
                .guardar(bpProyInvFileFormulaMapper.bpProyInvFileFormulaDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un BpProyInvFileEstudio en la BD
     *
     * @param bpProyInvFileEstudioDTO objeto de tipo BpProyInvFileEstudioDTO con la iformacion a guardar.
     * @return un objeto de tipo BpProyInvFileEstudioDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFileEstudioDTO guardarBpProyInvFileEstudio(BpProyInvFileEstudioDTO bpProyInvFileEstudioDTO)
            throws SpddExceptions {
        return bpProyInvFileEstudioMapper.bpProyInvFileEstudioEntityToDTO(bpProyInvFileEstudioServiceRepo
                .guardar(bpProyInvFileEstudioMapper.bpProyInvFileEstudioDTOToEntity(bpProyInvFileEstudioDTO)));
    }

    /**
     * Metodo que permite guardar un BpProyInvViabilidad en la BD
     *
     * @param peticion objeto de tipo BpProyInvViabilidadDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvViabilidadDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvViabilidadDTO guardarBpProyInvViabilidad(BpProyInvViabilidadDTO peticion) throws SpddExceptions {
        return bpProyInvViabilidadMapper.bpProyInvViabilidadEntityToDTO(bpProyInvViabilidadServiceRepo
                .guardar(bpProyInvViabilidadMapper.bpProyInvViabilidadDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un BpProyInvFileResp en la BD
     *
     * @param peticion objeto de tipo BpProyInvFileRespDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvFileRespDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvFileRespDTO guardarBpProyInvFileResp(BpProyInvFileRespDTO peticion) throws SpddExceptions {
        return bpProyInvFileRespMapper.bpProyInvFileRespEntityToDTO(
                bpProyInvFileRespServiceRepo.guardar(bpProyInvFileRespMapper.bpProyInvFileRespDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un BpProyInvCompApp en la BD
     *
     * @param peticion objeto de tipo BpProyInvCompAppDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvCompAppDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvCompAppDTO guardarBpProyInvCompApp(BpProyInvCompAppDTO peticion) throws SpddExceptions {
        return bpProyInvCompAppMapper.bpProyInvCompaPPEntityToDTO(
                bpProyInvCompAppServiceRepo.guardar(bpProyInvCompAppMapper.bpProyInvCompaPPDTOToEntity(peticion)));
    }

    /**
     * Metodo que permite guardar un BpProyInvPreguntaVia en la BD
     *
     * @param bpProyInvPreguntaViaDTO objeto de tipo BpProyInvPreguntaViaDTO con la informacion a guardar
     * @return un objeto de tipo BpProyInvPreguntaViaDTO con la informacion guardada
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvPreguntaViaDTO guardarBpProyInvPreguntaVia(BpProyInvPreguntaViaDTO bpProyInvPreguntaViaDTO) throws SpddExceptions {
        return bpProyInvPreguntaViaMapper.bpProyInvPreguntaViaEntityToDTO(bpProyInvPreguntaViaServiceRepo.guardar(bpProyInvPreguntaViaMapper.bpProyInvPreguntaViaDTOToEntity(bpProyInvPreguntaViaDTO)));
    }

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el
     * versionamiento o copia de informacion de toda informacion del proyecto de inversion especificado.
     *
     * @param idProyInversion Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
     * @return un Long que representa el proyecto de inversion creado para la nueva version
     * @throws SpddExceptions excepcion general de Segplan
     */
    public Long realizarVersionamientoDeBpProyectoInversion(Long idProyInversion) throws SpddExceptions {
        return bpProyectoInversionServiceRepo.realizarVersionamientoDeBpProyectoInversion(idProyInversion);
    }

    /**
     * Metodo que permite realizar el llamado del procedimiento almacenado en BD que se encarga de realizar el versionamiento
     * o copia de informacion de cronograma de tareas del proyecto de inversion especificado al nuevo especificado.
     *
     * @param idProyInversion      Long que representa el proyecto de inversion al cual se le va a realizar la copia de informacion.
     * @param idProyInversionNuevo Long que representa el proyecto de inversión destino
     */
    public void realizarCopiaCronogramaTareasVersionamiento(Long idProyInversion, Long idProyInversionNuevo) {
        bpProyectoInversionServiceRepo.realizarCopiaCronogramaTareasVersionamiento(idProyInversion, idProyInversionNuevo);
    }

    /**
     * Metodo que crea el reporte de diferencias entre dos versiones de fichas EBI
     *
     * @param codigoEntidad  String que identifica a la entidad
     * @param codigo         Long que representa el codigo del proyecto
     * @param versionInicial String que representa la version inicial del proyecto
     * @param versionFinal   String que representa la version final del proyecto
     * @return un valor booleano dependiendo si se genera errores al crear el reporte
     */
    public boolean crearReporteDiferenciaFichaEbi(String codigoEntidad, Long codigo, String versionInicial, String versionFinal) {
        return iBPReporteDifFichaEbiRepo.crearReporteDiferenciaFichaEbi(codigoEntidad, codigo, versionInicial, versionFinal);
    }

    /**
     * Metodo que registra en BD los metadados del archivo UCM a enviar
     *
     * @param gestionArchivoUcmDTO objeto DTO de tipo GestionArchivoUcmDTO que contiene la informacion para filtrar
     * @return un valor booleano dependiendo si se registro el archivo Ucm
     */
    public boolean registrarArchivoUcmFichaEbi(GestionArchivoUcmDTO gestionArchivoUcmDTO) {
        return iArchivoUcmServiceRepo.registrarArchivoUcmFichaEbi(gestionArchivoUcmDTO);
    }

    /**
     * Metodo que permite actualizar el archivo Ucm Ficha Ebi
     *
     * @param archivoUcm Objeto de tipo ArchivoUcm que contiene la informacion para filtrar
     */
    public void actualizarArchivoUcmFichaEbi(ArchivoUcm archivoUcm) {
        iArchivoUcmServiceRepo.guardar(archivoUcm);
    }

    /**
     * Metodo que permiter guardar una lista de registros de archivo SDH
     *
     * @param listaArchivoSdh List que contien una lista de registros de archivo SDH
     */
    public void guardarArchivoSdh(List<ArchivoSDH> listaArchivoSdh) {
        iArchivoSdhServiceRepo.guardarAll(listaArchivoSdh);
    }

    /**
     * Metodo que permite guardar la informacion basica de la asociacion de un proyecto de inversion con una Upl
     *
     * @param bpProyInvUplDto Objeto de tipo BpProyInvUplDto que contiene la informacion para guardar
     * @return un objeto de tipo BpProyInvUplDto con la informacion que se guardo
     * @throws SpddExceptions excepcion general de Segplan
     */
    public BpProyInvUplDto guardarProyInvUpl(BpProyInvUplDto bpProyInvUplDto) throws SpddExceptions {
        return bpProyInvUplMapper.bpProyInvUplEntityToDTO(
                bpProyInvUplServiceRepo.guardar(bpProyInvUplMapper.bpProyInvUplDtoToEntity(bpProyInvUplDto)));
    }

}
