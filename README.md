# 🎄 CHRISTMAS TERMINAL

Um projeto natalino desenvolvido em **Java**, que permite criar uma árvore de Natal personalizada diretamente no terminal.

O programa combina personalização, elementos aleatórios, cores e mensagens temáticas em uma experiência interativa.

## ✨ Funcionalidades

- Escolha da altura da árvore.
- Personalização do símbolo e da cor da estrela.
- Árvore decorada com enfeites aleatórios.
- Exibição de mensagens natalinas aleatórias.
- Opção para gerar novas mensagens.
- Efeito de digitação nos textos.
- Cores no terminal utilizando códigos ANSI.
- Validação das opções selecionadas pelo usuário.

## 🛠️ Tecnologias utilizadas

- Java
- Scanner
- Random
- ANSI Escape Codes
- Thread.sleep()

## ⚙️ Configuração do terminal

Para garantir a exibição correta de caracteres especiais, como estrelas e símbolos, configure a codificação UTF-8 no PowerShell:

```powershell
[Console]::OutputEncoding = [System.Text.UTF8Encoding]::new()
```

Execute esse comando ao abrir uma nova sessão do terminal.

## ▶️ Como executar

**1.** Clone este repositório:

```bash
git clone https://github.com/Ceci-Roque/projeto-natal-terminal-java.git
```

**2.** Entre na pasta do projeto:

```bash
cd projeto-natal-terminal-java
```

**3.** Compile o programa:

```bash
javac -encoding UTF-8 -d out src/Main.java
```

**4.** Execute:

```bash
java -cp out Main
```

## 🎅 Sobre o projeto

Este projeto foi desenvolvido como prática de programação em Java, explorando conceitos fundamentais da linguagem por meio de uma aplicação interativa e temática.

---

## 🎥 Demonstração

![Christmas Terminal](assets/christmas-terminal.gif)

**Feito com 🍫 e espírito natalino!**