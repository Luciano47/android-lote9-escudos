# Escudos Android — Lote 9 📱🛡️

Nono lote dos programas rodando no **Android Studio**, num app só.
Este lote protege **contas, código e dados** contra invasão.
Com ele são **90 programas** nos lotes Android.

Este lote usa `applicationId` próprio (`com.luciano.escudos9`), então
instala **sem substituir** os lotes anteriores no mesmo aparelho.

## Como testar no seu Linux (passo a passo, sem pressa)

1. Abra o **Android Studio** que você já instalou.
2. **File > New > Project from Version Control**
3. Cole o link de um lote, por exemplo o lote 1:
   `https://github.com/Luciano47/android-lote1-escudos`
4. Clique **Clone** e **espere o Sync terminar** (barra embaixo da tela;
   na primeira vez demora, é normal).
5. Em cima, escolha o aparelho: **emulador** ou seu **celular**
   (celular precisa de depuração USB ligada).
6. Clique no **Run ▶** verde.
7. **Deu certo** quando abre a tela "Escudos Android - Lote 1" com a lista
   dos 10 programas e "Mosca Imune ativa".
8. **Deu erro?** Não apague nada: tire foto da aba **Build** (embaixo,
   texto vermelho) e mande aqui — a gente acha e conserta juntos.
   Um lote por vez: só passe pro próximo depois que um rodar.

## Programas neste lote (10 + Mosca)
1. Escudo Segredo no Git — token, chave privada ou senha no código: não commitar
2. Escudo Token — guardado no cofre e trocado em até 90 dias
3. Escudo Sessão — aparelho conhecido, sessão de até 24 horas; estranha encerra
4. Escudo Servidor Atualizado — falha crítica pede patch em 1 dia
5. Escudo Dependência — fonte oficial, versão fixada, sem falha conhecida
6. Escudo Log de Acesso — 5 falhas seguidas alerta; 10, bloqueia o IP
7. Escudo Ransomware — backup offline testado; extensão `.locked` é suspeita
8. Escudo Disco Criptografado — disco cifrado e chave guardada fora dele
9. Escudo Vazamento — campo sensível exposto (cpf, senha, cartão, token): risco
10. Contagem dos Lotes — 9 lotes × 10 = 90 programas

🪰 **Mosca Imune sempre ativa** — cabeça, corpo e asas com assinatura
SHA-256; ovo-armadilha eclode na hora e trava quem tentar infectar.

## Prova
`teste/Testar100.java` — **100/100** verificações (10 por programa),
rodadas em Java puro antes da publicação. O teste no Android Studio
é o Run no aparelho/emulador — se der erro, mande a foto da aba Build.

## Aberto para estudantes e universidades
Estudantes e universidades podem usar, estudar e melhorar este projeto.
Licença **MIT** — Copyright (c) 2026 Luciano Alves Bucci.
