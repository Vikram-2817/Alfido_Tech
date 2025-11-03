import java.util.Scanner;
public class calculator{
    public static void main(String[] args) {
        try (Scanner scan = new Scanner(System.in)) {

            System.out.print("Enter the 1st number : ");
            int num1 = scan.nextInt();
            
            System.out.print("Enter the operation : ");
            char ch = scan.next().charAt(0);

            System.out.print("Enter the 2nd number : ");
            int num2 = scan.nextInt();
            double divide = (double)num1/num2;
            
            switch (ch) {
                case '+' -> System.out.println(num1+num2);
                case '-' -> System.out.println(num1-num2);
                case '*' -> System.out.println(num1*num2);
                case '/' -> {
                    if(num2==0){
                        System.out.println("Division by zero cannot be done");
                    }
                    else{
                        System.out.println(divide);
                    
                    }
                }
                default -> System.out.println("Invalid Operation");
            }
        }
    }
}
