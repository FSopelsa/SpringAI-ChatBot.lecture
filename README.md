# Spring AI Lecture Demo

A Java and Spring Boot lecture demo for learning how to add OpenAI features with Spring AI. The travel guide shows direct model calls, the `ChatClient` abstraction, structured JSON, and streaming. The event assistant shows how to give a chatbot instructions, expose Java methods as tools, and persist conversation history with MySQL.

[Start locally](#start-locally) · [Try the travel guide](#travel-guides) · [Try chat and events](#chat-and-events) · [Find your way around the code](#code-map)

## Start locally

### 1. Check Java

Install JDK 25 or later. Set `JAVA_HOME` to the JDK directory and add its `bin` directory to your `PATH`. Run `java -version` to check the version. The Maven Wrapper downloads Maven on first use.

### 2. Start MySQL

The app connects to MySQL at `localhost:3306` and stores event assistant chat history in `ASSISTANT_CHAT`. If MySQL is already running on that port, go to step 3. Otherwise, download [MySQL Community Server](https://dev.mysql.com/downloads/mysql/) and choose one of the options below.

**Windows installed service**

Find the MySQL service and check whether it is running.

```powershell
Get-Service -Name 'MySQL*'
```

If the service is `Stopped`, open PowerShell as administrator and run `Start-Service -Name MySQL80`. Replace `MySQL80` with the service name from `Get-Service`.

**Windows portable ZIP**

Download the Windows x86-64 ZIP Archive and extract it to a folder you can write to. The steps below were tested with MySQL 8.4.10. Replace the example path with your extracted folder. Run `--initialize` once for a new data directory and save the temporary `root@localhost` password shown in the console for step 3.

```powershell
$mysqlHome = 'C:\path\to\mysql-8.4.10-winx64'
$mysqlData = Join-Path $mysqlHome 'data'
& "$mysqlHome\bin\mysqld.exe" --no-defaults --initialize --console "--basedir=$mysqlHome" "--datadir=$mysqlData"
```

Start the server in the same terminal. Keep it open while you set up the database and run the app in another terminal. On later starts, reuse the same data directory and run only this command.

```powershell
& "$mysqlHome\bin\mysqld.exe" --no-defaults --console --bind-address=127.0.0.1 --port=3306 --mysqlx=OFF --skip-log-bin "--basedir=$mysqlHome" "--datadir=$mysqlData"
```

Wait for `ready for connections`. When you finish using the app, stop the portable server from another PowerShell terminal. Set `$mysqlHome` in that terminal and enter your MySQL administrator password when prompted.

```powershell
& "$mysqlHome\bin\mysqladmin.exe" --no-defaults --host=localhost --port=3306 --protocol=TCP --user=root --password shutdown
```

**Check the port on Windows**

Run this in a separate PowerShell terminal after starting either version.

```powershell
Test-NetConnection localhost -Port 3306 -InformationLevel Quiet
```

`True` means the port is reachable. The login below also checks that MySQL accepts your credentials.

**macOS or Linux**

Start the MySQL service using the command for your installation. For example, use `brew services start mysql` for Homebrew's `mysql` formula or `sudo systemctl start mysql` on Ubuntu with the `mysql` service.

### 3. Create the database and a local account

Connect with your MySQL administrator account. Enter its password when `mysql` prompts. If your terminal cannot find `mysql`, run the client from your MySQL installation's `bin` directory. If your administrator uses socket authentication, use the login method configured by your installation.

```text
mysql --host=localhost --port=3306 --protocol=TCP --user=root --password
```

For the portable ZIP, set `$mysqlHome` to your extracted folder in the new PowerShell terminal and use the bundled client. On the first login, enter the temporary root password printed by `--initialize`.

```powershell
& "$mysqlHome\bin\mysql.exe" --no-defaults --host=localhost --port=3306 --protocol=TCP --user=root --password --connect-expired-password
```

On that first portable login, change the temporary password at the `mysql>` prompt before running the database setup. Replace the example with your own administrator password.

```sql
ALTER USER 'root'@'localhost' IDENTIFIED BY 'replace-with-an-admin-password';
```

At the `mysql>` prompt, run the SQL below once. Replace `replace-with-a-local-password` with a password of your choice. If you already have a MySQL account with access to `ASSISTANT_CHAT` and permission to create tables, you can reuse it.

```sql
CREATE DATABASE IF NOT EXISTS ASSISTANT_CHAT;
CREATE USER 'assistant_app'@'localhost' IDENTIFIED BY 'replace-with-a-local-password';
GRANT ALL PRIVILEGES ON ASSISTANT_CHAT.* TO 'assistant_app'@'localhost';
```

Enter `exit` to leave MySQL. The app creates its chat tables at startup.

### 4. Set credentials and run the app

Open a terminal in the repository root, where `pom.xml` and the Maven Wrapper are located. Use these values when prompted.

- `OPENAI_API_KEY` is a key from your [OpenAI Platform API keys](https://platform.openai.com/api-keys) page.
- `SPRING_DATASOURCE_USERNAME` is your MySQL app account, `assistant_app` in the setup above.
- `SPRING_DATASOURCE_PASSWORD` is the password you set for that MySQL account.

The commands hide the key and password as you enter them. The variables apply to this terminal and the app it starts. Set them again when you open a new terminal.

**Windows PowerShell**

```powershell
$env:OPENAI_API_KEY = [System.Net.NetworkCredential]::new('', (Read-Host 'OpenAI API key' -AsSecureString)).Password
$env:SPRING_DATASOURCE_USERNAME = Read-Host 'MySQL app username'
$env:SPRING_DATASOURCE_PASSWORD = [System.Net.NetworkCredential]::new('', (Read-Host 'MySQL app password' -AsSecureString)).Password
.\mvnw.cmd spring-boot:run
```

**macOS or Linux (Bash)**

```bash
read -rs -p 'OpenAI API key: ' OPENAI_API_KEY
printf '\n'
read -r -p 'MySQL app username: ' SPRING_DATASOURCE_USERNAME
read -rs -p 'MySQL app password: ' SPRING_DATASOURCE_PASSWORD
printf '\n'
export OPENAI_API_KEY SPRING_DATASOURCE_USERNAME SPRING_DATASOURCE_PASSWORD
./mvnw spring-boot:run
```

If MySQL uses a different host or port, set `SPRING_DATASOURCE_URL` in the same terminal before running Maven. Use the `spring.datasource.url` from [application.yaml](src/main/resources/application.yaml) and replace `localhost:3306` with your host and port.

Wait for `Started G62SpringAiLectureApplication` in the terminal. Open the [travel guide](http://localhost:8080/) or check the [events endpoint](http://localhost:8080/api/v1/events). The events endpoint returns sample events without making an OpenAI request. Use `Ctrl+C` in the server terminal to stop the app.

## Travel guides

- [Travel guide](http://localhost:8080/) loads the complete guide at once. [Streaming travel guide](http://localhost:8080/stream.html) displays sections as they arrive. Both take a city, month, language, and budget and return an overview, attractions, local food, budget guidance, and language tips. The pages load browser libraries from public CDNs.
- All guide endpoints take a `POST` with the same JSON body. `/api/v1/ai/travel-guide` and `/api/v1/ai/travel-guide-new` return text, `/api/v1/ai/travel-guide/json` returns JSON, and `/api/v1/ai/travel-guide/stream` returns server-sent events.

Run this in a second PowerShell terminal to get a JSON guide.

```powershell
$guide = @{ city = 'Stockholm'; month = 'June'; language = 'English'; budget = '1500' } | ConvertTo-Json
Invoke-RestMethod -Method Post -Uri 'http://localhost:8080/api/v1/ai/travel-guide/json' -ContentType 'application/json' -Body $guide
```

Expect a JSON guide for Stockholm in June with `topAttractions`, `localFood`, `budgetSummary`, and `translationNote`.

## Chat and events

- [Ask a general AI question](http://localhost:8080/api/v1/ai/model?question=What%20is%20Spring%20AI%3F) using `GET /api/v1/ai/model` with the `question` parameter.
- [Ask the event assistant for upcoming events](http://localhost:8080/api/v1/ai/event-chat?chatId=demo&message=Show%20upcoming%20events) using `GET /api/v1/ai/event-chat` with `chatId` and `message`. Reuse the same `chatId` for follow-ups. Ask for details by event ID, or ask to register or cancel with an event ID and email. The assistant is prompted to ask for confirmation before changing a registration.
- [List upcoming events](http://localhost:8080/api/v1/events) directly through the event API. The example below creates an event, registers a test email, fetches the event, and removes the registration and sample event.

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
Invoke-RestMethod -Method Delete -Uri "$events/$($event.id)"
```

Use `PUT /api/v1/events/{id}` with the same JSON fields to update an event. Use `DELETE /api/v1/events/{id}` to remove it. See [event-api-requests.http](src/main/java/se/lexicon/g62springailecture/controller/event-api-requests.http) for all event requests. Replace the sample ID with an ID from the running app and choose a future date for create and update requests.

## Code map

- [G62SpringAiLectureApplication](src/main/java/se/lexicon/g62springailecture/G62SpringAiLectureApplication.java) starts Spring Boot. [application.yaml](src/main/resources/application.yaml) configures OpenAI, the MySQL connection, and JDBC session table initialization.
- The [standard page](src/main/resources/static/index.html) and [streaming page](src/main/resources/static/stream.html) call endpoints in [OpenAIController](src/main/java/se/lexicon/g62springailecture/controller/OpenAIController.java). [OpenAIService](src/main/java/se/lexicon/g62springailecture/service/OpenAIService.java) builds the prompts and handles text, JSON, and streamed responses. The [DTOs](src/main/java/se/lexicon/g62springailecture/dto) define the request and response shapes.
- [EventAIController](src/main/java/se/lexicon/g62springailecture/controller/EventAIController.java) passes `chatId` and `message` to [EventAssistant](src/main/java/se/lexicon/g62springailecture/service/EventAssistant.java). `EventAssistant` configures the system prompt, conversation memory, and event tools. Start here to change how the bot responds or which tools it can use.
- [EventController](src/main/java/se/lexicon/g62springailecture/controller/EventController.java) exposes the event API. [EventServiceImpl](src/main/java/se/lexicon/g62springailecture/service/EventServiceImpl.java) seeds sample events and keeps events and registrations in memory. The API and chatbot tools both use this service.

## Data and checks

- MySQL stores event assistant chat history. Events and registrations live in memory and reset on restart. AI requests go to OpenAI. Use sample participant emails and keep credentials out of prompts and source control.
- Run `./mvnw test` on macOS/Linux or `.\mvnw.cmd test` on Windows with the same environment variables and MySQL running. The test loads the application context. To build the JAR under `target/`, use `package` in place of `test`.

## Troubleshooting

- If Maven reports an unsupported Java release, confirm the Java version Maven uses with `.\mvnw.cmd -v` on Windows or `./mvnw -v` on macOS or Linux. Set `JAVA_HOME` to your JDK 25 or later and run the wrapper again.
- If MySQL refuses the connection, verify port `3306`. If it reports `Access denied`, check the application username and password from step 3 and confirm that account has access to `ASSISTANT_CHAT`.
- If port `8080` is in use, set `SERVER_PORT` to a free port in the terminal before starting Maven. Use that port in the browser links and example requests.
- If events load but guide generation fails, check the app terminal for the OpenAI error. Check that the key was set in the terminal that launched Maven and that the OpenAI project has API quota.
