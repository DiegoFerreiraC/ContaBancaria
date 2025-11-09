package contaBancaria;

import java.util.Scanner;

public class MenuConta {
	public static void main(String[] args) {

		ContaBancaria a = new ContaBancaria(300.00, 300.00);

		Scanner sc = new Scanner(System.in);
		
		int escolha = 0;
		
		System.out.println("========= BEM VINDO AO BANCO =========\n");
		System.out.println("Saldo inicial: R$ " + a.getSaldo() + "\nLimite: R$ " + a.getLimite()+ "\nSaldo + Limite: R$ " + a.getSaldoComLimite());

		while (escolha != 3) {
			System.out.println("\nOlá! O que deseja realizar? \n 1. Sacar \n 2. Depositar \n 3. Sair");
			escolha = sc.nextInt();

			try {
				if (escolha == 1) {
					System.out.println("Quanto deseja Sacar?");
					double valor = sc.nextDouble();
					a.sacar(valor);
					System.out.println("Saque realizado com sucesso!");
					System.out.println("\nSaldo atual: R$ " + a.getSaldo() + "\nSaldo + Limite: R$ " + a.getSaldoComLimite());

				} else if (escolha == 2) {
					System.out.println("Quanto deseja Depositar?");
					double deposito = sc.nextDouble();
					a.depositar(deposito);
					System.out.println("Depósito realizado com sucesso!");
					System.out.println("Saldo atual: R$ " + a.getSaldo() + "\nSaldo + Limite: R$ " + a.getSaldoComLimite());
					
				} else if (escolha == 3) {
	                    System.out.println("Saindo...");
				} else {
					throw new ContaException("Escolha inválida!");
				}
			} catch (ContaException e) {
				System.out.println("Erro: " + e.getMessage());
			}
		}

	}
}
