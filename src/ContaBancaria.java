public class ContaBancaria {

    private String titular;
    private double saldo;

    public void setDados(String titular, double saldo) {
        if (saldo < 0) {
            System.out.printf("Saldo não pode ser negativo!%n");
            return;
        }
        this.titular = titular;
        this.saldo = saldo;
    }

    public void getDados() {
        System.out.printf("Titular: %s%nSaldo: %.2f%n", titular, saldo);
    }

    public void sacar(double saldo) {
        if (this.saldo < saldo) {
            System.out.printf("Saldo insuficiente!%n");
            return;
        }
        this.saldo -= saldo;
        System.out.printf("Saque realizado com sucesso!%nNovo saldo: %.2f%n", this.saldo);
    }
}
