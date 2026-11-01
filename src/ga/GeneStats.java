package ga;

import java.util.List;

/**
 * Snapshot of one generation, recorded every generation of every run.
 * The report needs, averaged over seeds: best fitness per generation and
 * average population fitness per generation.
 */

public class GeneStats {
    public final int generation;
    public final double bestFitness;
    public final double averageFitness;
    public final String bestKey;

    public GeneStats(int generation, double bestFitness, double averageFitness, String bestKey) {
        this.generation = generation;
        this.bestFitness = bestFitness;
        this.averageFitness = averageFitness;
        this.bestKey = bestKey;
    }

    /**
     * Computes the stats for an evaluated population.
     *
     * @param generation the generation number
     * @param population evaluated individuals
     */
    public static GeneStats from(int generation, List<Chromosome> population) {
        double bestFitness = Double.POSITIVE_INFINITY;
        double totalFitness = 0.0;
        String bestKey = null;

        for (Chromosome c : population) {
            double fitness = c.getFitness();
            totalFitness += fitness;
            if (fitness < bestFitness) {
                bestFitness = fitness;
                bestKey = c.toString();
            }
        }

        double averageFitness = totalFitness / population.size();
        return new GeneStats(generation, bestFitness, averageFitness, bestKey);
    }

    /** One CSV row: generation,best,average,bestKey */
    public String toCsv() {
        return generation + "," + bestFitness + "," + averageFitness + "," + bestKey;
    }

    public static String csvHeader() {
        return "generation,bestFitness,averageFitness,bestKey";
    }
}
