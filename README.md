# Vignette

Aplicativo Android desenvolvido como projeto inicial de faculdade, com foco na interface e na navegação de uma experiência de descoberta de vinhos.

O app apresenta telas de Login e Registro, uma seleção de rótulos e sugestões de harmonização, com uma identidade visual em tons de vinho e creme.

## Tecnologias

- Kotlin
- Jetpack Compose e Material 3
- Navigation Compose

## Fluxo do app

O aplicativo inicia no Login. O botão **Entrar** abre a Home, enquanto **Criar conta** leva ao Registro. No Registro, **Criar conta** e **Já tenho uma conta** retornam ao Login.

```mermaid
flowchart LR
    Login -->|Entrar|Home
    Login -->|Criar conta|Registro
    Registro -->|Criar conta ou Já tenho uma conta|Login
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

Este é um protótipo de interface. Login e Registro demonstram a navegação, sem autenticação ou persistência de usuários. Busca, favoritos, carrinho, sommelier e os demais itens da barra inferior exibem mensagens de funcionalidades futuras.
