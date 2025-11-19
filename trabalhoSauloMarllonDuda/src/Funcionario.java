public class Funcionario {

    //ATRIBUTOS
    private String nome;
    private String funcao;
    double salario;
    private int id;
    private static int count = 0;

    //MÉTODOS
    public Funcionario(String nome, String funcao, double salario) {
        this.nome = nome;
        this.funcao = funcao;
        this.salario = salario;
        this.id = ++count;
    }

    public void aplicarAumento(int percentual) {
        this.salario = this.salario + (this.salario * percentual)/100;
    }

    //GETTERS E SETTER DE CADA UM
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFuncao() {
        return funcao;
    }
    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public double getSalario() {
        return salario;
    }
    public void setSalario(double salario) {
        if (salario > 0) {
            this.salario = salario;
        }  else {
            System.out.println("Salário inválido");
        }
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Id: " + this.id + ", Nome:" + nome + ", Salario:" + salario;
    }

}