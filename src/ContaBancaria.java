public class ContaBancaria {

    // atributos
    private String titular;
    private int numeroConta;
    private double saldo;

    // construtor
    public ContaBancaria(String titular, int numeroConta, double saldo) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0; // saldo inicial igual a zero
    }

    //getter end setter
    public String getTitular() {
        return this.titular;
    }
    public String setTitular() {
        return this.titular;
    }
    public int getNumeroConta() {
        return this.numeroConta;
    }
    public int setnumeroConta() {
        return this.numeroConta;
    }
    public double getSaldo() {
        return this.saldo;
    }
    public double setSaldo() {
        return this.saldo;
    }

    //metodos comportamentais
}