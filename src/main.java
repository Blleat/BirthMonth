import java.util.Scanner;
public class main {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int birthMonth = 0;
        int trash = 0;


        System.out.print("Enter your birth month [1-12]: ");

        if(in.hasNextInt()) {
            birthMonth = in.nextInt();
             if (birthMonth >= 1 && birthMonth <= 12) {

                System.out.println("Your Birth month is: " + birthMonth);
            }

             else {
                System.out.println("You entered an incorrect month value: " + birthMonth);
            }
        }

        else {

            System.out.println("Enter a integer");
        }


    }
}
