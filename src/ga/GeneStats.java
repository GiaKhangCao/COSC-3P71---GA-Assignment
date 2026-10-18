package ga;

public class GeneStats {
    public final int generation;
    public final double bestFitness;
    public final double averageFitness;
    public final String bestKey;

    public GeneStats(int generation, double bestFitness, double averageFitness, String bestKey) {
        this.generation = generation;
        this.bestFitness = bestFitness;
        this.averageFitness = averageFitness;
        this.bestKey = bestKey;
    }

    public static GeneStats from(int generation, double bestFitness, double averageFitness, String bestKey) {
        return new GeneStats(generation, bestFitness, averageFitness, bestKey);
    }

    public String toCsv() {
        return generation + "," + bestFitness + "," + averageFitness + "," + bestKey;
    }

    public static String csvHeader() {
        return "generation,bestFitness,averageFitness,bestKey";
    }
}
