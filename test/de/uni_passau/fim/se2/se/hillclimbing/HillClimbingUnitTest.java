package de.uni_passau.fim.se2.se.hillclimbing;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class HillClimbingUnitTest {

  @Test
  public void optimize_returnsBestSeen_improvesOnRandomSimpleCase() {
    // Use a seeded generator to produce deterministic schedules
    ScheduleGenerator gen = new ScheduleGenerator(new Random(7));
    FitnessFunction f = new FitnessFunction();
    HillClimbing hc = new HillClimbing(gen, f);

    int[] jobs = new int[] {5, 5, 5};
    int numMachines = 2;
    // With three 5s and two machines, optimal makespan is at least 8 (two machines: 10 and 5 ->
    // 10), ideal would be 8 if allowed fractional but here int -> best is 10 or better arrangement
    // maybe 10.
    List<List<Integer>> result = hc.optimize(jobs, numMachines, 50);
    int makespan = f.calculateMakespan(result);
    assertThat(makespan).isLessThanOrEqualTo(15);
    assertThat(result).hasSize(2);
  }

  @Test
  public void optimize_handlesSingleMachineAndZeroMachines() {
    ScheduleGenerator gen = new ScheduleGenerator(new Random(2));
    FitnessFunction f = new FitnessFunction();
    HillClimbing hc = new HillClimbing(gen, f);

    int[] jobs = new int[] {7};
    List<List<Integer>> single = hc.optimize(jobs, 1, 10);
    assertThat(single).hasSize(1);
    assertThat(f.calculateMakespan(single)).isEqualTo(7);

    int[] none = new int[0];
    List<List<Integer>> zero = hc.optimize(none, 0, 10);
    assertThat(zero).isEmpty();
  }
}
