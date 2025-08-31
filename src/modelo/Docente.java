/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Programador
 */
public class Docente extends Persona {
    Conexion cn;
    private String codigo, nit;
    private double salario; 
    private int id,id_profesiones;

    public Docente() {
    }

    public Docente(String nit, String codigo,int id,int id_profesiones, String nombres, String apellidos, String direccion, String telefono, String fecha_nacimiento, boolean genero, double salario) {
        super(nombres, apellidos, direccion, telefono, fecha_nacimiento, genero);
        this.nit = nit;
        this.codigo = codigo;
        this.id = id;
        this.id_profesiones = id_profesiones;
        this.salario = salario;
    }

     public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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
    
     public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    
    @Override
  public DefaultTableModel leer(){
  DefaultTableModel tabla = new DefaultTableModel();
  try{
      cn = new Conexion();
      cn.abrir_conexion();
      String query = "select d.id_docentes as id,d.nit,d.codigo,d.nombres,d.apellidos,d.direccion,d.telefono,d.fecha_nacimiento, d.genero, d.salario,concat(p.id_profesiones,') ',p.profesion) as profesion from docentes as d inner join profesiones as p on d.id_profesiones = p.id_profesiones;";
      ResultSet consulta = cn.conexionBD.createStatement().executeQuery(query);
      String encabezado[] = {"Id","nit","Codigo","Nombres","Apellidos","Direccion","Telefono","Nacimiento","Genero","salario","Profesion"};
      tabla.setColumnIdentifiers(encabezado);
      String datos[] = new String[11];
      while(consulta.next()){
          datos[0] = consulta.getString("id");
           datos[1] = consulta.getString("nit");
          datos[2] = consulta.getString("codigo");
          datos[3] = consulta.getString("nombres");
          datos[4] = consulta.getString("apellidos");
          datos[5] = consulta.getString("direccion");
          datos[6] = consulta.getString("telefono");
          datos[7] = consulta.getString("fecha_nacimiento");
          boolean genero = consulta.getBoolean ("genero");
          datos[8] = genero ? "Masculino" : "Femenino";
          datos[9] = consulta.getString("salario");
          datos[10] = consulta.getString("profesion");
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
         
          String query = "INSERT INTO docentes(nit,codigo,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero, salario,id_profesiones) VALUES(?,?,?,?,?,?,?,?,?,?)";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
          parametro.setString(1, getNit());
          parametro.setString(2, getCodigo());
          parametro.setString(3, getNombres());
          parametro.setString(4, getApellidos());
          parametro.setString(5, getDireccion());
          parametro.setString(6, getTelefono());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setBoolean(8, getGenero());
          parametro.setDouble(9, getSalario());
          parametro.setInt(10, getId_profesiones());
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
          String query = "update docentes set nit=?,codigo=?,nombres=?,apellidos=?,direccion=?,telefono=?,fecha_nacimiento=?,genero=?,salario=?,id_profesiones=? where id_docentes = ?;";
          parametro = (PreparedStatement) cn.conexionBD.prepareStatement(query);
           parametro.setString(1, getNit());
          parametro.setString(2, getCodigo());
          parametro.setString(3, getNombres());
          parametro.setString(4, getApellidos());
          parametro.setString(5, getDireccion());
          parametro.setString(6, getTelefono());
          parametro.setString(7, getFecha_nacimiento());
          parametro.setBoolean(8, getGenero());
          parametro.setDouble(9, getSalario());
          parametro.setInt(10, getId_profesiones());
          parametro.setInt(11, getId());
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
          String query = "delete from docentes where id_docentes = ?;";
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
