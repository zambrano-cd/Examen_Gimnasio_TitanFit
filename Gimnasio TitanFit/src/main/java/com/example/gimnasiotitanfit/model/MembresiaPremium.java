package com.example.gimnasiotitanfit.model;

public class MembresiaPremium extends Membresia {
    private int clasesGrupales;
    private String entrenadorPersonal;

    public MembresiaPremium(String codigo, String tipo, int duracionMeses, String estado, Socio socio) {
        super(codigo, tipo, duracionMeses, estado, socio);
    }

    public MembresiaPremium(String codigo, int duracionMeses, String estado, Socio socio, int clasesGrupales, String entrenadorPersonal) {
        super(codigo, "Premium", duracionMeses, estado, socio);
        this.clasesGrupales = clasesGrupales;
        this.entrenadorPersonal = entrenadorPersonal;
    }

    @Override
    public int calcularCostoTotal() {
        int costo = 40000 * getDuracionMeses();
        if (entrenadorPersonal.equals("Si")) {
            costo = costo + (15000 * getDuracionMeses());
        }
        return costo;
    }

    public int getClasesGrupales() {
        return clasesGrupales;
    }

    public void setClasesGrupales(int clasesGrupales) {
        this.clasesGrupales = clasesGrupales;
    }

    public String getEntrenadorPersonal() {
        return entrenadorPersonal;
    }

    public void setEntrenadorPersonal(String entrenadorPersonal) {
        this.entrenadorPersonal = entrenadorPersonal;
    }
}
