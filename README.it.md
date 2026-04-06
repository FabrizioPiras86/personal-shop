# personal-expense-tracker

> Disponibile anche in [inglese](README.md)

Un piccolo gestionale per il tracciamento delle spese personali. Il backend è in Spring Boot, il frontend in Angular. I dati vengono gestiti interamente in memoria: nessun database, nessuna configurazione esterna.

## Stack

- **Backend**: Java 17, Spring Boot 3.2, Maven
- **Frontend**: Angular 17, Bootstrap 5, Chart.js

## Funzionalità

- Aggiunta, modifica ed eliminazione delle spese
- Categorie personalizzabili con colore
- Filtri per anno, mese e categoria
- Totali mensili e ripartizione per categoria
- Dashboard con riepilogo del mese corrente e grafico a barre

## Struttura del repository

```
personal-expense-tracker/
├── backend/          Applicazione Spring Boot
└── frontend/         Applicazione Angular
```

## Avvio

### Backend

Richiede Java 17 e Maven.

```bash
cd backend
mvn spring-boot:run
```

L'API parte su `http://localhost:8080`. Al primo avvio vengono caricati automaticamente dei dati di esempio.

### Frontend

Richiede Node.js 18+ e Angular CLI.

```bash
cd frontend
npm install
npm start
```

L'app si apre su `http://localhost:4200`.

## Persistenza

Tutti i dati risiedono in memoria. Riavviando il backend si riparte dai dati iniziali. Non c'è nessun database, nessun file di storage, nessuna dipendenza esterna oltre alla JVM.

## Principali endpoint

| Metodo | Path | Descrizione |
|--------|------|-------------|
| GET | /api/categories | Lista categorie |
| POST | /api/categories | Crea categoria |
| PUT | /api/categories/{id} | Modifica categoria |
| DELETE | /api/categories/{id} | Elimina categoria |
| GET | /api/expenses | Lista spese (filtrabile) |
| POST | /api/expenses | Crea spesa |
| PUT | /api/expenses/{id} | Modifica spesa |
| DELETE | /api/expenses/{id} | Elimina spesa |
| GET | /api/expenses/summary/monthly | Totale mensile |
| GET | /api/expenses/summary/by-category | Totale per categoria |
| GET | /api/dashboard | Riepilogo dashboard |

Parametri query per `GET /api/expenses`: `year`, `month`, `categoryId`, `startDate`, `endDate`.

## Dashboard

La dashboard mostra il totale del mese corrente, il numero di spese registrate, la categoria con la spesa più alta e il totale complessivo. Il grafico a barre visualizza la distribuzione delle spese per categoria nel mese selezionato.

## Possibili miglioramenti

- Persistenza su database (PostgreSQL o SQLite)
- Export in CSV
- Grafico trend su più mesi
- Budget per categoria
- Supporto PWA per uso mobile
