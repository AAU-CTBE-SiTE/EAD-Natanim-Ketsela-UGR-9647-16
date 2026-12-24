# Lab 12 — Spring AI

## 1. Ollama (independent of Spring)
- Model: `llama3.2:latest`
- Server: `http://localhost:11434`
- Verified with `ollama list`, `GET /api/tags`, `POST /api/generate`.

## 2. Spring Boot + Spring AI Ollama starter
- Spring Boot 4.2.1, Spring AI 2.1.1 (BOM imported via `spring-ai-bom`).
- Dependency: `spring-ai-starter-model-ollama`.
- Config in `application.properties`:
    - `spring.ai.ollama.base-url=http://localhost:11434`
    - `spring.ai.ollama.chat.model=llama3.2:latest`

## 3. Core concepts

### ChatModel
Spring AI's provider-agnostic chat interface. Extends `Model<Prompt, ChatResponse>`
and `StreamingChatModel`. Declares:
- `call(Prompt)` → `ChatResponse`
- `stream(Prompt)` → `Flux<ChatResponse>`

Purpose: keep application code decoupled from the AI provider, so switching
between Ollama, OpenAI, etc. does not change calling code.

### OllamaChatModel
The `ChatModel` implementation for Ollama. Internally holds `OllamaApi`,
`OllamaChatOptions`, and a `ToolCallingManager`; sends HTTP requests to
Ollama's `/api/chat` and parses responses. Created automatically by Spring Boot
autoconfiguration — never instantiated manually.

### ChatClient
A fluent API wrapper around `ChatModel`:
```java
chatClient.prompt().user("...").call().content();