package ga;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Builds the initial population of random individuals.
 */
public class PopulationInitializer {
    private final Random rng;
    
    public PopulationInitializer(Random rng) {
        this.rng = rng;
    }

    public List<Chromosome> CreatePopulation(int popSize, int chromosomeLength) {
        List<Chromosome> pop = new ArrayList<>(popSize);
        for (int i = 0; i < popSize; i++) {
            Chromosome c = new Chromosome(chromosomeLength);
            for (int j = 0; j < chromosomeLength; j++) {
                c.setGene(j, Chromosome.ALPHABET[rng.nextInt(Chromosome.ALPHABET.length)]);
            }
            pop.add(c);
        }

        return pop;
    }
}
