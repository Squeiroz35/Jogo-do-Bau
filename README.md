# 🗝️ Jogo da Chave - O Baú Secreto 🏺

Um jogo de adivinhação desenvolvido em **Java**, utilizando o padrão de projeto **Proxy** e arquitetura **MVC**.

---

## 🧠 Sobre o jogo

O jogador possui uma **chave mágica** que abre apenas **um** dos **100 baús** numerados de 1 a 100.

A cada tentativa de abrir um baú, o jogo informa se o baú correto tem número:

* 🔼 Maior
* 🔽 Menor

Quando o jogador acerta:

* 🔓 O baú é aberto e revela seu tesouro
* 🏆 O resultado entra no ranking
* 📊 O TOP 5 é exibido

---

## 🧩 Tecnologias e conceitos

* ☕ Java
* 🧠 Programação Orientada a Objetos (POO)
* 🛡️ Padrão de Projeto Proxy
* 🏗️ Arquitetura MVC

---

## 📦 Estrutura do projeto

```
src/
│
├── model/        → Regras do jogo e entidades (Bau, BauReal, BauProxy, Jogador)
├── service/      → Lógica de ranking
├── view/         → Interface com o usuário (console)
├── controller/   → Controle do fluxo do jogo
└── main/         → Classe principal
```

---

## 🚀 Como executar no Eclipse

1. Abra o Eclipse
2. Clique em **File > Import**
3. Selecione:

   ```
   Existing Projects into Workspace
   ```
4. Escolha a pasta do projeto `BauDaChave`
5. Clique em **Finish**

---

## ▶️ Executar o jogo

1. Vá até:

```
main/Main.java
```

2. Clique com o botão direito
3. Selecione:

```
Run As > Java Application
```

---

## 🎮 Funcionalidades

* 👤 Nome do jogador
* 🔢 Baú aleatório (1 a 100)
* 📢 Dicas (número maior ou menor)
* 🔓 Animação textual do baú sendo aberto
* 🏆 Ranking com TOP 5
* 🔁 Jogar novamente
* 🔄 Trocar jogador

---

## 🧠 Padrão Proxy no projeto

O Proxy (`BauProxy`) controla o acesso ao `BauReal`, permitindo:

* Contar tentativas
* Validar a entrada do jogador (1 a 100)
* Proteger o número do baú secreto

---

## 📸 Exemplo do jogo

```
╔══════════════════════════════════════════╗
║   🗝️  BEM-VINDO AO JOGO DA CHAVE!  🗝️    ║
╚══════════════════════════════════════════╝

  Você possui uma chave mágica que abre
  apenas UM dos 100 baús numerados (1-100).
  Descubra qual baú ela abre!

👤 Digite seu nome: Maria

🗝️  Maria, os 100 baús estão à sua frente...
    Qual deles a sua chave mágica abre?

🗝️  Tente abrir o baú número: 50
🔼 A chave não abre... O baú certo tem número MAIOR!

🗝️  Tente abrir o baú número: 75
🔽 A chave não abre... O baú certo tem número MENOR!

🗝️  Tente abrir o baú número: 63
╔══════════════════════════════════════════╗
║         🔓 O BAÚ FOI ABERTO! 🔓          ║
╚══════════════════════════════════════════╝

🎉 Parabéns, Maria!
✨ Você encontrou o baú certo em 3 tentativa(s)!

🏆 TOP 5 RANKING:
🥇 Maria                → 3 tentativa(s)
```

---

## 💡 Melhorias futuras

* 💾 Salvar ranking em arquivo
* 🖥️ Interface gráfica (JavaFX/Swing)
* 🎵 Sons no jogo
* 🌐 Versão web

---

## 👨‍💻 Autor

Desenvolvido por **devlucasfernandes02**

---

## ⭐ Contribuição

Sinta-se à vontade para contribuir com melhorias!

---
