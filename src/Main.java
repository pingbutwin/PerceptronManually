
public class Main {
    public static void main(String[] args) {
//        Perceptron.learn("perceptron.data", "Iris-virginica");

        Teacher teacher = new Teacher();
        teacher.loadTraining(
                "perceptron.data", teacher.trainVectors,
                teacher.trainAnswers, teacher.labels
        );
        teacher.loadTest("perceptron.test.data");
        teacher.train(1000);
        teacher.test();
    }
}