# Maintenance service

## Tehničke specifikacije
- **Framework** Spring Boot 4.0.3
- **Jezik** Java 17
- **Baza** PostgreSQL
- **Port** 8082
- **Build tool** Maven

## Opis sistema
Ovaj mikroservis upravlja zaposlenima i njihovim radnim zadacima. Automatski generiše logove na osnovu izvršenja zadataka,
i pruža mogučnost izmene stanja u okviru pojedinačnog zadatka. Moguće je kreirati radnike i zadatke, brisati ih i menjati stanje.

## Baza podataka
Mikroservis koristi PostgreSQL bazu `maintenance_db`.
Šema baze i skripta za popunjavanje podacima se nalaze u `src/main/resources/`:
- `schema.sql` - kreira sve tabele
- `data.sql` - popunjava ih podacima

## Instrukcije za pokretanje
### Preduslovi
- Java 17+
- PostgreSQL pokrenut lokalno
- Kreirana baza `maintenance_db`

### Setup
1. Kreirati bazu:
```bash
psql -U your_username -d postgres
CREATE DATABASE maintenance_db; 
```

2. Unutar `src/main/resources/application.properties` dodati sopstvene kredencijale:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. Pokrenuti servis:
```bash
./mvnw spring-boot:run
```

4. Pokrenuti Swagger UI:
```
http://localhost:8082/swagger-ui/index.html
```

## API Endpointi
| Metoda | Endpoint                         | Opis                                               |
|--------|----------------------------------|----------------------------------------------------|
| POST   | /workers                         | Kreira novog radnika                               |
| GET    | /workers                         | Vraća sve radnike uz filter po specijalizaciji     |
| GET    | /workers/{id}                    | Vraća radnika po ID                                |
| DELETE | /workers/{id}                    | Briše radnika                                      |
| POST   | /workers/tasks                   | Kreira radni zadatak                               |
| GET    | /workers/tasks                   | Vraća sve radne zadatke                            |
| POST   | /work-orders                     | Kreira novi radni nalog                            |
| PATCH  | /work-orders/{id}/status         | Menja status radnog naloga                         |
| GET    | /work-orders                     | Filtrira radne naloge statusu, unitId ili workerId |
| GET    | /work-orders/units/{unitId}/logs | Vraća istoriju održavanja na određenom smeštaju    |
| GET    | /work-orders/{id}                | Vraća radni nalog po ID                            |
| GET    | /work-orders/{id}                | Briše radni nalog po ID                            |
| PUT    | /workers/{id}                    | Updatuje postojećeg radnika                        |
| GET    | /tasks/{id}                      | Vraća task po ID                                   |
| PUT    | /tasks/{id}                      | Updatuje izabrani task                             |
| DELETE | /tasks/{id}                      | Briše task                                         |


