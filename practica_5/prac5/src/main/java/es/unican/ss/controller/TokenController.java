package es.unican.ss.controller;

import java.time.Instant;
import java.util.Date;

import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

import es.unican.ss.jwt.JwtKey;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

/**
 * Controlador de las URI de los tokens
 * @author Adrian Garcia Cubas
 * Path token - Path base de los tokens
 */
@Path("/tokens")
public class TokenController {

	// CONSTRUCTOR
	
	public TokenController() { 
	}
	
	// METODOS
	
	/**
	 * Metodo que crea y devuelve un token para un usuario
	 * @return token token del usuario
	 */
	@GET
	@Path("/creaToken")
	@Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
	public String createToken() {
		// Llave secreta
		//Key SECRET_KEY = JwtKey.getJwtKey();
		String SECRET_KEY = JwtKey.getJwtKey();
		
		// 2 minutos de validez
		Date expiration = Date.from(Instant.now().plusSeconds(120));
		
		//Creamos el token
		String token = Jwts.builder().
				signWith(SignatureAlgorithm.HS256, SECRET_KEY).
				setExpiration(expiration).
				compact();
		
		return token;
	}
	
}
