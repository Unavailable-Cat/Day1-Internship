import java.util.Scanner;
public class Task5 {
	public static void main(String[] args) {
        int choice;
        Scanner scanner=new Scanner(System.in);
        do{
            System.out.println("=========================");
            System.out.println("========Employee========");
            System.out.println("enter 1 to add employee");
            System.out.println("enter 2 to update employee");
            System.out.println("enter 3 to delete employee");
            System.out.println("enter 4 to exit");
            System.out.print("enter your choice: ");
            choice= scanner.nextInt();
            switch(choice){
                case 1:
                    System.out.println("add Employee");
                    break;
                case 2:
                    System.out.println("update Employee");
                    break;
                case 3:
                    System.out.println("delete Employee");
                    break;
                case 4:
                    System.out.println("exited");
                    break;
                default:
                    System.out.println("invalid input");
                    break;
            }
        }while(choice!=4);
        scanner.close();
    }
}
