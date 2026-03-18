# Accomodation service

## Tehničke specifikacije
- **Framework** Spring Boot 4.0.3
- **Jezik** Java 17
- **Baza** PostgreSQL
- **Port** 8081
- **Build tool** Maven

## Opis sistema
Ovaj mikroservis upravlja jedinicama smeštaja u okviru aplikacije za ekološki turizam. Sadrži:
- CRUD operacije za jedinice smeštaja, njihove sadržaje i adrese.
- Različite cenovnike koje je moguće podešavati sa multiplierima i u odnosu na datum.
- Kalendar koji prati zauzete datume i datume kada iz drugih razloga nije moguće rezervisati.
- Kalkulacije cene u odnosu na željene sadržaje, vreme u godini i standardnu cenu.

## Baza podataka
Mikroservis koristi PostgreSQL bazu `accommodation_db`.
Šema baze i skripta za popunjavanje podacima se nalaze u `src/main/resources/`:
- `schema.sql` - kreira sve tabele
- `data.sql` - popunjava ih podacima

## Instrukcije za pokretanje
### Preduslovi
- Java 17+
- PostgreSQL pokrenut lokalno
- Kreirana baza `accommodation_db`

### Setup
1. Kreirati bazu:
```bash
psql -U your_username -d postgres
CREATE DATABASE accommodation_db; 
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
http://localhost:8081/swagger-ui/index.html
```

## API Endpointi
| Metoda | Endpoint                         | Opis                                             |
|--------|----------------------------------|--------------------------------------------------|
| POST   | /units/addresses                 | Dodaje novu adresu                               |
| POST   | /units                           | Dodaje novu smeštajnu jedinicu                   |
| GET    | /units                           | Vraća sve smeštaje, uz filter po gradu ili vrsti |
| GET    | /units/{id}                      | Vraća smeštaj po ID                              |
| DELETE | /units/{id}                      | Briše smeštaj po ID                              |
| POST   | /units/{id}/availability         | Blokira datume za smeštaj                        |
| GET    | /units/{id}/availability         | Proverava dostupnost smeštaja za datume          |
| GET    | /units/{id}/price                | Računa cenu rezervacije po datumu                |
| POST   | /facilities                      | Dodaje novi sadržaj                              |
| GET    | /facilities                      | Vraća sve sadržaje                               |
| POST   | /facilities/price-tiers          | Dodaje cenovnik za smeštaj                       |
| GET    | /facilities/price-tiers/{unitId} | Vraća sve cenovnike za smeštaj                   |
| POST   | /addresses                       | Dodaje novu adresu                               |
| PUT    | /addresses/{id}                  | Updatuje postojeću adresu                        |
| DELETE | /addresses/{id}                  | Briše postojeću adresu                           |
| DELETE | /price-tiers/{id}                | Briše postojeći cenovnik                         |


