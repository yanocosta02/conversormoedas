# 💱 Conversor de Moedas em Java

Este projeto é um **conversor de moedas em Java** que consulta cotações atualizadas utilizando a API **ExchangeRate-API** e realiza conversões entre diferentes moedas. O sistema faz requisições HTTP para obter os dados da API e utiliza a biblioteca **Gson** para interpretar as respostas em JSON.

## 📁 Estrutura do Projeto e descrição dos componentes

- **Main.java** → responsável por iniciar a execução do programa.  
- **model/Moeda.java** → classe que representa os dados da moeda retornados pela API.  
- **service/ConsultaMoeda.java** → realiza a requisição HTTP para buscar as cotações.  
- **principal/Principal.java** → contém a lógica principal e a interação com o usuário.

## ⚙️ Tecnologias Utilizadas

- Java  
- HttpClient (Java 11+)  
- Gson  
- ExchangeRate-API

## ▶️ Execução

Compile e execute o arquivo `Main.java`. O programa irá consultar a API de câmbio e permitir a conversão entre moedas via terminal.

## 🎯 Objetivo

Projeto desenvolvido para praticar **consumo de APIs, manipulação de JSON e organização de projetos Java em pacotes**.
Por Yan Oliveira da Costa :)
