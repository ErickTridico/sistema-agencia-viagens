# 🌎 ViaMundo Viagens – Sistema de Gerenciamento de Agência de Viagens

## 📌 Sobre o Projeto

O **ViaMundo Viagens** é um sistema desenvolvido como parte de um Projeto de Extensão em Desenvolvimento de Sistemas, com o objetivo de auxiliar no gerenciamento das atividades de uma agência de viagens.

A plataforma permite organizar informações de clientes, funcionários, pacotes de viagem e reservas, integrando uma aplicação desenvolvida em Java, um banco de dados MySQL e uma interface web.

A integração entre essas tecnologias busca centralizar as informações e facilitar os processos de gerenciamento, proporcionando uma solução organizada e eficiente para as atividades da agência.

## 🎯 Objetivos

- Organizar o cadastro e as informações dos clientes.
- Gerenciar os dados dos funcionários.
- Cadastrar e consultar pacotes de viagem.
- Registrar, confirmar e cancelar reservas.
- Integrar a aplicação Java ao banco de dados MySQL e à interface web.
- Aplicar conceitos de Programação Orientada a Objetos e modelagem UML.

## 🛠️ Tecnologias e Ferramentas

| Tecnologia/Ferramenta | Utilização |
|---|---|
| Java | Desenvolvimento da aplicação e regras do sistema |
| MySQL | Armazenamento e gerenciamento dos dados |
| HTML5 | Estruturação das páginas web |
| CSS3 | Estilização da interface |
| Bootstrap | Desenvolvimento da interface responsiva |
| Eclipse IDE | Desenvolvimento dos códigos Java |
| Draw.io | Criação dos diagramas UML |
| GitHub | Versionamento e armazenamento do projeto |

## 🧩 Programação Orientada a Objetos

O desenvolvimento da aplicação Java utiliza os quatro pilares da Programação Orientada a Objetos (POO):

### 1. Abstração

A classe `Usuario` foi definida como abstrata, representando características comuns aos usuários do sistema, como nome e e-mail. Dessa forma, ela serve como uma estrutura geral para as classes `Cliente` e `Funcionario`, evitando a repetição de atributos e comportamentos.

### 2. Encapsulamento

Os atributos das classes foram definidos como privados (`private`), impedindo o acesso direto aos dados. Para consultar essas informações, são utilizados métodos públicos, como getters, permitindo um acesso mais controlado aos atributos dos objetos.

### 3. Herança

A herança é aplicada por meio das classes `Cliente` e `Funcionario`, que herdam características da classe abstrata `Usuario`. Assim, ambas compartilham os atributos e comportamentos comuns, podendo também possuir suas próprias características e funcionalidades.

### 4. Polimorfismo

O polimorfismo é aplicado por meio do método `tipoUsuario()`, declarado na classe abstrata `Usuario` e sobrescrito nas classes `Cliente` e `Funcionario`. Cada classe apresenta sua própria implementação, retornando o tipo correspondente ao usuário.

## 🔗 Relacionamentos entre as Classes

A modelagem UML apresenta diferentes formas de relacionamento entre classes, demonstrando como os elementos do sistema se conectam.

### 1. Herança

Representa uma relação em que uma classe herda atributos e métodos de outra classe.

**Aplicação no projeto:**
- `Cliente` herda de `Usuario`.
- `Funcionario` herda de `Usuario`.

Essa estrutura permite reutilizar características comuns e especializar cada tipo de usuário.

### 2. Associação

Representa uma ligação entre duas ou mais classes, indicando que seus objetos se relacionam ou colaboram entre si.

**Aplicação no projeto:**
- `Cliente` possui relação com `Reserva`, pois pode realizar várias reservas.
- `Reserva` está relacionada a `PacoteViagem`, pois cada reserva corresponde a um pacote.
- `Funcionario` está relacionado a `PacoteViagem`, pois pode cadastrar pacotes de viagem.

### 3. Agregação

Representa uma relação de todo e parte em que os objetos relacionados podem existir independentemente uns dos outros.

**Aplicação no contexto do projeto:**

Um exemplo conceitual seria uma agência que mantém uma coleção de pacotes de viagem, enquanto esses pacotes continuam existindo independentemente da agência. Essa relação somente deve ser representada como agregação no diagrama se essa regra fizer parte da modelagem adotada.

### 4. Composição

Representa uma relação mais forte de todo e parte, na qual a existência da parte está diretamente vinculada ao ciclo de vida do objeto principal.

**Aplicação no contexto do projeto:**

Um exemplo seria um objeto de reserva composto por itens internos que não possuem existência independente da própria reserva. No modelo atual, não foi estabelecida uma relação de composição entre as classes principais.

**Observação:** herança e associação são os relacionamentos efetivamente utilizados no modelo atual. Agregação e composição são apresentados para explicar os conceitos, mas não devem ser confundidos com relacionamentos implementados no sistema.

## 📂 Estrutura do Projeto

```text
ViaMundo-Viagens/
│
├── src/
│   └── main/
│       ├── Cliente.java
│       ├── Executor.java
│       ├── Funcionario.java
│       ├── PacoteViagem.java
│       ├── Reserva.java
│       └── Usuario.java
│
├── diagramas/
│   ├── Diagrama de Classes
│   ├── Diagrama de Casos de Uso
│   ├── Diagrama de Sequência
│   ├── Diagrama de Estados
│   └── Diagrama de Atividades
│
└── README.md
```

## 📊 Diagramas UML

Foram desenvolvidos cinco diagramas UML para representar a estrutura, os relacionamentos e o funcionamento do sistema.

### 1. Diagrama de Classes

Apresenta a estrutura do sistema por meio das classes `Usuario`, `Cliente`, `Funcionario`, `Reserva` e `PacoteViagem`, mostrando seus atributos, métodos e relacionamentos. Também demonstra a herança entre usuários e as associações necessárias para o funcionamento das reservas e dos pacotes de viagem. É a representação da organização interna da aplicação.

### 2. Diagrama de Casos de Uso

Representa as funcionalidades disponíveis no sistema e como os usuários interagem com elas. O cliente pode consultar pacotes de viagem, realizar reservas e consultar suas reservas. Já o funcionário pode cadastrar pacotes, além de confirmar ou cancelar reservas, de acordo com suas responsabilidades.

### 3. Diagrama de Sequência

Demonstra a ordem das interações durante o processo de realização de uma reserva. O fluxo apresenta a participação do cliente, do sistema, do pacote de viagem, da reserva e do funcionário. Cada interação representa uma etapa necessária para registrar e dar andamento à solicitação do cliente.

### 4. Diagrama de Estados

Apresenta os possíveis estados de uma reserva durante seu ciclo de vida. Inicialmente, a reserva é criada com o estado **Pendente**, podendo posteriormente ser **Confirmada** ou **Cancelada**. O diagrama demonstra as mudanças de estado e as condições que determinam essas transições.

### 5. Diagrama de Atividades

Representa o fluxo de atividades necessário para realizar uma reserva de viagem. O processo começa com a seleção de um pacote e segue pelas etapas de verificação, preenchimento das informações e decisão sobre a disponibilidade. Ao final, a reserva pode ser confirmada ou o processo pode ser encerrado sem a confirmação.

---

## 🎥 Demonstração do Projeto

Para apresentar o funcionamento do **ViaMundo Viagens**, foi produzido um vídeo demonstrativo que explica a interface do site, a integração com o banco de dados MySQL e os principais recursos desenvolvidos para o sistema.

O vídeo permite visualizar na prática a aplicação e compreender melhor como as diferentes partes do projeto se conectam.

**▶️ [Assistir à demonstração do ViaMundo Viagens](https://drive.google.com/file/d/1bJA4fz4YDI2uXLiVicLyro5syTM1iVbK/view)**

---

## ▶️ Como Executar

Para executar o projeto, é necessário possuir:

- Java JDK instalado;
- Eclipse IDE for Java Developers;
- MySQL instalado e configurado.

A execução deve considerar a configuração do banco de dados e a integração com a interface web.

Para executar a aplicação Java pelo Eclipse:

1. Abra o projeto no Eclipse IDE.
2. Verifique se os arquivos Java estão no pacote `main`.
3. Confira as configurações de conexão com o banco de dados MySQL.
4. Localize a classe `Executor.java`.
5. Clique com o botão direito sobre ela e selecione **Run As → Java Application**.

## 👥 Integrantes

| Integrante | RA | Responsabilidade |
|---|---|---|
| Erick Tridico do Amaral | 3024101938 | Desenvolvimento do banco de dados e da interface web |
| Gabriel dos Santos Costa | 3024102338 | Desenvolvimento Java e modelagem UML |

## 📌 Informações Adicionais

**Projeto:** ViaMundo Viagens – Sistema de Gerenciamento de Agência de Viagens

**Disciplina:** Projeto de Extensão em Desenvolvimento de Sistemas

**Repositório GitHub:**  
https://github.com/ErickTridico/sistema-agencia-viagens

---

*ViaMundo Viagens – Seu próximo destino começa aqui!* ✈️
