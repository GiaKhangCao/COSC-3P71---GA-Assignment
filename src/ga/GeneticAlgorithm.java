package ga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

import ga.crossover.CrossoverOperator;
import ga.mutation.Mutator;

/**
 * The GA system: glues the components together and runs one complete run.
 *
 *   initialize POP
 *   for gen = 1..maxGenerations:
 *       evaluate POP, record stats
 *       new POP = elites
 *       while new POP not full:
 *           select two parents (tournament)
 *           with prob crossoverRate -> crossover, else copy parents
 *           with prob mutationRate  -> mutate each child
 *           add children
 *       POP = new POP
 */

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
                            FitnessEvaluator evaluator) {
        this.params = params;
        this.rng = rng;
        this.crossover = crossover;
        this.mutator = mutator;
        this.evaluator = evaluator;
        this.initializer = new PopulationInitializer(rng);
        this.selection = new Selection(params.selectionSize, rng);
    }

    public Chromosome run() {
        List<Chromosome> population = initializer.CreatePopulation(params.populationSize, params.chromosomeLength);

        for (int gen = 1; gen <= params.maxGenerations; gen++) {
            evaluator.evaluateAll(population);
            recordGenerationStats(gen, population);
            population = nextGeneration(population);
        }
        evaluator.evaluateAll(population);
        recordGenerationStats(params.maxGenerations + 1, population);
        return bestEver;
    }

    /**
     * Builds the next population from the current (evaluated) one.
     */
    private List<Chromosome> nextGeneration(List<Chromosome> population) {
        List<Chromosome> nextGene = new ArrayList<>(params.populationSize);

        //Sort a copy (or find the top eliteCount) and add copy()s of them to next.
        List<Chromosome> sorted = new ArrayList<>(population);
        Collections.sort(sorted);
        int elites = Math.min(params.eliteCount, params.populationSize);
        for (int i = 0; i < elites; i++) {
            nextGene.add(sorted.get(i).copy());
        }

        //Generate new generation by crossover and mutation
        while (nextGene.size() < params.populationSize) {
            Chromosome a = selection.select(population).copy();
            Chromosome b = selection.select(population).copy();

            Chromosome[] offsprings = (rng.nextDouble() < params.crossoverRate) ? crossover.crossover(a, b) : new Chromosome[]{a, b};

            for (Chromosome offspring : offsprings) {
                if (nextGene.size() >= params.populationSize) {
                    break;
                }

                if (rng.nextDouble() < params.mutationRate) {
                    mutator.mutate(offspring);
                }
                nextGene.add(offspring);
            }
        }

        return nextGene;
    }

    /** Stores this generation's stats and updates bestEver. */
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
