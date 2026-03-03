# 💱 Conversor de Moedas - Challenge Alura ONE

Este é um projeto de um conversor de moedas interativo, desenvolvido em **Java**, que utiliza a **ExchangeRate-API** para fornecer cotações em tempo real. O projeto faz parte do desafio do programa Oracle Next Education (ONE) em parceria com a Alura.

## 🚀 Funcionalidades
O sistema oferece um menu interativo no console com as seguintes opções de conversão:
1. Dólar [USD] para Peso Argentino [ARS]
2. Peso Argentino [ARS] para Dólar [USD]
3. Dólar [USD] para Real Brasileiro [BRL]
4. Real Brasileiro [BRL] para Dólar [USD]
5. Dólar [USD] para Peso Colombiano [COP]
6. Peso Colombiano [COP] para Dólar [USD]
7. Sair

## 🛠️ Tecnologias e Ferramentas
* **Linguagem**: Java 17.
* **Biblioteca**: GSON 2.11.0 (para processamento de JSON).
* **API**: [ExchangeRate-API](https://www.exchangerate-api.com/).
* **IDE**: IntelliJ IDEA.

## 📦 Estrutura do Projeto
O projeto está dividido em duas partes principais:
* **`Principal.java`**: Contém a lógica do menu, a captura de dados do usuário via `Scanner` e as requisições HTTP utilizando `HttpClient`.
* **`Moedas.java`**: Um `record` Java utilizado para mapear os campos `base_code` e `conversion_rates` retornados pela API.

## 🔧 Como Executar
1. Clone este repositório.
2. Adicione a biblioteca **Gson** às dependências do seu projeto no IntelliJ.
3. No arquivo `Principal.java`, certifique-se de que a variável `chaveAPI` contenha sua chave válida (Ex: `a201545a26f859e6b4fd8b18`).
4. Execute a classe `Principal` e siga as instruções no console.

---
Desenvolvido por Fernando Menezes como parte do Challenge de Java.