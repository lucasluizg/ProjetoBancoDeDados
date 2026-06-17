CREATE TABLE IF NOT EXISTS Grupo (
            idGrupo INT NOT NULL AUTO_INCREMENT,
            Nome VARCHAR(45) NULL ,
            PRIMARY KEY (idGrupo));

CREATE TABLE IF NOT EXISTS Especie (
            idEspecie INT NOT NULL AUTO_INCREMENT,
            Nome VARCHAR(45) NULL,
            ataqueBase INT NULL,
            defesaBase INT NULL,
            hpBase INT NULL,
            raridade VARCHAR(45) NULL,
            vitoriaEvolucao INT NULL,
            idGrupo INT NOT NULL,
            PRIMARY KEY (idEspecie),
            INDEX fk_Especie_Grupo1_idx (idGrupo ASC) VISIBLE,
            CONSTRAINT `fk_Especie_Grupo1`
            FOREIGN KEY (idGrupo)
            REFERENCES Grupo(idGrupo)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION);

CREATE TABLE IF NOT EXISTS Jogador (
            idJogador INT NOT NULL AUTO_INCREMENT,
            nickname VARCHAR(45) NULL,
            dataCadastro DATE NULL,
            nivelTreinador INT NOT NULL DEFAULT 1,
            vitorias INT NOT NULL DEFAULT 0,
            derrotas INT NOT NULL DEFAULT 0,
            PRIMARY KEY (idJogador));

CREATE TABLE IF NOT EXISTS Carta (
            idCarta INT NOT NULL AUTO_INCREMENT,
            nivel INT NULL,
            vitoriasAtuais INT NULL,
            idEspecie INT NOT NULL,
            idJogador INT NOT NULL,
            PRIMARY KEY (idCarta),
            INDEX fk_Carta_Especie1_idx (idEspecie ASC) VISIBLE,
            INDEX fk_Carta_Jogador1_idx (idJogador ASC) VISIBLE,
            CONSTRAINT fk_Carta_Especie1
            FOREIGN KEY (idEspecie)
            REFERENCES pokemon_bcd.Especie (idEspecie)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION,
            CONSTRAINT fk_Carta_Jogador1
            FOREIGN KEY (idJogador)
            REFERENCES pokemon_bcd.Jogador (idJogador)
            ON DELETE NO ACTION
            ON UPDATE NO ACTION);

CREATE TABLE IF NOT EXISTS EvolucaoEspecie (
           idEvolucaoEspecie INT NOT NULL AUTO_INCREMENT,
           idEspecieAtual INT NULL,
           idEspecieProxima INT NULL,
           PRIMARY KEY (idEvolucaoEspecie),
           INDEX fk_EvolucaoEspecie_Especie1_idx (idEspecieProxima ASC, idEspecieAtual ASC) VISIBLE,
           CONSTRAINT fk_EvolucaoEspecie_idEspecieAtual1
           FOREIGN KEY (idEspecieAtual)
           REFERENCES pokemon_bcd.Especie(idEspecie)
           ON DELETE NO ACTION
           ON UPDATE NO ACTION,
           CONSTRAINT fk_EvolucaoEspecie_idEspecieProxima1
           FOREIGN KEY (idEspecieProxima)
           REFERENCES pokemon_bcd.Especie(idEspecie)
           ON DELETE NO ACTION
           ON UPDATE NO ACTION);

CREATE TABLE IF NOT EXISTS EvolucaoCarta (
           idEvolucaoCarta INT NOT NULL AUTO_INCREMENT,
           idEspecieAtual INT NULL,
           idEspecieProxima INT NULL,
           idCarta INT NOT NULL,
           PRIMARY KEY (idEvolucaoCarta),
           INDEX fk_EvolucaoCarta_Carta1_idx (idCarta ASC, idEspecieAtual ASC, idEspecieProxima ASC) VISIBLE,
           CONSTRAINT fk_EvolucaoCarta_idEspecieAtual1
           FOREIGN KEY (idEspecieAtual)
           REFERENCES Especie(idEspecie)
           ON DELETE NO ACTION
           ON UPDATE NO ACTION,
           CONSTRAINT fk_EvolucaoCarta_idEspecieProxima1
           FOREIGN KEY (idEspecieProxima)
           REFERENCES Especie(idEspecie)
           ON DELETE NO ACTION
           ON UPDATE NO ACTION,
           CONSTRAINT fk_EvolucaoCarta_idCarta1
           FOREIGN KEY (idCarta)
           REFERENCES Carta(idCarta)
           ON DELETE NO ACTION
           ON UPDATE NO ACTION);

CREATE TABLE IF NOT EXISTS Transferencia (
          idTransferencia INT NOT NULL AUTO_INCREMENT,
          idJogadorAtual INT NULL,
          idJogadorProximo INT NULL,
          dataTransferencia DATE NULL,
          idCarta INT NOT NULL,
          PRIMARY KEY (idTransferencia),
          INDEX fk_Transferencia_Jogador1_idx (idJogadorProximo ASC, idJogadorAtual ASC) VISIBLE,
          INDEX fk_Transferencia_Carta1_idx (idCarta ASC) VISIBLE,
          CONSTRAINT fk_Transferencia_Carta1
          FOREIGN KEY (`idCarta`)
          REFERENCES pokemon_bcd.Carta (idCarta)
          ON DELETE NO ACTION
          ON UPDATE NO ACTION,
          CONSTRAINT fk_Transferencia_idJogadorAtual1
          FOREIGN KEY (idJogadorAtual)
          REFERENCES Jogador (idJogador)
          ON DELETE NO ACTION
          ON UPDATE NO ACTION,
          CONSTRAINT fk_Transferencia_idJogadorProximo1
          FOREIGN KEY (idJogadorProximo)
          REFERENCES Jogador (idJogador)
          ON DELETE NO ACTION
          ON UPDATE NO ACTION);

CREATE TABLE IF NOT EXISTS HistoricoBatalha (
         idHistoricoBatalha INT NOT NULL AUTO_INCREMENT,
         dataHora DATE NULL,
         poder INT NULL,
         resultado VARCHAR(45) NULL,
         resultadoEmpate INT NULL,
         idMandante INT NULL,
         idVisitante INT NULL,
         idCartaMandante INT NOT NULL,
         idCartaVisitante INT NOT NULL,
         PRIMARY KEY (idHistoricoBatalha),
         INDEX fk_HistoricoBatalha_Jogador1_idx (idMandante ASC, idVisitante ASC) VISIBLE,
         INDEX fk_HistoricoBatalha_Carta1_idx (idCartaMandante ASC, idCartaVisitante ASC) VISIBLE,
         CONSTRAINT fk_HistoricoBatalha_idMandante1
         FOREIGN KEY (idMandante)
         REFERENCES Jogador (idJogador)
         ON DELETE NO ACTION
         ON UPDATE NO ACTION,
         CONSTRAINT fk_HistoricoBatalha_idVisitante1
         FOREIGN KEY (idVisitante)
         REFERENCES Jogador (idJogador)
         ON DELETE NO ACTION
         ON UPDATE NO ACTION,
         CONSTRAINT fk_HistoricoBatalha_idCartaMandante1
         FOREIGN KEY (idCartaMandante)
         REFERENCES Carta (idCarta)
         ON DELETE NO ACTION
         ON UPDATE NO ACTION,
         CONSTRAINT fk_HistoricoBatalha_idCartaVisitante1
         FOREIGN KEY (idCartaVisitante)
         REFERENCES Carta (idCarta)
         ON DELETE NO ACTION
         ON UPDATE NO ACTION);