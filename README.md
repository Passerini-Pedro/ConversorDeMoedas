<h1>ConversorDeMoedas</h1>

Projeto simples em Java que consome a API do exchangerate-api.com para realizar conversão de moedas via terminal.

Funcionalidades

Exibe taxas de câmbio da moeda base.

Filtra moedas específicas.

Converte valores entre moedas.

Tecnologias

Java 17+

Gson (para ler JSON da API)

Maven

<h3>O que o projeto faz</h3>

Ao rodar o projeto no terminal, o usuário informa uma moeda base (como BRL ou USD), e o programa:

<li>Consulta as taxas de câmbio atuais para essa moeda.</li>

<li>Permite que o usuário visualize todas as taxas disponíveis.</li>

<li>Dá a opção de filtrar moedas específicas.</li>

<li>Realiza a conversão de um valor da moeda base para a moeda escolhida, usando a taxa de câmbio atual.</li>
