package data;

public class DataTeste {

    public static void main(String[] args) {
        Data data1 = new Data(2026, 8, 20);
        data1.displayData();

        Data data2 = new Data(2006, 6, 6);
        data2.displayData();

        Data data3 = new Data(2024, 2, 29);
        data3.displayData();

        try {
            new Data(2008, 4, 31);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new Data(2023, 2, 29);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
