Port: 8086
Swagger: http://localhost:8086/swagger-ui.html
H2 Konzola: http://localhost:8086/h2-console
JDBC URL: jdbc:h2:mem:guidesdb

Mikroservis za upravljanje vodicima, jezicima koje govore i sertifikate koje imaju.

Servis koristi Spring Boot 3.4.3 i Javu 21.

Za bazu koristi H2 bazu.

Poslovna logika obuhvata:
- Upravljanje profilima vodica (ime, prezime, biografija, ocena)
- Evidencija sertifikata po vodicu (naziv, izdavac, datum isticanja)
- Mapiranje vodiza sa jezicima koje govore (Many to Many)
- Specijalna logika: Kada se prikazuje sertifikat, servis automatski proverava "expiryDate" i postavlja flag "isExpired" na true ako je sertifikat istekao u odnosu na trenutni datum.

Endpointovi:

- GET    | /api/guides                     | Prikaz svih vodica sa njihovim jezicima i listom sertifikata.
- POST   | /api/guides                     | Registrovanje novog vodica u sistem.
- GET    | /api/guides/{id}                | Dobijanje detalja o odredjenom vodicu.
- PUT    | /api/guides/{id}                | Azuriranje podataka o vodicu.
- DELETE | /api/guides/{id}                | Uklanjanje vodica.
- GET    | /api/guides/top-rated           | Filtriranje vodica koji imaju ocenu vecu ili jednaku od zadate.
- GET    | /api/guides/{id}/certifications | Prikaz sertifikata vodica sa informacijom da li su istekli.
- GET    | /api/guides/{id}/verify         | Provera kompletnosti profila vodica.

