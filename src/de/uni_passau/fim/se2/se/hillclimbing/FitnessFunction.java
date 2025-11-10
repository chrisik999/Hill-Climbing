package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.List;

/**
 * Fitness function for the hill climbing algorithm.
 */
public class FitnessFunction {

    /**
     * Calculates the makespan of a schedule.
     *
     * @param schedule the schedule to calculate the makespan for
     * @return the makespan of the schedule
     */
    int calculateMakespan(List<List<Integer>> schedule) {
        if (schedule == null || schedule.isEmpty()) {
            return 0;
        }

        int max = 0;
        for (List<Integer> machine : schedule) {
            int sum = 0;
            if (machine != null) {
                for (Integer job : machine) {
                    if (job != null) {
                        sum += job;
                    }
                }
            }
            if (sum > max) {
                max = sum;
            }
        }
        return max;
    }
}
