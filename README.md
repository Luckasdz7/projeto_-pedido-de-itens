# projeto_pedido-de-itens
exercicio de java para recptular e fixar aprendizado de enumeracoes-composicao

# Sistema de Pedidos e Itens

## Descrição do Projeto
Este projeto foi desenvolvido para explorar e consolidar conhecimentos sobre classes, composições e enumerações em Java. Ele simula um sistema de compras onde um cliente pode realizar um pedido contendo vários itens, cada um associado a um produto específico.

## Estrutura do Sistema
O projeto é composto pelas seguintes entidades:

* **Cliente**: Armazena nome, email e data de nascimento do comprador.
* **Produto**: Define o nome e o preço base de cada item disponível.
* **OrderItem**: Representa a associação entre um produto e a quantidade pedida, calculando o subtotal.
* **Order**: Classe central que gerencia o cliente, o status do pedido, o momento da compra e a lista de itens.
* **OrderStatus**: Enum que define os estados do pedido: `PROCESANDO_PAGAMENTO`, `PROCESSANDO`, `ENVIADO` e `ENTREGUE`.
* **PedidoPrincipal**: Classe que contém o método `main` e gerencia a interação com o usuário via console.

## Funcionalidades
* Entrada de dados do cliente e múltiplos itens de pedido.
* Cálculo automático do subtotal de cada item.
* Cálculo do valor total do pedido através de composição de objetos.
* Exibição de um sumário detalhado da compra no terminal.

## Como Executar
1. Certifique-se de ter o Java instalado em sua máquina.
2. Compile todos os arquivos `.java` dentro do pacote `exxpedido`.
3. Execute a classe `PedidoPrincipal`.
4. Insira os dados solicitados conforme as instruções no console.

---
*Este é um projeto de estudo focado em Engenharia de Software e Programação Orientada a Objetos.*
