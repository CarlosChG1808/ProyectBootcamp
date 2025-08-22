package service;

import models.Alquiler;
import models.Auto;

import java.util.ArrayList;
import java.util.List;

public class AgenciaAlquiler {

    private List<Auto> autosDisponibles = new ArrayList<>();
    private List<Alquiler> alquileresActivos = new ArrayList<>();
    private List<Alquiler> historialAlquileres = new ArrayList<>();

    public void agregarAuto(Auto auto){
        autosDisponibles.add(auto);
    }

    public List<String> obtenerAutosDisponibles(){
        List<String> informacion = new ArrayList<>();
        if (autosDisponibles.isEmpty()){
            informacion.add("No hay autos disponibles");
        } else {
            for (Auto auto : autosDisponibles){
                informacion.add(auto.toString());
            }
        }
        return informacion;
    }

    public boolean alquilarAuto(String placa, String nombreCLiente, int dias){
        Auto autoParaAlquilar = null;
    for (Auto auto : autosDisponibles){
        if (auto.getPlaca().equalsIgnoreCase(placa)) {
            autoParaAlquilar = auto;
            break;
        }
    }
    if (autoParaAlquilar != null){
        autosDisponibles.remove(autoParaAlquilar);
        Alquiler alquiler = new Alquiler(autoParaAlquilar, nombreCLiente, dias);
        alquileresActivos.add(alquiler);
        return true;
    }
    return false;
    }

    public boolean devolverAuto(String placa){
        Alquiler alquilerParaDevolver = null;
        for (Alquiler alquiler : alquileresActivos){
            if(alquiler.getAuto().getPlaca().equalsIgnoreCase(placa)){
                alquilerParaDevolver = alquiler;
                break;
            }
        }

        if(alquilerParaDevolver != null){
            alquileresActivos.remove(alquilerParaDevolver);
            autosDisponibles.add(alquilerParaDevolver.getAuto());
            historialAlquileres.add(alquilerParaDevolver);
            return true;
        }
        return false;
    }

    public List<String> obtenerAlquileresActivos(){
        List<String> alquileres = new ArrayList<>();
        if(alquileresActivos.isEmpty()){
            alquileres.add("No hay alquileres activos");
        } else {
            for (Alquiler alquiler : alquileresActivos){
                alquileres.add(alquiler.toString());
            }
        }
        return alquileres;
    }

    public double obtenerIngresosTotales(){
        double total = 0;
        for (Alquiler alquiler : historialAlquileres){
            total += alquiler.getCostoTotal();
        }
        return total;
    }

    public List<String> obtenerReporteIngresos(){
        List<String> reporte = new ArrayList<>();
        if(historialAlquileres.isEmpty()){
            reporte.add("No hay historial de alquileres");
        } else {
            for (Alquiler alquiler : historialAlquileres){
                reporte.add(alquiler.getInformacionIngresos());
            }
        }
        return reporte;
    }
}

