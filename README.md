# Untitled Spring Boot Web App

This project is now a Spring Boot web application packaged as a WAR file so it can be deployed to an external Tomcat server.

## Requirements

- Java 17
- Maven
- Tomcat 10.1 or newer
- Jenkins

Spring Boot 3 uses Jakarta Servlet APIs, so it should be deployed on Tomcat 10.1+. If you only have Tomcat 9, use Tomcat 10.1+ or downgrade the project to Spring Boot 2.7.

## Run Locally

```powershell
mvn clean package
java -jar target\untitled.war
```

Open:

```text
http://localhost:8080/
```

Expected response:

```text
Hello Dhruv, Spring Boot is running!
```

## Deploy WAR To Tomcat Manually

1. Build the WAR:

```powershell
mvn clean package
```

2. Stop Tomcat.
3. Copy the WAR file:

```powershell
copy target\untitled.war C:\path\to\tomcat\webapps\untitled.war
```

4. Start Tomcat.
5. Open:

```text
http://localhost:8080/untitled/
```

## Jenkins CI/CD Setup

1. Start Jenkins from the WAR file:

```powershell
java -jar jenkins.war --httpPort=8081
```

2. Open Jenkins:

```text
http://localhost:8081/
```

3. Install the recommended Jenkins plugins.
4. Configure tools in Jenkins:
   - Manage Jenkins > Tools > JDK installations: create one named `JDK17`
   - Manage Jenkins > Tools > Maven installations: create one named `Maven`
5. Create a new Pipeline job.
6. Point it to this Git repository.
7. Make sure Jenkins uses the included `Jenkinsfile`.
8. For deployment, set the `TOMCAT_WEBAPPS` environment variable in Jenkins to your Tomcat `webapps` folder path.

Example:

```text
C:\apache-tomcat-10.1.x\webapps
```

The pipeline will build, test, package, archive `target/untitled.war`, and deploy it to Tomcat when `TOMCAT_WEBAPPS` is configured.
