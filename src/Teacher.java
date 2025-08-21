import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Teacher {
    Perceptron perceptron = null;
    List<List<Double>> trainVectors = new ArrayList<>();
    List<Integer> trainAnswers = new ArrayList<>();
    List<List<Double>> testVectors = new ArrayList<>();
    List<Integer> testAnswers = new ArrayList<>();
    HashMap<String, Integer> labels = new HashMap<>();


    public void loadTraining(String data, List<List<Double>> vectors,
                         List<Integer> answers, Map<String, Integer> labs) {
        try(
                BufferedReader br = new BufferedReader(new FileReader(data))
        ) {
            String line = br.readLine();
            List<String> temp;

            int dimension = line.split(",").length - 1;
            if(perceptron == null)
                perceptron = new Perceptron(dimension);

            do {
                temp = Arrays.asList(line.split(","));
                vectors.add(
                        IntStream.range(0, dimension)
                        .mapToObj(temp::get).map(Double::parseDouble)
                        .collect(Collectors.toList())
                );

                String name = temp.get(dimension);
                if(labs.isEmpty()) {
                    labs.put(name, 1);
                } else {
                    labs.put(name, labs.getOrDefault(name, 0));
                }
                answers.add(labs.get(name));

            } while ((line = br.readLine()) != null);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadTest(String data) {
        try (
            BufferedReader br = new BufferedReader(new FileReader(data))
        ) {
            String line;
            while((line = br.readLine()) != null) {
                List<String> temp = Arrays.asList(line.split(","));
                testVectors.add(
                        IntStream.range(0, temp.size() - 1)
                                .mapToObj(temp::get).map(Double::parseDouble)
                                .collect(Collectors.toList())
                );
                testAnswers.add(labels.get(temp.get(temp.size() - 1)));
            }
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
    public void train(int liczbaEpok) {
        for(int i = 0; i < liczbaEpok; i++) {
            for(int j = 0; j < trainVectors.size(); j++)
                perceptron.learn(trainVectors.get(j), trainAnswers.get(j));
            System.out.println("Epoch N" + i + ": " +
                    ((double)perceptron.correctAns / trainVectors.size()) * 100 + "%");
            perceptron.correctAns = 0;
        }
    }

    public void test() {
        for(int i = 0; i < testVectors.size(); i++) {
            if(perceptron.compute(testVectors.get(i)) == testAnswers.get(i))
                perceptron.correctAns++;
        }

        System.out.println("Test: " +
                ((double)perceptron.correctAns / testVectors.size()) * 100 + "%");
        perceptron.correctAns = 0;
    }


}
