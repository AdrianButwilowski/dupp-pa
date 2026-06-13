# Scripts

## `start-backend.ps1`

Uruchamia lokalną aplikację Spring Boot z katalogu `backend-java`.

Skrypt:

- wyszukuje JDK 21,
- wyszukuje Maven z `PATH`, IntelliJ IDEA albo lokalnego cache `.m2`,
- ustawia lokalne połączenie z PostgreSQL pod `localhost:5433/chessarbiter`,
- czyta z `.env` wartości `AUTH_SECRET`, `ADMIN_EMAIL` i `ADMIN_PASSWORD`,
- uruchamia `mvn spring-boot:run`.

Uruchomienie z katalogu głównego projektu:

```powershell
powershell -NoProfile -ExecutionPolicy Bypass -File .\scripts\start-backend.ps1
```
