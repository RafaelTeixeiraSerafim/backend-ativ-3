package empregado;

public class EmpregadoTeste {

    public static void main(String[] args) {

        Empregado empregado1 = new Empregado("Rafael", "Teixeira Serafim", 2000);

        System.out.println(empregado1);
        System.out.println("Salário anual: R$ " + empregado1.getSalarioAnual());

        empregado1.setSalarioMensal(empregado1.getSalarioMensal() * 1.1);
        System.out.println("Salário anual após aumento: R$ " + empregado1.getSalarioAnual());

        System.out.println();

        Empregado empregado2 = new Empregado("Maria Joana", "Apolinario Ceron", 4500);

        System.out.println(empregado2);
        System.out.println("Salário anual: R$ " + empregado2.getSalarioAnual());

        empregado2.setSalarioMensal(empregado2.getSalarioMensal() * 1.1);
        System.out.println("Salário anual após aumento: R$ " + empregado2.getSalarioAnual());

    }
}
