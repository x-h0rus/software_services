package es.unican.ss.procesamiento;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

import es.unican.ss.Cliente;
import es.unican.ss.Parte;
import es.unican.ss.Seguro;
import es.unican.ss.SeguroTerceros;
import es.unican.ss.Vehiculo;

public class Manejador extends DefaultHandler{

	//Creamos atributos donde guardar los objetos que manejamos actualmente
	private Cliente clienteActual;
	private Seguro seguroActual;
	private Parte parteActual;
	
	//Atributo para el metodo characters
	private String texto = null;

	//Lista con los partes mal hechos
	private List<Parte> partesMalHechos = new LinkedList<Parte>();

	//Creamos un mapa de clientes de la empresa (Creo mapa para que no me duplique clientes)
	private Map<String, Cliente> clientesEmpresa = new HashMap<String, Cliente>();


	//METODOS

	@Override
	public void startDocument() {
		System.out.println("Se comienza a procesar el documento");
	}

	@Override
	public void startElement(String uri, String localName,
			String qName, Attributes attributes) {

		//Vamos a realizar un procesamiento top-down
		//Buscamos la etiqueta (qName) clientes
		if (qName.equals("clientes")) {		
			String id = attributes.getValue("id");
			String dni = attributes.getValue("dni");

			//Creamos el cliente con los datos procesados
			Cliente c = new Cliente();
			c.setId(id);
			c.setDni(dni);

			//Asignamos este cliente como el cliente en procesamiento
			clienteActual = c;
		}
		//Lo primero que tiene un cliente son seguros
		else if(qName.equals("seguros")) {
			String id = attributes.getValue("identificador");
			SeguroTerceros s = new SeguroTerceros(); //Da igual el tipo de seguro (nos da igual el precio)
			s.setIdentificador(id);

			//Asignamos este seguro como el seguro en procesamiento
			seguroActual = s;
		}
		//Lo que tiene un seguro dentro son vehiculos
		else if(qName.equals("VEHICULO")) {
			String matricula = attributes.getValue("matricula");
			Vehiculo v = new Vehiculo();
			v.setMatricula(matricula);

			//Anhadimos el vehiculo al seguro actual
			seguroActual.setVehiculo(v);
			//Anhadimos el seguro (ahora con el vehiculo) a la lista de seguros del cliente
			clienteActual.getSeguro().add(seguroActual);
		}
		else if(qName.equals("partes")) {

			//Si llega aqui ha pasado por todos los seguros del cliente
			//por lo tanto ya podemos anhadir el cliente a la empresa
			if(!clientesEmpresa.containsKey(clienteActual.getId())) {
				clientesEmpresa.put(clienteActual.getId(), clienteActual);
			}

			//Parseamos el parte
			String id = attributes.getValue("id");
			String fechaAccidenteString = attributes.getValue("fechaAccidente");
			Date fechaAccidente = null;
			//Parseamos la decha de String a Date
			try {
				SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
				fechaAccidente = formato.parse(fechaAccidenteString);
			} catch (ParseException e) {
				System.out.println("No se ha podido parsear");
				e.printStackTrace();
			}

			Parte p = new Parte();
			p.setId(id);
			p.setFechaAccidente(fechaAccidente);

			parteActual = p;
		}
	}

	@Override
	public void endElement(String uri, String localName, String qName) {
		if(qName.equals("seguro")) {
			if (buscaSeguro(texto) == null) {
				partesMalHechos.add(parteActual);
			}
		}
	}

	@Override
	public void characters(char[] ch, int start, int length) throws SAXException {
		texto = new String(ch, start, length).trim(); 
	}

	@Override
	public void endDocument() {
		imprimir();

		System.out.println("\nSe ha terminado el procesamiento del documento");
	}

	//Metodos auxiliares

	
	/**
	 * Busca un seguro entre los seguros del cliente en manejo
	 * @param idSeguro identificador del seguro del cliente
	 * @return Seguro encontrado
	 */
	private Seguro buscaSeguro(String idSeguro) {
		for(Seguro s : clienteActual.getSeguro()) {
			if(s.getIdentificador().equals(idSeguro)) {
				return s;
			}
		}
		return null;
	}

	private void imprimir() {
		
		System.out.println("\nCLIENTES EMPRESA\n");
		
		for(Cliente c : clientesEmpresa.values()) {
			int numSeguro = 1;
			System.out.println("Dni cliente: " + c.getDni());
			System.out.println("\t Numero de seguros: " + c.getSeguro().size());
			for(Seguro s : c.getSeguro()) {
				System.out.println("\t\t Seguro " + numSeguro + ": Matricula " + s.getVehiculo().getMatricula());
				numSeguro++;
			}
			System.out.println();
		}

		System.out.println();
		
		System.out.println("PARTES\n");

		for(Parte p : partesMalHechos) {
			System.out.println("El parte de accidente con fecha: " + p.getFechaAccidente()
			+ " no pertenece a ningun seguro valido");
		}
	}
}
