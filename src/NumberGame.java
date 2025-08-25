import java.util.Scanner;

public class NumberGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // Number of chances to guess the number
        int chances = 8;
//        int n = 0; // number of attempts to guess the number.
        // if we want to play again then
        boolean playagain = true;
        System.out.println("Welcome to NumberGame!");

        while (playagain) {
            int rand = getrandN(1, 100);
            boolean guess = false;
            for (int i = 0; i < chances; i++) {
                System.out.println("Please enter a number between 1 and 100," + (i + 1));
                int user = sc.nextInt();
                if (user == rand) {
                    guess = true;
//                    n += 1;
                    System.out.println("You guessed it right");
                    break;
                } else if (user > rand) {
                    System.out.println("number is too high");

                } else {
                    System.out.println("number is too low");
                }
            }

            if (!guess) {
                System.out.println("You are unable to guess the number");
            }
            System.out.println("Do you want to playagain? (Y/N)");
            String answer = sc.next();
            playagain = answer.equals("Y");
        }
        System.out.println("Well played,Hope we can see you next time");
    }


        public static int getrandN(int min, int max){
            return(int)(Math.random()*(max-min+1)+min);
        }




    }

