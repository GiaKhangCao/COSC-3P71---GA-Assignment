package ga;

import java.util.List;
import java.util.Random;

/**
 * Tournament selection: pick K individuals at random, return the fittest.
 */
public class Selection {
    private final int k;
    private final Random rng;

    /**
     * @param k   tournament size
     * @param rng the run's seeded random generator
     */
    public Selection(int k, Random rng) {
        if (k < 2 || k > 5) {
            throw new IllegalArgumentException("Tournament size must be 2-5, got " + k);
        }
        this.k = k;
        this.rng = rng;
    }

    /**
     * Runs one tournament over an already-evaluated population.
     *
     * @param population evaluated individuals
     * @return the winner
     */
    public Chromosome select(List<Chromosome> population) {
        Chromosome best = null;
        for (int i = 0; i < k; i++) {
            int index = rng.nextInt(population.size());
            Chromosome candidate = population.get(index);
            if (best == null || candidate.getFitness() < best.getFitness()) {
                best = candidate;
            }
        }
        return best;
    }
}
