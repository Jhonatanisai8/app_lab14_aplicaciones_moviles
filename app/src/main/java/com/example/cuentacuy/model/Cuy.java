package com.example.cuentacuy.model;

public class Cuy {

    private String id;
    private String codigoCuy;
    private String raza;
    private String estadoSalud;

    public Cuy() {
    }

    public Cuy(String id, String codigoCuy, String raza, String estadoSalud) {
        this.id = id;
        this.codigoCuy = codigoCuy;
        this.raza = raza;
        this.estadoSalud = estadoSalud;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigoCuy() {
        return codigoCuy;
    }

    public void setCodigoCuy(String codigoCuy) {
        this.codigoCuy = codigoCuy;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getEstadoSalud() {
        return estadoSalud;
    }

    public void setEstadoSalud(String estadoSalud) {
        this.estadoSalud = estadoSalud;
    }

    public String getInformacion() {
        return "C\u00f3digo: " + codigoCuy + " | Raza: " + raza + " | Estado: " + estadoSalud;
    }
}
