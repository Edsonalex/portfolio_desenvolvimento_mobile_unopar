# HamburgueriaZ - Engenharia de Software e Arquitetura Android

Este repositório apresenta o projeto HamburgueriaZ, uma aplicação móvel desenvolvida para o ecossistema Android que serve como demonstração técnica de práticas avançadas de engenharia de software. O projeto evoluiu de uma implementação básica para um sistema robusto, escalável e altamente testável, fundamentado nos princípios da Arquitetura Limpa (Clean Architecture).

## 1. Visão Geral do Projeto

O HamburgueriaZ é um sistema de gerenciamento de pedidos de varejo que permite a personalização de itens, cálculo automático de preços e finalização de transações via integração com serviços do sistema operacional. O foco principal do desenvolvimento não foi apenas a funcionalidade visual, mas a aplicação rigorosa de padrões arquiteturais que garantem a independência de frameworks e a facilidade de manutenção adaptativa.

## 2. Modelo Arquitetural

A aplicação adota a Clean Architecture em conjunto com o padrão de apresentação Model-View-Presenter (MVP). Esta combinação foi escolhida para garantir que as regras de negócio permaneçam isoladas de detalhes técnicos e da interface do usuário.

### Camadas do Sistema

- **Domain (Domínio)**: O núcleo da aplicação, contendo Entidades e Casos de Uso. É escrito em Java puro, sem dependências do Android SDK, o que permite testes de unidade extremamente rápidos.

- **Data (Dados)**: Responsável pela persistência e gestão de estado. Implementa as interfaces definidas no domínio, permitindo que a forma de armazenamento (Memória, SQLite, API) seja trocada sem afetar o negócio.

- **Presentation (Apresentação)**: Utiliza o Presenter como mediador. Ele coordena o fluxo de dados entre a interface e os Casos de Uso, formatando informações para exibição e tratando eventos do usuário.

- **Framework Layer**: Composta por componentes do Android (Activities, Intents, ViewBinding). Funciona como um plug-in do sistema, sendo facilmente substituível ou atualizável.

## 3. Destaques Técnicos

- **Gerenciamento de Estado Estável**: Implementação de lógica para rascunhos estáveis (GetDraftOrderUseCase), garantindo que identificadores únicos (UUID) e timestamps de pedidos permaneçam consistentes durante toda a interação do usuário.

- **Reatividade em Tempo Real**: Sincronização instantânea da interface conforme a entrada de dados, orquestrada por Casos de Uso específicos para geração de resumos e cálculos.

- **Inversão de Dependência**: Uso extensivo de interfaces para desacoplar módulos, facilitando a injeção de dependências manuais e o uso de Mocks em ambientes de teste.

- **Gestão de Dependências Dinâmica**: Utilização do Gradle Version Catalog (libs.versions.toml) para centralização e controle de versões de bibliotecas.

## 4. Garantia de Qualidade e Testes

O projeto atingiu uma cobertura de código superior a 90%, validando tanto a integridade dos dados quanto a experiência do usuário.

### Testes de Unidade (Local Unit Tests)

Utilizam JUnit 4 e Mockito para isolar componentes.

- Validação de Entidades (Integridade de dados).
- Testes de Casos de Uso (Regras de negócio e limites).
- Testes de Orquestração do Presenter (Fluxo lógico sem UI).

### Testes de Integração e UI (Instrumented Tests)

Utilizam Espresso e Espresso Intents em ambiente real/emulado.

- **IdlingResource**: Implementação de CountingIdlingResource para sincronizar testes com animações assíncronas, garantindo estabilidade e eliminando falhas aleatórias.

- **Intent Stubbing**: Interceptação de comunicações externas para validar o comportamento do app sem sair do fluxo de teste.

## 5. Estrutura de Diretórios

```
app/src/main/java/com/example/hamburgueriaz/
├── data/
│   └── repository/        # Implementações concretas de persistência
├── domain/
│   ├── model/             # Entidades de negócio (Order.java)
│   ├── repository/        # Interfaces de contrato de dados
│   └── usecase/           # Casos de uso especializados (Interactors)
├── presentation/
│   ├── presenter/         # Lógica de apresentação (MVP)
│   ├── view/              # Interfaces de contrato da UI
│   └── util/              # Utilitários de sistema (Email, Animações)
└── MainActivity.java      # Ponto de entrada e compositor de dependências
```

## 6. Referências Teóricas

O desenvolvimento seguiu as diretrizes de Sommerville (2018) sobre evolução e manutenção de software, garantindo que o sistema preserve sua utilidade e relevância através de um design que suporta mudanças contínuas sem degradação da estrutura principal.

## 7. Requisitos para Execução

- Android Studio Ladybug ou superior.
- JDK 11 ou superior.
- Android SDK 35 (API Level 35).
- Mínimo SDK 23.

---

Desenvolvido por Edson Alex como parte de um portfólio de engenharia de software para dispositivos móveis.
