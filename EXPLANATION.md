# Detailed Explanation

## Problem

Given integer job durations and a fixed number of machines, assign jobs to machines to minimize the makespan.

- Makespan = maximum machine load.
- Machine load = sum of job durations assigned to that machine.

## Data Model

- Schedule type: `List<List<Integer>>`
- Outer list index = machine id.
- Inner list values = job durations on that machine.

Example for 3 machines:

```text
[[5, 1], [3], [4, 2]]
```

Machine loads are `6`, `3`, `6`, so makespan is `6`.

## Core Components

### `ScheduleGenerator`

- `generateSchedule(int[] jobs, int numMachines)`
  - Returns empty outer list when `numMachines <= 0`.
  - For positive machine count, creates exactly `numMachines` inner lists.
  - Randomly assigns each job to one machine.
- `getNeighbors(List<List<Integer>> schedule)`
  - Produces neighbors by one-job relocation.
  - For each job and each different target machine, creates one deep-copied neighbor.
  - Returns empty list for `null` schedule or fewer than two machines.

### `FitnessFunction`

- `calculateMakespan(List<List<Integer>> schedule)`
  - Returns `0` for `null` or empty schedule.
  - Sums non-null jobs in each non-null machine list.
  - Returns maximum machine sum.

### `HillClimbing`

- `optimize(int[] jobs, int numMachines, int maxIterations)`
  - Early return for `numMachines <= 0`.
  - Starts from a random schedule.
  - Repeats up to `maxIterations`:
    - Enumerate all neighbors.
    - Move to best improving neighbor if one exists.
    - Otherwise restart from a new random schedule.
  - Tracks and returns the best schedule seen over all iterations.

### `Main`

- Picocli command with required options:
  - `-i, --max-iterations`
  - `-j, --jobs`
  - `-m, --num-machines`
- Prints schedule and computed makespan.

### `DemoZeroSchedule`

- Demonstrates zero-jobs and zero-machines behavior.

## Behavioral Notes and Edge Cases

- `numMachines <= 0` is treated as valid input and results in an empty schedule.
- Empty jobs with positive machines produce a list of empty machine buckets.
- With exactly one machine, no neighbors exist, so the optimizer repeatedly restarts but still returns a valid one-machine schedule.
- Null safety exists in both neighbor generation and fitness evaluation.

## Complexity Overview

Let:

- `m` = number of machines
- `n` = number of jobs

Per iteration:

- Number of neighbors is roughly `n * (m - 1)`.
- Each neighbor currently deep-copies the schedule structure, so practical cost grows with both `n` and `m`.

This is appropriate for small to moderate assignment-size instances but can grow expensive for larger search spaces.

## Test Coverage Summary

Test classes cover:

- Fitness correctness and null handling.
- Random schedule generation behavior and deterministic injection.
- Neighbor generation count and non-mutation of originals.
- Trivial and edge-case optimizer behavior.
- CLI callable execution path and demo smoke path.

Latest local run:

- `mvn test`
- Result: 16 tests, 0 failures, build success.

## Build and Tooling Notes

From the current Maven setup:

- Java 17 compilation target.
- Shaded runnable jar at package time.
- JaCoCo report generated as part of test phase.
- PIT plugin configured for mutation testing.
