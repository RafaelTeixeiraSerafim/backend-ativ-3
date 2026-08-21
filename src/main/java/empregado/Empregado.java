package empregado;

public class Empregado {

    private String nome;
    private String sobrenome;
    private double salarioMensal;

    public Empregado(String nome, String sobrenome, double salarioMensal) {
        setNome(nome);
        setSobrenome(sobrenome);
        setSalarioMensal(salarioMensal);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty())
            throw new IllegalArgumentException("Nome não pode estar vazio");

        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        if (sobrenome == null || sobrenome.trim().isEmpty())
            throw new IllegalArgumentException("Sobrenome não pode estar vazio");

        this.sobrenome = sobrenome;
    }

    public double getSalarioMensal() {
        return salarioMensal;
    }

    public void setSalarioMensal(double salarioMensal) {
        if (salarioMensal < 0)
            throw new IllegalArgumentException("Salário mensal não pode ser menor que zero");

        this.salarioMensal = salarioMensal;
    }

    @Override
    public String toString() {
        return "Empregado{" +
                "nome='" + nome + '\'' +
                ", sobrenome='" + sobrenome + '\'' +
                ", salarioMensal=" + salarioMensal +
                '}';
    }

    public double getSalarioAnual() {
        return salarioMensal * 13;
    }
}
