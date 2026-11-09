# ScreenMatch

Aplicação web para consultar séries e seus episódios. O back-end é uma API REST em **Spring Boot** que guarda os dados em **PostgreSQL**, e o front-end é uma interface em HTML, CSS e JavaScript puro que consome essa API.

Os dados das séries vêm da API do **OMDb** e as sinopses são traduzidas para português com o **MyMemory**. O projeto foi desenvolvido durante a formação Java da Alura.

## Funcionalidades

- Listagem de todas as séries cadastradas
- Top 5 séries mais bem avaliadas
- Lançamentos: séries com os episódios mais recentes
- Filtro de séries por categoria
- Página de detalhes com pôster, avaliação, sinopse e elenco
- Consulta de episódios por temporada ou de todas as temporadas

## Tecnologias

**Back-end**
- Java 25
- Spring Boot 4.1.0 (Web MVC e Data JPA)
- PostgreSQL e Hibernate
- Maven
- API do OMDb (dados das séries) e API do MyMemory (tradução)

**Front-end**
- HTML5, CSS3 e JavaScript (ES Modules)
- Fetch API para consumir o back-end

## Estrutura do projeto

```
ScreenMatch
├── Front-end
│   ├── css/            # Estilos da home e da página de detalhes
│   ├── img/            # Logo
│   ├── scripts/        # getDados.js, index.js e series.js
│   ├── index.html      # Página inicial
│   └── detalhes.html   # Página de detalhes da série
└── ScreenMatch         # Back-end (Spring Boot)
    └── src/main/java/br/com/modelos/ScreenMatch
        ├── config      # Configuração de CORS
        ├── controller  # Endpoints REST (SerieControler)
        ├── models      # Categoria, DTOs e entidades (Serie e Episodio)
        ├── repository  # Repositórios Spring Data JPA
        ├── service     # Consumo de APIs, conversão de JSON e regras de busca
        └── principal   # Versão antiga de console
```

## Endpoints da API

Base URL: `http://localhost:8080`

| Método | Rota                                | Descrição                                      |
|--------|---------------------
