# BurgerFlow

BurgerFlow é um projeto Java acadêmico que demonstra a aplicação dos **23 padrões de projeto GoF (Gang of Four)** em um sistema temático de hamburgueria.

O projeto foi desenvolvido com foco educacional, utilizando uma arquitetura orientada a objetos onde todos os padrões participam do fluxo principal do sistema e interagem entre si de forma coerente.

A execução do sistema pode ser realizada pela classe `BurgerFlowApplication`, enquanto a validação das funcionalidades também é feita por meio de testes unitários utilizando **JUnit 5**.

---

# Objetivo

Demonstrar a utilização dos **23 padrões GoF** em um único projeto Java, aplicando cada padrão em um contexto onde sua responsabilidade faça sentido dentro de um sistema de gerenciamento de pedidos de uma hamburgueria.

O fluxo principal implementado é:

```
Cliente
    ↓
Cardápio
    ↓
Montagem do Pedido
    ↓
Validação
    ↓
Descontos
    ↓
Pagamento
    ↓
Cozinha
    ↓
Atualização do Estoque
    ↓
Notificações
    ↓
Mudança de Estado
    ↓
Entrega
```

Todos os padrões participam desse fluxo.

---

# Execução

Compilar:

```bash
mvn clean compile
```

Executar os testes:

```bash
mvn test
```

Gerar o pacote:

```bash
mvn clean package
```

---

# Diagrama UML

Os diagramas PlantUML encontram-se na pasta:

```
docs/
```

ou

```
uml/
```

(dependendo da organização do projeto)

São disponibilizados quatro diagramas:

- Integração principal entre padrões
- Padrões Criacionais
- Padrões Estruturais
- Padrões Comportamentais

Todos os diagramas foram construídos diretamente a partir do código do projeto.

---

# Estrutura do projeto

```
src
 ├── main
 │    └── java
 │          └── br.com.burgerflow
 │
 │               app
 │               facade
 │               model
 │               menu
 │               order
 │               payment
 │               promotion
 │               kitchen
 │               stock
 │               notification
 │               delivery
 │               validation
 │               state
 │               strategy
 │               visitor
 │               mediator
 │               builder
 │               prototype
 │               decorator
 │               composite
 │               iterator
 │               interpreter
 │               command
 │               memento
 │               flyweight
 │               adapter
 │               proxy
 │               factory
 │
 └── test
        └── java
```

---

# Padrões GoF utilizados

## Abstract Factory

**Onde:**

- `MealFamilyFactory`
- `ClassicMealFactory`
- `VeggieMealFactory`
- `PremiumMealFactory`
- `KidsMealFactory`

**Problema**

A hamburgueria possui diferentes famílias de combos.

**Por que faz sentido**

Cada fábrica cria um conjunto consistente de hambúrguer, bebida, acompanhamento e molho pertencentes à mesma família.

---

## Builder

**Onde**

- `OrderBuilder`
- `CustomBurgerBuilder`
- `OrderAssemblyDirector`

**Problema**

Pedidos personalizados possuem diversas combinações possíveis.

**Por que faz sentido**

O Builder permite montar o pedido passo a passo sem criar construtores enormes.

---

## Factory Method

**Onde**

- `MenuItemCreator`
- `BurgerOfTheDayCreator`
- `FriesCreator`
- `MilkshakeCreator`
- `DessertCreator`

**Problema**

Itens avulsos do cardápio precisam ser criados dinamicamente.

**Por que faz sentido**

Cada criador conhece somente seu próprio produto.

---

## Prototype

**Onde**

- `FavoriteOrderPrototype`
- `OrderTemplate`
- `FavoriteOrderCatalog`

**Problema**

Clientes podem repetir pedidos anteriores.

**Por que faz sentido**

O Prototype clona um pedido existente sem reconstruí-lo completamente.

---

## Singleton

**Onde**

- `BurgerFlowStore`

**Problema**

A aplicação possui uma única loja compartilhando estoque, cardápio e configurações.

**Por que faz sentido**

Existe apenas uma instância global da hamburgueria durante toda a execução.

---

## Adapter

**Onde**

- `CardMachineAdapter`
- `PixProviderAdapter`
- `LegacyVoucherAdapter`

**Problema**

Os meios de pagamento possuem APIs diferentes.

**Por que faz sentido**

Os adaptadores convertem essas APIs para a interface única `PaymentGateway`.

---

## Bridge

**Onde**

- `NotificationMessage`
- `OrderStatusMessage`
- `PaymentReceiptMessage`
- `NotificationChannel`
- `EmailChannel`
- `WhatsappChannel`
- `CounterPanelChannel`

**Problema**

Mensagens e canais variam independentemente.

**Por que faz sentido**

É possível criar novas mensagens ou novos canais sem alterar o outro lado da abstração.

---

## Composite

**Onde**

- `SellableItem`
- `SingleProduct`
- `MealCombo`
- `OrderBundle`

**Problema**

Pedidos podem conter itens simples ou combos completos.

**Por que faz sentido**

Todos são tratados pela mesma interface.

---

## Decorator

**Onde**

- `ItemAddon`
- `ExtraCheddarAddon`
- `SmokedBaconAddon`
- `SpicySauceAddon`
- `DoubleMeatAddon`

**Problema**

Adicionais modificam o produto sem criar inúmeras subclasses.

**Por que faz sentido**

Cada adicional envolve outro item e acrescenta novas características.

---

## Facade

**Onde**

- `CentralAtendimentoFacade`

**Problema**

Fechar um pedido envolve muitas etapas.

**Por que faz sentido**

A fachada centraliza todo o fluxo do atendimento.

---

## Flyweight

**Onde**

- `IngredientFlyweight`
- `SharedIngredient`
- `IngredientPool`

**Problema**

Ingredientes repetem-se em diversos produtos.

**Por que faz sentido**

Os ingredientes são compartilhados para evitar duplicação.

---

## Proxy

**Onde**

- `DigitalMenuProxy`

**Problema**

O acesso ao cardápio depende das regras da loja.

**Por que faz sentido**

O Proxy controla quando o cardápio real pode ser acessado.

---

## Chain of Responsibility

**Onde**

Validação:

- `WaiterValidationHandler`
- `CashierValidationHandler`
- `KitchenValidationHandler`
- `ManagerValidationHandler`

Descontos:

- `CouponDiscountHandler`
- `LoyaltyDiscountHandler`
- `HappyHourDiscountHandler`
- `ComboDiscountHandler`

**Problema**

Validações e descontos acontecem em sequência.

**Por que faz sentido**

Cada etapa é independente e pode interromper ou continuar o processamento.

---

## Command

**Onde**

- `AddProductCommand`
- `RemoveProductCommand`
- `ApplyAddonCommand`
- `ChangeDeliveryCommand`
- `CommandHistory`

**Problema**

Alterações no pedido devem ser executáveis e reversíveis.

**Por que faz sentido**

Cada operação torna-se um objeto independente.

---

## Interpreter

**Onde**

- `PromotionExpression`
- `MinimumValueExpression`
- `CustomerCategoryExpression`
- `HasComboExpression`
- `DayPeriodExpression`
- `AndPromotionExpression`
- `OrPromotionExpression`

**Problema**

Promoções são compostas por regras.

**Por que faz sentido**

Cada regra torna-se uma expressão reutilizável.

---

## Iterator

**Onde**

- `MenuIterator`
- `OrderItemIterator`
- `ComboItemIterator`

**Problema**

Coleções do sistema precisam ser percorridas sem expor sua implementação.

**Por que faz sentido**

Os iteradores permitem navegar pelos elementos de maneira uniforme.

---

## Mediator

**Onde**

- `KitchenCoordinator`
- `KitchenMediator`
- `GrillStation`
- `FryerStation`
- `DrinkStation`
- `PackingStation`

**Problema**

As estações da cozinha não devem depender umas das outras.

**Por que faz sentido**

Toda comunicação ocorre através do coordenador.

---

## Memento

**Onde**

- `OrderMemento`
- `OrderDraftHistory`
- `DraftCheckpoint`

**Problema**

O cliente pode desfazer alterações.

**Por que faz sentido**

Snapshots do pedido são armazenados sem expor sua estrutura interna.

---

## Observer

**Onde**

- `OrderObserver`
- `CustomerStatusObserver`
- `KitchenPanelObserver`
- `DeliveryObserver`
- `CashierObserver`

**Problema**

Diversos interessados precisam acompanhar o pedido.

**Por que faz sentido**

Todos recebem notificações automaticamente quando o pedido muda.

---

## State

**Onde**

- `DraftState`
- `ValidatedState`
- `PaidState`
- `PreparingState`
- `ReadyState`
- `OutForDeliveryState`
- `DeliveredState`
- `CancelledState`

**Problema**

O pedido possui diversas fases.

**Por que faz sentido**

Cada estado controla suas próprias transições.

---

## Strategy

**Onde**

- `PickupStrategy`
- `BikeDeliveryStrategy`
- `MotorcycleDeliveryStrategy`
- `NeighborhoodDeliveryStrategy`
- `DeliveryCalculator`

**Problema**

Existem diferentes formas de entrega.

**Por que faz sentido**

O algoritmo pode ser trocado dinamicamente.

---

## Template Method

**Onde**

- `MealPreparationTemplate`
- `BurgerMealPreparation`
- `VeggieMealPreparation`
- `KidsMealPreparation`
- `PremiumMealPreparation`

**Problema**

O preparo segue uma sequência fixa.

**Por que faz sentido**

A classe abstrata define o algoritmo e as subclasses especializam as etapas.

---

## Visitor

**Onde**

- `OrderItemVisitor`
- `StockConsumptionVisitor`
- `PriceAuditVisitor`
- `NutritionalAuditVisitor`
- `PreparationRouteVisitor`

**Problema**

Diversas operações precisam ser executadas sobre os itens do pedido.

**Por que faz sentido**

Novas operações podem ser adicionadas sem modificar as classes dos produtos.

---

# Fluxo principal

O fluxo completo do sistema ocorre da seguinte forma:

1. Cliente inicia um pedido.
2. O cardápio é acessado através do Proxy.
3. Itens são criados pelas fábricas.
4. O Builder monta o pedido.
5. Comandos permitem editar o pedido.
6. Snapshots são armazenados pelo Memento.
7. O pedido é validado pela Chain of Responsibility.
8. Promoções são avaliadas pelo Interpreter.
9. O pagamento é realizado pelo Adapter.
10. O pedido muda de estado.
11. A cozinha é coordenada pelo Mediator.
12. O Template Method define o preparo.
13. O Visitor atualiza o estoque.
14. O Observer notifica cliente e cozinha.
15. A Strategy define a entrega.
16. O pedido é finalizado.

---

# Testes

Os testes encontram-se em:

```
src/test/java
```

Características:

- JUnit 5
- Um teste para cada classe concreta
- Um único `assertEquals()` por método
- Sem Mockito
- Sem PowerMock
- Sem `System.out.println()`
- Sem logs
- Testes independentes
- Testes determinísticos
- Foco no comportamento público das classes

---

# Tecnologias

- Java
- Maven
- JUnit 5
- PlantUML

---

# Finalidade acadêmica

Este projeto possui finalidade exclusivamente didática e foi desenvolvido para demonstrar a aplicação integrada dos **23 padrões de projeto GoF** em um único sistema orientado a objetos.

O foco principal é apresentar exemplos claros de utilização, interação e colaboração entre os padrões dentro de um domínio único, mantendo uma arquitetura coesa, modular e de fácil compreensão.