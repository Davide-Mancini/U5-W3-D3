package davidemancini.U5_W3_D3.es3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class RunnerUfficiali implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
        Ufficiale tenente = new Tenente(1000,"tenente");
        Ufficiale capitano = new Capitano(2000,"capitano");
        Ufficiale maggiore = new Maggiore(3000,"maggiore");
        Ufficiale colonnello = new Colonnello(4000,"colonnello");
        Ufficiale generale = new Generale(5000,"generale");
        tenente.setResponsabile(capitano);
        capitano.setResponsabile(maggiore);
        maggiore.setResponsabile(colonnello);
        colonnello.setResponsabile(generale);
        tenente.gestiaciRichiesta("richiestaPerColonnello");
    }
}
