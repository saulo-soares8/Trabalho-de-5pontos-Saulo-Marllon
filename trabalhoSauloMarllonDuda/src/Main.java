public class Main {
    public static void main(String[] args) {
        Funcionario func = new Operador("Fábio",   1000, 20);
        Funcionario func2 = new Operador("Paulo",  1350, 10);
        Funcionario func3 = new Operador("David",  1400, 5);
        Funcionario func4 = new Gerente("Saulo",   6575,10);
        Funcionario func5 = new Gerente("Marllon", 7999, 5);

        func.aplicarAumento(10);
        func2.aplicarAumento(10);
        func3.aplicarAumento(10);



        System.out.println(func);
        System.out.println(func2);
        System.out.println(func3);
        System.out.println(func4);
        System.out.println(func5);

    }
}