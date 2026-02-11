import java.util.Scanner;

public class CalculatorApp {
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);
        Calculator calc = new Calculator();
        boolean keepGoing = true;

        while  (keepGoing) {
            System.out.println("Enter the first value: ");
            double a = kbd.nextDouble();
            System.out.println("Enter the Operator (+, -, *, /): ");
            char ops = kbd.next().charAt(0);
            System.out.println("Enter the second value: ");
            double b = kbd.nextDouble();

            try{
            double result;
            switch(ops){
                case '+':
                    result = calc.add(a,b);
                    System.out.println("The result " + result);
                    break;
                case '-':
                    result = calc.sub(a,b);
                    System.out.println("The result " + result);
                    break;
                case '*':
                    result= calc.mul(a, b);
                    System.out.println("The result " + result);
                    break;
                case '/':
                    result = calc.div(a,b);
                    System.out.println("The result " + result);
                    break;
                    default:
                        System.out.println("Invalid input");
            }

            }catch(ArithmeticException e){
                System.out.println(e.getMessage());
            }

            System.out.println("Do you want to continue? [Y/N]");
            keepGoing = kbd.next().charAt(0) == 'y';

        }
        System.out.println("Program terminated");
        kbd.close();
    }
}
