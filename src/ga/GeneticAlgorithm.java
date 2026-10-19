package ga;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Random;

import decryptga.Evaluation;
import ga.crossover.CrossoverOperator;
import ga.mutation.Mutator;

public class GeneticAlgorithm {
    private final GAParameters params;
    private final Random rng;
    private final PopulationInitializer initializer;
    private final Selection selection;
    private final CrossoverOperator crossover;
    private final Mutator mutator;
    private final Evaluation evaluator;
    private final String cipherText;

    private final List<GeneStats> history = new ArrayList<>();
    private Chromosome bestEver;

    public GeneticAlgorithm(GAParameters params,
                            Random rng,
                            CrossoverOperator crossover,
                            Mutator mutator,
                            Evaluation evaluator,
                            String cipherText) {
        this.params = params;
        this.rng = rng;
        this.crossover = crossover;
        this.mutator = mutator;
        this.evaluator = evaluator;
        this.initializer = new PopulationInitializer(rng);
        this.selection = new Selection(params.selectionSize, rng);
        this.cipherText = cipherText.toLowerCase().replaceAll("[^a-z]", "");
    }

    private void evaluate(List<Chromosome> population) {
        for (Chromosome c : population) {
            if (!c.isEvaluated()) {
                c.setFitness(Evaluation.fitness(c.toKey(), cipherText));
            }
        }
    }

    public Chromosome run() {
        List<Chromosome> population = initializer.CreatePopulation(params.populationSize, params.chromosomeLength1);
        evaluate(population);

        // for (int gen = 0; gen < params.maxGenerations; gen++) {
        //     Collection.sort(population);
        // }
        return null;
    }

    private void recordStats(int gen, List<Chromosome> sortedPop) {
        Chromosome best = sortedPop.get(0);
        if (bestEver == null || best.getFitness() < best.getFitness()) {
            bestEver = best.copy();
        }
    }
}
