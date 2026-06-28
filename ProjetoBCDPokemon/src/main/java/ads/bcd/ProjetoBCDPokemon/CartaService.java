package ads.bcd.ProjetoBCDPokemon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CartaService {

    @Autowired
    private CartaRepository cartaRepository;

    @Autowired
    private EspecieRepository especieRepository;

    @Autowired
    private JogadorRepository jogadorRepository;

    @Autowired
    private TransferenciaRepository transferenciaRepository;

    @Transactional
    public Carta cadastrarCarta(Integer nivel, Integer vitoriasAtuais, Integer idEspecie, Integer idJogador) {
        Especie especie = especieRepository.findById(idEspecie)
                .orElseThrow(() -> new IllegalArgumentException("Espécie não encontrada para o ID: " + idEspecie));
        Jogador jogador = jogadorRepository.findById(idJogador)
                .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado para o ID: " + idJogador));

        Carta novaCarta = new Carta();
        novaCarta.setNivel(nivel != null ? nivel : 1);
        novaCarta.setVitoriasAtuais(vitoriasAtuais != null ? vitoriasAtuais : 0);
        novaCarta.setIdEspecie(especie);
        novaCarta.setIdJogador(jogador);

        return cartaRepository.save(novaCarta);
    }

    @Transactional(readOnly = true)
    public Iterable<Carta> consultarInventario(Integer idJogador) {
        if (!jogadorRepository.existsById(idJogador)) {
            throw new IllegalArgumentException("Jogador não encontrado para o ID: " + idJogador);
        }
        Iterable<Carta> cartas = cartaRepository.findByJogadorId(idJogador);
        cartas.forEach(c -> {
            c.getIdEspecie().getNome(); // Initialize proxy
            c.getIdEspecie().getIdGrupo().getNome(); // Initialize proxy
            c.getIdJogador().getNickname(); // Initialize proxy
        });
        return cartas;
    }

    @Transactional
    public Carta atualizarNivel(Integer idCarta, Integer novoNivel) {
        Carta carta = cartaRepository.findById(idCarta)
                .orElseThrow(() -> new IllegalArgumentException("Carta não encontrada para o ID: " + idCarta));
        carta.setNivel(novoNivel);
        return cartaRepository.save(carta);
    }

    @Transactional
    public Carta atualizarVitorias(Integer idCarta, Integer novasVitorias) {
        Carta carta = cartaRepository.findById(idCarta)
                .orElseThrow(() -> new IllegalArgumentException("Carta não encontrada para o ID: " + idCarta));
        carta.setVitoriasAtuais(novasVitorias);
        return cartaRepository.save(carta);
    }

    @Transactional
    public void deletarCarta(Integer id) {
        if (!cartaRepository.existsById(id)) {
            throw new IllegalArgumentException("Carta não encontrada para o ID: " + id);
        }
        cartaRepository.deleteById(id);
    }

    @Transactional
    public Carta associarCartaJogador(Integer idCarta, Integer idNovoJogador) {
        Carta carta = cartaRepository.findById(idCarta)
                .orElseThrow(() -> new IllegalArgumentException("Carta não encontrada para o ID: " + idCarta));
        Jogador novoJogador = jogadorRepository.findById(idNovoJogador)
                .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado para o ID: " + idNovoJogador));
        
        Jogador donoAntigo = carta.getIdJogador();
        if (donoAntigo != null && !donoAntigo.getId().equals(novoJogador.getId())) {
            Transferencia transferencia = new Transferencia();
            transferencia.setDataTransferencia(java.time.LocalDate.now());
            transferencia.setOrigem(donoAntigo);
            transferencia.setDestino(novoJogador);
            transferencia.setCarta(carta);
            transferenciaRepository.save(transferencia);
        }

        carta.setIdJogador(novoJogador);
        return cartaRepository.save(carta);
    }

    @Transactional(readOnly = true)
    public Iterable<Transferencia> listarTransferencias() {
        Iterable<Transferencia> transferencias = transferenciaRepository.findAll();
        transferencias.forEach(t -> {
            t.getCarta().getIdEspecie().getNome();
            t.getOrigem().getNickname();
            t.getDestino().getNickname();
        });
        return transferencias;
    }
}
