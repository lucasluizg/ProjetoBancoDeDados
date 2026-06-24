package ads.bcd.ProjetoBCDPokemon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class JogadorService {

    @Autowired private JogadorRepository jogadorRepository;
    @Autowired private CartaRepository cartaRepository;
    @Autowired private EspecieRepository especieRepository;

    @Transactional
    public Jogador cadastrarJogador(String nickname, Integer idEspecieInicial) {
        // Validação básica
        if (nickname == null || nickname.trim().isEmpty()) {
            throw new IllegalArgumentException("O nickname não pode ser vazio.");
        }

        // Cria o novo jogador
        Jogador novoJogador = new Jogador();
        novoJogador.setNickname(nickname);
        novoJogador.setDataCadastro(LocalDate.now());
        novoJogador.setNivelTreinador(1);
        novoJogador.setVitorias(0);
        novoJogador.setDerrotas(0);
        
        // Salva o jogador no banco
        novoJogador = jogadorRepository.save(novoJogador);

        // Se uma espécie inicial foi passada, atribui uma carta ao jogador
        if (idEspecieInicial != null) {
            Especie especie = especieRepository.findById(idEspecieInicial)
                    .orElseThrow(() -> new IllegalArgumentException("Espécie inicial não encontrada para o ID: " + idEspecieInicial));
            
            Carta cartaInicial = new Carta();
            cartaInicial.setNivel(1);
            cartaInicial.setVitoriasAtuais(0);
            cartaInicial.setIdEspecie(especie);
            cartaInicial.setIdJogador(novoJogador); // Relaciona a carta ao novo jogador
            
            cartaRepository.save(cartaInicial);
        }

        return novoJogador;
    }

    public Iterable<Jogador> listarJogadores() {
        return jogadorRepository.findAll();
    }

    @Transactional
    public Jogador atualizarJogador(Integer id, String novoNickname) {
        if (novoNickname == null || novoNickname.trim().isEmpty()) {
            throw new IllegalArgumentException("O nickname não pode ser vazio.");
        }

        Jogador jogador = jogadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado para o ID: " + id));
        
        jogador.setNickname(novoNickname);
        return jogadorRepository.save(jogador);
    }

    @Transactional
    public void deletarJogador(Integer id) {
        if (!jogadorRepository.existsById(id)) {
            throw new IllegalArgumentException("Jogador não encontrado para o ID: " + id);
        }
        jogadorRepository.deleteById(id);
    }

    @Transactional
    public Jogador atualizarEstatisticas(Integer id, boolean vitoria) {
        Jogador jogador = jogadorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado para o ID: " + id));
        
        if (vitoria) {
            jogador.setVitorias(jogador.getVitorias() + 1);
        } else {
            jogador.setDerrotas(jogador.getDerrotas() + 1);
        }
        
        return jogadorRepository.save(jogador);
    }

    public Iterable<Jogador> exibirRanking() {
        return jogadorRepository.findByOrderByVitoriasDesc();
    }
}
