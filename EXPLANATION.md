Hill Climbing Scheduling Project — Detailed Explanation

Overview

This project implements a simple hill-climbing search with restarts to solve a basic job scheduling problem: assign jobs (integers representing processing times) to machines to minimize the makespan (the maximum total processing time on any machine).

Schedule representation

- A schedule is represented as List<List<Integer>>.
  - Outer list: machines (index = machine id).
  - Inner list: the jobs assigned to that machine (each Integer is the job's processing time).

High-level flow

1. `ScheduleGenerator.generateSchedule(jobs, numMachines)` creates an initial (random) schedule.
2. `FitnessFunction.calculateMakespan(schedule)` computes the makespan of any schedule.
3. `HillClimbing.optimize(jobs, numMachines, maxIterations)` performs hill-climbing: at each iteration it considers all neighbors (single-job moves), moves to a strictly improving neighbor if one exists, otherwise restarts with a new random schedule. It returns the best schedule seen across iterations.
4. `Main` provides a CLI using picocli and `DemoZeroSchedule` shows a tiny example (0 machines / 0 jobs).

Files and responsibilities

- `ScheduleGenerator.java`
  - generateSchedule(int[] jobs, int numMachines)
    - Returns an empty schedule (outer list) when numMachines <= 0.
    - Otherwise returns a list of `numMachines` ArrayLists; if jobs is null/empty all inner lists remain empty.
    - If jobs present, assigns each job randomly to one of the machines.
  - getNeighbors(List<List<Integer>> schedule)
    - Returns the list of all neighbor schedules that are one-job moves: remove a job from one machine and append it to another machine.
    - If schedule is null or has fewer than 2 machines, returns an empty neighbor list.
    - Each neighbor is a deep copy of the schedule with one job moved.

- `FitnessFunction.java`
  - calculateMakespan(List<List<Integer>> schedule)
    - If schedule is null or empty returns 0.
    - For each machine sum non-null job values and return the maximum machine sum.
    - Null-safe for inner lists and job values.

- `HillClimbing.java`
  - Constructor accepts a `ScheduleGenerator` and `FitnessFunction` (dependency injection for testing).
  - optimize(int[] jobs, int numMachines, int maxIterations)
    - If numMachines <= 0 returns generator.generateSchedule(jobs, numMachines).
    - Otherwise: generates an initial schedule, computes fitness, and iteratively explores all neighbors to find a better neighbor. If no improving neighbor exists, the algorithm restarts with a new random schedule.
    - Tracks the best schedule (deep-copy) seen across all iterations and returns it.
  - deepCopySchedule(List<List<Integer>> schedule)
    - Produces a shallow copy of job Integers (Integer is immutable) but copies all collection structures.

- `Main.java`
  - CLI built with picocli. Options: `-i/--max-iterations`, `-j/--jobs` (comma split), `-m/--num-machines`.
  - Builds `HillClimbing` with default `ScheduleGenerator` and `FitnessFunction` and prints the optimal schedule and its makespan.
  - Note: the field storing machines uses the name `getNumMachines` (odd naming for a field).

- `DemoZeroSchedule.java`
  - Demonstrates handling of `numMachines = 0` and `jobs = new int[0]`. Prints generated and optimized schedules and their makespans.

- `HillClimbingTrivialTest.java` (JUnit + AssertJ)
  - `testZeroMachinesAndJobs()` checks generator returns empty schedule and makespan 0; optimize returns empty schedule and makespan 0.
  - `testOneMachineOneJob()` checks a single job on one machine is placed and makespan equals job size and optimizer returns makespan 7 as well.
  - `testNoJobsMultipleMachines()` checks that when there are no jobs but multiple machines, the schedule has the expected number of empty machine lists and makespan 0.

Contracts and data shapes (quick reference)

- Input: int[] jobs (job durations), int numMachines, int maxIterations.
- Schedule: List<List<Integer>>: outer list length should be numMachines for non-zero machine cases.
- FitnessFunction returns a non-negative int (0 for empty schedule).
- optimize returns a schedule (may be empty when numMachines <= 0).

Edge cases and handling

- `numMachines <= 0`:
  - `generateSchedule` returns an empty outer list.
  - `optimize` early-returns the generator result for numMachines <= 0.
- `jobs == null || jobs.length == 0`:
  - `generateSchedule` returns empty machine lists (if numMachines > 0) or an empty outer list (if numMachines <= 0).
  - `calculateMakespan` returns 0 for empty schedules or empty machines.
- Single machine (`numMachines == 1`):
  - `getNeighbors` returns empty list because there is no other machine to move jobs to. Hill-climbing will restart repeatedly but ultimately return the generated schedule.
- Null schedule passed to methods:
  - `getNeighbors` returns empty neighbor list; `calculateMakespan` returns 0.

Performance notes

- `getNeighbors` generates a deep copy of the schedule for each neighbor, making it expensive in time and memory for large instances. Consider lazy neighbor generation or incremental move evaluation for larger inputs.
- `optimize` evaluates all neighbors each iteration which is typical for exhaustive local search but may be costly.

How tests exercise the code

- Tests focus on correctness for trivial/edge cases and do not rely on RNG for those cases.
- The `testOneMachineOneJob` case is deterministic because there is only one machine and the only job must be assigned there.

How to run tests (Maven)

On Windows `cmd.exe` (project contains `pom.xml`):

```cmd
mvn test
```

Suggestions for small improvements

- Inject a `Random` instance into `ScheduleGenerator` to make schedules deterministic during tests (avoid flaky behavior).
- Rename the `getNumMachines` field in `Main` to `numMachines` for clarity.
- Improve neighbor generation performance by generating neighbors lazily or using incremental evaluation rather than full deep copies.
- Add unit tests to verify neighbor generation on small schedules, and tests that assert optimizer improves simple instances when possible.

Requirements coverage mapping

- Generate schedule with 0 machines/jobs: Covered by `ScheduleGenerator.generateSchedule` and `DemoZeroSchedule` and `testZeroMachinesAndJobs()` (Done).
- Hill-climbing trivial behavior: Covered by `HillClimbingTrivialTest` (Done).

Next steps (optional, I can implement)

- Make ScheduleGenerator deterministic by allowing injection of a seeded Random.
- Add unit tests for neighbor generation and deterministic optimizer behavior.
- Rename `getNumMachines` to `numMachines` in `Main`.

If you'd like, I can implement one of the next steps now — which would you prefer?

