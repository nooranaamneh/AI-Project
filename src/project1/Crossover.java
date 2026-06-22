package project1;

import java.util.Random;

public class Crossover {

	private static Random random = new Random();

	public static Chromosome crossover(Chromosome p1, Chromosome p2) {

		int size = p1.getSchedule().length;
		Chromosome child = new Chromosome(size);

		int point = random.nextInt(size);

		for (int i = 0; i < size; i++) {

			if (i < point) {
				child.setGene(i, p1.getGene(i));
			} else {
				child.setGene(i, p2.getGene(i));
			}
		}

		return child;
	}
}