import java.util.Scanner;


public class main {

    public static void main(String args[]){

        //JAVA BANKING PROGRAM

        //DECLARE VARIABLES

        Scanner scanner = new Scanner(System.in);
        double balence;
        boolean isRunning = true;
        int choice;


        //DISPLAY MENU 

        System.out.pritnln("******************");
        System.out.println("BANKING PROGRAM");
        System.out.pritnln("******************");
        System.out.println("1. Show Balence");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("******************");



        //GERT AND PROCESS USERS CHOICE

        System.out.print("Enter yout choice(1-4): ");
        choice = scanner.nextInt();

        switch(choice){
            case 1 -> System.out.println("SHOW BALANCE");
            case 2 -> System.out.println("DEPOSIT");
            case 3 -> System.out.println("WITHDRAW");
            case 4 -> isRunning = false;
            default -> System.out.println("INVALID CHOICE");
            
        }




        //showbalence()

        //deposit()

        //withdraw()

        //EXIT MASSAGE 



    }


}