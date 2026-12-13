# Algoritmos de Exclusão Mútua

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Status](https://img.shields.io/badge/Status-Concluído-2EA44F?style=flat-square)
![Licença](https://img.shields.io/badge/Finalidade-Acadêmica-555555?style=flat-square)

## Sobre o projeto

Projeto acadêmico desenvolvido para a disciplina de **Sistemas Operacionais**, do curso de Tecnologia em Banco de Dados da FATEC São José dos Campos — Prof. Jessen Vidal.

O projeto consiste na implementação de algoritmos clássicos de exclusão mútua em Java, seguindo os pseudocódigos apresentados no livro *Arquitetura de Sistemas Operacionais*, de Machado e Maia.

O objetivo é compreender a sincronização de processos concorrentes, analisando o funcionamento, as características e as limitações de cada algoritmo.

## Algoritmos implementados

| Algoritmo | Característica | Limitação |
|---|---|---|
| Algoritmo 1 | Controle por variável de vez | Alternância obrigatória |
| Algoritmo 2 | Controle por variáveis booleanas | Condição de corrida |
| Algoritmo 3 | Sinalização prévia de intenção | Possibilidade de deadlock |
| Algoritmo 4 | Recuo e espera aleatória | Possibilidade de livelock |
| Peterson | Controle de intenção e prioridade | Espera ocupada |

As implementações foram desenvolvidas de forma progressiva, permitindo compreender como cada algoritmo busca solucionar as limitações dos anteriores.

## Tecnologias e recursos utilizados

- Java;
- Threads;
- Variáveis compartilhadas;
- Modificadores `static` e `volatile`.

## Conceitos abordados

- Concorrência e sincronização de processos;
- Exclusão mútua;
- Região crítica;
- Condição de corrida;
- Espera ocupada (*busy waiting*);
- Deadlock e livelock.

## Execução

Cada algoritmo possui seu próprio método `main`, permitindo sua execução individual.

Para executar o projeto:

1. Clone o repositório.
2. Abra o projeto em uma IDE com suporte a Java.
3. Selecione a classe correspondente ao algoritmo.
4. Execute e acompanhe as mensagens no console.

A saída do console permite observar o comportamento dos processos concorrentes, embora não constitua uma comprovação formal da exclusão mútua.

## Referência

MACHADO, Francis Berenger; MAIA, Luiz Paulo. **Arquitetura de Sistemas Operacionais.** 4ª edição.

- Capítulo 7 — Sincronização e Comunicação entre Processos.
- Seção 7.5.2 — Soluções de Software.

---

Desenvolvido por **José Wesley** | Tecnologia em Banco de Dados — FATEC São José dos Campos.
