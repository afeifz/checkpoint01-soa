# WinerySys – Web Services com SOA 🍷

Este projeto demonstra a implementação de **Web Services SOAP** utilizando **Java e JAX-WS**, aplicando conceitos de **Arquitetura Orientada a Serviços (SOA)**.

A aplicação simula um sistema simples de uma vinícola, onde serviços são publicados para permitir que clientes consultem informações e realizem operações relacionadas ao estoque de vinhos.

Os serviços são disponibilizados por um servidor e consumidos por aplicações clientes através de **endpoints SOAP** descritos em **WSDL**.

## Funcionamento do Projeto

O servidor publica dois serviços principais:

- **WineStockService** – responsável por disponibilizar informações relacionadas ao estoque e pedidos de vinhos.
- **WineWarningService** – responsável por enviar avisos relacionados ao estoque.

Esses serviços são implementados nas classes:

- `WineStockServiceImplementation`
- `WineWarningServiceImplementation`

A publicação dos serviços é feita pela classe:

- `Loader`

Os clientes consomem esses serviços utilizando as classes:

- `ApplicationClient1` – cliente responsável por acessar o serviço de estoque.
- `ApplicationClient2` – cliente responsável por realizar pedidos e receber avisos.

Para acessar os serviços, os clientes utilizam **stubs gerados automaticamente a partir do WSDL**, utilizando o **jaxws-maven-plugin**.

## Tecnologias Utilizadas

- Java
- Maven
- JAX-WS
- SOAP Web Services
- WSDL

## Objetivo

O objetivo do projeto é demonstrar na prática:

- Publicação de Web Services em Java
- Consumo de serviços SOAP por aplicações clientes
- Comunicação entre aplicações utilizando o padrão **SOA**

## Integrantes

Mateus dos Santos da Silva — RM558436  
Mohamed Afif Smaili — RM554445