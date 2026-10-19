package ga;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class GAParameters {
    public String data1 = "data/Data1.txt";
    public String data2 = "data/Data2.txt";
    public int chromosomeLength1 = 26;
    public int chromosomeLength2 = 40;

    public int populationSize = 200;
    public int maxGenerations = 500;

    public double crossoverRate = 0.9;
    public double mutationRate = 0.1;
    public int selectionSize = 3;
    public int eliteCount = 2;
    public String crossoverType = "Uniform Crossover";

    public long[] seeds = {1, 2, 3, 4, 5};
    public String outputDir = "results";
    public String runLabel = "exp";

    public static GAParameters load(String path) throws IOException {
        GAParameters p = new GAParameters();
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(path)) {
            props.load(in);
        }

        p.data1 = props.getProperty("data1", p.data1).trim();
        p.data2 = props.getProperty("data2", p.data2).trim();
        p.chromosomeLength1 = Integer.parseInt(props.getProperty("chromosomeLength1", "" + p.chromosomeLength1).trim());
        p.chromosomeLength2 = Integer.parseInt(props.getProperty("chromosomeLength2", "" + p.chromosomeLength2).trim());

        p.populationSize = Integer.parseInt(props.getProperty("populationSize", "" + p.populationSize).trim());
        p.maxGenerations = Integer.parseInt(props.getProperty("maxGenerations", "" + p.maxGenerations).trim());

        p.crossoverRate = Double.parseDouble(props.getProperty("crossoverRate", "" + p.crossoverRate).trim());
        p.mutationRate = Double.parseDouble(props.getProperty("mutationRate", "" + p.mutationRate).trim());
        p.eliteCount = Integer.parseInt(props.getProperty("eliteCount", "" + p.eliteCount).trim());
        p.crossoverType = props.getProperty("crossoverType", p.crossoverType).trim();

        // Seeds are a comma-separated list, e.g. "seeds=1,2,3,4,5"
        String seedStr = props.getProperty("seeds");
        if (seedStr != null && !seedStr.isBlank()) {
            String[] parts = seedStr.split(",");
            p.seeds = new long[parts.length];
            for (int i = 0; i < parts.length; i++) {
                p.seeds[i] = Long.parseLong(parts[i].trim());
            }
        }

        p.outputDir = props.getProperty("outputDir", p.outputDir).trim();
        p.runLabel = props.getProperty("runLabel", p.runLabel).trim();
        return p;
    }
}
