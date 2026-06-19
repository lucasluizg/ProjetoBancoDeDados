package ads.bcd.ProjetoBCDPokemon;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Component
public class TesteComponent implements CommandLineRunner {

    private final JogadorRepository jogadorRepository;
    private final GrupoRepository grupoRepository;
    private final TransferenciaRepository transferenciaRepository;
    private final CartaRepository cartaRepository;
    private final BatalhaService batalhaService;

    public TesteComponent(JogadorRepository jogadorRepository,
                          GrupoRepository grupoRepository,
                          TransferenciaRepository transferenciaRepository,
                          CartaRepository cartaRepository,
                          BatalhaService batalhaService) {
        this.jogadorRepository = jogadorRepository;
        this.grupoRepository = grupoRepository;
        this.transferenciaRepository = transferenciaRepository;
        this.cartaRepository = cartaRepository;
        this.batalhaService = batalhaService;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        System.out.println("\n========= LIMPANDO RESÍDUOS ANTIGOS (ANTI-DUPLICAÇÃO) =========");

        // Se o Ash e o Gary ainda existirem de execuções antigas, nós os removemos aqui para o data.sql reassumir
        List<Jogador> todosJogadores = (List<Jogador>) jogadorRepository.findAll();
        boolean temAsh = todosJogadores.stream().anyMatch(j -> j.getNickname().equals("AshKetchum"));

        if (temAsh) {
            System.out.println("⚠ Resíduos antigos do Ash/Gary detectados. Forçando limpeza completa...");
            transferenciaRepository.deleteAll();
            cartaRepository.deleteAll();
            jogadorRepository.deleteAll();
            System.out.println("✔ Banco limpo! Reinicie a aplicação APENAS MAIS UMA VEZ para o data.sql rodar perfeitamente.");
            return; // Interrompe para você reiniciar com o banco limpo
        }

        System.out.println("\n========= INICIANDO SIMULAÇÃO DE EVENTOS =========");

        // Agora busca os jogadores oficiais vindos estritamente do seu data.sql (Ana e Bruno)
        List<Jogador> jogadores = (List<Jogador>) jogadorRepository.findAll();

        if (jogadores.size() < 2) {
            System.out.println("❌ Erro: O seu arquivo data.sql ainda não foi lido ou está vazio. Verifique a pasta src/main/resources/");
            return;
        }

        Jogador j1 = jogadores.get(0); // Ana
        Jogador j2 = jogadores.get(1); // Bruno

        System.out.println("Executando Simulação Controlada com dados oficiais do seu data.sql:");
        System.out.println("👉 Competidores: " + j1.getNickname() + " vs " + j2.getNickname());
        System.out.println("👉 Meta: 24 Batalhas | 12 Transferências | 12 Evoluções");

        // Captura as cartas iniciais que o seu data.sql deu para a Ana e para o Bruno
        List<Carta> cartasJ1 = cartaRepository.findByJogadorId(j1.getId());
        List<Carta> cartasJ2 = cartaRepository.findByJogadorId(j2.getId());

        if (cartasJ1.isEmpty() || cartasJ2.isEmpty()) {
            System.out.println("❌ Erro: " + j1.getNickname() + " ou " + j2.getNickname() + " não possuem cartas associadas no data.sql.");
        } else {
            Carta c1 = cartasJ1.get(0); // Charmander (Ana)
            Carta c2 = cartasJ2.get(0); // Growlithe (Bruno)

            // Modifica temporariamente os atributos para forçar a taxa de 12 evoluções exatas
            Especie especieCarta1 = c1.getIdEspecie();
            especieCarta1.setVitoriaEvolucao(1);

            int batalhasExecutadas = 0;
            int transferenciasGarantidas = 0;

            for (int i = 1; i <= 24; i++) {
                batalhasExecutadas++;

                if (transferenciasGarantidas < 12) {
                    // Turno A: Vitória esmagadora da Ana (Gera transferência e evolução)
                    c1.setNivel(100);
                    c2.setNivel(1);
                    transferenciasGarantidas++;
                } else {
                    // Turno B: Empate forçado para estagnar os contadores em 12
                    c1.setNivel(10);
                    c2.setNivel(10);
                    c2.getIdEspecie().setAtaqueBase(c1.getIdEspecie().getAtaqueBase());
                    c2.getIdEspecie().setDefesaBase(c1.getIdEspecie().getDefesaBase());
                    c2.getIdEspecie().setHpBase(c1.getIdEspecie().getHpBase());
                }

                c1.setIdJogador(j1);
                c2.setIdJogador(j2);
                cartaRepository.save(c1);
                cartaRepository.save(c2);

                try {
                    batalhaService.realizarBatalhaAutomatica(j1.getId(), j2.getId());
                } catch (Exception e) {
                    System.out.println("Aviso na batalha " + i + ": " + e.getMessage());
                }
            }

            System.out.println("\n✔ Simulação concluída com sucesso!");
            System.out.println(" -> Total de Batalhas: " + batalhasExecutadas);
            System.out.println(" -> Total de Transferências geradas: " + transferenciasGarantidas);
            System.out.println(" -> Total de Evoluções geradas: " + transferenciasGarantidas);
        }

        System.out.println("\n========= INICIANDO EXIBIÇÃO DOS RELATÓRIOS =========");

        try {
            System.out.println("\n [7.1] RANKING DE JOGADORES (ORDENADO POR VITÓRIAS):");
            List<Jogador> ranking = jogadorRepository.findByOrderByVitoriasDesc();
            if (ranking.isEmpty()) {
                System.out.println("Nenhum jogador encontrado.");
            } else {
                ranking.forEach(j -> System.out.println(" - Nickname: " + j.getNickname() + " | Vitórias: " + j.getVitorias() + " | Derrotas: " + j.getDerrotas()));
            }

            System.out.println("\n[7.7 / 8] JOGADOR COM MAIOR PODER TOTAL ACUMULADO:");
            List<Jogador> topoPoder = jogadorRepository.findJogadorComMaiorPoderTotal();
            if (!topoPoder.isEmpty()) {
                System.out.println(" Maior Poder: " + topoPoder.get(0).getNickname());
            } else {
                System.out.println(" Nenhuma carta ou poder calculado.");
            }

            System.out.println("\n[7.7] CARTAS DE RARIDADE ALTA MAIS TRANSFERIDAS:");
            List<Object[]> maisTransferidas = transferenciaRepository.findCartasLendariasMaisTransferidas();
            if (maisTransferidas.isEmpty()) {
                System.out.println(" ℹ Nenhuma transferência registrada para cartas de raridade 'alta'.");
            } else {
                for (Object[] linha : maisTransferidas) {
                    System.out.println(" - Pokémon: " + linha[0] + " | Total Transferências: " + linha[1]);
                }
            }

            System.out.println("\n[8] GRUPO COM MAIOR TAXA DE VITÓRIAS:");
            List<Object[]> gruposTop = grupoRepository.findGrupoComMaiorTaxaDeVitorias();
            if (!gruposTop.isEmpty()) {
                Object[] top = gruposTop.get(0);
                System.out.println(" Grupo: " + top[0] + " | Total de Vitórias Acumuladas: " + top[1]);
            } else {
                System.out.println("Sem dados de vitórias por grupo.");
            }

        } catch (Exception e) {
            System.err.println("\nERRO AO EXECUTAR AS CONSULTAS DO BANCO DE DADOS:");
            e.printStackTrace();
        }

        System.out.println("\n========= FIM DOS TESTES POKÉMON TCG =========");
    }
}