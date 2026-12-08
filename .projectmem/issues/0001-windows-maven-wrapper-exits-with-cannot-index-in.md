# #0001 Windows Maven Wrapper exits with 'Cannot index into a null array' when checking mvnw.cmd --version for the README.

- 2026-12-08T11:09:01Z `issue`: Windows Maven Wrapper exits with 'Cannot index into a null array' when checking mvnw.cmd --version for the README. [mvnw.cmd]
- 2026-12-08T12:08:13Z `attempt`: Ran mvnw.cmd --version outside the sandbox with a JDK 26 JAVA_HOME. Wrapper resolved cached Maven 3.10.2 and printed the version. [mvnw.cmd:92] (worked)
- 2026-12-08T12:08:17Z `fix`: Verified wrapper with JDK 26 outside Codex sandbox. mvnw.cmd --version printed Maven 3.10.2. Project wrapper needs no edit for README. [mvnw.cmd:92]
