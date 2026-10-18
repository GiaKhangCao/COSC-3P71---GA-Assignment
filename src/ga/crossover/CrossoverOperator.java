package ga.crossover;

import ga.Chromosome;

public interface CrossoverOperator {
    Chromosome[] crossover(Chromosome p1, Chromosome p2);
    String name();
}
