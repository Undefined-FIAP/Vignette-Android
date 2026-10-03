# Vignette

Aplicativo Android desenvolvido como projeto inicial de faculdade, com foco na interface e na navegação de uma experiência de descoberta de vinhos.

O app apresenta telas de Login e Registro, Home, Comunidade, detalhe de um vinho e rastreamento de pedido. É um protótipo de telas em Compose, inspirado no Figma e nos conteúdos e imagens mock da aplicação web.

## Tecnologias

- Kotlin
- Jetpack Compose e Material 3
- Navigation Compose

## Fluxo do app

O aplicativo inicia no Login. **Entrar** abre a Home; **Criar conta** leva ao Registro. Na Home, os cartões levam ao detalhe de exemplo. A barra inferior abre Início, Comunidade e Adega. O botão flutuante abre Pedidos em tela cheia, com um controle para voltar. No topo das outras telas, a bolsa representa o carrinho e o ícone de perfil oferece a opção de sair para o Login.

```mermaid
flowchart LR
    Login -->|Entrar|Home
    Login -->|Criar conta|Registro
    Registro -->|Criar conta ou Já tenho uma conta|Login
    Home -->|Barra inferior|Comunidade
    Home -->|Cartão ou barra inferior|Adega
    Home -->|Botão flutuante|Pedidos
```

## Capturas de tela

| Login | Registro |
| --- | --- |
| <img src="screenshots/screenshot_login.png" alt="Tela de Login" width="260"> | <img src="screenshots/screenshot_register.png" alt="Tela de Registro" width="260"> |

| Início | Comunidade |
| --- | --- |
| <img src="screenshots/screenshot_home.png" alt="Tela inicial com vinhos em destaque" width="260"> | <img src="screenshots/screenshot_community.png" alt="Tela da Comunidade" width="260"> |

| Adega | Pedidos |
| --- | --- |
| <img src="screenshots/screenshot_cellar.png" alt="Detalhe do vinho na Adega" width="260"> | <img src="screenshots/screenshot_order.png" alt="Rastreamento de pedido" width="260"> |

## Como executar

1. Abra o projeto no Android Studio.
2. Aguarde a sincronização do Gradle.
3. Selecione um emulador ou dispositivo com Android 9 (API 28) ou superior.
4. Execute o módulo `app`.

## Estado do projeto

Este é um protótipo de interface, sem autenticação, pedidos reais ou persistência de usuários. As ações de reserva, suporte, favoritos e carrinho ainda exibem mensagens de demonstração; o detalhe e o rastreamento mostram dados estáticos do Figma.
