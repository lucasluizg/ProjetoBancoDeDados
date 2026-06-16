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

        batalha(buscarCarta(23), buscarCarta(39));

    }

    // Batalha pega duas cartas, pega as espécies delas pelo id calcula o ataque do atacante e a defesa do defensor.
    // e gera o resultado.
    public void batalha(Carta atacante, Carta defensor) {
        int resultado = atacante.getIdEspecie().getAtaqueBase() - defensor.getIdEspecie().getDefesaBase();

        if (resultado > 0) {
            System.out.println("O atacante " + atacante.getIdJogador().getNickname()
                            + " ganhou do defensor por " + resultado + " pontos!");
        } else if (resultado == 0) {
            System.out.println("O resultado da batalha foi um empate!");
        } else {
            int resultadoDefesa = resultado * -1;
            System.out.println("O defensor ganhou do atacante por " + resultadoDefesa + " pontos!");
        }

    }

    // Método para buscar a carta pelo id dela.
    public Carta buscarCarta(int id) {
        Optional<Carta> cartaBuscada = cartaRepository.findById(id);

        return cartaBuscada.get();
    }

}
