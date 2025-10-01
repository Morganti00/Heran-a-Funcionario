package Heranca.Funcionario;

public class Atendente extends Funcionario {
	private double ajudadeCusto;

	public Atendente(String nome, double salario, String cpf, String cargo, String departamento, double ajudadeCusto) {
		super(nome, cpf, salario, cargo, departamento);
		this.ajudadeCusto = ajudadeCusto;
	}

	public double getAjudadeCusto() {
		return ajudadeCusto;
	}

	public void setCpf(double ajudadeCusto) {
		this.ajudadeCusto = ajudadeCusto;
	}
}
