package es.unican.ss.prac6.ddbb;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import es.unican.ss.prac6.dominio.Cliente;
import es.unican.ss.prac6.dominio.Seguro;
import es.unican.ss.prac6.dominio.TipoSeguro;
import es.unican.ss.prac6.dominio.Vehiculo;
import es.unican.ss.prac6.repository.ClienteRepository;

@Configuration
class LoadDatabase {

  private static final Logger log = LoggerFactory.getLogger(LoadDatabase.class);
    	
  @Bean
  CommandLineRunner initDatabase(ClienteRepository repository) {	  
    return args -> {
      log.info("Preloading " + repository.save(new Cliente("Adri", "11111111A" , "adri@hotmail.com", new Seguro(new Vehiculo("1111AAA", 80, false), TipoSeguro.TERCEROS))));
      log.info("Preloading " + repository.save(new Cliente("Juan", "22222222B" , "juan@hotmail.com")));
    };
  }
}