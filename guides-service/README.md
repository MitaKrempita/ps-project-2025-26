Port: 8081
Swagger: http://localhost:8081/swagger-ui.html
H2 Konzola: http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:adventuresdb

Mikroservis za upravljanje avanturama, razlicitim kategorijama koje postoje, ocenama za avanture, opremom koja je potrebna za avanturu i organizacijom vremena za avanture.

Servis koristi Spring Boot 4.0.3 i Javu 21.

Za bazu koristi H2 bazu.

Poslovna logika obuhvata:
- Upravljanje avanturama (naslov, opis, tezina, cena).
- Kategorije avantura.
- Definisanje neophodne i opcione opreme za svaku avanturu.
- Upravljanje ocenama avantura.
- Upravljanje terminima i praćenje popunjenosti.
- Specijalna logika: Servis izracunava procenat popunjenosti avanture na osnovu zbira trenutnih prijava i maksimalnog kapaciteta svih termina.

Endpointovi:

- GET    | /api/adventures                   | Prikaz svih dostupnih avantura.
- POST   | /api/adventures                   | Kreiranje nove avanture.
- GET    | /api/adventures/{id}              | Detaljan prikaz jedne avanture po ID-ju.
- PUT    | /api/adventures/{id}              | Izmena podataka postojeće avanture.
- DELETE | /api/adventures/{id}              | Brisanje avanture iz sistema.
- GET    | /api/adventures/searchByDiffiulty | Filtriranje avantura po tezini (EASY, MEDIUM, HARD).
- GET    | /api/adventures/{id}/occupancy    | Procenat popunjenosti avanture.

