package fatura;

public class FaturaTeste {

    public static void main(String[] args) {
        Fatura fatura1 = new Fatura("1", "Primeira fatura", 4, 2.5);
        System.out.println(fatura1);
        System.out.println("Total fatura: " + fatura1.getTotalFatura());

        Fatura fatura2 = new Fatura("2", "Segunda fatura", 2, 7.5);
        System.out.println(fatura2);
        System.out.println("Total fatura: " + fatura2.getTotalFatura());
    }
}
