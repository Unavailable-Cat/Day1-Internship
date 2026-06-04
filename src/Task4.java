import java.util.Scanner;
public class Task4 {
	public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int age=scanner.nextInt();
        System.out.print("the age is "+age +" and the person is ");
        if(age<18){
            System.out.println("Not Eligible");
        } else if (age>=18 && age<60) {
            System.out.println("Eligible");
        }
        else{
            System.out.println("Senior citizen");
        }
        scanner.close();
    }
}
