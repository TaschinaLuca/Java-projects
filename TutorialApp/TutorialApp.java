import java.util.Scanner;

class TutorialApp {
    public static void main(String[] args){
        System.out.println("Choose the execution mode: ");
        System.out.println("1. Administrator");
        System.out.println("2. User");
        
        Scanner scanner = new Scanner(System.in);
        int option = scanner.nextInt();

        if(option == 1)Administator.AdminMain(scanner);
        else if(option == 2)User.UserMain(scanner);
        else System.out.println("Not a valid option !");

        scanner.close();
    }
}
