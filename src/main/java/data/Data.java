package data;

import java.time.YearMonth;

public class Data {

    private int ano;
    private int mes;
    private int dia;

    public Data(int ano, int mes, int dia) {
        setAno(ano);
        setMes(mes);
        setDia(dia);
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        if (mes < 1 || mes > 12)
            throw new IllegalArgumentException("Mês deve estar entre 1 e 12");

        this.mes = mes;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        int maxDays = YearMonth.of(ano, mes).lengthOfMonth();

        if (dia < 1 || dia > maxDays)
            throw new IllegalArgumentException("Dia deve estar entre 1 e " + maxDays);

        this.dia = dia;
    }

    public void displayData() {
        System.out.println(dia + "/" + mes + "/" + ano);
    }
}
