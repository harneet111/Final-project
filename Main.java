import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int score = 0;

        // Mascot creation//
        System.out.println("  ████████ ");
        System.out.println(" █ (•‿•)  █");
        System.out.println(" █  💥💥   █");
        System.out.println("  █████████ ");
        System.out.println("Ralphie: Hey there! I'm Ralphie, you may know me from Wreck it Ralph!");
        System.out.println("Ralphie: I used to wreck buildings...");
        System.out.println("Ralphie: Now I'm a host :)");
        System.out.println();

        // Game intro//
        System.out.println("Welcome to the Ralphie knows stuff quiz");
        System.out.println("You will be asked 10 questions.");
        System.out.println("Each correct answer earns 1 point, the points don't mean anything tho lol");
        System.out.println("Choose a mode: easy, medium, or hard");

        String choice = scanner.nextLine();

        // Easy mode//
        if (choice.equalsIgnoreCase("easy")) {

            System.out.println("\nRalphie: Easy mode! Laid back I see, I like that :)\n");

            String[] questions = {
                    "What colour is the grass?",
                    "How many hours in a day?",
                    "When is Christmas (month then day)?",
                    "How many days in a week?",
                    "Is the weather hot or cold in summer?",
                    "When is Valentines' day?",
                    "What is the 3rd state of matter: solid, liquid, and...?",
                    "What is the capital of Canada?",
                    "What is the largest country in the world?",
                    "What is the largest land animal?"
            };

            String[] answers = {
                    "green", "24", "December 25","7", "hot", "February 14",
                    "gas", "Ottawa", "Russia", "Elephant"
            };

            for (int i = 0; i < questions.length; i++) {
                System.out.println("Ralphie: Question " + (i + 1));
                System.out.println(questions[i]);
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase(answers[i])) {
                    score++;
                    System.out.println("Ralphie: LET'S GOOO YOU'RE A GENIUS 💥 Correct!\n");
                } else {
                    System.out.println("Ralphie: Ohh...the correct answer was actually: " + answers[i] + "\n");
                }
            }

            // Medium mode//
        } else if (choice.equalsIgnoreCase("medium")) {

            System.out.println("\nRalphie: Medium mode, I see you're confident!\n");

            String[] questions = {
                    "How many points on a dice?",
                    "What is Greek number 4 called?",
                    "Which country has the highest life expectancy as of 2026?",
                    "What is the most common surname in USA?",
                    "What art form is decorative handwriting called?",
                    "What is acrophobia a fear of?",
                    "Which country is the ‘Land of the Rising Sun’?",
                    "Who invented the telephone?",
                    "What is the longest river in the world?",
                    "Which is the hardest natural substance on Earth?"
            };

            String[] answers = {
                    "42", "delta", "Monaco", "Smith",
                    "calligraphy", "heights", "Japan", "Alexandar graham bell",
                    "Nile", "Diamond"
            };

            for (int i = 0; i < questions.length; i++) {
                System.out.println("Ralphie: Question " + (i + 1));
                System.out.println(questions[i]);
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase(answers[i])) {
                    score++;
                    System.out.println("Ralphie: BIG BRAIN ALERT 🧠 Correct!\n");
                } else {
                    System.out.println("Ralphie: Nah, you messed up! The answer was: " + answers[i] + "\n");
                }
            }

            // Hard mode//
        } else if (choice.equalsIgnoreCase("hard")) {

            System.out.println("\nRalphie: HARD MODE?! You’re either a genius or overly confident\n");

            String[] questions = {
                    "In what country did the first Starbucks open outside of North America?",
                    "In a website browser address bar, what does “www” stand for?",
                    "What is the tiny piece at the end of a shoelace called?",
                    "Who was the first televised President?",
                    "Pocahontas was baptized and given what English name?",
                    "Originally, Amazon only sold what kind of product?",
                    "Who was the first woman to win a Nobel Prize?",
                    "Which bulbs were once used as currency?",
                    "The tiny pocket in jeans were originally used for storing what?",
                    "What does SPF in sunscreen stand for?"
            };

            String[] answers = {
                    "japan", "world wide web", "aglet",
                    "franklin d roosevelt", "rebecca",
                    "books", "marie curie", "tulips", "pocket watches",
                    "sun protection factor"
            };

            for (int i = 0; i < questions.length; i++) {
                System.out.println("Ralphie: Question " + (i + 1));
                System.out.println(questions[i]);
                String input = scanner.nextLine().trim();

                if (input.equalsIgnoreCase(answers[i])) {
                    score++;
                    System.out.println("Ralphie: INSANEE SKILLSS 🔥 Correct!\n");
                } else {
                    System.out.println("Ralphie: I guess you were the second one. The correct answer was: " + answers[i] + "\n");
                }
            }

        } else {
            System.out.println("Ralphie: Uh oh… that difficulty doesn't exist...don't try breaking rules 😅");
            System.out.println("Ralphie: You saw what happened to turbo");
            scanner.close();
            return;
        }

        // Final results
        System.out.println("================================");
        System.out.println("Final Score: " + score + "/10");

        if (score >= 9) {
            System.out.println("Level: EXPERT 🏆");
            System.out.println("Ralphie: Are you related to Fix it Felix?");
        } else if (score >= 7) {
            System.out.println("Level: ADVANCED 💪");
            System.out.println("Ralphie: Pretty good I can't lie");
        } else if (score >= 5) {
            System.out.println("Level: INTERMEDIATE 🙂");
            System.out.println("Ralphie: Maybe stick to easy mode?");
        } else {
            System.out.println("Level: BEGINNER 🌱");
            System.out.println("Ralphie: Hahahaha now you're at Venellope level!");
        }

        // Replay//
        System.out.println("\nRalphie: Wanna play again? (yes/no)");
        String again = scanner.nextLine();

        if (again.equalsIgnoreCase("yes")) {
            main(args);
        } else {
            System.out.println("Ralphie: Thanks for checking my game out! 💥");
        }

        scanner.close();
    }
}
