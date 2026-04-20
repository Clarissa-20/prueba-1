/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba1;

/**
 *
 * @author HP
 */
public class EmailAccount {

    private String direccion;
    private String password;
    private String nombre;
    private Email[] inbox;

    public EmailAccount(String direccion, String password, String nombre) {
        this.direccion = direccion;
        this.password = password;
        this.nombre = nombre;
        this.inbox = new Email[100];
    }

    public String getDireccion() {
        return direccion;
    }
    
    public String getPassword(){
        return password;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public boolean recibirCorreo(Email nuevoEmail){
        for (int i = 0; i < inbox.length; i++) {
            if(inbox[i]==null){
                inbox[i]=nuevoEmail;
                return true;
            }
        }
        return false;
    }
    
    public void mostrarInbox(){
        System.out.println("\nCUENTA: "+direccion+" | USUARIO: "+nombre);
        int sinLeer = 0;
        int total = 0;
        
        for (int i = 0; i < inbox.length; i++) {
            if(inbox[i] != null){
                total++;
                String estado = inbox[i].isLeido() ? "LEIDO" : "SIN LEER";
                if(!inbox[i].isLeido()) sinLeer++;
                System.out.println((i+1)+" - "+inbox[i].getEmisor()+" - "+inbox[i].getAsunto()+" - "+estado);
            }
        }
        System.out.println("Correos sin Leer: "+sinLeer);
        System.out.println("Total de correos recibos: "+total);
    }
    
    public void leerCorreo(int posicion) {
        int index =posicion - 1;
        if (index >=0 && index <100 && inbox[index] !=null) {
            inbox[index].imprimir();
            inbox[index].marcarComoLeido();
        } else {
            System.out.println("Correo no existe");
        }
    }
    
    public void eliminarLeidos() {
        for (int i =0; i < inbox.length; i++) {
            if (inbox[i] !=null && inbox[i].isLeido()) {
                inbox[i] =null;
            }
        }
        System.out.println("Inbox limpiado (correos leídos eliminados).");
    }
}
