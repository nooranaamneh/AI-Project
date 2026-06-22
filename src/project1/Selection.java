package project1;

import java.util.ArrayList;
import java.util.Random;

public class Selection {

	private static Random random = new Random();

	public static Chromosome tournamentSelection(Population population) {

		ArrayList<Chromosome> chromosomes = population.getChromosomes();

		Chromosome chromosome1 = chromosomes.get(random.nextInt(chromosomes.size()));

		Chromosome chromosome2 = chromosomes.get(random.nextInt(chromosomes.size()));

		if (chromosome1.getFitness() > chromosome2.getFitness()) {

			return chromosome1;
		}

		return chromosome2;
	}
}