package models;

import java.time.LocalDate;
import java.time.chrono.ChronoLocalDate;

public class Alquiler {

    private Auto auto;
    private String nombreCLiente;
    private int diasAlquiler;
    private LocalDate fechaAlquiler;
    private double costoTotal;

    public Alquiler(Auto auto, String nombreCLiente, int diasAlquiler) {
        this.auto = auto;
        this.nombreCLiente = nombreCLiente;
        this.diasAlquiler = diasAlquiler;
        this.fechaAlquiler = LocalDate.now();
        this.costoTotal = auto.calcularCostoAlquiler(diasAlquiler);
    }

    public Auto getAuto() {
        return auto;
    }

    public void setAuto(Auto auto) {
        this.auto = auto;
    }

    public String getNombreCLiente() {
        return nombreCLiente;
    }

    public void setNombreCLiente(String nombreCLiente) {
        this.nombreCLiente = nombreCLiente;
    }

    public int getDiasAlquiler() {
        return diasAlquiler;
    }

    public void setDiasAlquiler(int diasAlquiler) {
        this.diasAlquiler = diasAlquiler;
    }

    public LocalDate getFechaAlquiler() {
        return fechaAlquiler;
    }

    public void setFechaAlquiler(LocalDate fechaAlquiler) {
        this.fechaAlquiler = fechaAlquiler;
    }

    public double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(double costoTotal) {
        this.costoTotal = costoTotal;
    }

    public String getInformacionIngresos() {
        return "Cliente: " + nombreCLiente + " | " + auto.getModelo() +
                " | " + diasAlquiler + " dias | Total: $" + costoTotal;
    }

    @Override
    public String toString() {
        return "Cliente: " + nombreCLiente + " | Auto: " + auto.getModelo() +
                " (Placa: " + auto.getPlaca() + ") | Dias: " + diasAlquiler +
                " | Costo Total: $" + costoTotal + " | Fecha: " + fechaAlquiler;
    }
}
