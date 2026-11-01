package ga;

import java.util.List;

import decryptga.Evaluation;

/**
 * Adapter between the GA and the course-provided fitness function
 * (src/decryptga/Evaluation.java, left unmodified). Lower fitness = better.
 *
 * IMPORTANT: Evaluation.fitness sizes its array with the RAW text length but
 * reads from the SANITIZED text, so any space/newline/punctuation in the cipher
 * text throws StringIndexOutOfBoundsException. Always pass text that is already
 * lowercase a-z only (Main.loadCipherText does this).
 *
 */
public class FitnessEvaluator {
    private final String cipherText;
    private long evaluations = 0;

    public FitnessEvaluator(String cipherText) {
        this.cipherText = cipherText.toLowerCase().replace("[^a-z]", "");
    }

    public double evaluate(Chromosome c) {
        double fitnessScore = Evaluation.fitness(c.toString(), cipherText);
        c.setFitness(fitnessScore);
        evaluations++;
        return fitnessScore;
    }

    public String decrypt(Chromosome c) {
        return Evaluation.decrypt(c.toString(), cipherText);
    }

    public void evaluateAll(List<Chromosome> population) {
        for (Chromosome c : population) {
            if (!c.isEvaluated()) {
                evaluate(c);
            }
        }
    }

    public long getEvaluationCount() {
        return evaluations;
    }

    public String getCipherText() {
        return cipherText;
    }
}
