import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        int balance = 100;
        int bet;
        int payout;
        int newBalance = 0;
        String[] row;
        String playAgain;
        String[] emoji = {"😒","👍","😊","😎","😍"};

        System.out.println("----------------------------");
        System.out.println("Welcome to Java Slot Machine");
        System.out.println("----------------------------");

        String instructions = """
                1. A random 3 emojis will be selected from ["😒","👍","😊","😎","😍"]
                2. If your spin got all 3 matched then you will win money on basis of the symbol
                3. For the partial win you get 2 consecutive emoji of same type
                Note:- even though you got 1st and 3rd same you are not going to win !
                """;

        System.out.println("Here are the instructions for the Java Slot Machine: " + instructions);
        while(balance > 0){

            System.out.println("Your current balance is $" + balance);
            System.out.print("Enter the amount you want to bet: ");
            bet = Integer.parseInt(sc.nextLine());

            if(bet > balance){
                System.out.println("Insufficient Funds.!!!");
                continue;
            }else if(bet <= 0){
                System.out.println("Your bet should be more than zero");
                continue;
            }else{
                balance -= bet;
            }

            row = spinRow(emoji);
            Thread.sleep(2000);
            printRow(row);
            payout = getPayout(row, bet);
            balance += payout;
            newBalance += payout;

            System.out.print("Do you want to play again(Y/N): ");
            playAgain = sc.nextLine().toUpperCase();
            if(!playAgain.equals("Y")){
                break;
            }
        }
        if(newBalance > balance) {
            System.out.println("You have won an amount of $" + (newBalance - balance));
        }
        System.out.println("You Quit the Game with a total balance of $" + balance);
    }
    static String[] spinRow(String[] emoji) {

        Random rand = new Random();

        String[] row = new String[3];
        System.out.println("spinning...");
        for(int i = 0;i < 3;i++){
            row[i] = emoji[rand.nextInt(emoji.length)];
        }
        return row;
    }
    static void printRow(String[] row){
        System.out.println(" " + String.join(" | ", row));
    }
    static int getPayout(String[] row, int bet){
        int payout = 0;

        if(row[0].equals(row[1]) && row[1].equals(row[2])) {
            System.out.println("That's a Jackpot ...!!!, You Won ");
            switch(row[0]){
                case "😒" -> payout = bet * 3;
                case "👍" -> payout = bet * 4;
                case "😊" -> payout = bet * 5;
                case "😎" -> payout = bet * 10;
                case "😍" -> payout = bet * 20;
                default -> System.out.println("Invalid String");
            }
        }else if((row[0].equals(row[1]) || row[1].equals(row[2]))){
            System.out.println("You have Won partially...");
            switch(row[1]) {
                case "😒" -> payout = bet;
                case "👍" -> payout = bet * 2;
                case "😊" -> payout = bet * 3;
                case "😎" -> payout = bet * 4;
                case "😍" -> payout = bet * 5;
                default -> System.out.println("Invalid String");
            }
        } else {
            System.out.println("You lose...");
        }
        return payout ;
    }
}
