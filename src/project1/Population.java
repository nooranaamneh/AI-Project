package project1;

import java.util.ArrayList;

public class Population {

    private ArrayList<Chromosome> chromosomes;

    public Population() {
        chromosomes = new ArrayList<>();
    }

    public void addChromosome(Chromosome c) {
        chromosomes.add(c);
    }

    public ArrayList<Chromosome> getChromosomes() {
        return chromosomes;
    }
}