/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import modelo.Conexion;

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

    public Profesion(String profesion,int id) {
        this.profesion = profesion;
        this.id = id;
        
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
    
   
  public DefaultTableModel leer(){
  DefaultTableModel tabla = new DefaultTableModel();
  try{
      cn = new Conexion();
      cn.abrir_conexion();
      String query = "select p.id_profesiones as id,p.profesion as profesion from profesiones as p;";
      ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
      String encabezado[] = {"Id","profesion"};
      tabla.setColumnIdentifiers(encabezado);
      String datos[] = new String[2];
      while(consulta.next()){
          datos[0] = consulta.getString("id");
        
          datos[1] = consulta.getString("profesion");
          tabla.addRow(datos);
      }
      cn.cerrar_conexion();
  }catch(SQLException ex){
  System.out.println("Error: " + ex.getMessage());
  }
  return tabla;
  }  

  public void crear(){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
         
          String query = "INSERT INTO profesiones(id_profesiones,profesion) VALUES(?,?)";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(2, getProfesion());
          parametro.setInt(1, getId());
         
          int executar = parametro.executeUpdate();
          System.out.println("Se inserto " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  }
 
  public void actualizar(){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "update profesiones set profesion=? set id_profesiones=? where id_profesiones = ?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
           parametro.setString(1, getProfesion());
         
          parametro.setInt(2, getId());
          int executar = parametro.executeUpdate();
          System.out.println("Se actualizo " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  }
   
  public void borrar(){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "delete from profesiones where id_profesiones = ?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setInt(1, getId());
          int executar = parametro.executeUpdate();
          System.out.println("Se elimino " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  }

    public DefaultComboBoxModel leerr(){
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
