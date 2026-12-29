package co.gov.sdp.nhspdd.common.dto.pa;

import co.gov.sdp.nhspdd.common.dto.RespuestaDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
public class ReportesBackgroundDTO extends RespuestaDTO {
    private Long idBackground;
    private String userRequest;
    private Date datetimeRequest;
    private String filters;
    private Date datetimeResponse;
    private short state;
}
