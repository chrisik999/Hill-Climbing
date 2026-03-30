# Test Guide

## Stack

- JUnit 5 (Jupiter)
- AssertJ
- Maven Surefire
- JaCoCo (coverage report during `mvn test`)

## Run Tests

Run all tests:

```cmd
mvn test
```

Run one test class:

```cmd
mvn -Dtest=de.uni_passau.fim.se2.se.hillclimbing.HillClimbingTrivialTest test
```

Run one test method:

```cmd
mvn -Dtest=de.uni_passau.fim.se2.se.hillclimbing.ScheduleGeneratorUnitTest#getNeighbors_movesProduceExpectedCountAndDoNotMutateOriginal test
```

## Current Suite Contents

- `FitnessFunctionUnitTest`
  - Null and empty schedule handling.
  - Null inner lists and null jobs.
  - Correct max-machine-sum logic.
- `ScheduleGeneratorUnitTest`
  - Zero-machine behavior.
  - Empty-jobs behavior.
  - Deterministic assignment with predictable RNG.
  - Neighbor generation count and non-mutation of original schedule.
- `HillClimbingUnitTest`
  - Best-seen result on seeded random setup.
  - Single-machine and zero-machine handling.
- `HillClimbingTrivialTest`
  - Trivial edge cases (`0` machines/jobs, single job, no jobs).
- `HillClimbingSmokeAndDeterministicTest`
  - Smoke/invariant validation.
  - Deterministic schedule generation checks.
- `MainAndDemoUnitTest`
  - `Main.call()` return value.
  - `DemoZeroSchedule` non-throwing execution path.

## Latest Verified Result

Command used:

```cmd
mvn test
```

Observed summary:

- Tests run: 16
- Failures: 0
- Errors: 0
- Skipped: 0
- Build: SUCCESS

## Coverage Output

JaCoCo execution data is written to:

- `target/coverage-reports/jacoco-ut.exec`

JaCoCo HTML report is generated under:

- `target/site/jacoco-ut`

## Mutation Testing (Optional)

The project includes PIT configuration in `pom.xml`.

Run mutation testing:

```cmd
mvn org.pitest:pitest-maven:mutationCoverage
```
