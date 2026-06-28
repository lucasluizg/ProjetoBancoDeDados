package ads.bcd.ProjetoBCDPokemon;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class TesteComponent implements CommandLineRunner {

    private final JogadorService jogadorService;
    private final EspecieService especieService;
    private final JogadorRepository jogadorRepository;
    private final GrupoRepository grupoRepository;
    private final EspecieRepository especieRepository;
    private final TransferenciaRepository transferenciaRepository;
    private final CartaRepository cartaRepository;
    private final BatalhaService batalhaService;
    private final CartaService cartaService;
    private final RelatorioService relatorioService;

    public TesteComponent(JogadorService jogadorService,
                          EspecieService especieService,
                          JogadorRepository jogadorRepository,
                          GrupoRepository grupoRepository,
                          EspecieRepository especieRepository,
                          TransferenciaRepository transferenciaRepository,
                          CartaRepository cartaRepository,
                          BatalhaService batalhaService,
                          CartaService cartaService,
                          RelatorioService relatorioService) {
        this.jogadorService = jogadorService;
        this.especieService = especieService;
        this.jogadorRepository = jogadorRepository;
        this.grupoRepository = grupoRepository;
        this.especieRepository = especieRepository;
        this.transferenciaRepository = transferenciaRepository;
        this.cartaRepository = cartaRepository;
        this.batalhaService = batalhaService;
        this.cartaService = cartaService;
        this.relatorioService = relatorioService;
    }

    @Override
    public void run(String... args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1. Gerenciar Jogadores");
            System.out.println("2. Gerenciar Espécies");
            System.out.println("3. Batalhas");
            System.out.println("4. Gerenciar Cartas");
            System.out.println("5. Relatórios e Consultas");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                if (!scanner.hasNextLine()) {
                    System.out.println("Entrada padrão indisponível. Saindo...");
                    break;
                }
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) continue;
                opcao = Integer.parseInt(input);

                switch (opcao) {
                    case 1:
                        menuJogador(scanner);
                        break;
                    case 2:
                        menuEspecie(scanner);
                        break;
                    case 3:
                        menuBatalha(scanner);
                        break;
                    case 4:
                        menuCarta(scanner);
                        break;
                    case 5:
                        menuRelatorio(scanner);
                        break;
                    case 0:
                        System.out.println("Saindo...");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void menuJogador(Scanner scanner) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== MENU JOGADOR =====");
            System.out.println("1. Cadastrar Jogador");
            System.out.println("2. Listar Jogadores");
            System.out.println("3. Atualizar Jogador");
            System.out.println("4. Deletar Jogador");
            System.out.println("5. Atualizar Estatísticas (Vitória/Derrota)");
            System.out.println("6. Exibir Ranking de Jogadores");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                if (!scanner.hasNextLine()) break;
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) continue;
                opcao = Integer.parseInt(input);

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o nickname do novo jogador: ");
                        String nick = scanner.nextLine();
                        System.out.print("Digite o nome da Espécie inicial (ou deixe em branco para nenhuma): ");
                        String especieInput = scanner.nextLine();
                        Integer idEspecie = null;
                        if (!especieInput.trim().isEmpty()) {
                            Especie especie = especieRepository.findByNomeIgnoreCase(especieInput.trim())
                                .orElseThrow(() -> new IllegalArgumentException("Espécie não encontrada: " + especieInput));
                            idEspecie = especie.getId();
                        }

                        Jogador cadastrado = jogadorService.cadastrarJogador(nick, idEspecie);
                        System.out.println("Jogador cadastrado com sucesso! ID: " + cadastrado.getId());
                        break;
                    case 2:
                        System.out.println("\n--- LISTA DE JOGADORES ---");
                        jogadorService.listarJogadores().forEach(j ->
                                System.out.printf("ID: %d | Nickname: %s | Nível: %d | Vitórias: %d | Derrotas: %d%n",
                                        j.getId(), j.getNickname(), j.getNivelTreinador(), j.getVitorias(), j.getDerrotas())
                        );
                        break;
                    case 3:
                        System.out.print("Digite o nickname do jogador a atualizar: ");
                        String nickBusca = scanner.nextLine();
                        Jogador jogadorUpdate = jogadorRepository.findByNicknameIgnoreCase(nickBusca)
                            .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + nickBusca));
                        System.out.print("Digite o novo nickname: ");
                        String novoNick = scanner.nextLine();

                        Jogador atualizado = jogadorService.atualizarJogador(jogadorUpdate.getId(), novoNick);
                        System.out.println("Jogador atualizado com sucesso! Novo Nickname: " + atualizado.getNickname());
                        break;
                    case 4:
                        System.out.print("Digite o nickname do jogador a deletar: ");
                        String nickDelete = scanner.nextLine();
                        Jogador jogadorDelete = jogadorRepository.findByNicknameIgnoreCase(nickDelete)
                            .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + nickDelete));
                        jogadorService.deletarJogador(jogadorDelete.getId());
                        System.out.println("Jogador deletado com sucesso!");
                        break;
                    case 5:
                        System.out.print("Digite o nickname do jogador: ");
                        String nickEstat = scanner.nextLine();
                        Jogador jogadorEstat = jogadorRepository.findByNicknameIgnoreCase(nickEstat)
                            .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + nickEstat));
                        System.out.print("Foi uma vitória? (S/N): ");
                        boolean isVitoria = scanner.nextLine().trim().equalsIgnoreCase("S");
                        jogadorService.atualizarEstatisticas(jogadorEstat.getId(), isVitoria);
                        System.out.println("Estatísticas atualizadas com sucesso!");
                        break;
                    case 6:
                        System.out.println("\n--- RANKING DE JOGADORES (Por Vitórias) ---");
                        jogadorService.exibirRanking().forEach(j ->
                                System.out.printf("ID: %d | Nickname: %s | Vitórias: %d | Derrotas: %d%n",
                                        j.getId(), j.getNickname(), j.getVitorias(), j.getDerrotas())
                        );
                        break;
                    case 0:
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void menuEspecie(Scanner scanner) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== MENU ESPÉCIE =====");
            System.out.println("1. Cadastrar Espécie");
            System.out.println("2. Listar Espécies");
            System.out.println("3. Atualizar Espécie");
            System.out.println("4. Deletar Espécie");
            System.out.println("5. Registrar Cadeia Evolutiva");
            System.out.println("6. Consultar Espécies por Raridade");
            System.out.println("7. Consultar Espécies por Grupo");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                if (!scanner.hasNextLine()) break;
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) continue;
                opcao = Integer.parseInt(input);

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o nome da espécie: ");
                        String nome = scanner.nextLine();
                        System.out.print("Digite o Ataque Base: ");
                        int atk = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite a Defesa Base: ");
                        int def = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o HP Base: ");
                        int hp = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite a Raridade (Baixa, Média, Alta): ");
                        String raridade = scanner.nextLine();
                        System.out.print("Digite as Vitórias necessárias para Evolução: ");
                        int vit = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o nome do Grupo (Fogo, Água, Terra, Pedra, Lutador, Metal): ");
                        String nomeGrupo = scanner.nextLine();
                        Grupo grupo = grupoRepository.findByNomeIgnoreCase(nomeGrupo)
                            .orElseThrow(() -> new IllegalArgumentException("Grupo não encontrado: " + nomeGrupo));

                        Especie cadastrada = especieService.cadastrarEspecie(nome, atk, def, hp, raridade, vit, grupo.getId());
                        System.out.println("Espécie cadastrada com sucesso! ID: " + cadastrada.getId());
                        break;
                    case 2:
                        System.out.println("\n--- LISTA DE ESPÉCIES ---");
                        especieService.listarEspecies().forEach(e ->
                                System.out.printf("ID: %d | Nome: %s | Grupo: %s | ATK: %d | DEF: %d | HP: %d%n",
                                        e.getId(), e.getNome(), e.getIdGrupo().getNome(), e.getAtaqueBase(), e.getDefesaBase(), e.getHpBase())
                        );
                        break;
                    case 3:
                        System.out.print("Digite o nome da espécie a atualizar: ");
                        String nomeBusca = scanner.nextLine();
                        Especie especieUpdate = especieRepository.findByNomeIgnoreCase(nomeBusca)
                            .orElseThrow(() -> new IllegalArgumentException("Espécie não encontrada: " + nomeBusca));
                        System.out.print("Digite o novo nome (ou Enter para manter): ");
                        String novoNome = scanner.nextLine();
                        System.out.print("Digite o novo ATK (ou 0 para manter): ");
                        int novoAtk = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite a nova DEF (ou 0 para manter): ");
                        int novoDef = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o novo HP (ou 0 para manter): ");
                        int novoHp = Integer.parseInt(scanner.nextLine());

                        Especie atualizada = especieService.atualizarEspecie(
                                especieUpdate.getId(), 
                                novoNome.isEmpty() ? null : novoNome, 
                                novoAtk == 0 ? null : novoAtk, 
                                novoDef == 0 ? null : novoDef, 
                                novoHp == 0 ? null : novoHp
                        );
                        System.out.println("Espécie atualizada com sucesso! Nome: " + atualizada.getNome());
                        break;
                    case 4:
                        System.out.print("Digite o nome da espécie a deletar: ");
                        String nomeDelete = scanner.nextLine();
                        Especie especieDelete = especieRepository.findByNomeIgnoreCase(nomeDelete)
                            .orElseThrow(() -> new IllegalArgumentException("Espécie não encontrada: " + nomeDelete));
                        especieService.deletarEspecie(especieDelete.getId());
                        System.out.println("Espécie deletada com sucesso!");
                        break;
                    case 5:
                        System.out.print("Digite o nome da espécie atual: ");
                        String nomeAtual = scanner.nextLine();
                        Especie especieAtual = especieRepository.findByNomeIgnoreCase(nomeAtual)
                            .orElseThrow(() -> new IllegalArgumentException("Espécie não encontrada: " + nomeAtual));
                        System.out.print("Digite o nome da próxima espécie (evolução): ");
                        String nomeProxima = scanner.nextLine();
                        Especie especieProxima = especieRepository.findByNomeIgnoreCase(nomeProxima)
                            .orElseThrow(() -> new IllegalArgumentException("Espécie não encontrada: " + nomeProxima));
                        especieService.registrarEvolucao(especieAtual.getId(), especieProxima.getId());
                        System.out.println("Cadeia evolutiva registrada com sucesso!");
                        break;
                    case 6:
                        System.out.print("Digite a raridade (ex: Comum, Raro, Épico): ");
                        String raridadeBusca = scanner.nextLine();
                        System.out.println("\n--- ESPÉCIES: " + raridadeBusca.toUpperCase() + " ---");
                        especieService.consultarPorRaridade(raridadeBusca).forEach(e ->
                                System.out.printf("ID: %d | Nome: %s | Grupo: %s | ATK: %d | DEF: %d | HP: %d%n",
                                        e.getId(), e.getNome(), e.getIdGrupo().getNome(), e.getAtaqueBase(), e.getDefesaBase(), e.getHpBase())
                        );
                        break;
                    case 7:
                        System.out.print("Digite o nome do grupo para buscar (ex: Fogo, Água): ");
                        String nomeGrupoBusca = scanner.nextLine();
                        System.out.println("\n--- ESPÉCIES DO GRUPO " + nomeGrupoBusca.toUpperCase() + " ---");
                        especieService.consultarPorGrupo(nomeGrupoBusca).forEach(e ->
                                System.out.printf("ID: %d | Nome: %s | Grupo: %s | ATK: %d | DEF: %d | HP: %d | Raridade: %s%n",
                                        e.getId(), e.getNome(), e.getIdGrupo().getNome(), e.getAtaqueBase(), e.getDefesaBase(), e.getHpBase(), e.getRaridade())
                        );
                        break;
                    case 0:
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void menuCarta(Scanner scanner) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== MENU CARTA =====");
            System.out.println("1. Cadastrar Carta");
            System.out.println("2. Consultar Inventário do Jogador");
            System.out.println("3. Atualizar Nível da Carta");
            System.out.println("4. Atualizar Vitórias da Carta");
            System.out.println("5. Transferir (Associar) Carta a Jogador");
            System.out.println("6. Deletar Carta");
            System.out.println("7. Ver Histórico de Transferências");
            System.out.println("8. Ver Histórico de Evoluções");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                if (!scanner.hasNextLine()) break;
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) continue;
                opcao = Integer.parseInt(input);

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o nome da Espécie (Pokémon): ");
                        String nomeEspecieCarta = scanner.nextLine();
                        Especie espCarta = especieRepository.findByNomeIgnoreCase(nomeEspecieCarta)
                            .orElseThrow(() -> new IllegalArgumentException("Espécie não encontrada: " + nomeEspecieCarta));
                        System.out.print("Digite o nickname do Jogador (Dono): ");
                        String nickDonoCarta = scanner.nextLine();
                        Jogador donoCarta = jogadorRepository.findByNicknameIgnoreCase(nickDonoCarta)
                            .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + nickDonoCarta));
                        System.out.print("Digite o Nível Inicial (ou deixe em branco para 1): ");
                        String nivelIn = scanner.nextLine();
                        Integer nivel = nivelIn.trim().isEmpty() ? 1 : Integer.parseInt(nivelIn);
                        System.out.print("Digite as Vitórias Iniciais (ou deixe em branco para 0): ");
                        String vitIn = scanner.nextLine();
                        Integer vit = vitIn.trim().isEmpty() ? 0 : Integer.parseInt(vitIn);

                        Carta cadastrada = cartaService.cadastrarCarta(nivel, vit, espCarta.getId(), donoCarta.getId());
                        System.out.println("Carta cadastrada com sucesso! ID da Carta: " + cadastrada.getId());
                        break;
                    case 2:
                        System.out.print("Digite o nickname do Jogador para ver o inventário: ");
                        String nickDonoInv = scanner.nextLine();
                        Jogador jogadorInv = jogadorRepository.findByNicknameIgnoreCase(nickDonoInv)
                            .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + nickDonoInv));
                        System.out.println("\n--- INVENTÁRIO DO JOGADOR " + jogadorInv.getNickname() + " ---");
                        cartaService.consultarInventario(jogadorInv.getId()).forEach(c ->
                                System.out.printf("ID Carta: %d | Pokémon: %s | Grupo: %s | Nível: %d | Vitórias: %d | Dono: %s%n",
                                        c.getId(), c.getIdEspecie().getNome(), c.getIdEspecie().getIdGrupo().getNome(), c.getNivel(), c.getVitoriasAtuais(), c.getIdJogador().getNickname())
                        );
                        break;
                    case 3:
                        System.out.print("Digite o ID da Carta: ");
                        int idCartaNivel = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o novo Nível: ");
                        int novoNivel = Integer.parseInt(scanner.nextLine());
                        Carta cNivel = cartaService.atualizarNivel(idCartaNivel, novoNivel);
                        System.out.println("Nível atualizado! Novo nível: " + cNivel.getNivel());
                        break;
                    case 4:
                        System.out.print("Digite o ID da Carta: ");
                        int idCartaVit = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o novo total de Vitórias: ");
                        int novasVit = Integer.parseInt(scanner.nextLine());
                        Carta cVit = cartaService.atualizarVitorias(idCartaVit, novasVit);
                        System.out.println("Vitórias atualizadas! Total: " + cVit.getVitoriasAtuais());
                        break;
                    case 5:
                        System.out.print("Digite o ID da Carta a ser transferida: ");
                        int idCartaTransf = Integer.parseInt(scanner.nextLine());
                        System.out.print("Digite o nickname do Novo Jogador (Dono): ");
                        String nickNovoDono = scanner.nextLine();
                        Jogador novoDono = jogadorRepository.findByNicknameIgnoreCase(nickNovoDono)
                            .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + nickNovoDono));
                        Carta cTransf = cartaService.associarCartaJogador(idCartaTransf, novoDono.getId());
                        System.out.println("Carta transferida com sucesso para: " + cTransf.getIdJogador().getNickname());
                        break;
                    case 6:
                        System.out.print("Digite o ID da Carta a ser deletada: ");
                        int idDel = Integer.parseInt(scanner.nextLine());
                        cartaService.deletarCarta(idDel);
                        System.out.println("Carta deletada com sucesso!");
                        break;
                    case 7:
                        System.out.println("\n--- HISTÓRICO DE TRANSFERÊNCIAS ---");
                        cartaService.listarTransferencias().forEach(t -> {
                            System.out.printf("ID: %d | Data: %s | Carta ID: %d (%s) | De: %s -> Para: %s%n",
                                    t.getId(), t.getDataTransferencia(), 
                                    t.getCarta().getId(), t.getCarta().getIdEspecie().getNome(),
                                    t.getOrigem().getNickname(), t.getDestino().getNickname());
                        });
                        break;
                    case 8:
                        System.out.println("\n--- HISTÓRICO DE EVOLUÇÕES ---");
                        batalhaService.listarEvolucoes().forEach(ev -> {
                            System.out.printf("ID Registro: %d | Carta ID: %d | Espécie Original: %s -> Evoluiu para: %s%n",
                                    ev.getId(), ev.getIdCarta().getId(), 
                                    ev.getIdEspecieAtual().getNome(), 
                                    ev.getIdEspecieProxima().getNome());
                        });
                        break;
                    case 0:
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void menuBatalha(Scanner scanner) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== MENU BATALHA =====");
            System.out.println("1. Iniciar Batalha Automática");
            System.out.println("2. Ver Histórico de Batalhas");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                if (!scanner.hasNextLine()) break;
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) continue;
                opcao = Integer.parseInt(input);

                switch (opcao) {
                    case 1:
                        System.out.print("Digite o nickname do Jogador 1: ");
                        String nickJ1 = scanner.nextLine();
                        Jogador j1Batalha = jogadorRepository.findByNicknameIgnoreCase(nickJ1)
                            .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + nickJ1));
                        System.out.print("Digite o nickname do Jogador 2: ");
                        String nickJ2 = scanner.nextLine();
                        Jogador j2Batalha = jogadorRepository.findByNicknameIgnoreCase(nickJ2)
                            .orElseThrow(() -> new IllegalArgumentException("Jogador não encontrado: " + nickJ2));
                        
                        String resultado = batalhaService.realizarBatalhaAutomatica(j1Batalha.getId(), j2Batalha.getId());
                        System.out.println("⚔️ BATALHA CONCLUÍDA ⚔️");
                        System.out.println(resultado);
                        break;
                    case 2:
                        System.out.println("\n--- HISTÓRICO DE BATALHAS ---");
                        batalhaService.listarHistorico().forEach(h -> {
                            String res = h.getResultado();
                            if ("Mandante".equals(res)) {
                                res = "Vitória de " + h.getMandante().getNickname() + " em Ataque";
                            } else if ("Visitante".equals(res)) {
                                res = "Vitória de " + h.getVisitante().getNickname() + " em Defesa";
                            } else if ("Empate".equals(res)) {
                                res = "Empate";
                            }
                            System.out.printf("ID: %d | Data: %s | J1: %s vs J2: %s | %s%n",
                                    h.getId(), h.getDataHora(), 
                                    h.getMandante().getNickname(), h.getVisitante().getNickname(), 
                                    res);
                        });
                        break;
                    case 0:
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }

    private void menuRelatorio(Scanner scanner) {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n===== MENU RELATÓRIOS E CONSULTAS =====");
            System.out.println("1. Jogador com Maior Poder Total");
            System.out.println("2. Cartas Lendárias Mais Transferidas");
            System.out.println("3. Quantidade de Evoluções por Jogador");
            System.out.println("4. Grupo com Maior Taxa de Vitórias");
            System.out.println("5. Jogadores com Todas as Raridades");
            System.out.println("0. Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                if (!scanner.hasNextLine()) break;
                String input = scanner.nextLine();
                if (input.trim().isEmpty()) continue;
                opcao = Integer.parseInt(input);

                switch (opcao) {
                    case 1:
                        System.out.println("\n--- JOGADOR COM MAIOR PODER TOTAL ---");
                        var jogadoresPoder = relatorioService.obterJogadorComMaiorPoderTotal();
                        if (jogadoresPoder.isEmpty()) {
                            System.out.println("Nenhum dado encontrado.");
                        } else {
                            System.out.println("Vencedor " + jogadoresPoder.get(0).getNickname());
                        }
                        break;
                    case 2:
                        System.out.println("\n--- CARTAS LENDÁRIAS MAIS TRANSFERIDAS ---");
                        relatorioService.obterCartasLendariasMaisTransferidas().forEach(obj -> {
                            System.out.printf("Espécie: %s | Total Transferências: %d%n", obj[0], ((Number) obj[1]).intValue());
                        });
                        break;
                    case 3:
                        System.out.println("\n--- QUANTIDADE DE EVOLUÇÕES POR JOGADOR ---");
                        relatorioService.obterQuantidadeDeEvolucoesPorJogador().forEach(obj -> {
                            System.out.printf("Jogador: %s | Total de Evoluções: %d%n", obj[0], ((Number) obj[1]).intValue());
                        });
                        break;
                    case 4:
                        System.out.println("\n--- GRUPO COM MAIOR TAXA DE VITÓRIAS ---");
                        var grupo = relatorioService.obterGrupoComMaiorTaxaDeVitorias();
                        if (!grupo.isEmpty()) {
                            System.out.printf("Vencedor %s | Vitórias Totais: %d%n", grupo.get(0)[0], ((Number) grupo.get(0)[1]).intValue());
                        } else {
                            System.out.println("Nenhum dado encontrado.");
                        }
                        break;
                    case 5:
                        System.out.println("\n--- JOGADORES COM TODAS AS RARIDADES (BAIXA, MÉDIA, ALTA) ---");
                        var raridades = relatorioService.obterJogadoresComTodasAsRaridades();
                        if (raridades.isEmpty()) {
                            System.out.println("Nenhum jogador completou a trindade de raridades.");
                        } else {
                            raridades.forEach(nick -> System.out.println("⭐ " + nick));
                        }
                        break;
                    case 0:
                        System.out.println("Voltando...");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }
    }
}