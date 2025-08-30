import java.util.Scanner;
public class Bankingprocess {

   static  Scanner scanner= new Scanner(System.in);

    public static void main(String[] args) {

        //java banking program for beginners

        //Declare variables
        
        double balance = 0;
        boolean isRunning = true;
        int choice;

        //display Menue
        while(isRunning){
        System.out.println("***************");
        System.out.println("Banking Program");
        System.out.println("***************");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("***************");

        //get and process users choice
        System.out.println("Enter your choice (1-4):");
        choice = scanner.nextInt();

        switch (choice) {
            case 1 -> showBalance(balance);
            case 2 -> balance += deposit() ;
            case 3 -> balance -= withdraw(balance);
            case 4 -> isRunning = false;
            default -> System.out.println("INVALID CHOICE");
        }
            
        }
        //deposite()


                
           

        

        //withdraw()

        //exit Message
    System.out.println("***************************");    
    System.out.println("Thank you! Have a nice day!");
    System.out.println("***************************");

        scanner.close();
    }
   //show balance
    static void showBalance(double balance) {
         System.out.println("***************");
         System.out.printf("Rs.%.2f\n", balance);
    }
   //deposite
    static double deposit() {

        double amount;

        System.out.print("Enter an amount to be deposited");
        amount = scanner.nextDouble();

        if (amount < 0) {
            System.out.println("Aount Can't be Negative");
            return 0;
        }
        else{
            return amount;

        }

    }
   //withdraw
    static double withdraw(double balance){

        double amount;

        System.out.print("Enter amount to be withdrawn");
        amount = scanner.nextDouble();

        if (amount > balance) {
            System.out.print("INSUFFICIENT FUNDS");
            return 0;
            
        }
        else if (amount < 0) {
            System.out.print("Amount Cant't Negative");
            return 0;
            
        }
        else{
            return amount;
        }


    }
}