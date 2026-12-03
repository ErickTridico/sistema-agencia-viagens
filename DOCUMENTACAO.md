# Agência de Viagens

**Disciplina:** Projeto de Extensão em Desenvolvimento de Sistemas  
**Repositório GitHub:** https://github.com/ErickTridico/sistema-agencia-viagens

## Equipe

| Nome do aluno | Matrícula / RA | Papel principal |
|---|---:|---|
| Erick Tridico do Amaral | 3024101938 | Desenvolvimento do banco de dados e da interface web |
| Gabriel dos Santos Costa | 3024102338 | Desenvolvimento Java e modelagem UML |

## 1. Visão Geral do Projeto (Elevator Pitch)

O Sistema de Agência de Viagens é uma solução desenvolvida para auxiliar agências no gerenciamento de clientes, funcionários, pacotes turísticos e reservas. Por meio de uma plataforma que combina sistema Java, banco de dados MySQL e interface web, buscamos centralizar informações e simplificar as atividades do dia a dia. Nosso principal diferencial é oferecer uma ferramenta organizada e acessível, capaz de otimizar processos, reduzir dificuldades no controle das informações e contribuir para um atendimento mais eficiente aos clientes.

## 2. O Problema e a Motivação

O gerenciamento de uma agência de viagens envolve diversas informações, como dados de clientes, funcionários, pacotes disponíveis e reservas realizadas. Quando essas informações não estão organizadas em um único sistema, podem surgir dificuldades para consultar dados e acompanhar as atividades. A motivação do projeto é desenvolver uma solução que facilite essa organização, utilizando recursos tecnológicos para tornar os processos mais simples e eficientes.

## 3. Objetivos

**Objetivo Geral:** Desenvolver um sistema para auxiliar no gerenciamento das principais atividades de uma agência de viagens, organizando informações de clientes, funcionários, pacotes e reservas.

**Objetivos Específicos:**

- Desenvolver classes Java para representar os principais elementos do sistema.
- Implementar funcionalidades relacionadas ao gerenciamento de clientes, funcionários, pacotes de viagens e reservas.
- Utilizar o MySQL para estruturar e armazenar os dados do projeto.
- Desenvolver uma interface web utilizando HTML, CSS e Bootstrap.
- Elaborar diagramas UML para representar a estrutura e o funcionamento do sistema.
- Utilizar o GitHub para armazenar e organizar os arquivos e documentações do projeto.

## 4. Análise de Concorrentes / Soluções Existentes

| Solução/Concorrente | Pontos fortes | Pontos fracos | Nosso diferencial |
|---|---|---|---|
| Controle por planilhas | Fácil acesso e utilização | Organização manual e possibilidade de informações duplicadas | Proposta de centralizar as informações em um sistema |
| Sistemas de gestão de agências | Oferecem diversas funcionalidades de gerenciamento | Podem apresentar recursos mais complexos do que o necessário para operações simples | Desenvolvimento de uma solução acadêmica com funcionalidades específicas |
| Plataformas de reservas online | Facilitam a consulta de viagens e reservas | Nem sempre são voltadas à organização interna de uma agência | Foco na organização de clientes, funcionários, pacotes e reservas |

## 5. Escopo e Limitações

### 5.1. O que o sistema FAZ (No Escopo)

- Representa e organiza os dados de clientes e funcionários.
- Permite trabalhar com informações de pacotes de viagens, como destino, duração e preço.
- Contempla o registro e o gerenciamento de reservas.
- Possui funcionalidades para confirmar e cancelar reservas.
- Apresenta uma estrutura de interface web desenvolvida com Bootstrap.
- Utiliza modelagem UML para representar as funcionalidades e a estrutura do sistema.

### 5.2. O que o sistema NÃO FAZ (Fora do Escopo/Limitações)

- Não realiza processamento de pagamentos reais.
- Não possui integração com companhias aéreas, hotéis ou plataformas externas de reservas.
- Não possui aplicativo mobile nativo.
- Não contempla, nesta versão, funcionalidades avançadas de emissão de passagens ou pacotes turísticos.
- Não utiliza serviços externos de consulta automática de preços e disponibilidade.

## 6. Arquitetura e Tecnologias (Tech Stack)

- **Front-end:** HTML5, CSS3 e Bootstrap.
- **Back-end:** Java.
- **Banco de Dados:** MySQL.
- **Ferramentas e DevOps:** Eclipse IDE, Draw.io e GitHub.

## 7. Modelagem do Sistema (UML)

Para representar a estrutura e o funcionamento do sistema, foram desenvolvidos cinco diagramas UML:

- **Diagrama de Classes:** apresenta as classes principais, seus atributos, métodos e relacionamentos.
- **Diagrama de Casos de Uso:** representa as funcionalidades disponíveis e as interações entre clientes, funcionários e o sistema.
- **Diagrama de Sequência:** demonstra a ordem das interações durante o processo de realização de uma reserva.
- **Diagrama de Estados:** representa os possíveis estados de uma reserva, como pendente, confirmada e cancelada.
- **Diagrama de Atividades:** apresenta o fluxo de atividades do processo de realização de uma reserva.

Os diagramas estão disponíveis na pasta `diagramas` do repositório GitHub.

## 8. Dificuldades e Desafios Encontrados

Durante o desenvolvimento do projeto, um dos principais desafios foi compreender e aplicar os conceitos de orientação a objetos, especialmente na organização das classes, seus relacionamentos e responsabilidades. Também foi necessário desenvolver os diagramas UML para representar corretamente o funcionamento do sistema. Outro desafio foi organizar as diferentes tecnologias utilizadas, como Java, MySQL e Bootstrap, além de manter os arquivos e as etapas do projeto organizados no GitHub. Esses desafios foram trabalhados por meio de pesquisas, planejamento e desenvolvimento gradual das funcionalidades.

## 9. Próximos Passos (Melhorias Futuras)

Como melhorias futuras, o projeto poderá receber a integração completa entre a interface web, as classes Java e o banco de dados MySQL. Também poderão ser implementadas funcionalidades de autenticação de usuários, consulta de disponibilidade de pacotes, relatórios de reservas, edição e exclusão de registros e melhorias na experiência de navegação. Essas implementações poderão ampliar as possibilidades do sistema em versões futuras.

## 10. Instruções de Execução (Como Rodar o Projeto)

### Requisitos necessários

- Java JDK instalado.
- Eclipse IDE para Java Developers.
- MySQL instalado.

### Passo a passo

1. Acesse o repositório do projeto no GitHub:  
   https://github.com/ErickTridico/sistema-agencia-viagens

2. Faça o download dos arquivos pelo botão **Code → Download ZIP**.

3. Extraia os arquivos baixados em uma pasta do computador.

4. Abra o Eclipse IDE e crie um projeto Java chamado `AgenciaDeViagens`.

5. Crie o pacote `main` dentro da pasta `src` e adicione os arquivos Java do projeto.

6. Confira se todas as classes estão no pacote `main`.

7. Localize a classe `Executor.java`, clique com o botão direito e selecione **Run As → Java Application**.

8. Verifique a execução do sistema no console do Eclipse.
