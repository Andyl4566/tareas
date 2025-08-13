/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package instrumento;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Instrumento {
    protected String rutaSonido;
    protected String nombre;
    protected String tipo;
    protected String musica;

    public Instrumento(String sonido, String nombre, String tipo, String musica) {
        this.rutaSonido = sonido;
        this.nombre = nombre;
        this.tipo = tipo;
        this.musica = musica;
    }

    public void mostrardatos() {
        System.out.println("Ruta del sonido: " + this.rutaSonido);
        System.out.println("Nombre del instrumento: " + this.nombre);
        System.out.println("Tipo del instrumento: " + this.tipo);
        System.out.println("tipo: " + this.musica);
    }

    public void reproducirUnaVez() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        File archivo = new File(rutaSonido);
        AudioInputStream audioStream = AudioSystem.getAudioInputStream(archivo);
        Clip clip = AudioSystem.getClip();
        clip.open(audioStream);
        clip.start();
    }
}

