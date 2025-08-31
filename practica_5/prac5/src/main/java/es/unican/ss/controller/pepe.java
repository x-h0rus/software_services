package es.unican.ss.controller;

import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.QueryParam;
import javax.ws.rs.core.Response;

import es.unican.ss.interfaces.Timed;

@Path("/")
public class pepe {
	
	@GET
	@Path("/paradas/{idParada}/pasoParada")
	@Produces({"application/xml"})
	public Response getPasosParada(@PathParam("idParada") String idParada,
			@QueryParam("idLinea") String idLinea) {}
	
	@GET
	@Path("/lineas/{idLinea}/paradas")
	@Produces({"application/xml"})
	public Response getParadasPorLinea(@PathParam("idLinea") String idLinea) {}
	
	@Timed
	@PUT
	@Path("/lineas/{idLinea}")
	@Produces({"application/xml"})
	@Consumes({"application/xml"})
	public Response putLinea(@PathParam("idLinea") String idLinea, Linea p) {
		
	}
	
	@Timed
	@DELETE
	@Path("/lineas/{idLinea}")
	@Produces({"application/xml"})
	@Consumes({"application/xml"})
	public Response deleteParada(@PathParam("idLinea") String idLinea) {
		
	}
}
