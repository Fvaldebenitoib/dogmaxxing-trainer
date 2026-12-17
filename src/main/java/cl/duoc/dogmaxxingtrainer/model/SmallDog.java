package cl.duoc.dogmaxxingtrainer.model;

public class SmallDog extends Dog {
    private int agilidad;
    private int sociabilidad;

    public SmallDog() {
    }

    public SmallDog(int chip, int idJugador, String nombre, String raza, int edadMeses, double pesoKg, double alturaCm, int nivel, int energia, int salud, int felicidad, int estado, int agilidad, int sociabilidad) {
        super(chip, idJugador, nombre, raza, edadMeses, pesoKg, alturaCm, nivel, energia, salud, felicidad, estado);
        this.agilidad = agilidad;
        this.sociabilidad = sociabilidad;
    }

    public int getAgilidad() {
        return agilidad;
    }

    public void setAgilidad(int agilidad) {
        this.agilidad = agilidad;
    }

    public int getSociabilidad() {
        return sociabilidad;
    }

    public void setSociabilidad(int sociabilidad) {
        this.sociabilidad = sociabilidad;
    }

    @Override
    public int calcularMonedas() {
        return 10 + agilidad / 10;
    }

    @Override
    public String getTipo() {
        return "pequeno";
    }
}
