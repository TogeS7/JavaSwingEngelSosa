package com.mycompany.mavenproject1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Mavenproject1 extends JFrame implements ActionListener {
    
    private JTextField campoNombre;
    private JLabel etiquetaResultado;
    private JButton botonSaludar;

    public Mavenproject1() {
        setTitle("Ejercicio 1");
        setSize(350, 250); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        JLabel etiquetaNombre = new JLabel("Introduce tu nombre:");
        campoNombre = new JTextField(20);

        botonSaludar = new JButton("Saludar");
        etiquetaResultado = new JLabel("Esperando..."); 

        panel.add(etiquetaNombre);
        panel.add(campoNombre);
        panel.add(botonSaludar);
        panel.add(etiquetaResultado);

        add(panel);

        botonSaludar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonSaludar) {
            String nombre = campoNombre.getText();
            etiquetaResultado.setText("¡Hola, " + nombre + "!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Mavenproject1 formulario = new Mavenproject1();
            formulario.setVisible(true);
        });
    }
}
