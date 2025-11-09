package contaBancaria;

public class ContaBancaria {

	private double saldo;
	private double limite;

	public ContaBancaria(double valorSaldo, double valorLimite) {
		this.saldo = valorSaldo;
		this.limite = valorLimite;
	}

	public double getSaldo() {
		return this.saldo;
	}

	protected double getLimite() {
		return this.limite;
	}

	public double getSaldoComLimite() {
		return this.saldo + this.limite;
	}
	
	public boolean sacar(double valor) throws ContaException {
		if(valor > 500) {
			throw new ContaException ("Valor superior a R$ 500,00. Saque inválido");
		}
		if(valor <= 0) {
			throw new ContaException("Valor inválido para saque");
		}
		if((this.saldo + this.limite) < valor) {
			throw new ContaException("Saldo insuficiente");
		}
		this.saldo -= valor;
        return true;
	}
	
	public void depositar(double valor) throws ContaException {
        if (valor > 1000) {
            throw new ContaException("Valor superior a R$ 1.000,00. Depósito inválido");
        }

        if (valor <= 0) {
            throw new ContaException("Valor inválido de depósito.");
        }
        this.saldo += valor;
    }
}
