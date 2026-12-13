package cl.duoc.dogmaxxingtrainer.model;

public class MediumDog extends Dog {
    private int resistencia;
    private int obediencia;

    public MediumDog() {
    }

    public MediumDog(int chip, int idJugador, String nombre, String raza, int edadMeses, double pesoKg, double alturaCm, int nivel, int energia, int salud, int felicidad, int estado, int monedasCalculadas, int resistencia, int obediencia) {
        super(chip, idJugador, nombre, raza, edadMeses, pesoKg, alturaCm, nivel, energia, salud, felicidad, estado, monedasCalculadas);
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
    public String getTipo() {
        return "mediano";
    }
}
