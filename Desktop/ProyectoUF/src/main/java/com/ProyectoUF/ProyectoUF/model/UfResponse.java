package com.ProyectoUF.ProyectoUF.model;

import java.util.List;

public class UfResponse {

    private List<Serie> serie;

    public List<Serie> getSerie() {
        return serie;
    }

    public void setSerie(List<Serie> serie) {
        this.serie = serie;
    }

    public static class Serie {
        private String fecha;
        private double valor;

        public String getFecha() {
            return fecha;
        }

        public void setFecha(String fecha) {
            this.fecha = fecha;
        }

        public double getValor() {
            return valor;
        }

        public void setValor(double valor) {
            this.valor = valor;
        }
    }
}