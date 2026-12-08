# #0002 README startup verification found Maven Wrapper bootstrap failure with JDK 26 and no MySQL listener on port 3306.

- 2026-12-08T12:49:38Z `issue`: README startup verification found Maven Wrapper bootstrap failure with JDK 26 and no MySQL listener on port 3306. [.mvn/wrapper/maven-wrapper.properties:3]
- 2026-12-08T12:50:54Z `attempt`: Ran the existing Maven Wrapper with JDK 26 and normal cache access; Maven validated the current POM and packaged the app. (worked)
- 2026-12-08T13:01:00Z `fix`: With JDK 26 and normal wrapper cache access, MySQL 8.4.10 started on 3306 and Spring Boot ran on 8081. Spring AI created three chat tables; events returned HTTP 200 and Chrome accepted travel-guide form input. [README.md:11]
