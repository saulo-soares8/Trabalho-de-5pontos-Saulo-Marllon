public class Gerente extends Funcionario {

    private double bonus;

    private final int AUMENTO = 2;
    private static final String FUNCAO = "Gerente";

    public Gerente(String nome, double salario, double bonus) {
        super(nome, "Gerente", salario);
        this.bonus = bonus;
    }

    @Override
    public void aplicarAumento(int percentual) {
        aplicarAumento(percentual * AUMENTO);
    }

    public double getSalario() {
        this.salario = salario + AUMENTO;
        return salario;
    }

    @Override
    public String toString() {
        return super.toString() + ", Bonus: " + this.bonus;
    }

}