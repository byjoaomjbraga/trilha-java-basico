import java.util.Locale;
import java.util.Scanner;

public class ContaTerminal {

    public static void main(String[] args) {

        int numero;
        String agencia;
        String nomeCliente;
        double saldo;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Por favor, digite o número da Conta!");
        numero = scanner.nextInt();

        System.out.println("Por favor, digite o número da Agência!");
        agencia = scanner.next();

        scanner.nextLine();

        System.out.println("Por favor, digite o nome do Cliente!");
        nomeCliente = scanner.nextLine();

        System.out.println("Por favor, digite o saldo!");
        String saldoTexto = scanner.next().replace(',', '.');
        saldo = Double.parseDouble(saldoTexto);

        String mensagem = "Olá " + nomeCliente
                + ", obrigado por criar uma conta em nosso banco, sua agência é " + agencia
                + ", conta " + numero + " e seu saldo "
                + String.format(Locale.US, "%.2f", saldo)
                + " já está disponível para saque";

        System.out.println(mensagem);

        scanner.close();
    }
}
