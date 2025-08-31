package es.unican.ss.jwt;

import java.io.IOException;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;

import es.unican.ss.interfaces.Timed;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;

/**
 * Clase para filtrar las peticiones por su autorizacion
 * @author Adrian Garcia Cubas
 *
 */
@Provider
@Timed
public class AuthorizationRequestFilter implements ContainerRequestFilter{

	@Override
	public void filter(ContainerRequestContext requestContext) throws IOException {

		String token = requestContext.getHeaderString(HttpHeaders.AUTHORIZATION);
		
		try { // Comprobamos que el token que pasan es correcto
			Jws<Claims> jwt = Jwts.parser().
					setSigningKey(JwtKey.getJwtKey()).
					parseClaimsJws(token);
			
			
		} catch (JwtException e) { // Si el token no coincide o expira, no tendra autorizacion
			requestContext.abortWith(Response.status(Response.Status.UNAUTHORIZED).build());
		}
		
	}
}

