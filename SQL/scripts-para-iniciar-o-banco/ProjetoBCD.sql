SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='ONLY_FULL_GROUP_BY,STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- -----------------------------------------------------
-- Schema pokemon_bcd
-- -----------------------------------------------------
CREATE SCHEMA IF NOT EXISTS `pokemon_bcd` DEFAULT CHARACTER SET utf8;
USE `pokemon_bcd`;

-- Tabela Grupo, representando o Grupo de uma Espécie.
CREATE TABLE IF NOT EXISTS `pokemon_bcd`.`Grupo` (
  `idGrupo` INT NOT NULL AUTO_INCREMENT,
  `Nome` VARCHAR(45) NULL,
  PRIMARY KEY (`idGrupo`))
ENGINE = InnoDB;

-- Tabela Espécie representando a Espécie de Pokémon.
CREATE TABLE IF NOT EXISTS `pokemon_bcd`.`Especie` (
  `idEspecie` INT NOT NULL AUTO_INCREMENT,
  `ataqueBase` INT NULL,
  `defesaBase` INT NULL,
  `hpBase` INT NULL,
  `raridade` VARCHAR(45) NULL,
  `vitoriaEvolucao` INT NULL,
  `idGrupo` INT NOT NULL,
  PRIMARY KEY (`idEspecie`),
  INDEX `fk_Especie_Grupo1_idx` (`idGrupo` ASC) VISIBLE,
  CONSTRAINT `fk_Especie_Grupo1`
    FOREIGN KEY (`idGrupo`)
    REFERENCES `pokemon_bcd`.`Grupo` (`idGrupo`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

-- Tabela representando a Evolução da Espécie de Pokémon
CREATE TABLE IF NOT EXISTS `pokemon_bcd`.`EvolucaoEspecie` (
  `idEvolucaoEspecie` INT NOT NULL AUTO_INCREMENT,
  `idEspecieAtual` INT NULL,
  `idEspecieProxima` INT NULL,
  PRIMARY KEY (`idEvolucaoEspecie`),
  INDEX `fk_EvolucaoEspecie_Especie1_idx` (`idEspecieProxima` ASC, `idEspecieAtual` ASC) VISIBLE,
  CONSTRAINT `fk_EvolucaoEspecie_idEspecieAtual1`
    FOREIGN KEY (idEspecieAtual) 
    REFERENCES `pokemon_bcd`.`Especie`(idEspecie)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,    
  CONSTRAINT `fk_EvolucaoEspecie_idEspecieProxima1`
    FOREIGN KEY (idEspecieProxima) 
    REFERENCES `pokemon_bcd`.`Especie`(idEspecie)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

-- Tabela representando o Jogador de Pokémon.
CREATE TABLE IF NOT EXISTS `pokemon_bcd`.`Jogador` (
  `idJogador` INT NOT NULL AUTO_INCREMENT,
  `nickname` VARCHAR(45) NULL,
  `dataCadastro` DATE NULL,
  `nivelTreinador` INT NOT NULL DEFAULT 1,
  `vitorias` INT NOT NULL DEFAULT 0,
  `derrotas` INT NOT NULL DEFAULT 0,
  PRIMARY KEY (`idJogador`))
ENGINE = InnoDB;

-- Tabela representando a Carta de Pokémon.
CREATE TABLE IF NOT EXISTS `pokemon_bcd`.`Carta` (
  `idCarta` INT NOT NULL AUTO_INCREMENT,
  `nivel` INT NULL,
  `vitoriasAtuais` INT NULL,
  `idEspecie` INT NOT NULL,
  `idJogador` INT NOT NULL,
  PRIMARY KEY (`idCarta`),
  INDEX `fk_Carta_Especie1_idx` (`idEspecie` ASC) VISIBLE,
  INDEX `fk_Carta_Jogador1_idx` (`idJogador` ASC) VISIBLE,
  CONSTRAINT `fk_Carta_Especie1`
    FOREIGN KEY (`idEspecie`)
    REFERENCES `pokemon_bcd`.`Especie` (`idEspecie`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Carta_Jogador1`
    FOREIGN KEY (`idJogador`)
    REFERENCES `pokemon_bcd`.`Jogador` (`idJogador`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

-- Tabela representando a evolução da carta de Pokémon.
CREATE TABLE IF NOT EXISTS `pokemon_bcd`.`EvolucaoCarta` (
  `idEvolucaoCarta` INT NOT NULL AUTO_INCREMENT,
  `idEspecieAtual` INT NULL,
  `idEspecieProxima` INT NULL,
  `idCarta` INT NOT NULL,
  PRIMARY KEY (`idEvolucaoCarta`),
  INDEX `fk_EvolucaoCarta_Carta1_idx` (`idCarta` ASC, `idEspecieAtual` ASC, `idEspecieProxima` ASC) VISIBLE,
  CONSTRAINT `fk_EvolucaoCarta_idEspecieAtual1`
  	FOREIGN KEY (idEspecieAtual)
  	REFERENCES `pokemon_bcd`.`Especie`(idEspecie)
  	ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_EvolucaoCarta_idEspecieProxima1`
  	FOREIGN KEY (idEspecieProxima)
  	REFERENCES `pokemon_bcd`.`Especie`(idEspecie)
  	ON DELETE NO ACTION
    ON UPDATE NO ACTION, 
  CONSTRAINT `fk_EvolucaoCarta_idCarta1`
  	FOREIGN KEY (idCarta)
  	REFERENCES `pokemon_bcd`.`Carta`(idCarta)
  	ON DELETE NO ACTION
  	ON UPDATE NO ACTION)
ENGINE = InnoDB;

-- Tabela representando a Transferência de cartas do jogo.
CREATE TABLE IF NOT EXISTS `pokemon_bcd`.`Transferencia` (
  `idTransferencia` INT NOT NULL AUTO_INCREMENT,
  `idJogadorAtual` INT NULL,
  `idJogadorProximo` INT NULL,
  `dataTransferencia` DATE NULL,
  `idCarta` INT NOT NULL,
  PRIMARY KEY (`idTransferencia`),
  INDEX `fk_Transferencia_Jogador1_idx` (`idJogadorProximo` ASC, `idJogadorAtual` ASC) VISIBLE,
  INDEX `fk_Transferencia_Carta1_idx` (`idCarta` ASC) VISIBLE,
  CONSTRAINT `fk_Transferencia_Carta1`
    FOREIGN KEY (`idCarta`)
    REFERENCES `pokemon_bcd`.`Carta` (`idCarta`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Transferencia_idJogadorAtual1`
    FOREIGN KEY (`idJogadorAtual`)
    REFERENCES `pokemon_bcd`.`Jogador` (`idJogador`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_Transferencia_idJogadorProximo1`
    FOREIGN KEY (`idJogadorProximo`)
    REFERENCES `pokemon_bcd`.`Jogador` (`idJogador`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)  
ENGINE = InnoDB;

-- Tabela representando o Histórico de Batalha e Batalha também.
CREATE TABLE IF NOT EXISTS `pokemon_bcd`.`HistoricoBatalha` (
  `idHistoricoBatalha` INT NOT NULL AUTO_INCREMENT,
  `dataHora` DATE NULL,
  `poder` INT NULL,
  `resultado` VARCHAR(45) NULL,
  `resultadoEmpate` INT NULL,
  `idMandante` INT NULL,
  `idVisitante` INT NULL,
  `idCartaMandante` INT NOT NULL,
  `idCartaVisitante` INT NOT NULL,
  PRIMARY KEY (`idHistoricoBatalha`),
  INDEX `fk_HistoricoBatalha_Jogador1_idx` (`idMandante` ASC, `idVisitante` ASC) VISIBLE,
  INDEX `fk_HistoricoBatalha_Carta1_idx` (`idCartaMandante` ASC, `idCartaVisitante` ASC) VISIBLE,
  CONSTRAINT `fk_HistoricoBatalha_idMandante1`
    FOREIGN KEY (`idMandante`)
    REFERENCES `pokemon_bcd`.`Jogador` (`idJogador`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
  CONSTRAINT `fk_HistoricoBatalha_idVisitante1`
    FOREIGN KEY (`idVisitante`)
    REFERENCES `pokemon_bcd`.`Jogador` (`idJogador`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,  
  CONSTRAINT `fk_HistoricoBatalha_idCartaMandante1`
    FOREIGN KEY (`idCartaMandante`)
    REFERENCES `pokemon_bcd`.`Carta` (`idCarta`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION,
   CONSTRAINT `fk_HistoricoBatalha_idCartaVisitante1`
    FOREIGN KEY (`idCartaVisitante`)
    REFERENCES `pokemon_bcd`.`Carta` (`idCarta`)
    ON DELETE NO ACTION
    ON UPDATE NO ACTION)
ENGINE = InnoDB;

SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;

-- Agora é a inserção de dados.
-- Grupos Pokémon, escolhemos o número de 6.
INSERT INTO Grupo(nome)
	VALUES('Fogo'),
		  ('Água'),
		  ('Gelo'),
		  ('Terra'),
		  ('Pedra'),
		  ('Aço')
	
-- Número de jogadores, escolhemos o número de 12 jogadores.
INSERT INTO Jogador(nickname, dataCadastro)
	VALUES('Ana', '15-01-2025'),
		  ('Bruno', '22-02-2025'),
		  ('Cecilia' '12-03-2025'),
		  ('Danilo', '30-04-2025'),
		  ('Eduardo', '03-05-2025'),
		  ('Fernanda', '09-06-2025'),
		  ('Gabriel', '18-07-2025'),
		  ('Heloísa', '10-08-2025'),
		  ('Ítalo', '25-09-2025'),
		  ('Juliana', '02-10-2025'),
		  ('Lucas', '14-11-2025'),
		  ('Maria', '31-12-2025')
	
	