package ga;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Writes run data to CSV so you can graph it in Excel and run stats tests.
 *
 * Suggested files:
 *   results/<data>/<type>/<rates>/<label>_<crossover>_seed<N>.csv      per-generation history of one run
 *   results/<data>/<type>/<rates>/<label>_<crossover>_averaged.csv     best/avg fitness averaged over seeds, per generation
 *   results/<data>/<type>/<rates>/<label>_<crossover>_final.csv        final best fitness + key for each seed
 *                                                                      (feeds min/max/mean/median/stdev table and t-test / Mann-Whitney U)
 */
public class ResultWriter {
    private final String outputDir;

    public ResultWriter(String outputDir) throws IOException {
        this.outputDir = outputDir;
        Files.createDirectories(Paths.get(outputDir));
    }

    /** Writes one run's per-generation history. */
    public void writeRunHistory(String fileName, List<GeneStats> history) throws IOException {
        List<String> lines = new ArrayList<>(history.size() + 1);
        lines.add(GeneStats.csvHeader());
        for (GeneStats stats : history) {
            lines.add(stats.toCsv());
        }
        Files.write(Paths.get(outputDir, fileName), lines);
    }

    /**
     * Averages several runs generation-by-generation and writes
     * generation,meanBestFitness,meanAverageFitness.
     * All runs must have the same number of generations.
     */
    public void writeAveraged(String fileName, List<List<GeneStats>> runs) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("generation,meanBestFitness,meanAverageFitness");

        if (!runs.isEmpty()) {
            int generations = runs.get(0).size();
            for (int i = 0; i < generations; i++) {
                double totalBest = 0.0;
                double totalAverage = 0.0;
                for (List<GeneStats> run : runs) {
                    GeneStats stats = run.get(i);
                    totalBest += stats.bestFitness;
                    totalAverage += stats.averageFitness;
                }
                int generation = runs.get(0).get(i).generation;
                lines.add(generation + "," + (totalBest / runs.size()) + "," + (totalAverage / runs.size()));
            }
        }
        Files.write(Paths.get(outputDir, fileName), lines);
    }

    /** Writes seed,bestFitness,bestKey for each run's final result. */
    public void writeFinalResults(String fileName, long[] seeds, List<Chromosome> bests) throws IOException {
        List<String> lines = new ArrayList<>(seeds.length + 1);
        lines.add("seed,bestFitness,bestKey");
        for (int i = 0; i < seeds.length; i++) {
            Chromosome best = bests.get(i);
            lines.add(seeds[i] + "," + best.getFitness() + "," + best.toKey());
        }
        Files.write(Paths.get(outputDir, fileName), lines);
    }
}
