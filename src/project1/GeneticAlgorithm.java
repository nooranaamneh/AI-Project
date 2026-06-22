package project1;

import java.util.ArrayList;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class GeneticAlgorithm {

	private int popSize = 50;
	private int generations = 100;

	private Population population;
	private Chromosome best;

	private ArrayList<Double> fitnessHistory = new ArrayList<>();

	public GeneticAlgorithm(int popSize, int generations) {
		this.popSize = popSize;
		this.generations = generations;
	}

	public Chromosome run(String filename) {

		int numberOfCourses = DataSet.courses.size();

		population = new Population();

		for (int i = 0; i < popSize; i++) {

			Chromosome c = new Chromosome(numberOfCourses);
			c.randomInitialize();
			c.setFitness(FitnessCalculator.calculateFitness(c));

			population.addChromosome(c);
		}

		best = population.getChromosomes().get(0);

		for (int gen = 0; gen < generations; gen++) {

			Population newPop = new Population();

			for (int i = 0; i < popSize; i++) {

				Chromosome parent1 = Selection.tournamentSelection(population);
				Chromosome parent2 = Selection.tournamentSelection(population);

				Chromosome child = Crossover.crossover(parent1, parent2);

				Mutation.mutate(child);

				child.setFitness(FitnessCalculator.calculateFitness(child));

				newPop.addChromosome(child);
			}

			population = newPop;

			updateBest();

			fitnessHistory.add(best.getFitness());

			System.out.println("Generation " + gen + " Best Fitness = " + best.getFitness());
		}

		generateHTMLGraph(filename);

		return best;
	}

	private void updateBest() {

		for (Chromosome c : population.getChromosomes()) {
			if (c.getFitness() > best.getFitness()) {
				best = c;
			}
		}
	}

	private void generateHTMLGraph(String filename) {

		try {
			FileWriter w = new FileWriter(filename);

			w.write("""
					<!DOCTYPE html>
					<html>
					<head>
					<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
					</head>
					<body>
					<h2>GA Convergence</h2>
					<canvas id="chart"></canvas>

					<script>
					const ctx = document.getElementById('chart').getContext('2d');

					new Chart(ctx, {
					    type: 'line',
					    data: {
					        labels: [
					""");

			for (int i = 0; i < fitnessHistory.size(); i++) {
				w.write(i + (i < fitnessHistory.size() - 1 ? "," : ""));
			}

			w.write("""
					        ],
					        datasets: [{
					            label: 'Fitness',
					            data: [
					""");

			for (int i = 0; i < fitnessHistory.size(); i++) {
				w.write(fitnessHistory.get(i) + (i < fitnessHistory.size() - 1 ? "," : ""));
			}

			w.write("""
					            ],
					            borderColor: 'blue',
					            fill: false,
					            tension: 0.2
					        }]
					    }
					});
					</script>

					</body>
					</html>
					""");

			w.close();

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}