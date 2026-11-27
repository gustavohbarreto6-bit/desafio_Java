💻 SmartDesk — Sistema Inteligente de Atendimento

O SmartDesk é um sistema de atendimento desenvolvido em Java Puro, com o objetivo de demonstrar na prática a aplicação de conceitos de Programação Orientada a Objetos (POO) e Design Patterns.

O projeto utiliza o padrão de projeto Chain of Responsibility (Cadeia de Responsabilidade) para organizar o encaminhamento de solicitações entre diferentes setores, permitindo que cada responsável analise e processe os chamados de acordo com sua categoria.

🎯 Objetivo do Projeto

Desenvolver uma aplicação simples e organizada que simule um sistema de atendimento, aplicando boas práticas de programação, reutilização de código, baixo acoplamento e separação de responsabilidades.

⚙️ Tecnologias Utilizadas

Java: linguagem principal do projeto.

Programação Orientada a Objetos (POO): organização e estruturação do código.

Chain of Responsibility: padrão de projeto utilizado no encaminhamento das solicitações.

Git e GitHub: versionamento e gerenciamento do projeto.

🧩 Design Pattern Aplicado

Chain of Responsibility

O padrão Chain of Responsibility permite que uma solicitação passe por uma sequência de responsáveis até encontrar aquele que pode atendê-la.

No SmartDesk, cada setor verifica se é responsável pela categoria recebida. Caso não seja, a solicitação é encaminhada para o próximo atendente.

Fluxo de atendimento:

Suporte Técnico

Financeiro

Comercial

Atendimento Geral

Essa abordagem reduz o acoplamento entre quem envia a solicitação e quem realiza seu processamento.

📁 Estrutura do Projeto

SmartDesk/
└── src/
    └── br/
        └── com/
            └── smartdesk/
                ├── Main.java
                ├── model/
                │   └── Solicitacao.java
                └── atendimento/
                    ├── Atendente.java
                    ├── AtendenteSuporte.java
                    ├── AtendenteFinanceiro.java
                    ├── AtendenteComercial.java
                    └── AtendenteGeral.java

🚀 Funcionalidades

Recebimento de solicitações.

Identificação da categoria do atendimento.

Encaminhamento automático entre setores.

Atendimento de solicitações de suporte técnico.

Atendimento de solicitações financeiras.

Atendimento de solicitações comerciais.

Direcionamento de solicitações desconhecidas para o atendimento geral.

Validação de campos obrigatórios.

▶️ Como Executar

1. Clone o repositório:

git clone https://github.com/SEU-USUARIO/SmartDesk.git

2. Acesse a pasta do projeto:

cd SmartDesk

3. Compile os arquivos Java:

Execute a compilação a partir da pasta src:

javac -d out br/com/smartdesk/Main.java br/com/smartdesk/model/Solicitacao.java br/com/smartdesk/atendimento/*.java

4. Execute a aplicação:

java -cp out br.com.smartdesk.Main

🧪 Exemplos de Utilização

Solicitação de suporte:

Categoria: SUPORTE
Descrição: Meu computador não liga

Resultado:

Solicitacao encaminhada para Suporte Tecnico:
Meu computador não liga

Solicitação financeira:

Categoria: FINANCEIRO
Descrição: Tenho uma duvida sobre pagamento

Resultado:

Solicitacao encaminhada para Financeiro:
Tenho uma duvida sobre pagamento

Categoria não identificada:

Categoria: RH
Descrição: Quero falar com um atendente

Resultado:

Solicitacao encaminhada para Atendimento Geral:
Quero falar com um atendente

📚 Conceitos Aplicados

Durante o desenvolvimento, foram trabalhados os seguintes conceitos:

Encapsulamento: proteção dos atributos das classes.

Herança: reutilização de comportamentos por meio de classes derivadas.

Polimorfismo: implementação de diferentes comportamentos para os atendentes.

Abstração: definição de uma estrutura comum para os responsáveis pelo atendimento.

Design Patterns: aplicação prática do padrão Chain of Responsibility.

🔮 Melhorias Futuras

Implementação de interface gráfica.

Cadastro e identificação de chamados.

Histórico de solicitações.

Controle de status dos atendimentos.

Integração com banco de dados.

Implementação de testes automatizados com JUnit 5.

Criação de relatórios de atendimento.

👨‍💻 Autor

Gustavo Barreto

Estudante de Desenvolvimento de Sistemas, com interesse em programação Java, desenvolvimento de software e arquitetura de aplicações.

⭐ Projeto desenvolvido com fins educacionais e de aprimoramento de conhecimentos em Java e Design Patterns.

Se este projeto foi útil para seus estudos, considere deixar uma estrela no repositório!
