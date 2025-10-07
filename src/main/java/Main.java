import java.util.*;

public class Main {
    public static void main(String[] args) {
        String[] quotes = new String[10];

        quotes[0] = "We are what we repeatedly do. Excellence, then, is not an act, but a habit. – Aristotle";
        quotes[1] = "You have power over your mind — not outside events. Realize this, and you will find strength. – Marcus Aurelius";
        quotes[2] = "It does not matter how slowly you go as long as you do not stop. – Confucius";
        quotes[3] = "Learning never exhausts the mind. – Leonardo da Vinci";
        quotes[4] = "It is not in the stars to hold our destiny but in ourselves. – William Shakespeare";
        quotes[5] = "Well done is better than well said. – Benjamin Franklin";
        quotes[6] = "Alone we can do so little; together we can do so much. – Helen Keller";
        quotes[7] = "Be the change that you wish to see in the world. – Mahatma Gandhi";
        quotes[8] = "Success is not final, failure is not fatal: it is the courage to continue that counts. – Winston Churchill";
        quotes[9] = "You may not control all the events that happen to you, but you can decide not to be reduced by them. – Maya Angelou";

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        boolean repeat;

        do {
            System.out.println("Pick a quote from #1-#10 or type \"random\" for a random quote: ");
            String userInputString = scanner.nextLine();

            if (userInputString.equalsIgnoreCase("random")) {
                int randomQuote = random.nextInt(quotes.length);
                System.out.println(quotes[randomQuote]);
            } else {
                try {
                    int userInputInt = Integer.parseInt(userInputString);
                    if (userInputInt >= 1 && userInputInt <= quotes.length) {
                        System.out.println(quotes[userInputInt - 1]);
                    } else {
                        System.out.println("Number out of range.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Invalid Input: " + e.getMessage());
                }
            }
            while (true) {
                System.out.println("\nWould you like to pick another quote? yes/no");
                String answer = scanner.nextLine();
                if (answer.equalsIgnoreCase("yes")) {
                    repeat = true;
                    break;
                } else if (answer.equalsIgnoreCase("no")) {
                    System.out.println("Goodbye!");
                    repeat = false;
                    break;
                } else {
                    System.out.println("Please \"type only yes or no\"");
                }
            }

        } while (repeat);

    }
}
