# Running tests

This project uses Maven and JUnit 5 with AssertJ for unit testing.

Run all tests locally with:

```cmd
mvn test
```

Run a single test class:

```cmd
mvn -Dtest=de.uni_passau.fim.se2.se.hillclimbing.HillClimbingTrivialTest test
```

If Maven is not installed, you can compile and run the demo with javac/java for quick checks:

```cmd
javac -d out src\de\uni_passau\fim\se2\se\hillclimbing\*.java
java -cp out de.uni_passau.fim.se2.se.hillclimbing.DemoZeroSchedule
```

