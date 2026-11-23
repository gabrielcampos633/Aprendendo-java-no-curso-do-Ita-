import java.util.Scanner;
public class exercicio {

    public static void main(String[] args) { 
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int numero = scanner.nextInt();
        var keepVerify = true;
        while (true) { 
            System.out.println("Informe o número para verificação: ");
            var toVerify = scanner.nextInt();
            if (toVerify < numero) {
                System.out.println("O número informado é menor que o número digitado, informe outro número: ");
                continue;
            }
            var result = toVerify % numero;
            keepVerify = result == 0; 
            System.out.printf("%d %% %d = %d%n", toVerify, numero, result);
        }
    }
    }