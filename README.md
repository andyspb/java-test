# Java examples

This repository contains Java, Scala, JAX-RS, and Spring examples organized as modules.

## Modules

- `java-tests` contains Java examples and algorithm tests.
- `jax-rs` contains the Jersey REST example and its HTTP tests.
- `scala-test` contains Scala and Spark examples with JUnit tests.
- `spring` groups the Spring examples into focused submodules.
- `data` stores shared CSV, text, and SQL files.

## Build

Run `mvn validate` from the repository root to validate the Maven reactor. Run tests in an individual
module with `mvn -f <module>/pom.xml test`.
