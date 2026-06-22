package project1;

import java.util.Random;

public class Chromosome {

    private Slot[] schedule;
    private double fitness;

    public Chromosome(int numberOfCourses) {
        schedule = new Slot[numberOfCourses];
    }

    public void randomInitialize() {

        Random rand = new Random();

        for (int i = 0; i < schedule.length; i++) {
            int day = rand.nextInt(6);
            int time = rand.nextInt(3);
            schedule[i] = new Slot(day, time);
        }
    }

    public Slot[] getSchedule() {
        return schedule;
    }

    public void setGene(int index, Slot slot) {
        schedule[index] = slot;
    }

    public Slot getGene(int index) {
        return schedule[index];
    }

    public double getFitness() {
        return fitness;
    }

    public void setFitness(double fitness) {
        this.fitness = fitness;
    }
}