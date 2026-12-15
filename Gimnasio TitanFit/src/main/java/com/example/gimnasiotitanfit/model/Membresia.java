package com.example.gimnasiotitanfit.model;

public abstract class Membresia implements Facturable {

    private String codigo;
    private String tipo;
    private int duracionMeses;
    private String estado;
    private Socio socio;

    public Membresia() {
    }

    public Membresia(String codigo, String tipo, int duracionMeses, String estado, Socio socio) {
        this.codigo = codigo;
        this.tipo = tipo;
        this.duracionMeses = duracionMeses;
        this.estado = estado;
        this.socio = socio;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public int getDuracionMeses() {
        return duracionMeses;
    }

    public void setDuracionMeses(int duracionMeses) {
        this.duracionMeses = duracionMeses;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Socio getSocio() {
        return socio;
    }

    public void setSocio(Socio socio) {
        this.socio = socio;
    }


    @Override
    public int calcularCostoConDescuento(int cantidadMembresiasSocio) {
        int total = calcularCostoTotal();
        if (cantidadMembresiasSocio >= 3) {
            return (int) (total * 0.90);
        }
        return total;
    }
}
