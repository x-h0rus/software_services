package es.unican.ss.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.UriInfo;

import es.unican.ss.dao.ILigaDAO;
import es.unican.ss.dao.LigaDAO;
import es.unican.ss.dominio.Equipo;
import es.unican.ss.dominio.Jugador;
import es.unican.ss.dto.EquiposDTO;
import es.unican.ss.dto.GoleadoresDTO;

/**
 * Controlador de las URIs de los grupos
 * @author Adrian Garcia
 * Path equipos - Path base de los grupos
 */
@Path("/grupos")
public class GruposController {

	ILigaDAO ligaDAO;

	public GruposController() {
		ligaDAO = new LigaDAO();
	}
	
	/**
	 * Metodo que devuelve la clasificacion de un grupo
	 * @param id id del grupo del cual mostrar la clasificacion
	 * @return respuesta con la clasificacion
	 */
	@GET
	@Path("/{id}/clasificacion")
	@Produces({"application/xml", "application/json"})
	public Response getClasificacion(@PathParam("id") String id, 
			@QueryParam("index") @DefaultValue("0") int index, @Context UriInfo uriInfo) {
		List<Equipo> equipos = ligaDAO.getEquipos(id);
		//Ordenamos los equipos para mostrarlos ordenados segun sus puntos de liga
		Collections.sort(equipos);

		//List<EquipoDTO> equiposDTO = new ArrayList<EquipoDTO>();
		Response.ResponseBuilder builder;

		if(equipos.isEmpty()){
			builder = Response.status(Response.Status.NOT_FOUND);
		} else {
			EquiposDTO equiposAMeter = new EquiposDTO(equipos, uriInfo, index);

			builder = Response.ok(equiposAMeter);
		}

		return builder.build();
	}

	/**
	 * Metodo que devuelve los goleadores de un grupo o equipo
	 * @param id id del grupo del cual mostrar los goleadores
	 * @param nombreEquipo nombre del equipo del que mostrar los goleadores
	 * @return respuesta con los goleadores
	 */
	@GET
	@Path("/{id}/goleadores")
	@Produces({"application/xml", "application/json"})
	public Response getGoleadores(@PathParam("id") String id,
			@QueryParam("nombreEquipo") String nombreEquipo,
			@QueryParam("index") @DefaultValue("0") int index, @Context UriInfo uriInfo) {
		
		// Creamos una lista donde meter todos los jugadores de un grupo
		List<Jugador> jugadores = new ArrayList<Jugador>();
		Response.ResponseBuilder builder;

		if(nombreEquipo == null) { // Si no hay queryParam
			//Creamos una lista con todos los equipos del grupo
			List<Equipo> equipos = ligaDAO.getEquipos(id);

			for(Equipo e : equipos) {
				for(Jugador j : e.getJugadores()) {
					//Anhadimos todos los jugadores del grupo a la lista.
					jugadores.add(j);
				}
			}
			// Ordenamos los jugadores por sus goles
			Collections.sort(jugadores);

			if(jugadores.isEmpty()) { // Si no hay jugadores devuelve un 404
				builder = Response.status(Response.Status.NOT_FOUND);
			} else { // Si hay jugadores creamos la lista y devolvemos 200
				GoleadoresDTO goleadoresDTO = new GoleadoresDTO(jugadores, uriInfo, index);

				builder = Response.ok(goleadoresDTO);
			}

		} else { // Si hay queryParam, hacemos lo mismo pero para un equipo solo
			Equipo equipo = ligaDAO.getEquipo(nombreEquipo);

			for(Jugador j : equipo.getJugadores()) {
				jugadores.add(j);
			}

			Collections.sort(jugadores);

			if(jugadores.isEmpty()) { // Si no hay jugadores devolvemos un 404
				builder = Response.status(Response.Status.NOT_FOUND);
			} else { // Si hay jugadores creamos la lista y devolvemos 200
				GoleadoresDTO goleadoresDTO = new GoleadoresDTO(jugadores, uriInfo, index);

				builder = Response.ok(goleadoresDTO);

			}
		}

		return builder.build();
	}

}
