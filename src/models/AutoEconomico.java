package models;

public class AutoEconomico extends Auto {

    public AutoEconomico(String modelo, String placa, double tarifaDiaria){
        super(modelo, placa, tarifaDiaria);
    }

    @Override
    public double calcularCostoAlquiler(int dias) {
        return getTarifaDiaria() * dias;
    }

    @Override
    public String getTipoAuto() {
        return "Auto Economico";
    }
}
