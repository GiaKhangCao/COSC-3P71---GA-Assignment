package ga;

import java.util.List;
import java.util.Random;

/**
 * Tournament selection: pick K individuals at random, return the fittest.
 * The assignment allows K = 2, 3, 4 or 5.
 */
public class Selection {
    private final int k;
    private final Random rng;

    public Selection(int k, Random rng) {
        if (k < 2 || k > 5) {
            throw new IllegalArgumentException("Tournament size must be 2-5, got " + k);
        }
        this.k = k;
        this.rng = rng;
    }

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
