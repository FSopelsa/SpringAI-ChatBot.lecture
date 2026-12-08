# Spring AI Lecture Demo

A Spring Boot app for generating travel guides and managing demo events. It uses Spring AI to call OpenAI.

## Start locally

1. Install JDK 25 or later. Set `JAVA_HOME` to the JDK directory and add its `bin` to your `PATH`. Check with `java -version`. The Maven Wrapper downloads Maven on first use.
2. Start MySQL on `localhost:3306`. The app uses the `ASSISTANT_CHAT` database and initializes its chat tables at startup. The configured JDBC URL asks MySQL to create the database if it is missing. If your account cannot create databases, create `ASSISTANT_CHAT` first and give the app account permission to create tables and read and write data there.
3. Set `OPENAI_API_KEY`, `SPRING_DATASOURCE_USERNAME`, and `SPRING_DATASOURCE_PASSWORD` in the terminal where you will run the app. If MySQL uses a different host or port, set `SPRING_DATASOURCE_URL` to its JDBC URL.
4. From the repository root, start the app.

   **Windows PowerShell**

   ```powershell
   $env:OPENAI_API_KEY = [System.Net.NetworkCredential]::new('', (Read-Host 'OpenAI API key' -AsSecureString)).Password
   $env:SPRING_DATASOURCE_USERNAME = Read-Host 'MySQL username'
   $env:SPRING_DATASOURCE_PASSWORD = [System.Net.NetworkCredential]::new('', (Read-Host 'MySQL password' -AsSecureString)).Password
   .\mvnw.cmd spring-boot:run
   ```

   **macOS or Linux (Bash)**

   ```bash
   read -rs -p 'OpenAI API key: ' OPENAI_API_KEY
   printf '\n'
   read -r -p 'MySQL username: ' SPRING_DATASOURCE_USERNAME
   read -rs -p 'MySQL password: ' SPRING_DATASOURCE_PASSWORD
   printf '\n'
   export OPENAI_API_KEY SPRING_DATASOURCE_USERNAME SPRING_DATASOURCE_PASSWORD
   ./mvnw spring-boot:run
   ```

5. Open [localhost:8080](http://localhost:8080/) after Spring Boot starts. Use `Ctrl+C` in the server terminal to stop it.

## Travel guides

- [Travel guide](http://localhost:8080/) loads the complete guide at once. [Streaming travel guide](http://localhost:8080/stream.html) displays sections as they arrive. Both take a city, month, language, and budget and return an overview, attractions, local food, budget guidance, and language tips. The pages load browser libraries from public CDNs.
- All guide endpoints take a `POST` with the same JSON body. `/api/v1/ai/travel-guide` and `/api/v1/ai/travel-guide-new` return text, `/api/v1/ai/travel-guide/json` returns JSON, and `/api/v1/ai/travel-guide/stream` returns server-sent events.

Run this in a second PowerShell terminal to get a JSON guide.

```powershell
$guide = @{ city = 'Stockholm'; month = 'June'; language = 'English'; budget = '1500' } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri 'http://localhost:8080/api/v1/ai/travel-guide/json' -ContentType 'application/json' -Body $guide
```

## Chat and events

- [Ask a general AI question](http://localhost:8080/api/v1/ai/model?question=What%20is%20Spring%20AI%3F) using `GET /api/v1/ai/model` with the `question` parameter.
- [Ask the event assistant for upcoming events](http://localhost:8080/api/v1/ai/event-chat?chatId=demo&message=Show%20upcoming%20events) using `GET /api/v1/ai/event-chat` with `chatId` and `message`. Reuse the same `chatId` for follow-ups. Ask for details by event ID, or ask to register or cancel with an event ID and email. The assistant is prompted to ask for confirmation before changing a registration.
- [List upcoming events](http://localhost:8080/api/v1/events) directly through the event API. For a terminal example, create an event with a future date, register a test email, then remove it.

```powershell
$events = 'http://localhost:8080/api/v1/events'
$body = @{
    name = 'Demo Workshop'
    description = 'A sample event for local testing'
    dateTime = (Get-Date).AddDays(1).ToString('s')
    location = 'Conference Room A'
} | ConvertTo-Json
$event = Invoke-RestMethod -Method Post -Uri $events -ContentType 'application/json' -Body $body
$participants = "$events/$($event.id)/participants?email=participant%40example.com"
Invoke-RestMethod -Method Post -Uri $participants
Invoke-RestMethod -Uri "$events/$($event.id)"
Invoke-RestMethod -Method Delete -Uri $participants
```

Use `PUT /api/v1/events/{id}` with the same JSON fields to update an event. Use `DELETE /api/v1/events/{id}` to remove it. See [event-api-requests.http](src/main/java/se/lexicon/g62springailecture/controller/event-api-requests.http) for all event requests. Replace the sample ID with an ID from the running app and choose a future date for create and update requests.

## Data and checks

- MySQL stores event assistant chat history. Events and registrations live in memory and reset on restart. AI requests go to OpenAI. Use sample participant emails and keep credentials out of prompts and source control.
- Run `./mvnw test` on macOS/Linux or `.\mvnw.cmd test` on Windows with the same environment variables and MySQL running. The test loads the application context. To build the JAR under `target/`, use `package` in place of `test`.
