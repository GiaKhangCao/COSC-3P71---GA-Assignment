package ga;

public class Chromosome implements Comparable<Chromosome> {
    public  static final char[] ALPHABET = "abcdefghijklmnopqrstuvwxyz-".toCharArray();

    private final char[] genes;
    private double fitness = Double.NaN;

    public  Chromosome(int length) {
        this.genes = new  char[length];
    }

    public Chromosome(char[] genes) {
        this.genes = genes.clone();
    }

    public  Chromosome copy() {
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

    @Override
    public String toString() {
        return new String(genes);
    }

    @Override
    public int compareTo(Chromosome other) {
        return Double.compare(this.fitness, other.fitness);
    }
    
}
