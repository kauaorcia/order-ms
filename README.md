# Desafio Backend - BTG Pactual

Microsserviço desenvolvido para processamento assíncrono de pedidos, baseado no escopo do Desafio Backend do BTG Pactual e inspirado pela proposta de Bruno Rana. O sistema consome eventos de uma fila de mensageria, processa os dados e os armazena em um banco de dados NoSQL, disponibilizando as informações através de uma API REST.

## Funcionalidades

A aplicação cumpre os seguintes requisitos:
- Processamento de pedidos a partir de uma fila no RabbitMQ.
- API REST para consultas de negócio, permitindo:
  - Obter o valor total de um pedido específico.
  - Consultar a quantidade total de pedidos realizados por cliente.
  - Listar todos os pedidos realizados por um determinado cliente.

## Tecnologias Utilizadas

- Java 21
- Spring Boot
- RabbitMQ (Mensageria)
- MongoDB (Banco de Dados NoSQL)
- Docker (Containerização dos serviços de banco e mensageria)
- SLF4J (Rastreamento e Logs)

## Estrutura da Mensagem (Payload)

A aplicação espera consumir mensagens da fila `btg-pactual-order-created` no formato JSON com a seguinte estrutura:

```json
{
  "codigoPedido": 1001,
  "codigoCliente": 1,
  "itens": [
    {
      "produto": "lápis",
      "quantidade": 100,
      "preco": 1.10
    },
    {
      "produto": "caderno",
      "quantidade": 10,
      "preco": 1.00
    }
  ]
}
```

## Aprendizados e Desafios Técnicos

Durante o desenvolvimento deste projeto, foram aplicados e consolidados os seguintes conceitos:
- Criação e estruturação de um microsserviço utilizando Spring Boot.
- Configuração de listeners para consumo eficiente de filas no RabbitMQ.
- Provisionamento e comunicação com o banco de dados MongoDB utilizando containers Docker.
- Mapeamento de collections e documentos do MongoDB para o domínio da aplicação no Spring.
- Construção de consultas complexas utilizando Aggregations no MongoDB através do Spring Data para calcular valores totais e agrupar dados.
- Implementação de logs estruturados com o SLF4J para facilitar o monitoramento e a depuração.

## Como Executar

### Pré-requisitos
- Java 21
- Maven
- Docker e Docker Compose

### Passos
1. Clone este repositório:
   ```bash
   git clone <url-do-repositorio>
   ```
2. Suba os containers do RabbitMQ e do MongoDB:
   ```bash
   docker-compose up -d
   ```
3. Compile e execute o projeto Spring Boot:
   ```bash
   mvn spring-boot:run
   ```

---
Desenvolvido por Kauã de Morais Orcia.
