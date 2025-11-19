import java.util.Arrays;

public class GerenciadorFuncionarios {

    private Funcionario[] funcionarios = new Funcionario[50];

    public GerenciadorFuncionarios(Funcionario[] funcionarios) {
        this.funcionarios = funcionarios;
    }

    public void adicionarFuncionario(Funcionario funcionario) {
        for (int i = 0; i < this.funcionarios.length; i++) {
            if (this.funcionarios[i] == null) {
                this.funcionarios[i] = funcionario;
                System.out.printf("Funcionário %s adicionado com sucesso!\n", funcionario.getNome());
                return;
            }
        }
    }

    public void removerFuncionario(String nome) {
        for( int i = 0; i < this.funcionarios.length; i++) {
            if (funcionarios[i] != null && funcionarios[i].getNome().equalsIgnoreCase(nome)) {
                this.funcionarios[i] = null;
                System.out.println("funcionário" + nome + " removido com sucesso!");
            }
        }

    }

    public void listarFuncionarios() {

    }


    public void buscarPorNome(String nome) {

    }


    public void calcularTotalSalarios() {

    }


    public void buscarPorFuncao(String funcao) {
        this.buscarPorFuncao(funcao);
        System.out.println(funcao);

    }


    public void aplicarAumentoGeral(double percentual){
        aplicarAumentoGeral(percentual * 10);
        this.aplicarAumentoGeral(percentual * 10);


    }



}