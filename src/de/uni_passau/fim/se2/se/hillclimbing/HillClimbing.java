package de.uni_passau.fim.se2.se.hillclimbing;

import java.util.ArrayList;
import java.util.List;

/**
 * Hill climbing algorithm with restarts to solve the job scheduling problem.
 */
public final class HillClimbing {

    private final ScheduleGenerator generator;
    private final FitnessFunction fitnessFunction;

    public HillClimbing(ScheduleGenerator generator, FitnessFunction fitnessFunction) {
        this.generator = generator;
        this.fitnessFunction = fitnessFunction;
    }

    /**
     * Optimize the job scheduling problem using the hill climbing algorithm with restarts.
     *
     * @param jobs             the jobs to schedule
     * @param numMachines      the number of machines
     * @param maxIterations    the maximum number of iterations
     * @return the optimal schedule
     */
    public List<List<Integer>> optimize(int[] jobs, int numMachines, int maxIterations) {
        // allow zero machines: return the generated schedule (empty) instead of throwing
        if (numMachines <= 0) {
            return generator.generateSchedule(jobs, numMachines);
        }

        // initial solution
        List<List<Integer>> current = generator.generateSchedule(jobs, numMachines);
        int currentFitness = fitnessFunction.calculateMakespan(current);

        // best seen overall (across restarts)
        List<List<Integer>> best = deepCopySchedule(current);
        int bestFitness = currentFitness;

        for (int iter = 0; iter < maxIterations; iter++) {
            List<List<List<Integer>>> neighbors = generator.getNeighbors(current);

            // find best neighbor
            List<List<Integer>> bestNeighbor = null;
            int bestNeighborFitness = Integer.MAX_VALUE;
            for (List<List<Integer>> neighbor : neighbors) {
                int f = fitnessFunction.calculateMakespan(neighbor);
                if (f < bestNeighborFitness) {
                    bestNeighborFitness = f;
                    bestNeighbor = neighbor;
                }
            }

            if (bestNeighbor != null && bestNeighborFitness < currentFitness) {
                // move to better neighbor
                current = bestNeighbor;
                currentFitness = bestNeighborFitness;

                if (currentFitness < bestFitness) {
                    best = deepCopySchedule(current);
                    bestFitness = currentFitness;
                }
            } else {
                // no improving neighbor: restart with a new random schedule
                current = generator.generateSchedule(jobs, numMachines);
                currentFitness = fitnessFunction.calculateMakespan(current);
                if (currentFitness < bestFitness) {
                    best = deepCopySchedule(current);
                    bestFitness = currentFitness;
                }
            }
        }

        return best;
    }


    /**
     *
     * @param schedule the schedule to deep copy
     * @return ArrayList deep copy of the given schedule
     */
    private List<List<Integer>> deepCopySchedule(List<List<Integer>> schedule) {
        if (schedule == null) {
            return new ArrayList<>();
        }
        List<List<Integer>> copy = new ArrayList<>(schedule.size());
        for (List<Integer> machine : schedule) {
            copy.add(new ArrayList<>(machine));
        }
        return copy;
    }

}
