package cl.duoc.dogmaxxingtrainer.model;

public class Jugador {
    private int idJugador;
    private String usuario;
    private int nivel;
    private int monedas;

    public Jugador() {
    }

    public Jugador(int idJugador, String usuario, int nivel, int monedas) {
        this.idJugador = idJugador;
        this.usuario = usuario;
        this.nivel = nivel;
        this.monedas = monedas;
    }

    public int getIdJugador() {
        return idJugador;
    }

    public void setIdJugador(int idJugador) {
        this.idJugador = idJugador;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public int getMonedas() {
        return monedas;
    }

    public void setMonedas(int monedas) {
        this.monedas = monedas;
    }
}
