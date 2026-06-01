package com.mycompany.mavenproject1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Mavenproject1 extends JFrame implements ActionListener {

    private JTextArea areaTexto;
    private JMenuItem itemLimpiar;
    private JMenuItem itemSalir;

    public Mavenproject1() {
        setTitle("Ejercicio 2: Mini Editor");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar barraMenu = new JMenuBar();
        setJMenuBar(barraMenu);

        JMenu menuArchivo = new JMenu("Archivo");
        barraMenu.add(menuArchivo);

        itemLimpiar = new JMenuItem("Limpiar texto");
        itemSalir = new JMenuItem("Salir");

        menuArchivo.add(itemLimpiar);
        menuArchivo.add(itemSalir);

        areaTexto = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(areaTexto);
        add(scrollPane);

        itemLimpiar.addActionListener(this);
        itemSalir.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == itemLimpiar) {
            areaTexto.setText("");
        } else if (e.getSource() == itemSalir) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Mavenproject1 editor = new Mavenproject1();
            editor.setVisible(true);
        });
    }
}
