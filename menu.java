/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package instrumento;

import java.io.IOException;
import java.util.Scanner;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 *
 * @author Andy Lopez
 */
public class menu {

    public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException{
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        do{
        System.out.print("Bienevenido Al Menu \n Elija una de las siguientes opciones \n");
        System.out.print("1. Guiterra\n");
        System.out.print("2. Bateria\n");
        System.out.print("3. Bajo\n");
        System.out.print("4. trompeta\n");
        System.out.print("5. Guiro\n");
        System.out.print("6. Todos los instrumentos\n");
        System.out.print("7. salir\n");
        opcion = scanner.nextInt();
        switch(opcion){
            case 1:
               Guitarra guitarra = new Guitarra("Guitarra.wav", "Guitarra", "Cuerda", "armonia");
               guitarra.mostrardatos();
               guitarra.reproducirSonido(); 
                break;
            case 2:
                Bateria bateria = new Bateria("Bateria.wav", "Percusion", "Acustica", "Ritmo");
                bateria.mostrardatos();
                bateria.reproducirSonido();
                break;
            case 3:
                Bajo bajo = new Bajo("Bajo.wav", "electrico", "cuerda", "base");
                bajo.mostrardatos();
                bajo.reproducirSonido();
                break;
            case 4: 
                Trompeta t1 = new Trompeta("Trompeta.wav", "normal", "viento", "armonia");
                t1.mostrardatos();
                t1.reproducirSonido();
                break;
            case 5:
                Guiro g1 = new Guiro ("Guiro.wav", "normal", "acompañamiento", "ritmo");
                g1.mostrardatos();
                g1.reproducirSonido();
                break;
            case 6:
                 Instrumento[] instrumentos = {
                        new Guitarra("C:\\Users\\Andy Lopez\\Desktop\\proyecto progra\\sonidos\\Guitarra.wav", "Guitarra", "Cuerda", "Rock"),
                        new Bateria("C:\\Users\\Andy Lopez\\Desktop\\proyecto progra\\sonidos\\Bateria.wav", "Percusion", "Acustica", "Ritmo"),
                        new Bajo("C:\\Users\\Andy Lopez\\Desktop\\proyecto progra\\sonidos\\Bajo.wav", "Electrico", "Cuerda", "Base"),
                        new Trompeta("C:\\Users\\Andy Lopez\\Desktop\\proyecto progra\\sonidos\\Trompeta.wav", "Normal", "Viento", "Armonia"),
                        new Guiro("C:\\Users\\Andy Lopez\\Desktop\\proyecto progra\\sonidos\\Guiro.wav", "Normal", "Acompañamiento", "Ritmo")
                    };

                    for (Instrumento inst : instrumentos) {
                        new Thread(() -> {
                            try {
                                inst.reproducirUnaVez();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }).start();
                    }
                break;
            case 7: 
                 System.out.println("adios");
                    System.exit(0);
                default:
                    System.out.println("Opcion no valida");
                break;
        }   
        }while(opcion != 7);
        System.out.println("el numero que dijito no esta en el menu de opciones. Elija otro numero");
    }
}

