package cl.duoc.dogmaxxingtrainer.repository;

import cl.duoc.dogmaxxingtrainer.model.*;
import cl.duoc.dogmaxxingtrainer.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;

public class DogRepository {
    private Connection coneLocal;

    public DogRepository() {
    }

    // CRUD
    public boolean agregarPerro(Dog p) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            if(coneLocal==null){
                throw new SQLException("No se pudo conectar a MySQL");
            }
            String sql = "INSERT INTO perro(id_jugador, nombre, raza, edad_meses, peso_kg, altura_cm, tipo, nivel, " +
                    "energia, salud, felicidad, estado, monedas_calculadas, agilidad, sociabilidad, " +
                    "resistencia, obediencia, fuerza, proteccion) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, p.getIdJugador() );
            ps.setString(2, p.getNombre() );
            ps.setString(3, p.getRaza() );
            ps.setInt(4, p.getEdadMeses() );
            ps.setDouble(5, p.getPesoKg() );
            ps.setDouble(6, p.getAlturaCm() );
            ps.setString(7, p.getTipo() );
            ps.setInt(8, p.getNivel() );
            ps.setInt(9, p.getEnergia() );
            ps.setInt(10, p.getSalud() );
            ps.setInt(11, p.getFelicidad() );
            ps.setInt(12, p.getEstado() );
            ps.setInt(13, p.calcularMonedas() );
            ps.setNull(14, Types.INTEGER);
            ps.setNull(15, Types.INTEGER);
            ps.setNull(16, Types.INTEGER);
            ps.setNull(17, Types.INTEGER);
            ps.setNull(18, Types.INTEGER);
            ps.setNull(19, Types.INTEGER);
            if(p instanceof SmallDog perro){
                ps.setInt(14, perro.getAgilidad() );
                ps.setInt(15, perro.getSociabilidad() );
            }else if(p instanceof MediumDog perro){
                ps.setInt(16, perro.getResistencia() );
                ps.setInt(17, perro.getObediencia() );
            }else if(p instanceof LargeDog perro){
                ps.setInt(18, perro.getFuerza() );
                ps.setInt(19, perro.getProteccion() );
            }
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        }catch (SQLException ex){
            System.err.println( ex.getMessage() );
            throw ex;
        }finally {
            if(coneLocal!=null){
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean modificarPerro(Dog p) throws SQLException {
        Dog actual = obtenerPerro(p.getChip());
        if(actual == null){
            return false;
        }
        actual.validarCambioEstado(p.getEstado());
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            if(coneLocal==null){
                throw new SQLException("No se pudo conectar a MySQL");
            }
            String sql = "UPDATE perro SET id_jugador=?, nombre=?, raza=?, edad_meses=?, peso_kg=?, altura_cm=?, " +
                    "tipo=?, nivel=?, energia=?, salud=?, felicidad=?, estado=?, monedas_calculadas=?, " +
                    "agilidad=?, sociabilidad=?, resistencia=?, obediencia=?, fuerza=?, proteccion=? WHERE " +
                    "chip=? AND estado=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, p.getIdJugador() );
            ps.setString(2, p.getNombre() );
            ps.setString(3, p.getRaza() );
            ps.setInt(4, p.getEdadMeses() );
            ps.setDouble(5, p.getPesoKg() );
            ps.setDouble(6, p.getAlturaCm() );
            ps.setString(7, p.getTipo() );
            ps.setInt(8, p.getNivel() );
            ps.setInt(9, p.getEnergia() );
            ps.setInt(10, p.getSalud() );
            ps.setInt(11, p.getFelicidad() );
            ps.setInt(12, p.getEstado() );
            ps.setInt(13, p.calcularMonedas() );
            ps.setNull(14, Types.INTEGER);
            ps.setNull(15, Types.INTEGER);
            ps.setNull(16, Types.INTEGER);
            ps.setNull(17, Types.INTEGER);
            ps.setNull(18, Types.INTEGER);
            ps.setNull(19, Types.INTEGER);
            if(p instanceof SmallDog perro){
                ps.setInt(14, perro.getAgilidad() );
                ps.setInt(15, perro.getSociabilidad() );
            }else if(p instanceof MediumDog perro){
                ps.setInt(16, perro.getResistencia() );
                ps.setInt(17, perro.getObediencia() );
            }else if(p instanceof LargeDog perro){
                ps.setInt(18, perro.getFuerza() );
                ps.setInt(19, perro.getProteccion() );
            }
            ps.setInt(20, p.getChip() );
            ps.setInt(21, actual.getEstado());
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        }catch (SQLException ex){
            System.err.println( ex.getMessage() );
            throw ex;
        }finally {
            if(coneLocal!=null){
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean eliminarPerro(int chip) throws SQLException {
        Dog actual = obtenerPerro(chip);
        if(actual == null){
            return false;
        }
        actual.validarEditable();
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            if(coneLocal==null){
                throw new SQLException("No se pudo conectar a MySQL");
            }
            String sql = "DELETE FROM perro WHERE chip=? AND estado=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, chip);
            ps.setInt(2, actual.getEstado());
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        }catch (SQLException ex){
            System.err.println( ex.getMessage() );
            throw ex;
        }finally {
            if(coneLocal!=null){
                coneLocal.close();
            }
        }
        return resp;
    }

    public ArrayList<Dog> obtenerPerros() throws SQLException {
        ArrayList<Dog> perros = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            if(coneLocal==null){
                throw new SQLException("No se pudo conectar a MySQL");
            }
            String sql = "SELECT chip, perro.id_jugador, nombre, raza, edad_meses, peso_kg, altura_cm, tipo, perro.nivel, " +
                    "energia, salud, felicidad, estado, monedas_calculadas, agilidad, sociabilidad, " +
                    "resistencia, obediencia, fuerza, proteccion, jugador.usuario, jugador.nivel, jugador.monedas " +
                    "FROM perro JOIN jugador ON perro.id_jugador = jugador.id_jugador ORDER BY chip";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while( rs.next() ){
                perros.add(leerPerro(rs));
            }
        }catch (SQLException ex){
            System.err.println( ex.getMessage() );
            throw ex;
        }finally {
            if(coneLocal!=null){
                coneLocal.close();
            }
        }
        return perros;
    }

    public Dog obtenerPerro(int chip) throws SQLException {
        Dog p = null;
        try {
            coneLocal = new Conexion().getCone();
            if(coneLocal==null){
                throw new SQLException("No se pudo conectar a MySQL");
            }
            String sql = "SELECT chip, perro.id_jugador, nombre, raza, edad_meses, peso_kg, altura_cm, tipo, perro.nivel, " +
                    "energia, salud, felicidad, estado, monedas_calculadas, agilidad, sociabilidad, " +
                    "resistencia, obediencia, fuerza, proteccion, jugador.usuario, jugador.nivel, jugador.monedas " +
                    "FROM perro JOIN jugador ON perro.id_jugador = jugador.id_jugador WHERE chip=?";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, chip);
            ResultSet rs = ps.executeQuery();
            if( rs.next() ){
                p = leerPerro(rs);
            }
        }catch (SQLException ex){
            System.err.println( ex.getMessage() );
            throw ex;
        }finally {
            if(coneLocal!=null){
                coneLocal.close();
            }
        }
        return p;
    }

    private Dog leerPerro(ResultSet rs) throws SQLException {
        int chip = rs.getInt(1);
        Jugador jugador = new Jugador(rs.getInt(2), rs.getString(21), rs.getInt(22), rs.getInt(23));
        String nombre = rs.getString(3);
        String raza = rs.getString(4);
        int edadMeses = rs.getInt(5);
        double pesoKg = rs.getDouble(6);
        double alturaCm = rs.getDouble(7);
        String tipo = rs.getString(8);
        int nivel = rs.getInt(9);
        int energia = rs.getInt(10);
        int salud = rs.getInt(11);
        int felicidad = rs.getInt(12);
        int estado = rs.getInt(13);
        if(tipo.equals("pequeno")){
            int agilidad = rs.getInt(15);
            int sociabilidad = rs.getInt(16);
            return new SmallDog(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm,
                    nivel, energia, salud, felicidad, estado, agilidad, sociabilidad);
        }
        if(tipo.equals("mediano")){
            int resistencia = rs.getInt(17);
            int obediencia = rs.getInt(18);
            return new MediumDog(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm,
                    nivel, energia, salud, felicidad, estado, resistencia, obediencia);
        }
        if(tipo.equals("grande")){
            int fuerza = rs.getInt(19);
            int proteccion = rs.getInt(20);
            return new LargeDog(chip, jugador, nombre, raza, edadMeses, pesoKg, alturaCm,
                    nivel, energia, salud, felicidad, estado, fuerza, proteccion);
        }
        throw new SQLException("Error: Tipo de perro desconocido");
    }
}
