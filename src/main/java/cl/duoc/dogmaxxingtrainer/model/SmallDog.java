package cl.duoc.dogmaxxingtrainer.model;

public class SmallDog extends Dog implements Entrenable {
    private int agilidad;
    private int sociabilidad;

    public SmallDog() {
    }

    public SmallDog(int chip, Jugador jugador, String nombre, String raza, int edadMeses, double pesoKg, double alturaCm, int nivel, int energia, int salud, int felicidad, int estado, int agilidad, int sociabilidad) {
        super(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm, nivel, energia, salud, felicidad, estado);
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
    public void entrenar() {
        validarEditable();
        if(getEnergia() < 10){
            throw new IllegalArgumentException("Se necesitan 10 puntos de energía para entrenar");
        }
        if(agilidad >= 100){
            throw new IllegalArgumentException("La habilidad ya está al máximo");
        }
        agilidad = Math.min(100, agilidad + 5);
        setEnergia(getEnergia() - 10);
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
