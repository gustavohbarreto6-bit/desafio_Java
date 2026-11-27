# SmartDesk – Sistema de Atendimento Inteligente

Sistema em **Java puro** que recebe solicitações e as encaminha ao setor responsável, usando o padrão de projeto **Chain of Responsibility**.

## Como funciona

Cada setor (Suporte, Financeiro, Comercial e Atendimento Geral) verifica se consegue atender à solicitação. Se não conseguir, passa para o próximo da cadeia. O Atendimento Geral recebe tudo o que não se encaixa nas outras categorias.

```
Suporte → Financeiro → Comercial → Geral
```

## Conceitos aplicados

- Encapsulamento (atributos privados em `Solicitacao`)
- Herança e abstração (`Atendente` é uma classe abstrata)
- Polimorfismo (cada setor implementa `podeAtender` e `processar`)
- Chain of Responsibility

## Estrutura

```
src/br/com/smartdesk/
├── Main.java
├── model/Solicitacao.java
└── atendimento/
    ├── Atendente.java
    ├── AtendenteSuporte.java
    ├── AtendenteFinanceiro.java
    ├── AtendenteComercial.java
    └── AtendenteGeral.java
```

## Como executar

Com o JDK instalado, na pasta do projeto:

```bash
mkdir out
javac -d out $(find src -name "*.java")
java -cp out br.com.smartdesk.Main
```

(No Windows PowerShell: `javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName`.)

Também funciona abrindo a pasta no IntelliJ IDEA, Eclipse ou VS Code e executando `Main.java`.

## Exemplos

| Entrada | Resultado |
|---|---|
| `SUPORTE` / Meu computador nao liga | Suporte Tecnico |
| `FINANCEIRO` / Duvida sobre pagamento | Financeiro |
| `RH` / Quero falar com um atendente | Atendimento Geral |

## Próximas melhorias

1. Identificadores nas solicitações
2. Histórico de atendimentos
3. Status dos chamados (aberto, em andamento, concluído)
4. Armazenamento em arquivos ou banco de dados
5. Testes com JUnit 5
6. Interface gráfica
