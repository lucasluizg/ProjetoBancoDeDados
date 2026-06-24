[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/dgb_7v-z)

# Projeto final da disciplina de Banco de Dados.

# Alunos: Lucas Luiz Guesser, Fernanda Mattos Vieira.

## Diagrama DER do Projeto:

![Diagrama DER](Imagens/DiagramaProjetoBCD.png)

### Descrição geral do projeto:

Nosso projeto é uma implementação baseada no jogo de cartas Pokémon, no qual montamos um banco de dados com as mais diversas implementações do jogo, como Batalha, Transferência, Histórico de Batalhas, entre outros.

### Explicação da modelagem do banco:

No nosso banco, temos a classe Espécie que se relaciona com a classe EvolucaoEspecie para evoluir a mesma, com o Grupo, que é o Grupo do Pokémon, e a Carta que vai representar o Pokémon. A Carta se relaciona com EvolucaoCarta, que é a evolução da carta de acordo com as vitórias que ela tem, Transferência que são as transferências de cartas de cada jogador, o próprio Jogador que é proprietário dela e o HistoricoBatalha que coordena as batalhas.

### Tecnologias utilizadas: 

Utilizamos MySQLWorkbench para modelar o diagrama e organizar o SQL, DBeaver no computador de uso doméstico e Intellij como IDE Java.

### Instruções de compilação:

Abra a pasta aonde o arquivo docker.compose.yml está localizada. Execute no terminal o comando 'docker compose up -d' para subir a conexão e verifique com 'docker ps' se está tudo correto.

### Instruções de execução:

Após isso abra o MySQLWorkbench crie uma nova conexão com o usuário 'root' e a senha 'senhaRoot'. Após isso compile o código SQL.

No Intellij vá na direita em 'Database', selecione o símbolo '+' e vá em 'Import Data Sources' escolha como opção de banco de dados o 'MySQL' e está tudo pronto.

Caso queira rodar pelo terminal, vá na pasta 'ProjetoBCDPokemkon' entre pelo terminal e rode o comando './gradlew bootRun'.
