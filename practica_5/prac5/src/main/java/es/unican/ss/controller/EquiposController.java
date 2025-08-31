package es.unican.ss.controller;

import java.io.IOException;
import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.HeaderParam;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

import es.unican.ss.dao.ILigaDAO;
import es.unican.ss.dao.LigaDAO;
import es.unican.ss.dominio.Equipo;
import es.unican.ss.dominio.Jugador;
import es.unican.ss.dto.JugadoresDTO;
import es.unican.ss.interfaces.Timed;
import es.unican.ss.jwt.AuthorizationRequestFilter;
import io.jsonwebtoken.JwtException;


/**
 * Controlador de las URIs de los equipo
 * @author Adrian Garcia
 * Path equipos - Path base de los equipos
 */
@Path("/equipos")
public class EquiposController {

	ILigaDAO ligaDAO;
	AuthorizationRequestFilter filtro; 

	/**
	 * Constructor de la clase
	 */
	public EquiposController() {
		ligaDAO = new LigaDAO();
		filtro = new AuthorizationRequestFilter();
	}


	/**
	 * Metodo de control de una llamada get sobre un equipo
	 *
	 * @param nombreEquipo nombre del equipo a mostrar
	 * @return el equipo
	 */
	@GET
	@Path("/{nombre}")
	@Produces({"application/xml", "application/json"})
	public Response getEquipo(@PathParam("nombre") String nombreEquipo) {
		// Buscamos el equipo mediante la DAO
		Equipo equipo = ligaDAO.getEquipo(nombreEquipo);

		Response.ResponseBuilder builder;

		if(equipo == null){ //Si el equipo es nulo, sacamos 404
			builder = Response.status(Response.Status.NOT_FOUND);
		} else { //Si el equipo existe devolvemos un 200 con el equipo
			builder = Response.ok(equipo);
		}
		return builder.build();
	}

	/**
	 * Metodo de control de una llamada put sobre un equipo
	 *
	 * @param nombreEquipo nombre del equipo a mostrar
	 * @return el equipo
	 */
	@PUT
	@Timed
	@Path("/{nombre}")
	@Produces({"application/xml", "application/json"})
	@Consumes({"application/xml", "application/json"})
	public Response actualizaEquipo(@PathParam("nombre") String nombreEquipo,
			@Context ContainerRequestContext context,
			@HeaderParam("Authorization") String token ,Equipo e) {

		Response.ResponseBuilder builder;

	

			// Si el token es valido, continuamos normalmente 

			// Buscamos el equipo mediante la DAO
			Equipo equipo = ligaDAO.getEquipo(nombreEquipo);

			if(equipo == null){ //Si el equipo es nulo, sacamos 404
				builder = Response.status(Response.Status.NOT_FOUND);
			} else { //Si el equipo existe devolvemos un 200 con el equipo
				ligaDAO.actualizaEquipo(e);
				builder = Response.ok(e);
			}
	


		return builder.build();
	}

	/**
	 * Metodo de control de una llamada get para mostrar
	 * los jugadores de un equipo
	 *
	 * @param nombreEquipo nombre del equipo
	 * @return jugadores del equipo
	 */
	@GET
	@Path("/{nombre}/jugadores")
	@Produces({"application/xml", "application/json"})
	public Response getJugadoresEquipo(@PathParam("nombre") String nombreEquipo) {
		//Buscamos el equipo en la DAO
		Equipo equipoEncontrado = ligaDAO.getEquipo(nombreEquipo);

		Response.ResponseBuilder builder;

		if(equipoEncontrado == null){ //Si el equipo es nulo devolvemos 404
			builder = Response.status(Response.Status.NOT_FOUND);
		}else {
			//Creamos una lista con lo jugadores del equipo encontrado
			List<Jugador> jugadores = equipoEncontrado.getJugadores();
			if(jugadores.isEmpty()) { //Si no hay jugadores devolvemos un 404
				builder = Response.status(Response.Status.NOT_FOUND);
			} else { //Si el equipo existe devolvemos un 200 con los jugadores
				JugadoresDTO jugadoresDTO = new JugadoresDTO(jugadores);

				builder = Response.ok(jugadoresDTO);
			}
		}
		return builder.build();
	}

	/**
	 * Metodo de control de una llamada get sobre un jugador
	 *
	 * @param nombreEquipo nombre del equipo
	 * @param dorsal dorsal del jugador buscado
	 * @return jugador
	 */
	@GET
	@Path("/{nombre}/jugadores/{dorsal}")
	@Produces({"application/xml", "application/json"})
	public Response getJugador(@PathParam("nombre") String nombreEquipo, @PathParam("dorsal") 
	String dorsal) {
		// Buscamos el jugador en la DAO
		Jugador jugador  = ligaDAO.getJugador(nombreEquipo, dorsal);
		Response.ResponseBuilder builder;

		if(jugador == null){ // Si no encontramos al jugador devolvemos un 404
			builder = Response.status(Response.Status.NOT_FOUND);
		} else { //Si el equipo existe devolvemos un 200 con el jugador
			builder = Response.ok(jugador);
		}
		return builder.build();
	}

	/**
	 * Metodo para añadir y actualizar un jugador
	 *
	 * @param nombreEquipo nombre del equipo del jugador
	 * @param dorsal dorsal del jugador
	 * @param j el dorsal
	 * @return jugador creado
	 */
	@PUT
	@Timed
	@Path("/{nombre}/jugadores/{dorsal}")
	@Produces({"application/xml", "application/json"})
	@Consumes({"application/xml", "application/json"})
	public Response putJugador(@PathParam("nombre") String nombreEquipo, 
			@PathParam("dorsal") int dorsal, @HeaderParam("Authorization") String token,
			@Context UriInfo uriInfo, @Context ContainerRequestContext context,
			Jugador j) {
		Response.ResponseBuilder builder;

		try {
			// Miramos si el token es valido
			filtro.filter(context);

			// Buscamos el jugador para mas adelante saber el codigo a devolver
			Jugador jugadorEncontrado = ligaDAO.getJugador(nombreEquipo, j.getDorsal());
			// Llamamos al metodo de la DAO que crea o actualiza al jugador
			Jugador jugador  = ligaDAO.actualizaJugador(nombreEquipo, j);

			if(jugador == null){ // Si eljugador no existe devolvemos 404
				builder = Response.status(Response.Status.NOT_FOUND);
			} else if (jugadorEncontrado == null){ // Si creamos al jugador devolvemos 201
				builder = Response.created(uriInfo.getAbsolutePath());
			} else { // Si actualizamos al jugador devolvemos 200
				builder = Response.ok(jugador);
			}

		} catch (JwtException exception) { // Si el token no es valido devolvemos 401
			builder = Response.status(Response.Status.UNAUTHORIZED);
		} catch (IOException e) { // Si sale este error estas jodido
			builder = Response.status(Response.Status.INTERNAL_SERVER_ERROR);
			e.printStackTrace();
		}

		return builder.build();
	}


	/**
	 * Metodo para borrar un jugador.
	 *
	 * @param nombreEquipo the nombre equipo
	 * @param dorsal dorsal del jugador
	 * @param j jugador a eliminar
	 * @return jugador eliminado
	 */
	@DELETE
	@Timed
	@Path("/{nombre}/jugadores/{dorsal}")
	@Produces({"application/xml", "application/json"})
	@Consumes({"application/xml", "application/json"})
	public Response deleteJugador(@PathParam("nombre") String nombreEquipo, 
			@PathParam("dorsal") String dorsal,
			@Context ContainerRequestContext context, 
			@HeaderParam("Authorization") String token) {
		Response.ResponseBuilder builder;

		// Miramos si el token es valido
		try {
			filtro.filter(context);

			// Si el token es valido continuamos normalmente

			// Buscamos el jugador para mas adelante saber el codigo a devolver
			Jugador jugadorEncontrado = ligaDAO.getJugador(nombreEquipo, dorsal);

			if(jugadorEncontrado == null){ // Si el jugador no existe devolvemos 404
				builder = Response.status(Response.Status.NOT_FOUND);
			} else { // Si el jjugador ha sido eliminado devolvemos 200
				// Llamamos al metodo de la DAO para eliminar un jugador
				Jugador jugador  = ligaDAO.eliminaJugador(nombreEquipo, jugadorEncontrado);
				builder = Response.ok(jugador);
			}

		} catch (JwtException exception) { // Si el token no es valido devolvemos 401
			builder = Response.status(Response.Status.UNAUTHORIZED);
		} catch (IOException e) {// Si sale este error estas jodido
			builder = Response.status(Response.Status.INTERNAL_SERVER_ERROR);
		}

		return builder.build();
	}

}
