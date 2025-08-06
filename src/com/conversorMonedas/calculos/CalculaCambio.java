package com.conversorMonedas.calculos;

public class CalculaCambio {
    private double cambio;

    public double getCambio() {
        return cambio;
    }

    public void setCambio(double cambio, double valorConversion) {
        this.cambio = cambio * valorConversion;
    }
}
