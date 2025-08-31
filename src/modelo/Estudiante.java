/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import javax.swing.JOptionPane;
/**
 *
 * @author Programador
 */
public class Estudiante extends Persona {
    private String nit, carnet;
  
    
    public Estudiante() {
    }

    public Estudiante(  String nit,String carnet, String nombres, String apellidos, String direccion, String telefono, String fecha_nacimiento, boolean genero) {
        super(nombres, apellidos, direccion, telefono, fecha_nacimiento, genero);
        this.nit = nit;
         this.carnet = carnet;
    }
 public Estudiante(String nit, String carnet, String nombres, String apellidos, String direccion, String telefono, String fecha_nacimiento, String genero) {
        super(nombres, apellidos, direccion, telefono, fecha_nacimiento, genero.equalsIgnoreCase("Masculino"));
        this.nit = nit;
        this.carnet = carnet;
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
    */
}
