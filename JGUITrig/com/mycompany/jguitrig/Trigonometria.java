// Trigonometria.java
package com.mycompany.jguitrig;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class Trigonometria extends JPanel {
    private JTextField campo1, campo2, campo3;
    private JLabel titulo1, titulo2, titulo3, resultado;
    private JButton descobrir, limpar, sair;

    public Trigonometria() {
        setLayout(null);

        campo1 = new JTextField();
        campo1.setBounds(50, 55, 380, 35);
        campo2 = new JTextField();
        campo2.setBounds(50, 130, 380, 35);
        campo3 = new JTextField();
        campo3.setBounds(50, 205, 380, 35);

        titulo1 = new JLabel("Digite o lado 1 aqui");
        titulo1.setBounds(50, 30, 380, 20);
        titulo1.setForeground(Color.WHITE);
        titulo1.setFont(new Font("Arial", Font.BOLD, 12));
        titulo2 = new JLabel("Digite o lado 2 aqui");
        titulo2.setBounds(50, 105, 380, 20);
        titulo2.setForeground(Color.WHITE);
        titulo2.setFont(new Font("Arial", Font.BOLD, 12));
        titulo3 = new JLabel("Digite o lado 3 aqui");
        titulo3.setBounds(50, 180, 380, 20);
        titulo3.setForeground(Color.WHITE);
        titulo3.setFont(new Font("Arial", Font.BOLD, 12));

        resultado = new JLabel("");
        resultado.setVisible(false);
        resultado.setBounds(50, 260, 380, 40);
        resultado.setFont(new Font("Arial", Font.BOLD, 16));
        resultado.setForeground(Color.WHITE);

        descobrir = new JButton("Descobrir");
        descobrir.setBounds(175, 375, 130, 40);
        descobrir.setBackground(new Color(188, 255, 159));
        descobrir.setForeground(new Color(93, 139, 73));
        descobrir.setFont(new Font("Arial", Font.BOLD, 14));

        limpar = new JButton("Limpar");
        limpar.setBounds(50, 375, 100, 40);
        limpar.setBackground(new Color(245, 245, 220));
        limpar.setForeground(new Color(93, 139, 73));
        limpar.setFont(new Font("Arial", Font.BOLD, 12));

        sair = new JButton("Sair");
        sair.setBounds(330, 375, 100, 40);
        sair.setBackground(new Color(245, 245, 220));
        sair.setForeground(new Color(93, 139, 73));
        sair.setFont(new Font("Arial", Font.BOLD, 12));

        add(titulo1); add(campo1);
        add(titulo2); add(campo2);
        add(titulo3); add(campo3);
        add(resultado);
        add(descobrir); add(limpar); add(sair);

        descobrir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double l1 = Double.parseDouble(campo1.getText());
                    double l2 = Double.parseDouble(campo2.getText());
                    double l3 = Double.parseDouble(campo3.getText());

                    String tipo;
                    if (l1 == l2 && l2 == l3) {
                        tipo = "Triângulo Equilátero";
                    } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                        tipo = "Triângulo Isósceles";
                    } else {
                        tipo = "Triângulo Escaleno";
                    }
                    resultado.setText(tipo);
                    resultado.setVisible(true);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Por favor, insira valores numéricos válidos.");
                }
            }
        });
        limpar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                campo1.setText(""); campo2.setText(""); campo3.setText("");
                resultado.setVisible(false);
            }
        });
        sair.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { System.exit(0); }
        });
    }
}