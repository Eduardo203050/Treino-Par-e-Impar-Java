import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        int num1, num2;
        String choose;

        while (true) {
            System.out.print("Imforme o primeiro numero: ");
            num1 = scanner.nextInt();
            System.out.print("Informe o segundo numero: ");
            num2 = scanner.nextInt();

            if (num1 >= num2) {
                System.out.println("O segundo valor deve ser maior que o primeiro");
            } else break;
        }


        while (true) {

            System.out.print("Par ou impar: ");
            choose = scanner.next();

            if (choose.equalsIgnoreCase("par")) {
                for (var i = num2; i >= num1; i--) {
                    if (i % 2 != 0) continue;
                    System.out.println(i);
                }break;
            } else if (choose.equalsIgnoreCase("impar")) {
                for (var i = num2; i >= num1; i--) {
                    if (i % 2 == 0) continue;
                    System.out.println(i);
                }break;
            } else {
                System.out.println("Opção invalida");
            }
        }


    }
}

