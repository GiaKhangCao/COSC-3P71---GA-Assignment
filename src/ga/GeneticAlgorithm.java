package ga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import ga.crossover.CrossoverOperator;
import ga.mutation.Mutator;

public class GeneticAlgorithm {
    private final GAParameters params;
    private final Random rng;
    private final PopulationInitializer initializer;
    private final Selection selection;
    private final CrossoverOperator crossover;
    private final Mutator mutator;
    private final FitnessEvaluator evaluator;

    private final List<GeneStats> history = new ArrayList<>();
    private Chromosome bestEver;

    public GeneticAlgorithm(GAParameters params,
                            Random rng,
                            CrossoverOperator crossover,
                            Mutator mutator,
                            FitnessEvaluator evaluator,
                            String cipherText) {
        this.params = params;
        this.rng = rng;
        this.crossover = crossover;
        this.mutator = mutator;
        this.evaluator = evaluator;
        this.initializer = new PopulationInitializer(rng);
        this.selection = new Selection(params.selectionSize, rng);
    }

    public Chromosome run() {
        List<Chromosome> population = initializer.CreatePopulation(params.populationSize, params.chromosomeLength1);

        for (int gen = 1; gen <= params.maxGenerations; gen++) {
            evaluator.evaluateAll(population);
            recordGenerationStats(gen, population);
        }
        evaluator.evaluateAll(population);
        recordGenerationStats(params.maxGenerations + 1, population);
        return bestEver;
    }

    private void recordGenerationStats(int gen, List<Chromosome> population) {
        GeneStats stats = GeneStats.from(gen, population);
        history.add(stats);

        if (bestEver == null || stats.bestFitness < bestEver.getFitness()) {
            bestEver = Collections.min(population).copy();
        }
    }

    public List<GeneStats> getHistory() {
        return history;
    }

    public Chromosome getBestEver() {
        return bestEver;
    }
}
