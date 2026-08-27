# POO_faculd_ETEP-3
# Engine de Cálculo Matemático - Behavioral Strategy Pattern

[![Java Version](https://img.shields.io/badge/Java-17%2B-orange.svg)](https://www.oracle.com/java/)
[![Pattern](https://img.shields.io/badge/Pattern-Strategy-brightgreen.svg)]()
[![Status](https://img.shields.io/badge/Status-Production%20Ready-green.svg)]()

## 📌 Visão Geral do Repositório

Módulo de processamento numérico construído utilizando o padrão de projeto comportamental **Strategy**. A arquitetura desacopla a execução das operações aritméticas de seu chamador, permitindo a troca dinâmica de algoritmos em tempo de execução sem alterar a classe consumidora.

---

## 🎯 Arquitetura da Solução

- **Interface (`OperacaoStrategy`):** Contrato padronizado para a execução do cálculo.
- **Estratégias Concretas (`Soma`, `Subtracao`, `Multiplicacao`, `Divisao`):** Implementações dos algoritmos matemáticos específicos.
- **Contexto (`CalculadoraContext`):** Mantém a referência para o objeto `Strategy` atual e delega a execução do algoritmo.

---

## ⚙️ Compilação e Execução

Para compilar todo o pacote e a classe de teste no terminal:

```bash
# Compilar todas as classes do pacote e a Principal
javac operacoes/*.java Principal.java

# Executar a aplicação
java Principal
