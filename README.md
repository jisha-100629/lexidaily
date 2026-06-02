\# Lexidaily - Vocabulary Aggregator \& REST API



Lexidaily is a fully functional Java backend application built with Spring Boot. It features an automated background worker that periodically polls vocabulary data into a localized MySQL database, alongside a suite of REST API endpoints designed for real-time data inspection and manipulation.



\---



\## 🛠️ Tech Stack

\* \*\*Framework:\*\* Spring Boot (Java)

\* \*\*Data Access:\*\* Spring Data JPA / Hibernate

\* \*\*Database:\*\* MySQL

\* \*\*API Testing \& Verification:\*\* Postman



\---



\## 🚀 Key Features

\* \*\*Automated Data Engine:\*\* A background poller that automatically fetches, processes, and persists new word records directly into the MySQL schema every 10 seconds.

\* \*\*REST API Endpoints:\*\*

&#x20; \* `GET /api/words` - Dynamically retrieves the current collection of stored database items in a clean JSON format.

&#x20; \* `POST /api/words` - Validates and securely injects custom entries into the persistent layer.

&#x20; \* `DELETE /api/words/{id}` - Dynamically targets and purges specific records by their database tracking ID.



\---



\## 📊 Project Execution \& Verification Results



\### 1. Database Persistence (MySQL Workbench)

The database structure dynamically creates tables and auto-populates records via the background engine without needing manual SQL generation.

!\[Database State](Screenshots/SQL.png)



\### 2. Fetching Records (API GET Request)

Reading the aggregated payload live via Postman to verify database-to-API communication.

!\[GET Request](Screenshots/GET.png)



\### 3. Injecting Custom Entries (API POST Request)

Successfully passing custom payloads into the endpoint to append unique terms securely.

!\[POST Request](Screenshots/POST.png)



\### 4. Records Management (API DELETE Request)

Purging a specific target item using its tracking index.

!\[DELETE Request](Screenshots/DELETE.png)



\### 5. Post-Purge Verification (API GET Request)

A final query verifying that the selected record was completely wiped from storage.

!\[GET After DELETE](Screenshots/GET\_after\_DELETE.png)

