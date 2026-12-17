package cl.duoc.dogmaxxingtrainer.model;

public class LargeDog extends Dog {
    private int fuerza;
    private int proteccion;

    public LargeDog() {
    }

    public LargeDog(int chip, int idJugador, String nombre, String raza, int edadMeses, double pesoKg, double alturaCm, int nivel, int energia, int salud, int felicidad, int estado, int fuerza, int proteccion) {
        super(chip, idJugador, nombre, raza, edadMeses, pesoKg, alturaCm, nivel, energia, salud, felicidad, estado);
        this.fuerza = fuerza;
        this.proteccion = proteccion;
    }

    public int getFuerza() {
        return fuerza;
    }

    public void setFuerza(int fuerza) {
        this.fuerza = fuerza;
    }

    public int getProteccion() {
        return proteccion;
    }

    public void setProteccion(int proteccion) {
        this.proteccion = proteccion;
    }

    @Override
    public int calcularMonedas() {
        return 30 + fuerza / 10;
    }

    @Override
    public String getTipo() {
        return "grande";
    }
}
