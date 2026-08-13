import static java.lang.IO.*;
public class ContaBancaria {
    //Atributos da classe
    private String titular;
    private double saldo;
    private double limite;

    public double getLimite() {
        return limite;
    }
    public double getSaldo() {
        return saldo;
    }

    //Metodo construtor
    public ContaBancaria(String titular, double limite) {
        this.titular = titular;
        this.saldo = 0;
        this.limite = limite;
    }

    //Metodos da classe
    public void depositar(double valor) {
        if (valor > 0){
            saldo += valor;
        } else {
            println("O valor do deposito é invalido.");
        }
    }
    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo + limite){
            saldo -= valor;
        } else if (valor < 0) {
            println("O valor do saque é invalido.");
        }else if (valor > saldo + limite) {
            println("O saldo total é menor que o valor do saque!");
        }
    }
}