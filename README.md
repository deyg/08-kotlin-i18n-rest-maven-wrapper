# Kotlin i18n REST

REST API com **Kotlin 2.1.0**, **Language 2.0 - IntellJ 2024**, **Spring Boot 3.3.3**, **i18n (pt/en)** e **Maven Wrapper** incluído.
- Classe principal: `com.exemplo.demo.Application` (com `@JvmStatic`)
- Requer **Java 17**

## Rodar (Windows PowerShell/CMD)
```powershell
.\mvnw.cmd -v         # deve mostrar Java 17
.\mvnw.cmd clean test
.\mvnw.cmd spring-boot:run
```

## Rodar (Linux/macOS)
```bash
./mvnw -v             # deve mostrar Java 17
./mvnw clean test
./mvnw spring-boot:run
```

## Endpoints
- GET /api/saudacao
- GET /api/saudacao/{nome}
- POST /api/users   (validação i18n)
- GET /actuator/health

**Dica:** Se o wrapper precisar, ele baixa automaticamente o `maven-wrapper.jar` e a distribuição do Maven.
