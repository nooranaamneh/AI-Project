package project1;

public class main {

	public static void main(String[] args) {

		System.out.println("Working Directory:");
		System.out.println(System.getProperty("user.dir"));

		DataSet.loadData("data.xlsx");

		// GeneticAlgorithm ga =
		// new GeneticAlgorithm(50, 100);

		// Chromosome best = ga.run();

//        System.out.println("\n===== BEST SCHEDULE =====");
//
//        for (int i = 0; i < best.getSchedule().length; i++) {
//
//            String course = DataSet.courses.get(i).getCourseCode();
//            Slot slot = best.getGene(i);
//
//            int day = slot.getDay();
//            int time = slot.getTime();
//
//            System.out.println(
//                    course + " -> Day " + day +
//                    " Slot " + time);
//        }
//
//        System.out.println("\nBest Fitness = " + best.getFitness());

		int[] popSizes = { 50, 100, 200 };

		int[] genSizes = { 100, 200, 500 };

		System.out.println("=== Testing Population Size ===");
		for (int pop : popSizes) {
			System.out.println("\nRunning with popSize=" + pop);
			GeneticAlgorithm ga = new GeneticAlgorithm(pop, 100);
			Chromosome best = ga.run("popSize_" + pop + ".html");
			System.out.println("Best Fitness = " + best.getFitness());
		}

		System.out.println("\n=== Testing Generations ===");
		for (int gen : genSizes) {
			System.out.println("\nRunning with generations=" + gen);
			GeneticAlgorithm ga1 = new GeneticAlgorithm(50, gen);
			Chromosome best = ga1.run("generations_" + gen + ".html");
			System.out.println("Best Fitness = " + best.getFitness());
		}
	}
}