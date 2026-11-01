import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import ga.Chromosome;
import ga.FitnessEvaluator;
import ga.GAParameters;
import ga.GeneStats;
import ga.GeneticAlgorithm;
import ga.ResultWriter;
import ga.crossover.CrossoverOperator;
import ga.crossover.TwoPointCrossover;
import ga.crossover.UniformCrossover;
import ga.mutation.Mutate;
import ga.mutation.Mutator;

public class App {
     public static void main(String[] args) throws IOException {
        String paramFile = args.length > 0 ? args[0] : "params.properties";
        GAParameters params;
        try {
            params = GAParameters.load(paramFile);
        } catch (IOException e) {
            System.err.println("Error: could not read parameter file '" + paramFile + "': " + e.getMessage());
            System.exit(1);
            return;
        } catch (IllegalArgumentException e) {
            System.err.println("Error in parameter file '" + paramFile + "': " + e.getMessage());
            System.exit(1);
            return;
        }
        System.out.println(params.dataFile + " Running with: " + params.crossoverType + " Crossover Rate: " + params.crossoverRate + " Mutation Rate: " + params.mutationRate);

        String cipherText = loadCipherText(params.dataFile);
        // One subfolder per data file, crossover type and rate combination, e.g. results/Data1/UX/cx0.9_mut0.1
        String dataName = Paths.get(params.dataFile).getFileName().toString().replaceFirst("\\.[^.]*$", "");
        String rates = "cx" + params.crossoverRate + "_mut" + params.mutationRate;
        ResultWriter writer = new ResultWriter(Paths.get(params.outputDir, dataName, params.crossoverType.toUpperCase(), rates).toString());

        

        List<List<GeneStats>> allHistories = new ArrayList<>();
        List<Chromosome> bests = new ArrayList<>();

        for (long seed : params.seeds) {
            Random rng = new Random(seed); // ONE Random per run, shared by every component

            CrossoverOperator crossover = makeCrossover(params.crossoverType, rng);
            Mutator mutator = new Mutate(rng);
            FitnessEvaluator evaluator = new FitnessEvaluator(cipherText);

            GeneticAlgorithm ga = new GeneticAlgorithm(params, rng, crossover, mutator, evaluator);
            Chromosome best = ga.run();

            System.out.printf("seed %d  best=%.5f  key=%s%n", seed, best.getFitness(), best.toKey());
            System.out.println("  decrypted: " + evaluator.decrypt(best));

            String prefix = params.runLabel + "_" + crossover.name();
            writer.writeRunHistory(prefix + "_seed" + seed + ".csv", ga.getHistory());
            allHistories.add(ga.getHistory());
            bests.add(best);
        }

        String prefix = params.runLabel + "_" + params.crossoverType;
        writer.writeAveraged(prefix + "_averaged.csv", allHistories);
        writer.writeFinalResults(prefix + "_final.csv", params.seeds, bests);
    }

    /** Reads the cipher text file. The provided code strips spaces/newlines, but normalize here too. */
    private static String loadCipherText(String path) throws IOException {
        String raw = new String(Files.readAllBytes(Paths.get(path)));
        // Must be a-z only, or Evaluation.fitness throws (see FitnessEvaluator).
        return raw.toLowerCase().replaceAll("[^a-z]", "");
    }

    /** Maps the crossoverType parameter to an operator. */
    private static CrossoverOperator makeCrossover(String type, Random rng) {
        switch (type.toUpperCase()) {
            case "UX":  return new UniformCrossover(rng);
            case "2PX": return new TwoPointCrossover(rng);
            default: throw new IllegalArgumentException("Unknown crossoverType: " + type);
        }
    }
}
