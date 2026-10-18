package ga.crossover;

import java.util.Random;

import ga.Chromosome;

public class UniformCrossover implements CrossoverOperator {
    private final Random rng;

    public UniformCrossover(Random rng) {
        this.rng = rng;
    }

    @Override
    public Chromosome[] crossover(Chromosome p1, Chromosome p2) {
        Chromosome offspring1 = new Chromosome(p1.length());
        Chromosome offspring2 = new Chromosome(p1.length());
        for (int i = 0; i < p1.length(); i++) {
            if (rng.nextBoolean()) {
                offspring1.setGene(i, p1.getGene(i));
                offspring2.setGene(i, p2.getGene(i));
            } else {
                offspring1.setGene(i, p2.getGene(i));
                offspring2.setGene(i, p1.getGene(i));
            }
        }
        return new Chromosome[]{offspring1, offspring2};
    }

    @Override
    public String name() {
        return "Uniform Crossover";
    }
}
