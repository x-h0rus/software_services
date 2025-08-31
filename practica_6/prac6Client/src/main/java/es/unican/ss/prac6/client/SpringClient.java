package es.unican.ss.prac6.client;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import es.unican.ss.prac6.dominio.Cliente;
import es.unican.ss.prac6.dominio.Seguro;
import es.unican.ss.prac6.dominio.TipoSeguro;
import es.unican.ss.prac6.dominio.Vehiculo;

public class SpringClient {

	private static final String URIBASE = "http://localhost:8080/clientes";
	
	public static void main(String[] args) {
		RestTemplate r = new RestTemplate();
		
		System.out.println("IMPRIMO ANTES DE ANHADIR UN SEGURO AL CLIENTE 3");
		
		imprimeClientes(r);
		
		// Creo cliente con seguro
		Cliente c = new Cliente("Patri", "33333333C", "patri@ss.es");
		Seguro s = new Seguro(new Vehiculo("3333CCC", 120, true), TipoSeguro.TERCEROS);
		c.getSeguro().add(s);
		r.put(URIBASE+"/33333333C", c);
		
		System.out.println("IMPRIMO DESPUES DE ANHADIR UN SEGURO AL CLIENTE 3");
		
		imprimeClientes(r);
		
		// Creo cliente
		Cliente c1 = new Cliente("Pablo", "44444444D", "pablo@pablo.es");
		r.postForLocation(URIBASE, c1);
		
		imprimeClientes(r);
		
		// Y ahora le añado el seguro
		Seguro s1 = new Seguro(new Vehiculo("4444DDD", 120, false), TipoSeguro.TODORIESGO);
		r.postForLocation(URIBASE + "/" + c1.getDni() + "/seguro", s1);
		
		imprimeClientes(r);
		
		Seguro s2 = new Seguro(new Vehiculo("4444FGH", 190, false), TipoSeguro.TODORIESGOFRANQUICIA);
		r.postForLocation(URIBASE + "/" + c1.getDni() + "/seguro", s2);
		
		imprimeClientes(r);
	}

	private static void imprimeClientes(RestTemplate r) {
		ResponseEntity<Cliente[]> response = r.getForEntity(URIBASE, Cliente[].class);
		Cliente[] clientes = response.getBody();
		for(Cliente c: clientes)
			System.out.println(c. getNombre() + ", total a pagar: " + c.calculaPrecioSeguros());
	}
}
