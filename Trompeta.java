/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrumento;

import java.io.File;
import java.util.Scanner;
import javax.sound.sampled.*;
import java.io.IOException;
public class Trompeta extends Instrumento{
    

    public Trompeta (String sonido, String nombre, String tipo, String musica){
    super (sonido, nombre,tipo, musica);    
    }
/*por si el metodo tira errores, en ves de usar try se usa estan estos metodos  
  por si el archivo no es soportado se usa (unsopportedAudioFileExcepcion)
   por si hay problemas al leerlo se usa (IOException)
    por si no se puede usar la targeta de sonido se usa (lineunavailablexception)
    */  
public void reproducirSonido() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        Scanner scanner = new Scanner(System.in);
        File archivo = new File("C:\\Users\\Andy Lopez\\Desktop\\proyecto progra\\sonidos\\Trompeta.wav"); //se usa esto para la busqueda del sonido en los archivos
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(archivo); //esto es para hace que el erchivo pueda reproducirlo java
        Clip clip = AudioSystem.getClip(); // se utiliza para hacer interaccion como play, detener etc...
        clip.open(audioStream); //carga el audio en el clip

        System.out.println("Reproduciendo sonido... Presiona Enter para mostrar opciones.");
        scanner.nextLine();

        String respuesta = "";

        while (!respuesta.equalsIgnoreCase("s")) {
            System.out.println("p = play, d = detener, r = reiniciar, s = salir");
            System.out.print("Ingrese su respuesta: ");
            respuesta = scanner.nextLine().toLowerCase();

            switch (respuesta) {
                case "p" -> clip.start();
                case "d" -> clip.stop();
                case "r" -> clip.setMicrosecondPosition(0);
                case "s" -> clip.close();
                default -> System.out.println("ingrese denuevo.");
            }
        }

        System.out.println("regresando menu.");
    }
}
