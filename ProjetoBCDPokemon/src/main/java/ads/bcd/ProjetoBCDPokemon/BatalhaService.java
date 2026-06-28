package ads.bcd.ProjetoBCDPokemon;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;

@Service
public class BatalhaService {

    @Autowired private JogadorRepository jogadorRepository;
    @Autowired private CartaRepository cartaRepository;
    @Autowired private HistoricoBatalhaRepository historicoBatalhaRepository;
    @Autowired private EvolucaoEspecieRepository evolucaoEspecieRepository;
    @Autowired private EvolucaoCartaRepository evolucaoCartaRepository;
    @Autowired private TransferenciaRepository transferenciaRepository;

    @Transactional
    public String realizarBatalhaAutomatica(Integer idJogador1, Integer idJogador2) {
        if (idJogador1.equals(idJogador2)) {
            throw new IllegalArgumentException("Um jogador não pode batalhar contra si mesmo.");
        }

        Jogador j1 = jogadorRepository.findById(idJogador1)
                .orElseThrow(() -> new IllegalArgumentException("Jogador 1 não encontrado."));
        Jogador j2 = jogadorRepository.findById(idJogador2)
                .orElseThrow(() -> new IllegalArgumentException("Jogador 2 não encontrado."));

        // Seleção automática de cartas do inventário de cada jogador
        List<Carta> cartasJ1 = cartaRepository.findByJogadorId(j1.getId());
        List<Carta> cartasJ2 = cartaRepository.findByJogadorId(j2.getId());

        if (cartasJ1.isEmpty() || cartasJ2.isEmpty()) {
            return "Ambos os jogadores precisam de cartas no inventário para batalhar.";
        }

        Random random = new Random();
        Carta cartaJ1 = cartasJ1.get(random.nextInt(cartasJ1.size()));
        Carta cartaJ2 = cartasJ2.get(random.nextInt(cartasJ2.size()));

        // Cálculo do poder: Sorteia entre Ataque e Defesa, e multiplica pelo Nível da Carta
        boolean isAtaque = random.nextBoolean();
        int poderJ1;
        int poderJ2;
        String tipoBatalha = isAtaque ? "Ataque" : "Defesa";

        if (isAtaque) {
            poderJ1 = cartaJ1.getIdEspecie().getAtaqueBase() * cartaJ1.getNivel();
            poderJ2 = cartaJ2.getIdEspecie().getAtaqueBase() * cartaJ2.getNivel();
        } else {
            poderJ1 = cartaJ1.getIdEspecie().getDefesaBase() * cartaJ1.getNivel();
            poderJ2 = cartaJ2.getIdEspecie().getDefesaBase() * cartaJ2.getNivel();
        }

        HistoricoBatalha historico = new HistoricoBatalha();
        historico.setDataHora(LocalDate.now());
        historico.setMandante(j1);
        historico.setVisitante(j2);
        historico.setCartaMandante(cartaJ1);
        historico.setCartaVisitante(cartaJ2);

        String resultadoFinal;

        String infoCarta1 = formatarCarta(cartaJ1, j1);
        String infoCarta2 = formatarCarta(cartaJ2, j2);

        if (poderJ1 > poderJ2) {
            processarFimDaPartida(j1, j2, cartaJ1, cartaJ2);
            historico.setPoder(poderJ1);
            historico.setResultado("Vitória de " + j1.getNickname() + " em " + tipoBatalha);
            historico.setResultadoEmpate(0);
            resultadoFinal = "Vencedor: " + j1.getNickname() + " | Tipo: " + tipoBatalha
                    + "\n" + infoCarta1
                    + "\n" + infoCarta2
                    + "\nPoder: " + poderJ1 + " vs " + poderJ2;
        } else if (poderJ2 > poderJ1) {
            processarFimDaPartida(j2, j1, cartaJ2, cartaJ1);
            historico.setPoder(poderJ2);
            historico.setResultado("Vitória de " + j2.getNickname() + " em " + tipoBatalha);
            historico.setResultadoEmpate(0);
            resultadoFinal = "Vencedor: " + j2.getNickname() + " | Tipo: " + tipoBatalha
                    + "\n" + infoCarta1
                    + "\n" + infoCarta2
                    + "\nPoder: " + poderJ2 + " vs " + poderJ1;
        } else {
            historico.setPoder(poderJ1);
            historico.setResultado("Empate em " + tipoBatalha);
            historico.setResultadoEmpate(1);
            resultadoFinal = "Empate técnico! Tipo: " + tipoBatalha
                    + "\n" + infoCarta1
                    + "\n" + infoCarta2
                    + "\nPoder igual: " + poderJ1;
        }

        historicoBatalhaRepository.save(historico);
        return resultadoFinal;
    }

    private String formatarCarta(Carta carta, Jogador jogador) {
        return String.format("%s -> Carta ID: %d | %s (%s) | Nível: %d | ATK: %d | DEF: %d | HP: %d",
                jogador.getNickname(),
                carta.getId(),
                carta.getIdEspecie().getNome(),
                carta.getIdEspecie().getIdGrupo().getNome(),
                carta.getNivel(),
                carta.getIdEspecie().getAtaqueBase(),
                carta.getIdEspecie().getDefesaBase(),
                carta.getIdEspecie().getHpBase());
    }

    private void processarFimDaPartida(Jogador vencedor, Jogador derrotado, Carta cartaVencedora, Carta cartaDerrotada) {
        // Atualiza estatísticas dos jogadores
        vencedor.setVitorias(vencedor.getVitorias() + 1);
        derrotado.setDerrotas(derrotado.getDerrotas() + 1);

        // Sobe o nível e as vitórias da carta vencedora
        cartaVencedora.setVitoriasAtuais(cartaVencedora.getVitoriasAtuais() + 1);
        cartaVencedora.setNivel(cartaVencedora.getNivel() + 1);

        // Verifica se a carta pode evoluir com a nova vitória
        verificarEvolucao(cartaVencedora);

        // Registra o histórico da transferência compulsória da carta perdedora
        Transferencia transferencia = new Transferencia();
        transferencia.setDataTransferencia(LocalDate.now());
        transferencia.setOrigem(derrotado);
        transferencia.setDestino(vencedor);
        transferencia.setCarta(cartaDerrotada);
        transferenciaRepository.save(transferencia);

        // Altera o dono da carta derrotada para o vencedor
        cartaDerrotada.setIdJogador(vencedor);

        // Salva tudo de forma eficiente no banco de dados
        jogadorRepository.save(vencedor);
        jogadorRepository.save(derrotado);
        cartaRepository.save(cartaVencedora);
        cartaRepository.save(cartaDerrotada);
    }

    private void verificarEvolucao(Carta carta) {
        Especie especieAtual = carta.getIdEspecie();
        
        if (carta.getVitoriasAtuais() >= especieAtual.getVitoriaEvolucao()) {
            EvolucaoEspecie evolucaoMapeada = evolucaoEspecieRepository.findByIdEspecieAtual(especieAtual).orElse(null);
            
            if (evolucaoMapeada != null) {
                Especie proximaEspecie = evolucaoMapeada.getIdEspecieProxima();
                
                EvolucaoCarta logEvolucao = new EvolucaoCarta();
                logEvolucao.setIdCarta(carta);
                logEvolucao.setIdEspecieAtual(especieAtual);
                logEvolucao.setIdEspecieProxima(proximaEspecie);
                evolucaoCartaRepository.save(logEvolucao);

                carta.setIdEspecie(proximaEspecie);
                carta.setVitoriasAtuais(0);
            }
        }
    }

    public Iterable<HistoricoBatalha> listarHistorico() {
        return historicoBatalhaRepository.findAll();
    }

    public Iterable<EvolucaoCarta> listarEvolucoes() {
        return evolucaoCartaRepository.findAll();
    }
}