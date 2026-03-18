import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double saldo =0.0, x =0.0;
        int temp =5;
        contaCorrente Conta = new contaCorrente(-99999.99);

        //Setando o dinheiro nos atributos de Conta
        System.out.printf("\nDigite o seu saldo: ");
        saldo = teclado.nextDouble();
        Conta.setDinheiro(saldo);
        //Verificação SE for maior do que -5000 roda.
        x = Conta.getDinheiro();
        if(x != -99999.99){
            while (temp != 0) {
                System.out.printf("\n1> Ver saldo\n2> Depositar\n3> Sacar\n0> Sair\n");
                temp = teclado.nextInt();
                if (temp == 0) {
                } else if (temp == 1) {
                    double aux = 0.0;
                    aux = Conta.getDinheiro();
                    System.out.printf("\nSaldo: %.2f", aux);
                } else if (temp == 2) {
                    double aux = 0.0;
                    System.out.printf("\nQuanto deseja depositar? ");
                    aux = teclado.nextDouble();
                    Conta.depositar(aux);
                } else if (temp == 3) {
                    double aux = 0.0;
                    System.out.printf("\nQuanto deseja sacar? ");
                    aux = teclado.nextDouble();
                    Conta.sacar(aux);
                }
            }
        }
        else
            return;
    }
}