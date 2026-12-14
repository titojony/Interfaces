package com.mycompany.relojdigital;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class DialogoAlarma extends JDialog {

    public DialogoAlarma(JFrame parent, String horaTexto) {
        super(parent, "Aviso de alarma", false);
        setSize(320, 170);
        setLocationRelativeTo(parent);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel panelInfo = new JPanel(new GridLayout(2, 1, 6, 6));
        panelInfo.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        JLabel lblTitulo = new JLabel("ALARMA ACTIVADA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("SansSerif", Font.BOLD, 18));

        JLabel lblHora = new JLabel("Hora: " + horaTexto, SwingConstants.CENTER);
        lblHora.setFont(new Font("SansSerif", Font.BOLD, 16));

        panelInfo.add(lblTitulo);
        panelInfo.add(lblHora);

        JButton btnAceptar = new JButton("Aceptar");
        btnAceptar.addActionListener(e -> dispose());

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelBoton.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        panelBoton.add(btnAceptar);

        add(panelInfo, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);
    }
}