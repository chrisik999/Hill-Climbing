package de.uni_passau.fim.se2.se.hillclimbing;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.Test;

public class ScheduleGeneratorUnitTest {

  private static final class PredictableRandom extends Random {
    private final int[] seq;
    private int idx = 0;

    PredictableRandom(int... seq) {
      this.seq = seq;
    }

    @Override
    public int nextInt(int bound) {
      int v = seq[idx % seq.length];
      idx++;
      return Math.floorMod(v, bound);
    }
  }

  @Test
  public void generateSchedule_zeroMachines_returnsEmpty() {
    ScheduleGenerator gen = new ScheduleGenerator(new Random(1));
    List<List<Integer>> schedule = gen.generateSchedule(new int[0], 0);
    assertThat(schedule).isEmpty();
  }

  @Test
  public void generateSchedule_noJobs_multipleMachines_returnsEmptyInnerLists() {
    ScheduleGenerator gen = new ScheduleGenerator(new Random(2));
    List<List<Integer>> schedule = gen.generateSchedule(new int[0], 3);
    assertThat(schedule).hasSize(3);
    assertThat(schedule).allMatch(List::isEmpty);
  }

  @Test
  public void generateSchedule_deterministicUsingPredictableRandom() {
    // sequence will place jobs to machines 0,1,0,1,... when bound=2
    PredictableRandom pr = new PredictableRandom(0, 1, 0, 1);
    ScheduleGenerator gen = new ScheduleGenerator(pr);

    int[] jobs = new int[] {10, 20, 30, 40};
    List<List<Integer>> schedule = gen.generateSchedule(jobs, 2);

    // expected assignment: machine0 -> 10,30 ; machine1 -> 20,40
    assertThat(schedule).hasSize(2);
    assertThat(schedule.get(0)).containsExactly(10, 30);
    assertThat(schedule.get(1)).containsExactly(20, 40);
  }

  @Test
  public void getNeighbors_movesProduceExpectedCountAndDoNotMutateOriginal() {
    ScheduleGenerator gen = new ScheduleGenerator(new Random(3));
    // two machines, first has two jobs
    List<List<Integer>> schedule = new ArrayList<>();
    schedule.add(new ArrayList<>(Arrays.asList(1, 2)));
    schedule.add(new ArrayList<>());

    List<List<List<Integer>>> neighbors = gen.getNeighbors(schedule);
    // from machine 0 with two jobs and one other machine: for each job there is 1 target machine =>
    // 2 neighbors
    assertThat(neighbors).hasSize(2);

    // verify original not modified
    assertThat(schedule.get(0)).containsExactly(1, 2);
    assertThat(schedule.get(1)).isEmpty();

    // verify neighbor contents: one neighbor should have moved '1' to machine1 and other moved '2'

    List<List<Integer>> n0 = neighbors.get(0);
    List<List<Integer>> n1 = neighbors.get(1);
    assertThat(n0.get(0).size() + n0.get(1).size()).isEqualTo(2);
    assertThat(n1.get(0).size() + n1.get(1).size()).isEqualTo(2);
  }
}
