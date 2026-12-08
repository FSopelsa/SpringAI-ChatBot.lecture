# #0005 IntelliJ Mend flags transitive dependency vulnerabilities under the Web MVC, OpenAI, and validation test dependencies.

- 2026-12-08T14:24:08Z `issue`: IntelliJ Mend flags transitive dependency vulnerabilities under the Web MVC, OpenAI, and validation test dependencies. [pom.xml:42]
- 2026-12-08T14:29:42Z `attempt`: Moved embedded Tomcat to 11.0.29 and replaced unused test starters with Spring Boot Test and JUnit. The dependency tree removes Objenesis and Android JSON. IntelliJ now flags only OkHttp CVE-2026-129482, which affects the latest published release. (partial)
- 2026-12-08T14:30:51Z `attempt`: Fresh Maven package passed the Spring context test against MySQL. The packaged app started Tomcat 11.0.29 and the events endpoint returned HTTP 200 with 16 events. Remaining OkHttp advisory kept open. (worked)
