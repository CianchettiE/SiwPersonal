# 🏋️ GymManager - Sistema di Gestione Palestra

![Java](https://img.shields.io/badge/Java-21-orange) ![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.1-green) ![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-blue)

Sistema web completo per la gestione di una palestra, sviluppato con Spring Boot e architettura MVC. Supporta gestione membri, corsi, schede di allenamento e autenticazione OAuth2 con Google.

## 📋 Indice

- [Caratteristiche](#-caratteristiche)
- [Tecnologie Utilizzate](#-tecnologie-utilizzate)
- [Architettura](#-architettura)
- [Prerequisiti](#-prerequisiti)
- [Installazione](#-installazione)
- [Configurazione](#-configurazione)
- [Utilizzo](#-utilizzo)
- [Struttura del Progetto](#-struttura-del-progetto)
- [Demo](#-demo)

## ✨ Caratteristiche

### Area Pubblica
- 🏠 **Home Page** moderna con presentazione della palestra
- 📚 **Catalogo Corsi** con filtro per livello di difficoltà
- 👤 **Registrazione e Login** con supporto OAuth2 Google
- 🔒 **Autenticazione sicura** con Spring Security

### Area Membro
- 📊 **Dashboard** personalizzata con panoramica abbonamento
- 🎯 **I Miei Corsi** - visualizzazione e gestione iscrizioni
- 💪 **Schede di Allenamento** personalizzate dall'admin
- 🔐 **Cambio Password** e gestione profilo
- 🔗 **Collegamento Account Google** per login veloce

### Area Amministratore
- 👥 **Gestione Membri** - creazione, modifica, attivazione/disattivazione
- 📝 **Gestione Corsi** - CRUD completo dei corsi offerti
- 🏋️ **Schede Allenamento** - creazione ed assegnazione schede personalizzate
- 📈 **Dashboard Admin** con statistiche

## 🛠 Tecnologie Utilizzate

### Backend
- **Java 21** - Linguaggio di programmazione
- **Spring Boot 3.2.1** - Framework applicativo
  - Spring MVC - Controller e routing
  - Spring Data JPA - Persistenza dati
  - Spring Security - Autenticazione e autorizzazione
  - OAuth2 Client - Login con Google
- **PostgreSQL 16** - Database relazionale
- **Hibernate** - ORM (Object-Relational Mapping)
- **Maven** - Build automation e dependency management

### Frontend
- **Thymeleaf** - Template engine server-side
- **Bootstrap 5** - Framework CSS responsive
- **HTML5/CSS3** - Markup e styling
- **JavaScript** - Interattività client-side

## 🏗 Architettura

Il progetto segue l'architettura **MVC (Model-View-Controller)** a 3 livelli:

```
┌─────────────────────────────────────────────────────────┐
│                     PRESENTATION LAYER                   │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐    │
│  │ Controllers │  │  Templates  │  │  Static CSS │    │
│  │   (Java)    │  │ (Thymeleaf) │  │     (CSS)   │    │
│  └─────────────┘  └─────────────┘  └─────────────┘    │
└───────────────────────┬─────────────────────────────────┘
                        │
┌───────────────────────┴─────────────────────────────────┐
│                    BUSINESS LOGIC LAYER                  │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐    │
│  │  Services   │  │   Config    │  │  Security   │    │
│  │   (Java)    │  │   (Java)    │  │   (Java)    │    │
│  └─────────────┘  └─────────────┘  └─────────────┘    │
└───────────────────────┬─────────────────────────────────┘
                        │
┌───────────────────────┴─────────────────────────────────┐
│                   DATA ACCESS LAYER                      │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐    │
│  │Repositories │  │   Entities  │  │  PostgreSQL │    │
│  │ (Spring JPA)│  │    (JPA)    │  │  Database   │    │
│  └─────────────┘  └─────────────┘  └─────────────┘    │
└─────────────────────────────────────────────────────────┘
```

### Pattern e Principi
- **Repository Pattern** - Astrazione accesso dati
- **Service Layer** - Logica di business separata
- **DTO Pattern** - Separazione tra entità e dati trasferiti
- **Dependency Injection** - IoC container Spring
- **Separation of Concerns** - Ogni layer ha responsabilità ben definite

## 📦 Prerequisiti

- **Java JDK 21** o superiore
- **PostgreSQL 16** o superiore
- **Maven 3.9+** (incluso wrapper)
- **Git** (per clonare il repository)

## 🚀 Installazione

### 1. Clona il Repository

```bash
git clone https://github.com/tuousername/gymmanager.git
cd gymmanager
```

### 2. Configura il Database

Crea un database PostgreSQL:

```sql
CREATE DATABASE palestra_db;
```

### 3. Configura le Variabili d'Ambiente

### 3. Configura le Variabili d'Ambiente

Il progetto supporta un file `.env` nella root per una configurazione semplice.
Crea un file chiamato `.env` nella cartella principale del progetto e inserisci:

```properties
# Database
DB_USERNAME=postgres
DB_PASSWORD=tua_password

# OAuth2 Google (opzionale)
GOOGLE_CLIENT_ID=tuo_client_id
GOOGLE_CLIENT_SECRET=tuo_client_secret
```

### 4. Avvia l'Applicazione

```bash
# Windows
./mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

L'applicazione sarà disponibile su: **http://localhost:8081**

## ⚙️ Configurazione

### Database

Modifica `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/palestra_db
spring.datasource.username=${DB_USERNAME:postgres}
spring.datasource.password=${DB_PASSWORD:postgres}

# Hibernate DDL: create-drop | create | update | validate
spring.jpa.hibernate.ddl-auto=create
```

### OAuth2 Google

1. Crea un progetto su [Google Cloud Console](https://console.cloud.google.com)
2. Abilita Google+ API
3. Crea credenziali OAuth 2.0
4. Configura URI di reindirizzamento: `http://localhost:8081/login/oauth2/code/google`
5. Inserisci Client ID e Secret in `application.properties`

## 📖 Utilizzo

### Credenziali Demo

Al primo avvio, l'applicazione crea automaticamente utenti di test:

**Amministratore:**
- Username: `admin`
- Password: `admin`

**Membro:**
- Username: `mario`
- Password: `mario`

### Flussi Principali

#### Iscrizione a un Corso
1. Login come membro
2. Naviga a "Corsi"
3. Seleziona un corso
4. Clicca "Iscriviti al Corso"
5. Visualizza i corsi iscritti in "I Miei Corsi"

#### Creazione Scheda Allenamento (Admin)
1. Login come admin
2. Vai a "Membri" → seleziona membro
3. Clicca "Crea Nuova Scheda"
4. Compila i dettagli
5. Aggiungi esercizi uno per uno

## 📁 Struttura del Progetto

```
GymManager/
├── src/
│   ├── main/
│   │   ├── java/it/uniroma3/siw/
│   │   │   ├── authentication/    # Security e autenticazione custom
│   │   │   ├── config/           # Configurazioni Spring
│   │   │   ├── controller/       # Controller MVC
│   │   │   ├── model/            # Entità JPA
│   │   │   ├── repository/       # Repository Spring Data
│   │   │   ├── service/          # Business logic
│   │   │   └── GymManagerApplication.java
│   │   └── resources/
│   │       ├── static/           # CSS, JS, immagini
│   │       ├── templates/        # Template Thymeleaf
│   │       └── application.properties
│   └── test/                     # Test unitari
├── pom.xml                       # Maven dependencies
└── README.md
```

### Entità Principali

- **Membro** - Utente iscritto alla palestra
- **Credentials** - Credenziali di login
- **Corso** - Corso offerto dalla palestra
- **SchedaAllenamento** - Piano di allenamento personalizzato
- **Esercizio** - Singolo esercizio in una scheda

### Relazioni Database

```mermaid
erDiagram
    MEMBRO ||--o{ SCHEDA_ALLENAMENTO : ha
    MEMBRO ||--|| CREDENTIALS : possiede
    MEMBRO }o--o{ CORSO : "iscritto a"
    SCHEDA_ALLENAMENTO ||--o{ ESERCIZIO : contiene
    
    MEMBRO {
        Long id PK
        String nome
        String cognome
        String email
        LocalDate dataIscrizione
        LocalDate dataScadenza
        Boolean attivo
    }
    
    CREDENTIALS {
        Long id PK
        String username
        String password
        String role
        Long membroId FK
    }
    
    CORSO {
        Long id PK
        String nome
        String descrizione
        String istruttore
        String livello
        Integer maxPartecipanti
    }
```

## 🎨 Demo

### Screenshots

#### Home Page
![Home Page](docs/images/home.png)

#### Dashboard Membro
![Dashboard](docs/images/dashboard.png)

#### Gestione Corsi (Admin)
![Admin Corsi](docs/images/admin-corsi.png)

## 👨‍💻 Autore

**Il Tuo Nome**  
Università degli Studi Roma Tre  
Corso: Sistemi Informativi sul Web  
Anno Accademico: 2024/2025

## 📄 Licenza

Questo progetto è stato sviluppato per scopi didattici.

---

**Nota**: Per maggiori informazioni consulta la sezione wiki o contatta l'autore.
