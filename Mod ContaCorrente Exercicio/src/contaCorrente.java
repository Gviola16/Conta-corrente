import java.util.Scanner;
public class contaCorrente {
    private double dinheiro;

    public contaCorrente(double dinheiro) {
        this.dinheiro = dinheiro;
    }
    public boolean setDinheiro(double dinheiro) {
        if (dinheiro < -5000.0){
            System.out.println("\nSaldo muito negativo para operações!\n");
            return false;
        }
        else {
            this.dinheiro = dinheiro;
            return true;
        }
    }
    public double getDinheiro() {
        return this.dinheiro;
    }
    public void depositar(double aux){
        this.dinheiro+=aux;
    }
    public void sacar(double aux){
        if(aux>0 && dinheiro>=(aux+1.5)){
            aux+=1.5;
            this.dinheiro -= aux;
        }
        else{
            System.out.println("\nSaldo insuficiente para a operação!\n");
        }
    }
}
