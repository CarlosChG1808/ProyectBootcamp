package models;

public abstract class Auto {

    private String modelo;
    private String placa;
    private double tarifaDiaria;

    public Auto() {
    }

    public Auto(String modelo, String placa, double tarifaDiaria) {
        this.modelo = modelo;
        this.placa = placa;
        this.tarifaDiaria = tarifaDiaria;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getTarifaDiaria() {
        return tarifaDiaria;
    }

    public void setTarifaDiaria(double tarifaDiaria) {
        this.tarifaDiaria = tarifaDiaria;
    }

    public abstract double calcularCostoAlquiler(int dias);

    public abstract  String getTipoAuto();

    @Override
    public String toString() {
        return getTipoAuto() + " - " + modelo + " (Placa: " + placa + ") - $" + tarifaDiaria + "/dia";
    }
}
