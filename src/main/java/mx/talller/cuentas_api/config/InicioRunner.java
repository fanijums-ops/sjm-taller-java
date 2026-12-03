package mx.talller.cuentas_api.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import mx.talller.cuentas_api.service.NumeroCuentaService;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component

public class InicioRunner implements CommandLineRunner {
    private final NumeroCuentaService numeroCuentaService;

    public InicioRunner(NumeroCuentaService numeroCuentaService) {
        this.numeroCuentaService=numeroCuentaService;
    }

    @Override
    public void run(String... args) throws Exception {
        log.debug("Iniciando la aplicación...");
        log.debug("Siguiente número " + numeroCuentaService.siguiente());
    }

}
