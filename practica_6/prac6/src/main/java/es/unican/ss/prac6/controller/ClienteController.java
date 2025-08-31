package es.unican.ss.prac6.controller;

import java.net.URI;
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import es.unican.ss.prac6.dominio.Cliente;
import es.unican.ss.prac6.dominio.Seguro;
import es.unican.ss.prac6.service.ClienteService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

	@Autowired
	private ClienteService clienteService;

	/**
	 * Metodo que retorna todos los clientes de la aseguradora
	 * @param nombre nombre parcial/entero de un cliente
	 * @return lista con los clientes
	 */
	@GetMapping
	public List<Cliente> getClientes(@RequestParam(value="nombre", required=false)String nombre){
		List<Cliente> clientes = clienteService.clientes();

		if(nombre != null) { // Si tiene queryParam
			List<Cliente> filtrada = new LinkedList<Cliente>();
			for (Cliente c : clientes) {
				if(c.getNombre().contains(nombre)) { // Si el nombre del usuario contiene paramtro
					filtrada.add(c);
				}
			}
			return filtrada;
		}

		return clientes;
	}

	/**
	 * Metodo que devuelve un cliente
	 * @param dni dni del cliente
	 * @return cliente requerido
	 */
	@GetMapping("/{dni}")
	public ResponseEntity<Cliente> getCliente(@PathVariable String dni){
		Cliente c = clienteService.clientePorDni(dni);

		if(c != null) {
			return ResponseEntity.ok(c);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	/**
	 * Metodo que devuelve el total a pagar por un cliente
	 * @param dni dni del cliente
	 * @return cantidad a pagar por ese cliente
	 */
	@GetMapping("/{dni}/pagoPendiente")
	public ResponseEntity<String> getPagoCliente(@PathVariable String dni) {
		Cliente c = clienteService.clientePorDni(dni);

		if(c != null) {
			return ResponseEntity.ok("El total a pagar por " + c.getNombre() + " es: " + c.calculaPrecioSeguros());
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping
	public ResponseEntity<Cliente> creaClientePOST(@RequestBody Cliente c){
		
		Cliente clienteCreado = clienteService.creaCliente(c);
		
		if(clienteCreado == null) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		} else {
			URI location = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();
			return ResponseEntity.created(location).body(clienteCreado);
		}
	}
	
	@PutMapping("/{dni}")
	public ResponseEntity<Cliente> creaClientePUT(@RequestBody Cliente c,
			@PathVariable String dni){
		
		Cliente clienteCreado = clienteService.creaCliente(c);
		
		if(clienteCreado == null) {
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		} else {
			URI location = ServletUriComponentsBuilder.fromCurrentRequest().build().toUri();
			return ResponseEntity.created(location).body(clienteCreado);
		}
	}
	
	@PostMapping("/{dni}/seguro")
	public ResponseEntity<Cliente> anhadeSeguro(@RequestBody Seguro s,
			@PathVariable String dni){
		
		Cliente c = clienteService.clientePorDni(dni);

		if(c != null) {
			c.getSeguro().add(s);
			clienteService.modificaCliente(c);
			return ResponseEntity.ok(c);
		} else {
			return ResponseEntity.notFound().build();
		}
		
	}
	
}
