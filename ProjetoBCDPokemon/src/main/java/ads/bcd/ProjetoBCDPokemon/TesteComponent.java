package ads.bcd.ProjetoBCDPokemon;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class TesteComponent implements CommandLineRunner {

    // Repositórios
    @Autowired private CartaRepository cartaRepository;
    @Autowired private EspecieRepository especieRepository;
    @Autowired private JogadorRepository jogadorRepository;

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        rodarTestes();
    }

    @Transactional
    public void rodarTestes() {
        System.out.println("Implementação das batalhas: ");

        Optional<Carta> carta1 = cartaRepository.findById(23);
        Optional<Carta> carta2 = cartaRepository.findById(39);

    }

}
