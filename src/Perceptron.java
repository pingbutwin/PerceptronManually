import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Perceptron {
    private static List<Double> weights;
    private static double threshold;
    private static double alpha;
    private static double beta;
    private static int dimension;
    int correctAns = 0;

    public Perceptron(int dimension) {
        Perceptron.dimension = dimension;
        weights = new ArrayList<>();
        for(int i = 0; i < dimension; i++) {
            weights.add(Math.random());
        }
//        alpha = Math.random();
        setAlpha();
        setBeta(0.01);
        threshold = Math.random() * 3;

        System.out.println("Alpha wolf: " + alpha + ", Beta wolf: " + beta);
        System.out.println("First weights: " + weights + "\n\n\n");
    }


    public void setAlpha() {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter your alpha: ");
        alpha = scan.nextDouble();
    }
    public void setBeta(double beta) {
        Perceptron.beta = beta;
    }
    public List<Double> getWeights() {
        return weights;
    }
    public double getThreshold() {
        return threshold;
    }
    public double getAlpha() {
        return alpha;
    }
    public double getBeta() {
        return beta;
    }

    public void learn(List<Double> input, int decision) {
        int y = compute(input);
        if(decision == y)
            correctAns++;

        for(int i = 0; i < input.size(); i++) {
            weights.set(i, weights.get(i) + alpha * (decision - y) * input.get(i));
        }
        threshold -= beta * (decision - y);
    }

    public int compute(List<Double> inputs) {
        double net = 0;
        for(int i = 0; i < weights.size(); i++) {
            net += weights.get(i) * inputs.get(i);
        }
        net -= threshold;
        return net >= 0? 1: 0;
    }

    public String toString() {
        return "weights: " + weights + " threshold: " + threshold;
    }
}
