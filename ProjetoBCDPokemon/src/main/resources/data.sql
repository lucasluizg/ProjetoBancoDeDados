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