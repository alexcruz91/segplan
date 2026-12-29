package co.gov.sdp.spdd.core.service.carga;

import co.gov.sdp.nhspdd.common.dto.ArchivoProcesadoDTO;
import co.gov.sdp.nhspdd.common.exception.SpddExceptions;
import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import co.gov.sdp.spdd.core.iservice.carga.IArchivoProcesadoCargaModificar;
import co.gov.sdp.spdd.data.dao.interfaces.afs.IArchivoProcesadoServiceRepo;
import co.gov.sdp.spdd.data.mapper.ArchivoProcesadoMapper;
import co.gov.sdp.spdd.data.model.afs.ArchivoProcesado;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.when;

/**
 * Clase que contiene los metodos y servicios para la modificacion
 * en el modulo de Archivo Procesado
 *
 * @author Bryan Muños
 * @version 1.0 10/04/2020
 */
@RunWith(SpringRunner.class)
@SpringBootTest(classes = {IArchivoProcesadoCargaModificar.class, ArchivoProcesadoCargaModificar.class})
class ArchivoProcesadoCargaModificarTest {

    @Autowired
    IArchivoProcesadoCargaModificar modificar;

    @MockBean
    IArchivoProcesadoServiceRepo archivoProcesadoServiceRepo;

    @MockBean
    ArchivoProcesadoMapper archivoProcesadoMapper;

    /**
     * Metodo que permite Modificar Archivo Procesado
     *
     * @throws SpddExceptions excepcion general de Segplan
     */
    @Test
    void testModificarArchivoProcesado() throws SpddExceptions {
        ArchivoProcesadoDTO peticion = new ArchivoProcesadoDTO();
        peticion.setIdArchivo(1L);

        ArchivoProcesado archivoProcesado = new ArchivoProcesado();
        archivoProcesado.setIdArchivo(null);

        ArchivoProcesadoDTO res;

        when(archivoProcesadoServiceRepo.obtener(peticion.getIdArchivo())).thenReturn(archivoProcesado);
        res = modificar.modificarArchivoProcesado(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_ERROR_EXTERNO);

        archivoProcesado.setIdArchivo(1L);
        when(archivoProcesadoMapper.ArchivoProcesadoDTOToEntity(peticion)).thenReturn(archivoProcesado);
        when(archivoProcesadoServiceRepo.guardar(archivoProcesado)).thenReturn(archivoProcesado);
        when(archivoProcesadoMapper.ArchivoProcesadoEntityToDTO(archivoProcesado)).thenReturn(new ArchivoProcesadoDTO());
        res = modificar.modificarArchivoProcesado(peticion);
        assertNotNull(res);
        assertThat(res.getCodigoRespuesta()).isEqualTo(NHSPDDConstantes.RESPUESTA_EXITOSA);

    }

}
