# AskYourFile

Proof-of-concept Spring Boot application that uses Spring AI with a local Ollama model to answer questions about database table descriptions stored in text files.

## Running

1. Install [Ollama](https://ollama.com/) and pull a model (e.g. `ollama pull llama2`).
2. Start Ollama service locally so it's available at `http://localhost:11434`.
3. Place your table description files under `src/main/resources/data`.
4. Build and run:

```bash
./gradlew bootRun
```

Then send a POST request:

```bash
curl -X POST localhost:8080/ask -d 'Сколько записей в таблице LOGOPF?'
```

The application will load all description files and ask the local model to generate an answer or SQL query.
