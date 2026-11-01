package ga.mutation;

import ga.Chromosome;

public interface Mutator {
    // Applies mutation to c
    void mutate(Chromosome c);
    //Short name for logs and the report
    String name();
}
