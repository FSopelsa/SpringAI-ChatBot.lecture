# projectmem - ChatBot-SpringAI_lecture

_Last updated: 2026-12-08_

## Project purpose
A Spring Boot app for generating travel guides and managing demo events. It uses Spring AI to call OpenAI.

## Recent issues
- [DONE] #0001 Windows Maven Wrapper exits with 'Cannot index into a null array' when checking mvnw.cmd --version for the README. [mvnw.cmd] (fixed)

## Decisions
- No decisions logged yet.

## Notes
- Simple interaction to OpenAI's chat model
- Interacting with chat client abstraction instead of model of a specific vendor.
- Add JSON travel guide generation
- Vibecoded - Add AI travel guide web interface
- Vibecoded - Add reactive streaming travel guide
- Starting Point for Lecture.
- Add AI event assistant chat endpoint
- Add persistent memory to event assistant
- Add event tools and sensitive data safeguards
- Merge pull request #1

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
