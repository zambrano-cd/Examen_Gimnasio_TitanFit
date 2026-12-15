package com.example.gimnasiotitanfit.model;

public class MembresiaDeluxe extends Membresia {
    private int sesionesNutricion;
    private String zonaRecuperacion;

    public MembresiaDeluxe() {
    }

    public MembresiaDeluxe(String codigo, int duracionMeses, String estado, Socio socio, int sesionesNutricion, String zonaRecuperacion) {
        super(codigo, "Deluxe", duracionMeses, estado, socio);
        this.sesionesNutricion = sesionesNutricion;
        this.zonaRecuperacion = zonaRecuperacion;
    }

    @Override
    public int calcularCostoTotal() {
        int costo = (65000 * getDuracionMeses()) + (8000 * sesionesNutricion);
        if (zonaRecuperacion.equals("Completo")) {
            costo = costo + 18000;
        } else {
            costo = costo + 10000;
        }
        return costo;
    }

    public int getSesionesNutricion() {
        return sesionesNutricion;
    }

    public void setSesionesNutricion(int sesionesNutricion) {
        this.sesionesNutricion = sesionesNutricion;
    }

    public String getZonaRecuperacion() {
        return zonaRecuperacion;
    }

    public void setZonaRecuperacion(String zonaRecuperacion) {
        this.zonaRecuperacion = zonaRecuperacion;
    }
}
