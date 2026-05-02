import java.util.Scanner;

public class Main {

    public static void main(String[] args ){

        Scanner sc = new Scanner(System.in);


        System.out.println("=== CALCULADORA JAVA ===");

        System.out.println("Introduce el primer numero");
        double num1 = sc.nextDouble();

        System.out.println("Introduce el segundo numero");
        double num2 = sc.nextDouble();

        System.out.println("Elije oreracion  +  -  /  * ");
        String op = sc.next();

        double resultado = 0;

        switch (op) {
            case "+":
                resultado = num1 + num2;
                
                break;

            case "-":
                resultado = num1 - num2;
                break;
            case "*":
                resultado = num1 * num2;
                break;
            case "/":
            if (num2 !=0 ) {
                resultado = num1 / num2;
            } else {
                System.out.println("Operacion no valida");
                return;
            }
             
        }
        System.out.println("Resultado: " + resultado);
            
    }
}

