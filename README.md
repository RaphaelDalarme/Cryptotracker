# 🚀 CryptoTracker - Simulador de Investimentos

O **CryptoTracker** é uma aplicação Java de linha de comando que permite consultar o preço em tempo real de criptomoedas através da API da CoinGecko e simular quanto o usuário poderia comprar com um determinado valor em Reais (BRL).

## 🛠️ Tecnologias e Conceitos Utilizados

- **Java 17**: Linguagem base do projeto.
- **HttpClient**: Para realizar requisições HTTP assíncronas à API.
- **Gson (Google)**: Biblioteca para processar e extrair dados de arquivos JSON.
- **API CoinGecko**: Fonte de dados real para preços de criptomoedas.
- **Manipulação de Arquivos (IO)**: Persistência de dados em arquivos `.txt`.

## 🎓 Aprendizados Técnicos

Neste projeto, consolidei conceitos fundamentais de desenvolvimento de software:

1. **Orientação a Objetos (POO)**: Organização do código em pacotes (`model`, `service`, `main`) e uso de classes, atributos, métodos e construtores.
2. **Consumo de API**: Entendimento de como realizar requisições `GET` e tratar as respostas.
3. **Tratamento de Exceções**: Uso de blocos `try-catch` para lidar com erros de rede, moedas inexistentes e falhas de arquivo.
4. **Estruturas de Dados**: Implementação de `ArrayList` para gerenciar um histórico de consultas em memória durante a execução.
5. **Entrada de Dados (Scanner)**: Gerenciamento de fluxo de entrada e resolução de problemas comuns como o consumo de buffer (quebra de linha).
6. **Formatação de Dados**: Uso de `System.out.printf` para exibição de relatórios financeiros precisos (8 casas decimais para tokens).

## 📋 Como funciona o fluxo?

1. O usuário informa seu nome e o valor que deseja investir.
2. O sistema solicita o nome da criptomoeda (ex: `bitcoin`).
3. A aplicação busca o preço atual via API e realiza o cálculo de conversão.
4. Os dados são exibidos no console, salvos em um histórico local (`historico.txt`) e adicionados a uma lista de sessão.
5. Ao final, um resumo formatado de todas as consultas é apresentado.

---
Desenvolvido por [Seu Nome]
