# Setup & run

This project has two parts — a Java backend and an Angular frontend — so there's
a bit more to install than the other projects. One-time setup, then it's two
commands to run.

## 1. Install the tools (macOS, via Homebrew)

```bash
brew install openjdk@21 maven        # Java + Maven (backend)
npm install -g @angular/cli          # Angular CLI (frontend)
```

After installing openjdk, Homebrew prints a line to make `java` available — follow it
(usually a `sudo ln -sfn ...` command or adding to PATH). Verify:

```bash
java -version      # should print 21
mvn -version       # should print Maven + the JDK
ng version         # should print Angular CLI
node -v            # already have this (18+)
```

## 2. Get an Anthropic API key
From https://console.anthropic.com → API keys. Billed per use, separate from Claude Pro.

## 3. Run the backend (terminal 1)
```bash
cd backend
ANTHROPIC_API_KEY=sk-ant-your-key ./mvnw spring-boot:run
```
Wait for "Started TaxAssistantApplication". Test it:
```bash
curl http://localhost:8080/api/health      # -> {"status":"ok"}
```

## 4. Run the frontend (terminal 2)
```bash
cd frontend
ng serve
```
Open http://localhost:4200, type a question, and ask.

## Test checklist
- [ ] `/api/health` returns ok.
- [ ] Asking a question returns a Claude answer in the chosen language.
- [ ] With no key set, the backend starts and the UI shows a clean "AI no configurada" message.

## Troubleshooting
- **CORS error in browser** → backend not running, or origin isn't `localhost:4200` (see `WebConfig.java`).
- **"no provider for HttpClient"** → add `provideHttpClient()` in `app.config.ts` (see APP_CONFIG_NOTE).
- **401 from Anthropic** → key not set in the terminal that runs the backend.
