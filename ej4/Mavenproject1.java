package com.mycompany.mavenproject1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;

public class Mavenproject1 extends JFrame implements ActionListener {

    private JTextField campoUsuario;
    private JPasswordField campoPass;
    private JButton botonAcceder;
    private final String CONTRASEÑA_CORRECTA = "1234";

    public Mavenproject1() {
        setTitle("Login");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.add(new JLabel("Usuario:"));
        campoUsuario = new JTextField(20);
        panel.add(campoUsuario);

        panel.add(new JLabel("Contraseña:"));
        campoPass = new JPasswordField("", 20);
        campoPass.setEchoChar('*');
        panel.add(campoPass);

        botonAcceder = new JButton("Acceder");
        panel.add(botonAcceder);

        add(panel);

        botonAcceder.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        char[] passwordCapturada = campoPass.getPassword();
        
        if (Arrays.equals(passwordCapturada, CONTRASEÑA_CORRECTA.toCharArray())) {
            JOptionPane.showMessageDialog(this, "Acceso correcto");
        } else {
            JOptionPane.showMessageDialog(this, "Contraseña incorrecta");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Mavenproject1 login = new Mavenproject1();
            login.setVisible(true);
        });
    }
}
