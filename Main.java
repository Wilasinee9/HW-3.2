import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LiveScoreBean bean = new LiveScoreBean();

        Subscriber sub1 = new Subscriber("Subscriber 1");
        Subscriber sub2 = new Subscriber("Subscriber 2");

        bean.addPropertyChangeListener(sub1);
        bean.addPropertyChangeListener(sub2);

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("Enter Score ");
                String input = scanner.nextLine();
                if (input.isEmpty()) break;
                bean.setScoreLine(input);
            }
        }
        System.out.println("Program ended.");
    }
}
