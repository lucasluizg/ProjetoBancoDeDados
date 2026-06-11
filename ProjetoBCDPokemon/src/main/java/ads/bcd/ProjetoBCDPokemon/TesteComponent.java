package ads.bcd.ProjetoBCDPokemon;

import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;

public class TesteComponent implements CommandLineRunner {
    @Override
    @Transactional
    public void run(String... args) throws Exception {
        rodarTestes();
    }

    public void rodarTestes() {

    }

}
