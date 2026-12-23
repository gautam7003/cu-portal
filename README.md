# CU Portal — Java/Maven Coursework Project

By [Gautam Mishra](https://www.linkedin.com/in/gautam-mishra-pm/) · MCA (AI & ML), Chandigarh University

## What this is

A small Java project built with Maven (`Main.java` + `pom.xml`), created as university coursework exploring how a student-portal style application is structured.

## Why I built it

University portals are products students use every day, often with confusing flows. Building even a small version is a way to practise thinking about the user's journey — what a student needs first, what can wait, and how the structure of the code mirrors the structure of the experience.

## What I learnt

- How Maven organises a Java project and its dependencies
- Why separating entry point, logic, and configuration matters as a project grows
- That portal UX is mostly information architecture: the right thing, findable in one or two taps

## Run it

Requires a JDK and Maven.

```bash
mvn compile
mvn exec:java
```

*(If the exec plugin is not configured, compile and run `Main` directly with `javac`/`java`.)*
