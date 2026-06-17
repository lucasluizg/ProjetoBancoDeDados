package ads.bcd.ProjetoBCDPokemon;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class TesteComponent implements CommandLineRunner {

    private final JogadorRepository jogadorRepository;
    private final GrupoRepository grupoRepository;
    private final TransferenciaRepository transferenciaRepository;
    private final BatalhaService batalhaService; // Injetando o serviço de batalha

    public TesteComponent(JogadorRepository jogadorRepository,
                          GrupoRepository grupoRepository,
                          TransferenciaRepository transferenciaRepository,
                          BatalhaService batalhaService) {
        this.jogadorRepository = jogadorRepository;
        this.grupoRepository = grupoRepository;
        this.transferenciaRepository = transferenciaRepository;
        this.batalhaService = batalhaService;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n========= INICIANDO SIMULAÇÃO DE EVENTOS =========");

        // Buscando os dois primeiros jogadores do banco para batalharem entre si
        List<Jogador> jogadores = (List<Jogador>) jogadorRepository.findAll();

        if (jogadores.size() < 2) {
            System.out.println("❌ Erro: É necessário ter pelo menos 2 jogadores cadastrados no banco para rodar a simulação.");
        } else {
            Integer idJ1 = jogadores.get(0).getId();
            Integer idJ2 = jogadores.get(1).getId();

            System.out.println("Executando 24 batalhas automáticas entre " + jogadores.get(0).getNickname() + " e " + jogadores.get(1).getNickname() + "...");

            int batalhasExecutadas = 0;
            for (int i = 1; i <= 24; i++) {
                try {
                    String resultado = batalhaService.realizarBatalhaAutomatica(idJ1, idJ2);
                    batalhasExecutadas++;
                } catch (Exception e) {
                    System.out.println("Aviso na batalha " + i + ": " + e.getMessage());
                }
            }

            System.out.println("✔ Simulação concluída! " + batalhasExecutadas + " batalhas processadas.");
            System.out.println("ℹ Nota: Cada batalha com vencedor gera 1 transferência automática. Se as cartas atingirem o limite da espécie, elas evoluem.");
        }

        System.out.println("\n========= INICIANDO EXIBIÇÃO DOS RELATÓRIOS =========");

        try {
            System.out.println("\n [7.1] RANKING DE JOGADORES (ORDENADO POR VITÓRIAS):");
            List<Jogador> ranking = jogadorRepository.findByOrderByVitoriasDesc();
            if (ranking.isEmpty()) {
                System.out.println("Nenhum jogador encontrado. O banco pode estar vazio.");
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