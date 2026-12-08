# projectmem - ChatBot-SpringAI_lecture

_Last updated: 2026-12-08_

## Project purpose
A Spring Boot app for generating travel guides and managing demo events. It uses Spring AI to call OpenAI.

## Recent issues
- [OPEN] #0005 IntelliJ Mend flags transitive dependency vulnerabilities under the Web MVC, OpenAI, and validation test dependencies. [pom.xml:42] (open)
  - Partial attempt: Moved embedded Tomcat to 11.0.29 and replaced unused test starters with Spring Boot Test and JUnit. The dependency tree removes Objenesis and Android JSON. IntelliJ now flags only OkHttp CVE-2026-129482, which affects the latest published release.
- [OPEN] #0003 GET /api/v1/ai/model without question returns HTTP 500 because MissingServletRequestParameterException reaches the global handler. Browser request with question returns the OpenAI reply. [src/main/java/se/lexicon/g62springailecture/controller/OpenAIController.java:25] (open)
- [DONE] #0004 POM puts the JDBC driver on the compile classpath and duplicates identical Lombok processor configuration for main and test compilation. [pom.xml:82] (fixed)
- [DONE] #0002 README startup verification found Maven Wrapper bootstrap failure with JDK 26 and no MySQL listener on port 3306. [.mvn/wrapper/maven-wrapper.properties:3] (fixed)
- [DONE] #0001 Windows Maven Wrapper exits with 'Cannot index into a null array' when checking mvnw.cmd --version for the README. [mvnw.cmd] (fixed)

## Decisions
- No decisions logged yet.

## Notes
- Interacting with chat client abstraction instead of model of a specific vendor.
- Add JSON travel guide generation
- Vibecoded - Add AI travel guide web interface
- Vibecoded - Add reactive streaming travel guide
- Starting Point for Lecture.
- Add AI event assistant chat endpoint
- Add persistent memory to event assistant
- Add event tools and sensitive data safeguards
- Merge pull request #1
- Verified README portable Windows ZIP setup with MySQL 8.4.10 on port 3306 and app on 8081. A live OpenAI JSON travel guide for Stockholm in June returned HTTP 200 with all fields. Stopped the temporary servers. [README.md:25]

## Key files
- `.gitattributes`
- `.gitignore`
- `.mvn/wrapper/maven-wrapper.properties`
- `mvnw`
- `mvnw.cmd`
- `pom.xml`
- `src/main/java/se/lexicon/g62springailecture/G62SpringAiLectureApplication.java`
- `src/main/resources/application.yaml`
- `src/test/java/se/lexicon/g62springailecture/G62SpringAiLectureApplicationTests.java`
- `src/main/java/se/lexicon/g62springailecture/controller/OpenAIController.java`
- `src/main/java/se/lexicon/g62springailecture/service/OpenAIService.java`
- `src/main/java/se/lexicon/g62springailecture/dto/TravelParameters.java`
- `src/main/java/se/lexicon/g62springailecture/dto/TravelGuideResponse.java`
- `src/main/resources/static/index.html`
- `src/main/java/se/lexicon/g62springailecture/dto/TravelGuideEvent.java`
- `src/main/java/se/lexicon/g62springailecture/dto/TravelGuideSections.java`
- `src/main/resources/static/stream.html`
- `src/main/java/se/lexicon/g62springailecture/controller/EventController.java`
- `src/main/java/se/lexicon/g62springailecture/controller/event-api-requests.http`
- `src/main/java/se/lexicon/g62springailecture/dto/Event.java`

## Open questions
- None logged yet.
