package de.uni_passau.fim.se2.se.hillclimbing;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class HillClimbingTrivialTest {

    @Test
    public void testZeroMachinesAndJobs() {
        ScheduleGenerator generator = new ScheduleGenerator();
        FitnessFunction fitness = new FitnessFunction();
        HillClimbing hc = new HillClimbing(generator, fitness);

        int[] jobs = new int[0];
        int numMachines = 0;

        List<List<Integer>> schedule = generator.generateSchedule(jobs, numMachines);
        assertThat(schedule).isEmpty();
        assertThat(fitness.calculateMakespan(schedule)).isZero();

        List<List<Integer>> optimized = hc.optimize(jobs, numMachines, 5);
        assertThat(optimized).isEmpty();
        assertThat(fitness.calculateMakespan(optimized)).isZero();
    }

    @Test
    public void testOneMachineOneJob() {
        ScheduleGenerator generator = new ScheduleGenerator();
        FitnessFunction fitness = new FitnessFunction();
        HillClimbing hc = new HillClimbing(generator, fitness);

        int[] jobs = new int[]{7};
        int numMachines = 1;

        List<List<Integer>> schedule = generator.generateSchedule(jobs, numMachines);
        assertThat(schedule).isNotEmpty();
        assertThat(schedule).hasSize(1);
        // index-based assertion is acceptable here; keeps types clear for containsExactly
        assertThat(schedule.get(0)).containsExactly(7);
        assertThat(fitness.calculateMakespan(schedule)).isEqualTo(7);

        List<List<Integer>> optimized = hc.optimize(jobs, numMachines, 5);
        assertThat(optimized).isNotEmpty();
        assertThat(optimized).hasSize(1);
        assertThat(fitness.calculateMakespan(optimized)).isEqualTo(7);
    }

    @Test
    public void testNoJobsMultipleMachines() {
        ScheduleGenerator generator = new ScheduleGenerator();
        FitnessFunction fitness = new FitnessFunction();
        HillClimbing hc = new HillClimbing(generator, fitness);

        int[] jobs = new int[0];
        int numMachines = 3;

        List<List<Integer>> schedule = generator.generateSchedule(jobs, numMachines);
        assertThat(schedule).hasSize(3);
        // assert all machines are empty
        assertThat(schedule).allMatch(List::isEmpty);
        assertThat(fitness.calculateMakespan(schedule)).isZero();

        List<List<Integer>> optimized = hc.optimize(jobs, numMachines, 5);
        assertThat(optimized).hasSize(3);
        assertThat(fitness.calculateMakespan(optimized)).isZero();
    }
}
