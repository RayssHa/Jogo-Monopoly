# Jogo-Monopoly
Jogo de Tabuleiro inspirado no Monopoly, aplicando  padrões de projetos vistos em classe.

##1.Sobre o projeto
O projeto consiste no desenvolvimento de um jogo de tabuleiro inspirado no Monopoly, usando Java, princípios de POO e Padrões de projeto.
O jogo permite que dois jogadores participem de uma partida, movimentem os personagens pelo tabuleiro, comprem propriedades, pague aluguel, recebam recompensa, enfrente penalidades e realize negociações.
O principal objetivo é administrar os recursos financeiros e permaner na partida até que o outro jogador vá a falência  e seja eliminado.

##2.Funcionalidades
- Cadastro de dois jogadores.
- Inicialização da partida e controle de turnos.
- Lançamento de dois dados e movimentação pelo tabuleiro.
- Recompensa ao completar uma volta.
- Compra e venda de propriedades.
- Cobrança e pagamento de aluguel.
- Construção de melhorias em propriedades.
- Casas especiais: início, sorte ou revés, impostos, prisão e descanso.
- Compra e execução de cartas de sorte ou revés.
- Negociação de dinheiro e propriedades entre jogadores.
- Gerenciamento de dívidas e falência.
- Encerramento da partida e identificação do vencedor.

  ## 3. Tecnologias utilizadas
- Java
- Programação Orientada a Objetos
- Padrões de projeto
- JUnit 5
- IntelliJ IDEA
- Git e GitHub

## 4. Organização do projeto
O sistema está organizado em classes de modelo e serviços, separando a representação dos elementos do jogo das regras e operações da aplicação. Além de conter uma pasta com os testes.

As principais classes são:
- Jogador: representa os participantes.
- Partida: mantém os dados e o estado da partida.
- Tabuleiro: representa o tabuleiro e suas casas.
- Propriedade: representa os imóveis disponíveis.
- Banco: administra operações financeiras.
- PartidaService: coordena a execução dos turnos.
- PropriedadeService: gerencia operações com propriedades.
- NegociacaoService: controla as negociações.
- FalenciaService: trata o pagamento de dívidas e a falência.

## 5. Como executar o projeto
1. Clone ou baixe o repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Configure o JDK utilizado no desenvolvimento.
4. Verifique as dependências necessárias, incluindo JUnit 5 para execução dos testes.
5. Localize a classe Main.
6. Execute o método main() para iniciar o jogo.

## 6. Testes 
O projeto utiliza JUnit 5 para verificar as principais regras e funcionalidades.
Os testes incluem os seguintes cenários:
- Compra e transferência de propriedades.
- Cálculo e pagamento de aluguel.
- Construção de melhorias.
- Compra e execução de cartas.
- Negociações entre jogadores.
- Pagamento de dívidas.
- Venda de propriedades para quitar obrigações.
- Declaração de falência.
- Encerramento da partida e identificação do vencedor.

## 7. Regras de encerramento
A partida só é encerrada quando restar apenas um jogador, que tem condições de pagar suas dívidas.
Se os dois jogadores estiverem falidos, a partida é encerrada sem nenhum vencedor.

## 8. Autoria
Projeto acadêmico desenvolvido por Rayssa Fetnanda para aplicação dos conceitos de padrões de projeto GoF e Programação Orientada a Objetos.
