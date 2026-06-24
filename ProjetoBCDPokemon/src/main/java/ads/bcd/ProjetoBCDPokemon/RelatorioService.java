package ads.bcd.ProjetoBCDPokemon;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RelatorioService {

    private final JogadorRepository jogadorRepository;
    private final TransferenciaRepository transferenciaRepository;
    private final EvolucaoCartaRepository evolucaoCartaRepository;
    private final GrupoRepository grupoRepository;

    public RelatorioService(JogadorRepository jogadorRepository,
                            TransferenciaRepository transferenciaRepository,
                            EvolucaoCartaRepository evolucaoCartaRepository,
                            GrupoRepository grupoRepository) {
        this.jogadorRepository = jogadorRepository;
        this.transferenciaRepository = transferenciaRepository;
        this.evolucaoCartaRepository = evolucaoCartaRepository;
        this.grupoRepository = grupoRepository;
    }

    public List<Jogador> obterJogadorComMaiorPoderTotal() {
        return jogadorRepository.findJogadorComMaiorPoderTotal();
    }

    public List<Object[]> obterCartasLendariasMaisTransferidas() {
        return transferenciaRepository.findCartasLendariasMaisTransferidas();
    }

    public List<Object[]> obterQuantidadeDeEvolucoesPorJogador() {
        return evolucaoCartaRepository.findQuantidadeDeEvolucoesPorJogador();
    }

    public List<Object[]> obterGrupoComMaiorTaxaDeVitorias() {
        return grupoRepository.findGrupoComMaiorTaxaDeVitorias();
    }

    public List<String> obterJogadoresComTodasAsRaridades() {
        return jogadorRepository.findJogadoresComTodasRaridades();
    }
}
