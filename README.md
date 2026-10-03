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
    Home --> Comunidade
    Home --> Detalhe
    Home --> Rastreamento
```

### Login e Registro

Formulários com campos de email e senha, opção de mostrar a senha e campo de nome no Registro.

| Login | Registro |
| --- | --- |
| <img src="screenshots/login_screenshot.png" alt="Tela de Login" width="260"> | <img src="screenshots/register_screenshot.png" alt="Tela de Registro" width="260"> |

### Home

A Home reúne os vinhos em destaque e uma seção com sugestões de harmonização. Os cartões podem ser explorados deslizando horizontalmente; para acessar mais conteúdo, basta rolar a tela.

| Vinhos em destaque | Harmonizações |
| --- | --- |
| <img src="screenshots/home_1_screenshot.png" alt="Home com os vinhos em destaque" width="260"> | <img src="screenshots/home_2_screenshot.png" alt="Home com as sugestões de harmonização" width="260"> |

## Como executar

1. Abra o projeto no Android Studio.
2. Aguarde a sincronização do Gradle.
3. Selecione um emulador ou dispositivo com Android 9 (API 28) ou superior.
4. Execute o módulo `app`.

## Estado do projeto

Este é um protótipo de interface, sem autenticação, pedidos reais ou persistência de usuários. As ações de reserva, suporte, favoritos e carrinho ainda exibem mensagens de demonstração; o detalhe e o rastreamento mostram dados estáticos do Figma.
