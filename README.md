# Hill Climbing - Job Scheduling

## Project Summary

This project solves a simplified parallel machine scheduling problem:

- Input: job durations (`int[]`) and a number of machines.
- Goal: minimize the makespan (maximum load of any machine).
- Method: hill climbing with random restarts.

Schedules are represented as `List<List<Integer>>`:

- Outer list: machines.
- Inner list: jobs assigned to each machine.

## Current Implementation

The optimizer follows this loop:

1. Create a random initial schedule.
2. Generate all neighbors by moving one job from one machine to another.
3. Move to the best improving neighbor (strictly lower makespan).
4. If no improving neighbor exists, perform a random restart.
5. Track and return the best schedule seen across all iterations.

Important behavior in the current code:

- `numMachines <= 0` returns an empty schedule.
- `jobs == null` or no jobs produces empty machine lists (for positive machine counts).
- Makespan calculation is null-safe for inner machine lists and job entries.

## Code Structure

- `src/de/uni_passau/fim/se2/se/hillclimbing/ScheduleGenerator.java`
  - Random schedule creation.
  - Neighbor generation via one-job moves.
- `src/de/uni_passau/fim/se2/se/hillclimbing/FitnessFunction.java`
  - Makespan computation.
- `src/de/uni_passau/fim/se2/se/hillclimbing/HillClimbing.java`
  - Search procedure with restarts.
- `src/de/uni_passau/fim/se2/se/hillclimbing/Main.java`
  - Picocli-based CLI.
- `src/de/uni_passau/fim/se2/se/hillclimbing/DemoZeroSchedule.java`
  - Minimal demo for the zero-machines case.

## Prerequisites

- JDK 17+
- Maven 3.9+

## Build

```cmd
mvn package
```

Build artifact:

- `target/HillClimber.jar`

## Run

Print CLI help:

```cmd
java -jar target/HillClimber.jar --help
```

Run optimizer:

```cmd
java -jar target/HillClimber.jar -i 100 -j 1,2,3,4 -m 2
```

CLI options:

- `-i, --max-iterations` required integer iteration budget.
- `-j, --jobs` required comma-separated integer processing times.
- `-m, --num-machines` required integer machine count.

## Test Status

Validated with:

```cmd
mvn test
```

Current result: 16 tests passed, 0 failures, 0 errors, 0 skipped.

## Notes

- The search is heuristic, not guaranteed globally optimal for all instances.
- The `Main` class currently stores the machine count in a field named `getNumMachines` (naming quirk only; behavior is correct).
- No explicit project license file is included.
