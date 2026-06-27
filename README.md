# Consultor Fiscal AI — Angular + Spring Boot + Claude 🇪🇸

A full-stack GenAI app: an **Angular** frontend asks Spanish-tax questions, a **Spring Boot (Java)** backend calls the **Claude API**, and the answer comes back in Dutch, Spanish or English.

Built to demonstrate an end-to-end **Angular + Java/Spring Boot + LLM** stack.

![App screenshot](screenshot.png)

## Architecture

```
Angular (localhost:4200)  ──POST /api/ask──►  Spring Boot (localhost:8080)  ──►  Anthropic API
        UI / form                               REST + ClaudeService                Claude
```

- **Frontend** — Angular standalone component, a question form with a language selector, calling the backend via `HttpClient`.
- **Backend** — Spring Boot REST API. `ClaudeService` calls the Anthropic Messages API with the JDK's built-in `HttpClient`; the API key stays server-side. CORS is opened only for the Angular dev server.
- **No key in the browser** — the frontend never sees the Anthropic key; it only talks to your backend.

## Tech stack

- **Angular** (TypeScript) · **Spring Boot 3 / Java 17+** · **Anthropic API**
- Maven build; Angular CLI dev server.

## Run it

See **[SETUP.md](SETUP.md)**. Two terminals:

```bash
# terminal 1 — backend
cd backend && ANTHROPIC_API_KEY=sk-ant-... ./mvnw spring-boot:run

# terminal 2 — frontend
cd frontend && ng serve
```

Open http://localhost:4200.

## Disclaimer

General guidance only, not binding tax advice.

## License

MIT
