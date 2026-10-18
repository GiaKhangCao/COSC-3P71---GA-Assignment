package ga.mutation;

import ga.Chromosome;
import java.util.Random;

public class Mutate implements Mutator {
    private final Random rng;

    public Mutate(Random rng) {
        this.rng = rng;
    }

    @Override
    public void mutate(Chromosome c) {
        int i = rng.nextInt(c.length());
        char newGene = Chromosome.ALPHABET[rng.nextInt(Chromosome.ALPHABET.length)];
        c.setGene(i, newGene);
    }

    @Override
    public String name() {
        return "Mutation";
    }
    
}
