SET FOREIGN_KEY_CHECKS = 0;

-- Tabela Grupo
INSERT INTO Grupo(nome) VALUES('Fogo');
INSERT INTO Grupo(nome) VALUES('Água');
INSERT INTO Grupo(nome) VALUES('Terra');
INSERT INTO Grupo(nome) VALUES('Pedra');
INSERT INTO Grupo(nome) VALUES('Lutador');
INSERT INTO Grupo(nome) VALUES('Metal');

-- Tabela Especie
-- Espécies de fogo.
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Charmander', 52, 43, 39, 'baixa', 3, 1);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Vulpix', 41, 40, 38, 'baixa', 3, 1);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Growlithe', 70, 45, 55, 'média', 3, 1);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Ponyta', 85, 55, 50, 'média', 4, 1);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Cyndaquil', 52, 43, 39, 'baixa', 1, 1);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Houndour', 60, 30, 45, 'alta', 2, 1);

-- Espécies de água.
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Squirtle', 48, 65, 44, 'baixa', 1, 2);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Psyduck', 52, 48, 50, 'baixa', 3, 2);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Poliwag', 50, 40, 40, 'baixa', 2, 2);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Horsea', 40, 70, 30, 'média', 3, 2);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Totodile', 65, 64, 50, 'média', 1, 2);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Mudkip', 70, 50, 50, 'alta', 1, 2);

-- Espécies de terra.
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Sandshrew', 75, 85, 50, 'baixa', 2, 3);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Cubone', 50, 95, 50, 'média', 2, 3);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Phanpy', 60, 60, 90, 'baixa', 2, 3);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Trapinch', 100, 45, 45, 'alta', 3, 3);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Swinub', 50, 40, 50, 'média', 3, 3);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Wooper', 45, 45, 55, 'baixa', 2, 3);

-- Espécies de pedra.
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Geodude', 80, 100, 40, 'baixa', 2, 4);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Rhyhorn', 85, 95, 80, 'alta', 4, 4);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Larvitar', 64, 50, 50, 'alta', 3, 4);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Nosepass', 45, 135, 30, 'baixa', 3, 4);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Lileep', 41, 77, 66, 'média', 4, 4);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Dwebble', 65, 85, 50, 'média', 3, 4);

-- Espécies lutador.
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Mankey', 80, 35, 40, 'baixa', 2, 5);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Machop', 80, 50, 70, 'média', 2, 5);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Tyrogue', 35, 35, 35, 'baixa', 2, 5);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Meditite', 40, 55, 30, 'média', 3, 5);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Makuhita', 60, 30, 72, 'baixa', 2, 5);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Riolu', 70, 40, 40, 'alta', 2, 5);

-- Espécies de metal.
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Magnemite', 35, 70, 25, 'baixa', 3, 6);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Aron', 70, 100, 50, 'média', 3, 6);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Beldum', 55, 80, 40, 'alta', 2, 6);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Meltan', 65, 65, 46, 'alta', 3, 6);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Pawniard', 85, 70, 45, 'média', 5, 6);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Bronzor', 24, 86, 57, 'baixa', 3, 6);

-- Espécies evoluídas
-- FOGO (Charmander)
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Charmeleon', 64, 58, 58, 'média', 3, 1);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Charizard', 84, 78, 78, 'alta', NULL, 1);

-- ÁGUA (Squirtle)
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Wartortle', 63, 80, 59, 'média', 3, 2);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Blastoise', 83, 100, 79, 'alta', NULL, 2);

-- TERRA (Trapinch)
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Vibrava', 70, 50, 50, 'média', 4, 3);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Flygon', 100, 80, 80, 'alta', NULL, 3);

-- PEDRA (Larvitar)
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Pupitar', 84, 70, 70, 'média', 5, 4);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Tyranitar', 134, 110, 100, 'alta', NULL, 4);

-- LUTADOR (Machop)
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Machoke', 100, 70, 80, 'média', 3, 5);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Machamp', 130, 80, 90, 'alta', NULL, 5);

-- METAL (Aron)
INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Lairon', 90, 140, 60, 'média', 4, 6);

INSERT INTO Especie(nome, ataqueBase, defesaBase, hpBase, raridade, vitoriaEvolucao, idGrupo)
VALUES('Aggron', 110, 180, 70, 'alta', NULL, 6);

-- Tabela de jogadores.
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Ana', '2025-01-05');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Bruno', '2025-02-12');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Carolina', '2025-03-30');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Daniel', '2025-04-07');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Eduardo', '2025-05-05');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Fernanda', '2025-06-20');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Gabriel', '2025-07-11');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Helena', '2025-08-25');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Ítalo', '2025-09-13');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Juliana', '2025-10-26');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Lucas', '2025-11-03');
INSERT INTO Jogador(nickname, dataCadastro) VALUES ('Marcela', '2025-12-21');

-- Implementação do EvolucaoEspecie.
-- Fogo
INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Charmander'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Charmeleon')
      );

INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES(
        (SELECT idEspecie FROM Especie WHERE nome = 'Charmeleon'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Charizard')
      );

-- Água
INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Squirtle'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Wartortle')
      );

INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Wartortle'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Blastoise')
      );

-- Terra
INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Trapinch'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Vibrava')
      );

INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Vibrava'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Flygon')
      );

-- Pedra
INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Larvitar'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Pupitar')
      );

INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Pupitar'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Tyranitar')
      );

-- Lutador
INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Machop'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Machoke')
      );

INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
        (SELECT idEspecie FROM Especie WHERE nome = 'Machoke'),
        (SELECT idEspecie FROM Especie WHERE nome = 'Machamp')
      );

-- Metal
INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
       (SELECT idEspecie FROM Especie WHERE nome = 'Aron'),
       (SELECT idEspecie FROM Especie WHERE nome = 'Lairon')
      );

INSERT INTO EvolucaoEspecie(idEspecieAtual, idEspecieProxima) VALUES (
       (SELECT idEspecie FROM Especie WHERE nome = 'Lairon'),
       (SELECT idEspecie FROM Especie WHERE nome = 'Aggron')
    );

-- Tabela Carta
-- Jogador 1 - Ana
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Charmander'), 1);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Squirtle'), 1);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Machop'), 1);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Trapinch'), 1);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Magnemite'), 1);

-- Jogador 2 - Bruno
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Growlithe'), 2);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Totodile'), 2);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Larvitar'), 2);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Meditite'), 2);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Aron'), 2);

-- Jogador 3 - Carolina
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Cyndaquil'), 3);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Mudkip'), 3);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Wooper'), 3);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Makuhita'), 3);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Bronzor'), 3);

-- Jogador 4 - Daniel
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Vulpix'), 4);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Horsea'), 4);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Geodude'), 4);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Pawniard'), 4);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Riolu'), 4);

-- Jogador 5 - Eduardo
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Ponyta'), 5);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Poliwag'), 5);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Cubone'), 5);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Tyrogue'), 5);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Beldum'), 5);

-- Jogador 6 - Fernanda
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Houndour'), 6);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Psyduck'), 6);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Sandshrew'), 6);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Makuhita'), 6);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Meltan'), 6);

-- Jogador 7 - Gabriel
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Charmander'), 7);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Totodile'), 7);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Trapinch'), 7);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Riolu'), 7);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Aron'), 7);

-- Jogador 8 - Helena
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Growlithe'), 8);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Psyduck'), 8);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Larvitar'), 8);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Machop'), 8);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Magnemite'), 8);

-- Jogador 9 - Ítalo
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Vulpix'), 9);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Mudkip'), 9);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Cubone'), 9);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Meditite'), 9);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Beldum'), 9);

-- Jogador 10 - Juliana
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Cyndaquil'), 10);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Horsea'), 10);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Wooper'), 10);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Tyrogue'), 10);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Pawniard'), 10);

-- Jogador 11 - Lucas
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Houndour'), 11);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Totodile'), 11);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Sandshrew'), 11);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Riolu'), 11);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Bronzor'), 11);

-- Jogador 12 - Marcela
INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Ponyta'), 12);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Poliwag'), 12);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Phanpy'), 12);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Machop'), 12);

INSERT INTO Carta(nivel, vitoriasAtuais, idEspecie, idJogador)
VALUES (1, 0, (SELECT idEspecie FROM Especie WHERE nome='Aron'), 12);

-- Partidas registradas:
INSERT INTO HistoricoBatalha
(dataHora, poder, resultado, resultadoEmpate, idMandante, idVisitante, idCartaMandante, idCartaVisitante)
VALUES
    ('2026-01-10', 117, 'Mandante', 0, 1, 2, 1, 6),

    ('2026-01-11', 122, 'Visitante', 0, 3, 4, 11, 18),

    ('2026-01-12', 135, 'Mandante', 0, 5, 6, 21, 27),

    ('2026-01-13', 128, 'Visitante', 0, 7, 8, 31, 37),

    ('2026-01-14', 119, 'Mandante', 0, 9, 10, 41, 46),

    ('2026-01-15', 140, 'Visitante', 0, 11, 12, 51, 56),

    ('2026-01-16', 121, 'Mandante', 0, 1, 3, 2, 12),

    ('2026-01-17', 126, 'Visitante', 0, 2, 4, 7, 19),

    ('2026-01-18', 133, 'Mandante', 0, 5, 7, 22, 32),

    ('2026-01-19', 125, 'Visitante', 0, 6, 8, 28, 38),

    ('2026-01-20', 118, 'Mandante', 0, 9, 11, 42, 52),

    ('2026-01-21', 136, 'Visitante', 0, 10, 12, 47, 57),

    ('2026-01-22', 124, 'Mandante', 0, 1, 4, 3, 20),

    ('2026-01-23', 129, 'Visitante', 0, 2, 5, 8, 23),

    ('2026-01-24', 138, 'Mandante', 0, 3, 6, 13, 29),

    ('2026-01-25', 127, 'Visitante', 0, 7, 10, 33, 48),

    ('2026-01-26', 120, 'Mandante', 0, 8, 11, 39, 53),

    ('2026-01-27', 142, 'Visitante', 0, 9, 12, 43, 58),

    ('2026-01-28', 123, 'Empate', 1, 1, 5, 4, 24),

    ('2026-01-29', 131, 'Mandante', 0, 2, 6, 9, 30),

    ('2026-01-30', 137, 'Visitante', 0, 3, 7, 14, 34),

    ('2026-01-31', 126, 'Mandante', 0, 4, 8, 16, 40),

    ('2026-02-01', 134, 'Visitante', 0, 5, 11, 25, 54),

    ('2026-02-02', 141, 'Mandante', 0, 10, 12, 50, 60);

INSERT INTO Transferencia
(idJogadorAtual, idJogadorProximo, dataTransferencia, idCarta)
VALUES
    (1, 2, '2026-02-05', 5),

    (3, 4, '2026-02-06', 15),

    (5, 6, '2026-02-07', 25),

    (7, 8, '2026-02-08', 35),

    (9, 10, '2026-02-09', 45),

    (11, 12, '2026-02-10', 55),

    (2, 5, '2026-02-11', 8),

    (4, 7, '2026-02-12', 18),

    (6, 9, '2026-02-13', 28),

    (8, 11, '2026-02-14', 38),

    (10, 1, '2026-02-15', 48),

    (12, 3, '2026-02-16', 58);

-- Atualiza vitórias e derrotas dos jogadores baseado no histórico
UPDATE Jogador j
SET vitorias = (
    SELECT COUNT(*) FROM HistoricoBatalha h
    WHERE (h.idMandante = j.idJogador AND h.resultado = 'Mandante')
       OR (h.idVisitante = j.idJogador AND h.resultado = 'Visitante')
);

UPDATE Jogador j
SET derrotas = (
    SELECT COUNT(*) FROM HistoricoBatalha h
    WHERE (h.idMandante = j.idJogador AND h.resultado = 'Visitante')
       OR (h.idVisitante = j.idJogador AND h.resultado = 'Mandante')
);

-- Atualiza vitórias atuais das cartas
UPDATE Carta c
SET vitoriasAtuais = (
    SELECT COUNT(*) FROM HistoricoBatalha h
    WHERE (h.idCartaMandante = c.idCarta AND h.resultado = 'Mandante')
       OR (h.idCartaVisitante = c.idCarta AND h.resultado = 'Visitante')
);

SET FOREIGN_KEY_CHECKS = 1;