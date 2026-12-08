# #0004 POM puts the JDBC driver on the compile classpath and duplicates identical Lombok processor configuration for main and test compilation.

- 2026-12-08T12:54:15Z `issue`: POM puts the JDBC driver on the compile classpath and duplicates identical Lombok processor configuration for main and test compilation. [pom.xml:82]
- 2026-12-08T13:01:04Z `fix`: Scoped MySQL Connector/J to runtime and shared the Lombok annotation processor configuration. A fresh Maven package compiled 16 production and 1 test source, passed the Spring context test against MySQL, and started with the new runtime classpath. [pom.xml:86]
