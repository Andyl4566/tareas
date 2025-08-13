/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrumento;

import java.io.File;
import java.util.Scanner;
import javax.sound.sampled.*;
import java.io.IOException;

public class Guitarra extends Instrumento {


    public Guitarra(String sonido, String nombre, String tipo, String musica) {
        super(sonido, nombre, tipo, musica);
        this.rutaSonido = sonido;
    }

    public void reproducirSonido() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        Scanner scanner = new Scanner(System.in);
        File archivo = new File("C:\\Users\\Andy Lopez\\Desktop\\proyecto progra\\sonidos\\Guitarra.wav");
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(archivo);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);

        System.out.println("Presiona Enter para mostrar opciones.");
        scanner.nextLine();

        String respuesta = "";

        do {
            System.out.println("p = play, d = detener, r = reiniciar, s = salir");
            System.out.print("Ingrese su respuesta: ");
            respuesta = scanner.nextLine().toLowerCase();

            switch (respuesta) {
                case "p" -> clip.start();
                case "d" -> clip.stop();
                case "r" -> clip.setMicrosecondPosition(0);
                case "s" -> clip.close();
                default -> System.out.println("ingre denuevo.");
            }
        }while (!respuesta.equalsIgnoreCase("s"));

        System.out.println("regresando al menu.");
    }
}




