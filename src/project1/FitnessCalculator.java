package project1;

public class FitnessCalculator {

	public static double calculateFitness(Chromosome chromosome) {

		int penalty = 0;

		penalty += examConflictPenalty(chromosome);
		penalty += sameDayPenalty(chromosome);
		penalty += moreThanTwoExamsPenalty(chromosome);
		penalty += consecutiveDaysPenalty(chromosome);
		penalty += usedDaysPenalty(chromosome);

		return 1.0 / (1 + penalty);
	}

	private static int examConflictPenalty(Chromosome c) {

		int penalty = 0;

		for (int i = 0; i < c.getSchedule().length; i++) {
			for (int j = i + 1; j < c.getSchedule().length; j++) {

				Slot s1 = c.getGene(i);
				Slot s2 = c.getGene(j);

				if (s1.getDay() == s2.getDay() && s1.getTime() == s2.getTime()) {
					penalty += 2000;
				}
			}
		}

		return penalty;
	}

	private static int sameDayPenalty(Chromosome c) {

		int penalty = 0;

		for (int i = 0; i < c.getSchedule().length; i++) {
			for (int j = i + 1; j < c.getSchedule().length; j++) {

				Slot s1 = c.getGene(i);
				Slot s2 = c.getGene(j);

				if (s1.getDay() == s2.getDay()) {
					penalty += 80;
				}
			}
		}

		return penalty;
	}

	private static int moreThanTwoExamsPenalty(Chromosome c) {

		int penalty = 0;

		int[] count = new int[6];

		for (Slot s : c.getSchedule()) {
			count[s.getDay()]++;
		}

		for (int i = 0; i < 6; i++) {
			if (count[i] > 2) {
				penalty += (count[i] - 2) * 500;
			}
		}

		return penalty;
	}

	private static int consecutiveDaysPenalty(Chromosome c) {

		int penalty = 0;

		int[] count = new int[6];

		for (Slot s : c.getSchedule()) {
			count[s.getDay()]++;
		}

		for (int i = 0; i < 5; i++) {
			if (count[i] > 0 && count[i + 1] > 0) {
				penalty += 150;
			}
		}

		return penalty;
	}

	private static int usedDaysPenalty(Chromosome c) {

		boolean[] used = new boolean[6];

		for (Slot s : c.getSchedule()) {
			used[s.getDay()] = true;
		}

		int usedDays = 0;

		for (boolean b : used) {
			if (b)
				usedDays++;
		}

		return usedDays * 15;
	}
}