

class Calculator{
    static int add(int a ,int b){
        return a+b;
    }
    static int substract(int a,int b){
        return a-b;
    }
    static int multiply(int a , int b){
        return a*b;
    }
    static float divide(float a, float b){
        return a/b;
    }
    static int modulus(int a,int b){
        return a%b;
    }
}

public class Task3 {
    public static void main(String[] args) {
        System.out.println(Calculator.add(1,8));
        System.out.println(Calculator.substract(3,5));
        System.out.println(Calculator.multiply(5,9));
        System.out.println(Calculator.divide(11,2));
        System.out.println(Calculator.modulus(7,5));
    }
}


