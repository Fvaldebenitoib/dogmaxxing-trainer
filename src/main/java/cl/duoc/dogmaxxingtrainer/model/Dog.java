package cl.duoc.dogmaxxingtrainer.model;

public abstract class Dog {
    private int chip;
    private int idJugador;
    private String nombre;
    private String raza;
    private int edadMeses;
    private double pesoKg;
    private double alturaCm;
    private int nivel;
    private int energia;
    private int salud;
    private int felicidad;
    private int estado;
    private int monedasCalculadas;

    public Dog() {
    }

    public Dog(int chip, int idJugador, String nombre, String raza, int edadMeses, double pesoKg, double alturaCm, int nivel, int energia, int salud, int felicidad, int estado, int monedasCalculadas) {
        this.chip = chip;
        this.idJugador = idJugador;
        this.nombre = nombre;
        this.raza = raza;
        this.edadMeses = edadMeses;
        this.pesoKg = pesoKg;
        this.alturaCm = alturaCm;
        this.nivel = nivel;
        this.energia = energia;
        this.salud = salud;
        this.felicidad = felicidad;
        this.estado = estado;
        this.monedasCalculadas = monedasCalculadas;
    }

    public int getChip() {
        return chip;
    }

    public void setChip(int chip) {
        this.chip = chip;
    }

    public int getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public int getEdadMeses() {
        return edadMeses;
    }

    public void setEdadMeses(int edadMeses) {
        this.edadMeses = edadMeses;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public double getAlturaCm() {
        return alturaCm;
    }

    public void setAlturaCm(double alturaCm) {
        this.alturaCm = alturaCm;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public int getSalud() {
        return salud;
    }

    public void setSalud(int salud) {
        this.salud = salud;
    }

    public int getFelicidad() {
        return felicidad;
    }

    public void setFelicidad(int felicidad) {
        this.felicidad = felicidad;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getMonedasCalculadas() {
        return monedasCalculadas;
    }

    public void setMonedasCalculadas(int monedasCalculadas) {
        this.monedasCalculadas = monedasCalculadas;
    }

    public abstract String getTipo();
}
