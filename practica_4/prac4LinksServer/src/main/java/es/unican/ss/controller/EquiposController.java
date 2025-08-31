package es.unican.ss.controller;

import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

import es.unican.ss.dao.ILigaDAO;
import es.unican.ss.dao.LigaDAO;
import es.unican.ss.dominio.Equipo;
import es.unican.ss.dominio.Jugador;
import es.unican.ss.dto.JugadoresDTO;


/**
 * Controlador de las URIs de los equipo
 * @author Adrian Garcia
 * Path equipos - Path base de los equipos
 */
@Path("/equipos")
public class EquiposController {

	ILigaDAO ligaDAO;

	/**
	 * Constructor de la clase
	 */
	public EquiposController() {
		ligaDAO = new LigaDAO();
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
	public Response getEquipo(@PathParam("nombre") String nombreEquipo,  @Context UriInfo uriInfo) {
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
	@Path("/{nombre}")
	@Produces({"application/xml", "application/json"})
	@Consumes({"application/xml", "application/json"})
	public Response actualizaEquipo(@PathParam("nombre") String nombreEquipo, Equipo e,  @Context UriInfo uriInfo) {
		Equipo equipo = ligaDAO.getEquipo(nombreEquipo);

		Response.ResponseBuilder builder;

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
	public Response getJugadoresEquipo(@PathParam("nombre") String nombreEquipo,  @Context UriInfo uriInfo) {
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
			} else{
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
	String dorsal,  @Context UriInfo uriInfo) {
		// Buscamos el jugador en la DAO
		Jugador jugador  = ligaDAO.getJugador(nombreEquipo, dorsal);
		Response.ResponseBuilder builder;

		if(jugador == null){ // Si no encontramos al jugador devolvemos un 404
			builder = Response.status(Response.Status.NOT_FOUND);
		} else {
			// JugadorDTO jugadorDTO = new JugadorDTO(jugador);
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
	@Path("/{nombre}/jugadores/{dorsal}")
	@Produces({"application/xml", "application/json"})
	@Consumes({"application/xml", "application/json"})
	public Response putJugador(@PathParam("nombre") String nombreEquipo, 
			@PathParam("dorsal") int dorsal, @Context UriInfo uriInfo, Jugador j) {
		// Buscamos el jugador para mas adelante saber el codigo a devolver
		Jugador jugadorEncontrado = ligaDAO.getJugador(nombreEquipo, j.getDorsal());
		// Llamamos al metodo de la DAO que crea o actualiza al jugador
		Jugador jugador  = ligaDAO.actualizaJugador(nombreEquipo, j);
		Response.ResponseBuilder builder;

		if(jugador == null){ // Si eljugador no existe devolvemos 404
			builder = Response.status(Response.Status.NOT_FOUND);
		} else if (jugadorEncontrado == null){ // Si creamos al jugador devolvemos 201
			builder = Response.created(uriInfo.getAbsolutePath());
		} else { // Si actualizamos al jugador devolvemos 200
			// JugadorDTO jugadorDTO = new JugadorDTO(jugador);
			builder = Response.ok(jugador);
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
	@Path("/{nombre}/jugadores/{dorsal}")
	@Produces({"application/xml", "application/json"})
	@Consumes({"application/xml", "application/json"})
	public Response deleteJugador(@PathParam("nombre") String nombreEquipo, @PathParam("dorsal") 
	String dorsal, @Context UriInfo uriInfo) {
		// Buscamos el jugador para mas adelante saber el codigo a devolver
		Jugador jugadorEncontrado = ligaDAO.getJugador(nombreEquipo, dorsal);
		Response.ResponseBuilder builder;

		if(jugadorEncontrado == null){ // Si el jugador no existe devolvemos 404
			builder = Response.status(Response.Status.NOT_FOUND);
		} else { // Si el jjugador ha sido eliminado devolvemos 200
			// JugadorDTO jugadorDTO = new JugadorDTO(jugador);
			// Llamamos al metodo de la DAO para eliminar un jugador
			Jugador jugador  = ligaDAO.eliminaJugador(nombreEquipo, jugadorEncontrado);
			builder = Response.ok(jugador);
		}
		return builder.build();
	}

}
