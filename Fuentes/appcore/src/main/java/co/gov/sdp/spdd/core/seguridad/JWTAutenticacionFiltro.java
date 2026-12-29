package co.gov.sdp.spdd.core.seguridad;

import co.gov.sdp.nhspdd.common.util.NHSPDDConstantes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Clase que contiene los metodos y servicios para la autenticacion JWT
 *
 * @author Raul Londono Murillo
 * @version 1.0 14/01/2020
 */
@Component
@Order(1)
public class JWTAutenticacionFiltro extends OncePerRequestFilter {

    @Autowired
    private JWTUtil jwtUtil;


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        boolean autorizar = false;
        String jwt = getJwtFromRequest(request);
        /*Se implementa esta condicion para permitir metodos publicos en un path espesifico*/
        if (request.toString().contains("/publico/")
                || (request.toString().contains(NHSPDDConstantes.CORE_CONTROLLER_BUZON_NOTIFICACION_OBTENER_NOTIFICACIONES)
                || request.toString().contains("proxy.jsp"))
                || (StringUtils.hasText(jwt) && jwtUtil.validarToken(jwt))) {
            autorizar = true;
        }
        if (autorizar) {
            filterChain.doFilter(request, response);
        } else {
            SecurityContextHolder.clearContext();
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);

        }

    }

    /**
     * Obtener el token desde una peticion https
     *
     * @param request Peticion http del lado del cliente
     * @return String que contiene el token de seguridad obtenido
     */
    private String getJwtFromRequest(HttpServletRequest request) {
        String token = request.getHeader(NHSPDDConstantes.HEADER_STRING);
        if (token != null && StringUtils.hasText(token) && token.startsWith(NHSPDDConstantes.TOKEN_PREFIX)) {
            return token.substring(6);
        }
        return "";
    }

}
