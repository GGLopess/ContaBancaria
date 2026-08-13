import static java.lang.IO.*;
void main() {
    ContaBancaria conta = new ContaBancaria("Gabriel Lopes", 500);
    println("Saldo atual: " + conta.getSaldo());
    conta.depositar(100);
    println("Saldo atual: " + conta.getSaldo());
    conta.sacar(50);
    println("Saldo atual: " + conta.getSaldo());
    conta.depositar(-20);
    println("Saldo atual: " + conta.getSaldo());
    conta.sacar(2000);
    println("Saldo atual: " + conta.getSaldo());
    conta.sacar(300);
    println("Saldo atual: " + conta.getSaldo());
}
