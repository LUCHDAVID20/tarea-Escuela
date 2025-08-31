/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Programador
 */
public class Estudiante extends Persona {
    private String nit, carnet;
    Conexion cn;
     private int id;
    public Estudiante() {
    }

    public Estudiante(  String nit,String carnet,int id, String nombres, String apellidos, String direccion, String telefono, String fecha_nacimiento, boolean genero) {
        super(nombres, apellidos, direccion, telefono, fecha_nacimiento, genero);
        this.nit = nit;
         this.carnet = carnet;
          this.id = id;
    }
 public Estudiante(String nit, String carnet, String nombres,int id, String apellidos, String direccion, String telefono, String fecha_nacimiento, String genero) {
        super(nombres, apellidos, direccion, telefono, fecha_nacimiento, genero.equalsIgnoreCase("Masculino"));
        this.nit = nit;
        this.carnet = carnet;
        this.id = id;
    }
    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }
     public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }
    
        public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
        @Override
  public DefaultTableModel leer(){
  DefaultTableModel tabla = new DefaultTableModel();
  try{
      cn = new Conexion();
      cn.abrir_conexion();
      String query = "select e.id_estudiantes as id,e.nit,e.carnet,e.nombres,e.apellidos,e.direccion,e.telefono,e.fecha_nacimiento, e.genero from estudiantes as e;";
      ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
      String encabezado[] = {"Id","nit","Carnet","Nombres","Apellidos","Direccion","Telefono","Nacimiento","Genero"};
      tabla.setColumnIdentifiers(encabezado);
      String datos[] = new String[9];
      while(consulta.next()){
          datos[0] = consulta.getString("id");
           datos[1] = consulta.getString("carnet");
          datos[2] = consulta.getString("nit");
          datos[3] = consulta.getString("nombres");
          datos[4] = consulta.getString("apellidos");
          datos[5] = consulta.getString("direccion");
          datos[6] = consulta.getString("telefono");
          datos[7] = consulta.getString("fecha_nacimiento");
          boolean genero = consulta.getBoolean ("genero");
          datos[8] = genero ? "Masculino" : "Femenino";
          tabla.addRow(datos);
      }
      cn.cerrar_conexion();
  }catch(SQLException ex){
  System.out.println("Error: " + ex.getMessage());
  }
  return tabla;
  }  
    @Override
  public void crear(){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "INSERT INTO estudiantes(nit,carnet,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero) VALUES(?,?,?,?,?,?,?,?)";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getNit());
          parametro.setString(2, getCarnet());
          parametro.setString(3, getNombres());
          parametro.setString(4, getApellidos());
          parametro.setString(5, getDireccion());
          parametro.setString(6, getTelefono());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setBoolean(8, getGenero());
          int executar = parametro.executeUpdate();
          System.out.println("Se inserto " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  }
    @Override
  public void actualizar(){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "update estudiantes set nit=?,carnet=?,nombres=?,apellidos=?,direccion=?,telefono=?,fecha_nacimiento=?,genero=? where id_estudiantes = ?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
           parametro.setString(1, getNit());
          parametro.setString(2, getCarnet());
          parametro.setString(3, getNombres());
          parametro.setString(4, getApellidos());
          parametro.setString(5, getDireccion());
          parametro.setString(6, getTelefono());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setBoolean(8, getGenero());
          parametro.setInt(9, getId());
          int executar = parametro.executeUpdate();
          System.out.println("Se actualizo " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  }
    @Override
  public void borrar(){
      try{
          PreparedStatement parametro;
          cn = new Conexion();
          cn.abrir_conexion();
          String query = "delete from estudiantes where id_estudiantes = ?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setInt(1, getId());
          int executar = parametro.executeUpdate();
          System.out.println("Se elimino " + Integer.toString(executar)  + " Registo");
          cn.cerrar_conexion();
          
      }catch(SQLException ex){
          System.out.println("Error: " + ex.getMessage());
      }
  }
}
   /* @Override
    public String[] crear(){
        
        try{
            String datos[] = new String[6];
            datos[0] = getNit();
            datos[1] = getNombres();
            datos[2] = getApellidos();
            datos[3] = getDireccion();
            datos[4] = getTelefono();
            datos[5] = getFecha_nacimiento();
            return datos;
            
        }catch(Exception ex){
            //System.out.println(ex.getMessage());
            JOptionPane.showMessageDialog(null, ex.getMessage(), "Mensaje", JOptionPane.ERROR_MESSAGE);
                return null;
        }
        
    
    }
} */
