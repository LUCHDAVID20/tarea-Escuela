/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel;

/**
 *
 * @author Programador
 */
public class Profesion {
    Conexion cn;
    private String profesion;
    private int id,id_profesiones;

    public Profesion() {
    }

    public Profesion(String profesion, int id, int id_profesiones) {
        this.profesion = profesion;
        this.id = id;
        this.id_profesiones = id_profesiones;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId_profesiones() {
        return id_profesiones;
    }

    public void setId_profesiones(int id_profesiones) {
        this.id_profesiones = id_profesiones;
    }
    
    public DefaultComboBoxModel leer(){
     DefaultComboBoxModel combo = new DefaultComboBoxModel();
     try{
         cn  = new Conexion();
         cn.abrir_conexion();
         String query = "select id_profesiones,profesion from profesiones;";
         ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
                combo.addElement("0) Elija Profesion");
            while(consulta.next()){
                combo.addElement(consulta.getString("id_profesiones") +") " + consulta.getString("profesion"));
            }
         cn.cerrar_conexion();
     }catch(SQLException ex){
       System.out.println("Error: " + ex.getMessage());
     }
     return combo;
    }
}
