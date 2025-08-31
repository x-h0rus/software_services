package es.unican.ss.dao;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

import es.unican.ss.dominio.Equipo;
import es.unican.ss.dominio.Grupo;
import es.unican.ss.dominio.Jugador;
import es.unican.ss.dominio.Liga;

/**
 * DAO de la Liga
 * @author Adrian Garcia
 *
 */
public class LigaDAO implements ILigaDAO{

	/** The liga. */
	private Liga liga;

	/** The jaxbctx. */
	JAXBContext jaxbctx;

	/**
	 * Constructor de la DAO
	 */
	public LigaDAO() {

		try {
			jaxbctx = JAXBContext.newInstance(Liga.class);

			Unmarshaller unmarshaller = jaxbctx.createUnmarshaller();

			liga = (Liga) unmarshaller.unmarshal(
					//new File("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\primeraRFEF.xml"));
					new File("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\primeraRFEF.xml"));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<Equipo> getEquipos(String grupo) {
		List<Grupo> grupos = liga.getGrupos();
		List<Equipo> equipos = new ArrayList<Equipo>();
		
		for(Grupo g : grupos) {
			if(g.getNumeroGrupo().equals(grupo)) {
				equipos = g.getEquipos();
			}
		}
		return equipos;
	}

	public Equipo getEquipo(String equipo) {
		List<Grupo> grupos = liga.getGrupos();
		Equipo equipoEncontrado = null;
		
		for(Grupo g : grupos) {
			for(Equipo e : g.getEquipos()) {
				if(e.getNombre().equals(equipo)) {
					equipoEncontrado = e;
				}
			}
		}
		return equipoEncontrado;
	}

	public Equipo actualizaEquipo(Equipo e) {
		List<Grupo> grupos = liga.getGrupos();
		Grupo grupoEncontrado = null;
		Equipo equipoEncontrado = null;
		for(Grupo g : grupos) {
			for(Equipo equipo : g.getEquipos()) {
				if(equipo.getNombre().equals(e.getNombre())) {
					grupoEncontrado = g;
					equipoEncontrado = equipo;
				}
			}
		}
		
		grupoEncontrado.getEquipos().remove(equipoEncontrado);
		grupoEncontrado.getEquipos().add(e);

		try {
			Marshaller marshaller = jaxbctx.createMarshaller();
			marshaller.marshal(liga, 
					//new File("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\primeraRFEF.xml"));
			new File("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\primeraRFEF.xml"));
		} catch (JAXBException e1) {
			e1.printStackTrace();
		}

		return e;
	}

	public List<Jugador> getJugadores(String grupo) {
		List<Grupo> grupos = liga.getGrupos();
		List<Jugador> jugadores = new ArrayList<Jugador>();
		for(Grupo g : grupos) {
			if(g.getNumeroGrupo().equals(grupo)) {
				for(Equipo e : g.getEquipos()) {
					jugadores.addAll(e.getJugadores());
				}
			}
		}

		return jugadores;
	}

	public Jugador getJugador(String equipo, String dorsal) {
		Equipo equipoEncontrado = this.getEquipo(equipo);
		Jugador jugadorEncontrado = null;

		for(Jugador j : equipoEncontrado.getJugadores()) {
			if(j.getDorsal().equals(dorsal)) {
				jugadorEncontrado = j;
			}
		}

		return jugadorEncontrado;
	}
	
	public Jugador actualizaJugador(String equipo, Jugador j) {
		Equipo equipoEncontrado = this.getEquipo(equipo);
		Jugador jugadorEncontrado = null;

		for(Jugador ju : equipoEncontrado.getJugadores()) {
			System.out.println(ju.getDorsal());
			if(j.getDorsal().equals(ju.getDorsal())) {
				jugadorEncontrado = ju;
			}
		}

		
		if(jugadorEncontrado == null) {
			equipoEncontrado.getJugadores().add(j);
		} else {
			equipoEncontrado.getJugadores().remove(jugadorEncontrado);
			equipoEncontrado.getJugadores().add(j);
		}

		try {
			Marshaller marshaller = jaxbctx.createMarshaller();
			marshaller.marshal(liga, 
					//new File("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\primeraRFEF.xml"));
			new File("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\primeraRFEF.xml"));
		} catch (JAXBException e1) {
			e1.printStackTrace();
		}

		return j;
	}

	public Jugador eliminaJugador(String equipo, Jugador j) {
		Equipo equipoEncontrado = this.getEquipo(equipo);
		Jugador jugadorEncontrado = null;

		for(Jugador ju : equipoEncontrado.getJugadores()) {
			if(j.getDorsal().equals(ju.getDorsal())) {
				jugadorEncontrado = ju;
			}
		}

		if(jugadorEncontrado != null) {
			equipoEncontrado.getJugadores().remove(jugadorEncontrado);
		}
		
		try {
			Marshaller marshaller = jaxbctx.createMarshaller();
			marshaller.marshal(liga, 
					//new File("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\primeraRFEF.xml"));
					new File("C:\\Users\\Adrid\\Desktop\\4_curso\\ss\\laboratorio\\practica_4\\auxiliar\\primeraRFEF.xml"));
		} catch (JAXBException e1) {
			e1.printStackTrace();
		}

		return jugadorEncontrado;
	}

}
