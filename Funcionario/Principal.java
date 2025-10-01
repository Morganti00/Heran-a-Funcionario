package Heranca.Funcionario;


public class Principal {

	public static void main(String[] args) {

		Funcionario funcionario = new Funcionario("João da Silva", "(11) 99999-9999", 1200.00, "Funcionario", "SESI");
		System.out.println("Nome:" + funcionario.getNome());
		System.out.println("CPF:" + funcionario.getCPF());
		System.out.println("Salario:" + funcionario.getSalario());
		System.out.println("Cargo:" + funcionario.getCargo());
		System.out.println("Departamento:" + funcionario.getDepartamento());

		Atendente atendente = new Atendente("João da Silva", 1200.00, "(11)99999-9999", "00000-00000", "12.560.340",
				1300.00);
		System.out.println("\nAtendente:");
		System.out.println("Nome:" + atendente.getNome());
		System.out.println("Salario:" + atendente.getSalario());
		System.out.println("CPF:" + atendente.getCPF());
		System.out.println("cargo" + atendente.getCargo());
		System.out.println("Departamento" + atendente.getDepartamento());

		Gerente gerente = new Gerente("João", "123-560.900", 1200.00, "Gerente", "SESI", "Plano de saude", 100000.00);
		System.out.println("\nGerente:");
		System.out.println("Nome:" + gerente.getNome());
		System.out.println("Salario:" + gerente.getSalario());
		System.out.println("CPF:" + gerente.getCPF());
		System.out.println("Cargo:" + gerente.getCargo());
		System.out.println("Departamento:" + gerente.getDepartamento());
		System.out.println("Beneficios:" + gerente.getBeneficios());
		System.out.println("Premiacao:" + gerente.getPremiacao());

	}

}
