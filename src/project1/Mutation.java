package project1;

import java.util.Random;

public class Mutation {

    private static Random random = new Random();
    private static final double MUTATION_RATE = 0.05;

    public static void mutate(Chromosome c) {

        if (random.nextDouble() < MUTATION_RATE) {

            int index = random.nextInt(c.getSchedule().length);

            int day = random.nextInt(6);
            int time = random.nextInt(3);

            c.setGene(index, new Slot(day, time));
        }
    }
}