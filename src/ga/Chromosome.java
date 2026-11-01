package ga;

public class Chromosome implements Comparable<Chromosome> {
    /** The 27 symbols a gene may take */
    public  static final char[] ALPHABET = "abcdefghijklmnopqrstuvwxyz-".toCharArray();

    private final char[] genes;
    private double fitness = Double.NaN;

    /** Creates a chromosome of the given length */
    public  Chromosome(int length) {
        this.genes = new  char[length];
    }

    /** Creates a chromosome wrapping a copy of the given genes */
    public Chromosome(char[] genes) {
        this.genes = genes.clone();
    }

    /** Returns a deep copy */
    public Chromosome copy() {
        Chromosome c = new Chromosome(genes);
        c.fitness = this.fitness;
        return c;
    }

    public int length() {
        return  genes.length;
    }

    public char getGene(int i) {
        return  genes[i];
    }

    /** Sets a gene and invalidates the cached fitness */
    public void setGene(int i, char c) {
        genes[i] = c;
        fitness = Double.NaN;
    }

    public double getFitness() {
        return fitness;
    }

    public  void setFitness(double f) {
        this.fitness = f;
    }

    public boolean isEvaluated() {
        return !Double.isNaN((fitness));
    }

    /**
     * Returns the key this chromosome encodes, with '-' characters removed.
     * This is what gets passed to the fitness function and printed as the result.
     */
    public  String toKey() {
        StringBuilder key = new StringBuilder();
        for (int i = 0; i < genes.length; i++) {
            if (genes[i] == '-') {
                continue;
            }
            key.append(genes[i]);
        }
        return key.toString();
    }

    public String toString() {
        return new String(genes);
    }

    /**
     * Orders chromosomes by fitness, best first.
     * With the provided fitness function, LOWER is better, so this sorts ascending.
     */
    @Override
    public int compareTo(Chromosome other) {
        return Double.compare(this.fitness, other.fitness);
    }
    
}
