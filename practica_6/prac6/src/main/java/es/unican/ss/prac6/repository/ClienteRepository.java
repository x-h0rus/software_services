package es.unican.ss.prac6.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.unican.ss.prac6.dominio.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{
	
	public Cliente findByDni(String dni);
}
