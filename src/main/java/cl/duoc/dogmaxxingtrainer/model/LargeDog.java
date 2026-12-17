package cl.duoc.dogmaxxingtrainer.model;

public class LargeDog extends Dog implements Entrenable {
    private int fuerza;
    private int proteccion;

    public LargeDog() {
    }

    public LargeDog(int chip, Jugador jugador, String nombre, String raza, int edadMeses, double pesoKg, double alturaCm, int nivel, int energia, int salud, int felicidad, int estado, int fuerza, int proteccion) {
        super(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm, nivel, energia, salud, felicidad, estado);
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
    public void entrenar() {
        validarEditable();
        if(getEnergia() < 10){
            throw new IllegalArgumentException("Se necesitan 10 puntos de energía para entrenar");
        }
        if(fuerza >= 100){
            throw new IllegalArgumentException("La habilidad ya está al máximo");
        }
        fuerza = Math.min(100, fuerza + 5);
        setEnergia(getEnergia() - 10);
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
