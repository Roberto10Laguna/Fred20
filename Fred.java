/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Roberto I. Laguna
 */
import java.awt.Color;
import java.awt.GridLayout;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Fred extends JFrame {

    JButton[] casillas = new JButton[4];
    int[] secuencia = new int[5];
    Random random = new Random();

    // Colores de cada botón
    Color[] colores = {Color.RED, Color.GREEN, Color.BLUE, Color.YELLOW};

    public Fred() {
        setTitle("Fred20");
        setDefaultCloseOperation(3);
        setSize(300, 300);
        setLayout(new GridLayout(2, 2));

        for (int i = 0; i < 4; i++) {
            casillas[i] = new JButton();
            casillas[i].setBackground(Color.LIGHT_GRAY);

            int indice = i; // importante para el click

            casillas[i].addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    prenderBoton(indice);
                }
            });

            add(casillas[i]);
        }

        generarSecuencia();
        mostrarSecuencia();
    }

    public void generarSecuencia() {
        for (int i = 0; i < secuencia.length; i++) {
            secuencia[i] = random.nextInt(4);
        }

        for (int s : secuencia) {
            System.out.print(s + " ");
        }
    }

    public void mostrarSecuencia() {
        Thread hilo = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    for (int i = 0; i < secuencia.length; i++) {
                        int indice = secuencia[i];
                        prenderBoton(indice);
                        Thread.sleep(500);
                    }
                } catch (Exception e) {}
            }
        });
        hilo.start();
    }

    // Método para prender un botón
    public void prenderBoton(int i) {
        try {
            casillas[i].setBackground(colores[i]); // prende con su color
            Thread.sleep(500);
            casillas[i].setBackground(Color.LIGHT_GRAY); // vuelve a gris
        } catch (Exception e) {}
    }

    public static void main(String[] args) {
        Fred f = new Fred();
        f.setVisible(true);
    }
}
