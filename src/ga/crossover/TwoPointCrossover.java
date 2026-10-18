package ga.crossover;

import java.util.Random;

import ga.Chromosome;

public class TwoPointCrossover implements CrossoverOperator {
    private final Random rng;

    public TwoPointCrossover(Random rng) {
        this.rng = rng;
    }

    @Override
    public Chromosome[] crossover(Chromosome p1, Chromosome p2) {
        int n = p1.length();
        if (n < 1) {
            return new Chromosome[]{p1.copy(), p2.copy()};
        }

        // pick two distinct cut points from [0, n], then order them so a < b
        int a = rng.nextInt(n + 1);
        int b = rng.nextInt(n);
        if (b >= a) {
            b++;
        }
        if (a > b) {
            int tmp = a;
            a = b;
            b = tmp;
        }

        Chromosome offspring1 = new Chromosome(n);
        Chromosome offspring2 = new Chromosome(n);
        for (int i = 0; i < n; i++) {
            if (i >= a && i < b) {
                offspring1.setGene(i, p2.getGene(i));
                offspring2.setGene(i, p1.getGene(i));
            } else {
                offspring1.setGene(i, p1.getGene(i));
                offspring2.setGene(i, p2.getGene(i));
            }
        }
        return new Chromosome[]{offspring1, offspring2};
    }

    @Override
    public String name() {
        return "Two Point Crossover";
    }
}
