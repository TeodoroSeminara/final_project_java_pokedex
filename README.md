# Pokedex

Pokedex è un progetto full-stack sviluppato in Java con Spring Boot e React, pensato per gestire una collezione di Pokémon con relative tipologie, visualizzazione dettagliata, operazioni CRUD e API REST.

Il progetto nasce come esercizio pratico per mettere in campo competenze su backend, frontend, database relazionali e gestione delle relazioni tra entità.

## Tecnologie utilizzate

### Backend
- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Spring Security
- Thymeleaf
- Hibernate
- MySQL

### Frontend
- React
- JavaScript
- HTML
- CSS
- Bootstrap

### Strumenti
- Git
- GitHub
- Postman
- MySQL Workbench
- Maven

## Funzionalità implementate

### Gestione Pokémon
- Visualizzazione della lista completa dei Pokémon.
- Visualizzazione della scheda dettaglio di un Pokémon.
- Creazione di nuovi Pokémon.
- Modifica dei dati di un Pokémon.
- Eliminazione di un Pokémon.

### Gestione Tipi
- Creazione e visualizzazione dei tipi dei Pokémon.
- Associazione di uno o più tipi a ciascun Pokémon.
- Gestione della relazione many-to-many tra Pokémon e Tipi.

### Interfaccia web
- Pagina index con elenco dei Pokémon.
- Pagine di creazione e modifica con form dinamici.
- Visualizzazione dei messaggi di errore e validazione.
- Template realizzati con Thymeleaf.

### API REST
- Endpoint REST per recuperare tutti i Pokémon.
- Endpoint REST per recuperare un Pokémon tramite id.
- Gestione degli errori con eccezione personalizzata e risposta `404 Not Found`.

## Struttura del progetto

Il progetto è organizzato in più livelli:

- `controller`: gestisce le richieste HTTP e la logica di presentazione.
- `service`: contiene la logica applicativa.
- `repository`: si occupa dell’accesso ai dati.
- `model`: contiene le entity JPA.
- `exception`: contiene le eccezioni personalizzate.

## Architettura

Il progetto segue un’architettura a strati:

1. **Controller** riceve la richiesta.
2. **Service** elabora la logica applicativa.
3. **Repository** interagisce con il database.
4. **Entity** rappresentano i dati persistenti.

Questo approccio mantiene il codice più ordinato, scalabile e facile da mantenere.

## Relazione tra entità

Il progetto utilizza una relazione **many-to-many** tra `Pokemon` e `Type`.

- Un Pokémon può avere uno o più tipi.
- Un tipo può appartenere a più Pokémon.

La relazione è gestita tramite JPA e la tabella ponte viene generata automaticamente.

## Gestione degli errori

Per gestire i casi in cui un Pokémon non viene trovato, è stata creata una eccezione personalizzata:

- `PokemonNotFoundException`

Questa eccezione permette di restituire uno status HTTP `404 Not Found` quando un id richiesto non esiste.

## Sicurezza

Nel progetto è stata configurata Spring Security per la protezione degli endpoint.

## Obiettivi del progetto

Questo progetto è stato sviluppato con l’obiettivo di:
- consolidare l’uso di Spring Boot;
- lavorare con entity relazionate;
- costruire sia pagine server-side con Thymeleaf che API REST;
- integrare React nel frontend;
- gestire validazione, errori e sicurezza;
- simulare una piccola applicazione reale in stile gestionale.

## Cosa ho imparato

Durante lo sviluppo del progetto ho approfondito:
- la creazione di CRUD complete in Spring;
- l’uso di JPA e Hibernate;
- la gestione delle relazioni tra entity;
- l’integrazione tra frontend e backend;
- l’uso di Thymeleaf per il rendering lato server;
- la costruzione di API REST;
- la gestione delle eccezioni personalizzate;
- l’utilizzo di Spring Security.

## Autore
Progetto realizzato da Teodoro Seminara.

Progetto realizzato da Teodoro Seminara.
