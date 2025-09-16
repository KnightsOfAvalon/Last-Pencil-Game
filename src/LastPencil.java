import java.util.Random;
import java.util.Scanner;

public class LastPencil {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Initialize scanner
        String[] playerArr = {"John", "Jack"}; // Only possible players
        int numOfPencils;
        String nextPlayer;

        // Request # of pencils to start with
        System.out.println("How many pencils would you like to use: ");
        numOfPencils = validatePencilInput(sc.nextLine()); // Validate input and set numOfPencils

        // Continue to prompt user until numOfPencils is set properly
        while (numOfPencils == 0) {
            numOfPencils = validatePencilInput(sc.nextLine());
        }

        // Request which player will start
        System.out.println("Who will be the first (John, Jack): ");
        nextPlayer = validateFirstPlayerInput(sc.nextLine(), playerArr); // Validate input and set nextPlayer

        // Continue to prompt user until nextPlayer is set properly
        while (nextPlayer.equals("0")) {
            nextPlayer = validateFirstPlayerInput(sc.nextLine(), playerArr);
        }

        // While there are still remaining pencils...
        while (numOfPencils > 0) {

            printPencilString(numOfPencils); // Print current number of pencils
            System.out.printf("%s's turn!\n", nextPlayer); // Announce whose turn it is

            if (nextPlayer.equals(playerArr[0])) { // Human's turn

                int numToSubtract = validateSubtractInput(sc.nextLine(), numOfPencils); // Validate input and set numToSubtract

                // Continue to prompt user until numToSubtract is set properly
                while (numToSubtract == 0) {
                    numToSubtract = validateSubtractInput(sc.nextLine(), numOfPencils);
                }

                numOfPencils -= numToSubtract; // Subtract the requested # of pencils from numOfPencils
            } else { // Bot's turn
                int numToSubtract = calculateNextMove(numOfPencils);
                System.out.println(numToSubtract);
                numOfPencils -= numToSubtract;
            }

            // Switch players in preparation for the next iteration
            if (nextPlayer.equals(playerArr[0])) {
                nextPlayer = playerArr[1];
            } else {
                nextPlayer = playerArr[0];
            }
        }

        System.out.printf("%s won!", nextPlayer);
    }

    /**
     * This function takes in an integer representing the # of pencils remaining in the game. Calculations are then
     * performed to determine the number of pencils that should be taken away. The output of this function is an
     * integer representing the number of pencils that should be taken away.
     */
    private static int calculateNextMove(int numOfPencils) {
        int takeAway;

        if (numOfPencils == 1) { // In a losing position - take last pencil
            takeAway = 1;
        } else if (numOfPencils % 4 == 1) { // In a losing position - take a random # of pencils between 1 and 3
            Random randomNumber = new Random();
            takeAway = randomNumber.nextInt(3) + 1;
        } else if (numOfPencils % 4 == 2) { // In a winning position - take 1 pencil
            takeAway = 1;
        } else if (numOfPencils % 4 == 3) { // In a winning position - take 2 pencils
            takeAway = 2;
        } else { // In a winning position (numOfPencils evenly divisible by 4) - take 3 pencils
            takeAway = 3;
        }

        return takeAway;
    }

    /**
     * This function ensures that the input string ensures that the input string can be parsed to
     * a valid integer value. The output of this function is either the input string converted to an int
     * or the integer 0.
     */
    private static int validateSubtractInput(String input, int numOfPencils) {
        if (input.equals("1") || input.equals("2") || input.equals("3")) {
            if (Integer.parseInt(input) <= numOfPencils) {
                return Integer.parseInt(input);
            } else {
                System.out.println("Too many pencils were taken");
                return 0;
            }
        } else {
            System.out.println("Possible values: '1', '2', or '3'");
            return 0;
        }
    }

    /**
     * This function ensures that the input string can be evaluated to a valid player name.
     * The output of this function is either the selected valid player name or the string "0".
     */
    private static String validateFirstPlayerInput(String input, String[] playerArr) {
        if (input.equals(playerArr[0])) {
            return playerArr[0];
        } else if (input.equals(playerArr[1])) {
            return playerArr[1];
        } else {
            System.out.println("Choose between John and Jack");
            return "0";
        }
    }

    /**
     * This function ensures that the input string can be parsed into a valid integer.
     * The output of this function is either the input string converted to an int or
     * the integer 0.
     * */
    private static int validatePencilInput(String inputToCheck) {
        try {
            if (inputToCheck.isBlank()) {
                System.out.println("The number of pencils should be numeric");
                return 0;
            }

            int output = Integer.parseInt(inputToCheck);

            if (output < 0) {
                System.out.println("The number of pencils should be numeric");
                return 0;
            } else if (output == 0) {
                System.out.println("The number of pencils should be positive");
                return 0;
            } else {
                return output;
            }
        } catch (NumberFormatException e) {
            System.out.println("The number of pencils should be numeric");
            return 0;
        }
    }

    /**
     * This function takes an int representing the number of pencils the game will
     * start with and prints a string representing the number of pencils the game will
     * start with.
     */
    private static void printPencilString(int numOfPencils) {

        for (int i = 0; i < numOfPencils; i++) {
            System.out.print("|");
        }

        System.out.println();
    }
}
