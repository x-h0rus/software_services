package es.unican.ss.prac6.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.stereotype.Service;

import es.unican.ss.prac6.dominio.Cliente;
import es.unican.ss.prac6.repository.*;


@Service
public class ClienteService {

	@Autowired
	private ClienteRepository repository;
	
	public List<Cliente> clientes(){
		return repository.findAll();
	}
	
	public Cliente clientePorId(Long id) {
		return repository.findById(id).orElse(null);
	}
	
	public Cliente clientePorDni(String dni) {
		return repository.findByDni(dni);
	}
	
	public Cliente creaCliente(Cliente c) {
		if(repository.findByDni(c.getDni()) != null) {
			return null;
		} else {
			return repository.save(c);			
		}
		
	}
	
	public Cliente modificaCliente(Cliente c) {
		return repository.save(c);
	}
	
	public Cliente eliminaCliente(String dni) {
		Cliente c = repository.findByDni(dni);
		
		if(c == null) {
			return null;
		}
		
		repository.deleteById(c.getId());
		return c;
	}
}
