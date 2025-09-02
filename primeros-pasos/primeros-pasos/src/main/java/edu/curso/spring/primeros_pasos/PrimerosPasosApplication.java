package edu.curso.spring.primeros_pasos;




import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PrimerosPasosApplication {

    private static Logger log = LoggerFactory.getLogger(PrimerosPasosApplication.class);

	public static void main(String[] args) {
        log.info("termino de cargar springBoot");
        SpringApplication.run(PrimerosPasosApplication.class, args);


	}

}
