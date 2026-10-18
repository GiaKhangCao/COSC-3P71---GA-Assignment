package ga.mutation;

import ga.Chromosome;

public interface Mutator {
    void mutate(Chromosome c);
    String name();
}
