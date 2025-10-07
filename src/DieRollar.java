import java.util.Random;

public class DieRollar {
    public static void main(String[] args) {
        Random gen = new Random();

        int die1 = 0;
        int die2 = 1;
        int die3 = 2;

        int dieRoll = die1 + die2 + die3;
        int rollNum = 0;

        System.out.println("Roll:         Die1 Die2 Die3  Sum");
        System.out.println("------------------------------");

        while (die1 != die2 || die2 != die3 || die1 != die3) {
            die1 = gen.nextInt(6) + 1;
            die2 = gen.nextInt(6) + 1;
            die3 = gen.nextInt(6) + 1;
            dieRoll = die1 + die2 + die3;
            rollNum++;


            System.out.printf("Roll%d:      %4d %4d %4d  %4d\n", rollNum, die1, die2, die3, dieRoll);

        }

            System.out.printf("--------------------------------");


    }
}


