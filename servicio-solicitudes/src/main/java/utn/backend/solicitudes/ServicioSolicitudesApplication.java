package utn.backend.solicitudes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext; // <-- ESTA LÍNEA FALTABA
import org.springframework.core.env.Environment;

@SpringBootApplication
public class ServicioSolicitudesApplication {

	public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ServicioSolicitudesApplication.class, args);
        // 2. Obtén el "Environment" (donde están tus application.properties)
        Environment environment = context.getEnvironment();

        // 3. Pide la propiedad "server.port"
        String port = environment.getProperty("server.port");
        System.out.println("Port: " + port);
	}

}
