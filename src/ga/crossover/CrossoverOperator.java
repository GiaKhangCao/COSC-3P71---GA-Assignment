package ga.crossover;

import ga.Chromosome;

public interface CrossoverOperator {
    /**
     * 
     * @param p1 first parent
     * @param p2 second parent
     * @return two element array {child1, child2}
     */
    Chromosome[] crossover(Chromosome p1, Chromosome p2);
    String name();
}
