package de.uni_passau.fim.se2.se.hillclimbing;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.Test;

public class MainAndDemoUnitTest {

  @Test
  public void mainCall_callableReturnsZeroAndPrintsNothingOfInterest() throws Exception {
    Main main = new Main();
    // set required fields via setters
    main.setMaxIterations(1);
    main.setJobs(new int[] {1});
    main.setNumMachines(1);

    Integer code = main.call();
    assertThat(code).isEqualTo(0);
  }

  @Test
  public void demoZeroSchedule_runsWithoutThrowingAndProducesEmptySchedule() {
    DemoZeroSchedule.main(new String[0]);
    // no exception is success; we can further instantiate generator to check behavior
    ScheduleGenerator gen = new ScheduleGenerator();
    List<List<Integer>> s = gen.generateSchedule(new int[0], 0);
    assertThat(s).isEmpty();
  }
}
