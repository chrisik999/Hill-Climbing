package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/** Generates random schedules for the hill climbing algorithm. */
public class ScheduleGenerator {

  private final Random rnd;

  /** Default constructor uses a new Random instance. */
  public ScheduleGenerator() {
    this(new Random());
  }

  /**
   * Constructor that allows injecting a Random instance for deterministic behavior (useful in
   * tests).
   *
   * @param rnd Random instance to use (if null a new Random will be created)
   */
  public ScheduleGenerator(Random rnd) {
    this.rnd = (rnd == null) ? new Random() : rnd;
  }

  /**
   * Generates a random schedule for the given jobs and number of machines.
   *
   * @param jobs the jobs to schedule
   * @param numMachines the number of machines
   * @return a random schedule
   */
  public List<List<Integer>> generateSchedule(int[] jobs, int numMachines) {
    // allow zero machines: return an empty schedule instead of throwing
    if (numMachines <= 0) {
      return new ArrayList<>();
    }

    List<List<Integer>> schedule = new ArrayList<>(numMachines);
    for (int i = 0; i < numMachines; i++) {
      schedule.add(new ArrayList<>());
    }

    if (jobs == null || jobs.length == 0) {
      return schedule;
    }

    for (int job : jobs) {
      int machine = rnd.nextInt(numMachines);
      schedule.get(machine).add(job);
    }

    return schedule;
  }

  /**
   * Generate all neighbors of the current schedule by moving a single from one machine to another.
   *
   * @param schedule the current schedule
   * @return a list of all neighbors of the current schedule
   */
  public List<List<List<Integer>>> getNeighbors(List<List<Integer>> schedule) {
    List<List<List<Integer>>> neighbors = new ArrayList<>();
    if (schedule == null) {
      return neighbors;
    }

    int machines = schedule.size();
    if (machines < 2) {
      return neighbors; // no possible move when less than 2 machines
    }

    for (int from = 0; from < machines; from++) {
      List<Integer> fromMachine = schedule.get(from);
      for (int pos = 0; pos < fromMachine.size(); pos++) {
        Integer job = fromMachine.get(pos);
        for (int to = 0; to < machines; to++) {
          if (to == from) continue;

          // deep copy schedule
          List<List<Integer>> copy = new ArrayList<>(machines);
          for (List<Integer> integers : schedule) {
            copy.add(new ArrayList<>(integers));
          }

          // perform move: remove job from 'from' at same position and add to 'to'
          copy.get(from).remove(pos);
          copy.get(to).add(job);
          neighbors.add(copy);
        }
      }
    }

    return neighbors;
  }
}
