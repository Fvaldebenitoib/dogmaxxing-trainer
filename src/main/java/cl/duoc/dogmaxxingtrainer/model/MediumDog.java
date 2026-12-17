package cl.duoc.dogmaxxingtrainer.model;

public class MediumDog extends Dog implements Entrenable {
    private int resistencia;
    private int obediencia;

    public MediumDog() {
    }

    public MediumDog(int chip, Jugador jugador, String nombre, String raza, int edadMeses, double pesoKg, double alturaCm, int nivel, int energia, int salud, int felicidad, int estado, int resistencia, int obediencia) {
        super(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm, nivel, energia, salud, felicidad, estado);
        this.resistencia = resistencia;
        this.obediencia = obediencia;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public int getObediencia() {
        return obediencia;
    }

    public void setObediencia(int obediencia) {
        this.obediencia = obediencia;
    }

    @Override
    public void entrenar() {
        validarEditable();
        if(getEnergia() < 10){
            throw new IllegalArgumentException("Se necesitan 10 puntos de energía para entrenar");
        }
        if(resistencia >= 100){
            throw new IllegalArgumentException("La habilidad ya está al máximo");
        }
        resistencia = Math.min(100, resistencia + 5);
        setEnergia(getEnergia() - 10);
    }

    @Override
    public int calcularMonedas() {
        return 20 + resistencia / 10;
    }

    @Override
    public String getTipo() {
        return "mediano";
    }
}
