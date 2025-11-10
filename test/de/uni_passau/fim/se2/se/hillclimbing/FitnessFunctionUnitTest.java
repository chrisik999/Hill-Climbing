package de.uni_passau.fim.se2.se.hillclimbing;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

public class FitnessFunctionUnitTest {

  @Test
  public void calculateMakespan_nullOrEmptySchedulesReturnZero() {
    FitnessFunction f = new FitnessFunction();
    assertThat(f.calculateMakespan(null)).isZero();
    assertThat(f.calculateMakespan(new ArrayList<>())).isZero();
  }

  @Test
  public void calculateMakespan_handlesInnerNullsAndNullJobs() {
    FitnessFunction f = new FitnessFunction();
    List<List<Integer>> schedule = new ArrayList<>();
    schedule.add(null);
    schedule.add(Arrays.asList(1, null, 2));
    int m = f.calculateMakespan(schedule);
    // second machine sum = 3
    assertThat(m).isEqualTo(3);
  }

  @Test
  public void calculateMakespan_computesCorrectMaximum() {
    FitnessFunction f = new FitnessFunction();
    List<List<Integer>> schedule = new ArrayList<>();
    schedule.add(Arrays.asList(3, 2)); // sum 5
    schedule.add(Arrays.asList(1)); // sum 1
    schedule.add(Arrays.asList(4)); // sum 4
    assertThat(f.calculateMakespan(schedule)).isEqualTo(5);
  }
}
