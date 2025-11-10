package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.List;

/**
 * Small runner to demonstrate generating a schedule with 0 machines and 0 jobs.
 */
public class DemoZeroSchedule {
    public static void main(String[] args) {
        ScheduleGenerator generator = new ScheduleGenerator();
        int[] jobs = new int[0];
        int numMachines = 0;
        List<List<Integer>> schedule = generator.generateSchedule(jobs, numMachines);
        FitnessFunction fitness = new FitnessFunction();
        System.out.println("Generated schedule: " + schedule);
        System.out.println("Makespan: " + fitness.calculateMakespan(schedule));

        HillClimbing hc = new HillClimbing(generator, fitness);
        List<List<Integer>> optimized = hc.optimize(jobs, numMachines, 10);
        System.out.println("Optimized schedule: " + optimized);
        System.out.println("Optimized makespan: " + fitness.calculateMakespan(optimized));
    }
}

