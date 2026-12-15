package com.example.gimnasiotitanfit.model;



public class MembresiaBasica extends Membresia {
    private String accesoMusculacion;
    private String horarioPermitido;

    public MembresiaBasica(String codigo, String tipo, int duracionMeses, String estado, Socio socio) {
        super(codigo, tipo, duracionMeses, estado, socio);
    }

    public MembresiaBasica(String codigo, int duracionMeses, String estado, Socio socio, String accesoMusculacion, String horarioPermitido) {
        super(codigo, "Basica", duracionMeses, estado, socio);
        this.accesoMusculacion = accesoMusculacion;
        this.horarioPermitido = horarioPermitido;
    }

    @Override
    public int calcularCostoTotal() {
        int costo = 25000 * getDuracionMeses();
        if (horarioPermitido.equals("Completo")) {
            costo = costo + (5000 * getDuracionMeses());
        }
        return costo;
    }

    public String getHorarioPermitido() {
        return horarioPermitido;
    }

    public void setHorarioPermitido(String horarioPermitido) {
        this.horarioPermitido = horarioPermitido;
    }

    public String getAccesoMusculacion() {
        return accesoMusculacion;
    }

    public void setAccesoMusculacion(String accesoMusculacion) {
        this.accesoMusculacion = accesoMusculacion;
    }
}
