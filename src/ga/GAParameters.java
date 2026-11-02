package ga;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Holds every user-tunable GA parameter in one place.
 *
 * Values are loaded from a .properties file (see params.properties) so settings can be changed without recompiling.
 */
public class GAParameters {
    public String dataFile;
    public int chromosomeLength;

    public int populationSize;
    public int maxGenerations;

    public double crossoverRate;
    public double mutationRate;
    public int selectionSize;
    public int eliteCount;
    public String crossoverType;

    public long[] seeds;
    public String outputDir;
    public String runLabel;

    /**
     * Loads parameters from a .properties file
     *
     * @param path path to the properties file
     * @throws IOException if the file cannot be read
     */
    public static GAParameters load(String path) throws IOException {
        GAParameters p = new GAParameters();
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream(path)) {
            props.load(in);
        }

        p.dataFile = getRequired(props, "dataFile");
        p.chromosomeLength = getInt(props, "chromosomeLength");

        p.populationSize = getInt(props, "populationSize");
        p.maxGenerations = getInt(props, "maxGenerations");

        p.crossoverRate = getDouble(props, "crossoverRate");
        p.mutationRate = getDouble(props, "mutationRate");
        p.selectionSize = getInt(props, "selectionSize");
        p.eliteCount = getInt(props, "eliteCount");
        p.crossoverType = getRequired(props, "crossoverType");

        // Seeds are a comma-separated list, e.g. "seeds=1,2,3,4,5"
        String[] parts = getRequired(props, "seeds").split(",");
        p.seeds = new long[parts.length];
        for (int i = 0; i < parts.length; i++) {
            try {
                p.seeds[i] = Long.parseLong(parts[i].trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Property 'seeds' has an invalid value: '" + parts[i].trim() + "'");
            }
        }

        p.outputDir = getRequired(props, "outputDir");
        p.runLabel = getRequired(props, "runLabel");
        return p;
    }

    /** Returns the trimmed value of a property, or throws if it is missing or blank. */
    private static String getRequired(Properties props, String key) {
        String value = props.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Missing required property: " + key);
        }
        return value.trim();
    }

    private static int getInt(Properties props, String key) {
        String value = getRequired(props, key);
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Property '" + key + "' must be an integer, got: '" + value + "'");
        }
    }

    private static double getDouble(Properties props, String key) {
        String value = getRequired(props, key);
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Property '" + key + "' must be a number, got: '" + value + "'");
        }
    }
}
