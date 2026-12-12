import java.util.Scanner;

public class Euclides {
    // Calcula el Máximo Común Divisor (MCD) de forma iterativa
    public static int calcularMCD(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int resto = a % b;
            a = b;
            b = resto;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

	System.out.print("Introduce el primer numero (resuelto main + rama-a): ");
        int num1 = scanner.nextInt();

        System.out.print("Introduce el segundo numero (version main + rama-b): ");
        int num2 = scanner.nextInt();

        int mcd = calcularMCD(num1, num2);
        System.out.println("El MCD de " + num1 + " y " + num2 + " es: " + mcd);

        scanner.close();
    }
}