public class Operador extends Funcionario {

    private int horasExtras;

    public Operador(String nome, double salario, int horasExtras) {
        super(nome, "Operador", salario);
        this.horasExtras = horasExtras;
    }

    public void calcularHorasExtras() {
        this.horasExtras = horasExtras + 1;
    }

    @Override
    public String toString() {
        return super.toString() + ", Horas Extras: " + this.horasExtras;
    }
}
