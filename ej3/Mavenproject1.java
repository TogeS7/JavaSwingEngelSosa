package com.mycompany.mavenproject1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Mavenproject1 extends JFrame implements ActionListener {

    private JLabel etiquetaOpciones;
    private JButton botonConfigurar;
    private DialogoPreferencias dialogo;

    public Mavenproject1() {
        setTitle("Ejercicio 3: Panel Principal");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        etiquetaOpciones = new JLabel("Opciones seleccionadas: Ninguna");
        botonConfigurar = new JButton("Configurar Preferencias");

        panel.add(etiquetaOpciones);
        panel.add(botonConfigurar);

        add(panel);

        botonConfigurar.addActionListener(this);

        dialogo = new DialogoPreferencias(this, etiquetaOpciones);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonConfigurar) {
            dialogo.setVisible(true);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Mavenproject1 ventana = new Mavenproject1();
            ventana.setVisible(true);
        });
    }
}

class DialogoPreferencias extends JDialog implements ActionListener {

    private JCheckBox checkModoOscuro;
    private JCheckBox checkNotificaciones;
    private JCheckBox checkAutoguardado;
    private JButton botonAceptar;
    private JLabel etiquetaPadre;

    public DialogoPreferencias(JFrame padre, JLabel etiquetaPadre) {
        super(padre, "Preferencias", true); 
        this.etiquetaPadre = etiquetaPadre;
        
        setSize(300, 200);
        setLocationRelativeTo(padre);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        checkModoOscuro = new JCheckBox("Modo Oscuro");
        checkNotificaciones = new JCheckBox("Notificaciones");
        checkAutoguardado = new JCheckBox("Autoguardado");
        botonAceptar = new JButton("Aceptar");

        panel.add(checkModoOscuro);
        panel.add(checkNotificaciones);
        panel.add(checkAutoguardado);
        panel.add(botonAceptar);

        add(panel);

        botonAceptar.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonAceptar) {
            String opciones = "";

            if (checkModoOscuro.isSelected()) opciones += "Modo Oscuro, ";
            if (checkNotificaciones.isSelected()) opciones += "Notificaciones, ";
            if (checkAutoguardado.isSelected()) opciones += "Autoguardado, ";

            if (opciones.isEmpty()) {
                etiquetaPadre.setText("Opciones seleccionadas: Ninguna");
            } else {
                opciones = opciones.substring(0, opciones.length() - 2);
                etiquetaPadre.setText("Opciones seleccionadas: " + opciones);
            }

            dispose();
        }
    }
}
