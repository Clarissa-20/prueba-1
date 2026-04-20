/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package prueba1;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class JavaLook {
    private static EmailAccount[] cuentas = new EmailAccount[100];
    private static EmailAccount cuentaActiva = null;
    private static Scanner lea = new Scanner(System.in);
    
    public static void main(String[] args){
        menuInicial();
    }
    
    public static void menuInicial() {
        while (true) {
            System.out.println("\n--------SISTEMA DE CORREO--------");
            System.out.println("1. Login");
            System.out.println("2. Crear cuenta");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcionción: ");
            int opcioncion = lea.nextInt();
            lea.nextLine();

            switch (opcioncion) {
                case 1:
                    login();
                    if (cuentaActiva !=null) menuPrincipal();
                    break;
                case 2:
                    crearCuenta();
                    if (cuentaActiva !=null) menuPrincipal();
                    break;
                case 3:
                    System.out.println("Saliendo del sistema :)");
                    return;
            }
        }
    }
    
    private static void login() {
        System.out.print("Correo: ");
        String correo = lea.nextLine();
        System.out.print("Password: ");
        String pass = lea.nextLine();

        for (EmailAccount acc : cuentas) {
            if (acc != null && acc.getDireccion().equals(correo) && acc.getPassword().equals(pass)) {
                cuentaActiva = acc;
                System.out.println("Bienvenido, " + acc.getNombre());
                return;
            }
        }
        System.out.println("Credenciales incorrectas.");
    }

    private static void crearCuenta() {
        System.out.print("Nueva dirección de correo: ");
        String correo = lea.nextLine();
        
        for (EmailAccount acc : cuentas) {
            if (acc != null && acc.getDireccion().equalsIgnoreCase(correo)) {
                System.out.println("Error: La dirección ya existe.");
                return;
            }
        }

        System.out.print("Nombre completo: ");
        String nombre = lea.nextLine();
        System.out.print("Contraseña: ");
        String pass = lea.nextLine();

        for (int i = 0; i < cuentas.length; i++) {
            if (cuentas[i] == null) {
                cuentas[i] = new EmailAccount(correo, pass, nombre);
                cuentaActiva = cuentas[i];
                System.out.println("Cuenta creada exitosamente.");
                return;
            }
        }
        System.out.println("No hay espacio para más cuentas.");
    }

    public static void menuPrincipal() {
        while (cuentaActiva != null) {
            System.out.println("\n--- MENÚ PRINCIPAL (" + cuentaActiva.getDireccion() + ") ---");
            System.out.println("1. Ver inbox");
            System.out.println("2. Mandar correo");
            System.out.println("3. Leer un correo");
            System.out.println("4. Limpiar inbox");
            System.out.println("5. Cerrar sesión");
            System.out.print("Seleccione: ");
            int opcion = lea.nextInt();
            lea.nextLine();

            switch (opcion) {
                case 1:
                    cuentaActiva.mostrarInbox();
                    break;
                case 2:
                    mandarCorreo();
                    break;
                case 3:
                    System.out.print("Ingrese posición del correo: ");
                    int pos = lea.nextInt();
                    cuentaActiva.leerCorreo(pos);
                    break;
                case 4:
                    cuentaActiva.eliminarLeidos();
                    break;
                case 5:
                    cuentaActiva = null;
                    System.out.println("Sesión cerrada.");
                    break;
            }
        }
    }
    
    private static void mandarCorreo() {
        System.out.print("Destinatario: ");
        String dest = lea.nextLine();
        System.out.print("Asunto: ");
        String asu = lea.nextLine();
        System.out.print("Contenido: ");
        String cont = lea.nextLine();

        EmailAccount destinatario = null;
        for (EmailAccount acc : cuentas) {
            if (acc != null && acc.getDireccion().equalsIgnoreCase(dest)) {
                destinatario = acc;
                break;
            }
        }

        if (destinatario != null) {
            Email email = new Email(cuentaActiva.getDireccion(), asu, cont);
            if (destinatario.recibirCorreo(email)) {
                System.out.println("Correo enviado con éxito.");
            } else {
                System.out.println("Error: El inbox del destinatario está lleno.");
            }
        } else {
            System.out.println("El destinatario no existe.");
        }
    }
}
