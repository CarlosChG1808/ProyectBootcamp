package models;

public class AutoLujo extends Auto{

    public AutoLujo(String modelo, String placa, double tarifaDiaria){
        super(modelo, placa, tarifaDiaria);
    }

    @Override
    public double calcularCostoAlquiler(int dias) {
        double costoBase = getTarifaDiaria() * dias;
        double recargoLujo = costoBase * 0.20;
        double seguro = 10.0 * dias;
        return costoBase + recargoLujo + seguro;
    }

    @Override
    public String getTipoAuto() {
        return "Auto de Lujo";
    }
}
