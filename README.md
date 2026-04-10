# 🎯 Jogo da Forca em Java

## 📌 Descrição

Este projeto é uma implementação simples do clássico jogo da forca, desenvolvido em Java para rodar no terminal.
O jogador deve adivinhar uma palavra secreta letra por letra antes que suas tentativas acabem.

---

## 🎮 Como funciona

* O sistema define uma palavra secreta
* O jogador tenta adivinhar digitando uma letra por vez
* A cada erro, perde uma tentativa
* O jogo termina quando:

  * ✔️ O jogador descobre a palavra
  * ❌ As tentativas acabam

---

## ⚙️ Funcionalidades

### 🔤 Palavra oculta

* A palavra é exibida com `_` no lugar das letras
* Exemplo:

```text
_ _ _ _
```

---

### ✏️ Entrada do jogador

* O jogador digita uma letra por rodada

---

### ✅ Verificação de acertos

* Se a letra existir:

  * Ela aparece na posição correta
* Se não existir:

  * O jogador perde uma tentativa

---

### 🔄 Atualização em tempo real

* O progresso da palavra é atualizado a cada rodada

---

### 🏆 Condição de vitória

* O jogador vence ao descobrir todas as letras

---

### 💀 Condição de derrota

* O jogador perde ao ficar sem tentativas

---

## 🧠 Lógica utilizada

* Uso de `String` para armazenar a palavra secreta
* Uso de `char[]` para representar o progresso do jogador
* Estrutura de repetição (`while`) para manter o jogo ativo
* Laços `for` para verificar letras
* Condicionais (`if/else`) para controle de fluxo

---

## 🛠️ Tecnologias utilizadas

* Java
* Scanner (entrada de dados)

---

## ▶️ Como executar

1. Compile o arquivo:

```bash
javac App.java
```

2. Execute o programa:

```bash
java App
```

---


## 👨‍💻 Autor

Projeto desenvolvido para prática de lógica de programação e Java.
