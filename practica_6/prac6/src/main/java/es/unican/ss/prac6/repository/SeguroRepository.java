package es.unican.ss.prac6.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import es.unican.ss.prac6.dominio.Seguro;
import es.unican.ss.prac6.dominio.Vehiculo;

public interface SeguroRepository extends JpaRepository<Seguro, Long>{

	public Vehiculo findByVehiculo(Vehiculo v);
}
