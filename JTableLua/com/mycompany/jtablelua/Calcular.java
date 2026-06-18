package com.mycompany.jtablelua;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.event.*;

public class Calcular extends JPanel{
    private JRadioButton primeiro, segundo, terceiro, quarto, quinto, sexto;
    private JTextField campo1;
    private JLabel titulo1, titulo2, resultado;
    private JButton descobrir;
    private ButtonGroup grupo;

    public Calcular(){
        setLayout(null);

        campo1 = new JTextField();
        campo1.setBounds(50, 55, 389, 35);
        titulo1 = new JLabel("Digite seu peso aqui");
        titulo1.setBounds(50, 30, 380, 20);
        titulo1.setForeground(new Color(255, 255, 255));
        titulo1.setFont(new Font("Arial", Font.BOLD, 12));
        titulo2 = new JLabel("Escolha o local que você deseja");
        titulo2.setBounds(50, 105, 380, 20);
        titulo2.setForeground(new Color(255, 255, 255));
        titulo2.setFont(new Font("Arial", Font.BOLD, 12));

       primeiro = new JRadioButton("Mercúrio");
       primeiro.setBounds(50, 155, 389, 35);
       segundo = new JRadioButton("Vênus");
       segundo.setBounds(50, 205, 389, 35);
       terceiro = new JRadioButton("Marte");
       terceiro.setBounds(50, 255, 389, 35);
       quarto = new JRadioButton("Júpiter");
       quarto.setBounds(50, 305, 389, 35);
       quinto = new JRadioButton("Saturno");
       quinto.setBounds(50, 355, 389, 35);
       sexto = new JRadioButton("Urano");
       sexto.setBounds(50, 405, 389, 35);
       resultado = new JLabel("Resultado");
       resultado.setBounds(50, 490, 389, 20);   
        resultado.setForeground(new Color(255, 255, 255));
        resultado.setFont(new Font("Arial", Font.BOLD, 12));
        resultado.setVisible(false);
       descobrir = new JButton("Descobrir");
       descobrir.setBounds(50, 455, 389, 35);

       primeiro.setMnemonic(KeyEvent.VK_M);
       segundo.setMnemonic(KeyEvent.VK_D);
       terceiro.setMnemonic(KeyEvent.VK_V);
       quarto.setMnemonic(KeyEvent.VK_J);
       quinto.setMnemonic(KeyEvent.VK_S);
       sexto.setMnemonic(KeyEvent.VK_U);

       grupo = new ButtonGroup();
       grupo.add(primeiro);
       grupo.add(segundo);
       grupo.add(terceiro);
       grupo.add(quarto);
       grupo.add(quinto);
       grupo.add(sexto);
       descobrir.addActionListener(new ActionListener() {

        public void actionPerformed(ActionEvent e){
        
            if (primeiro.isSelected()==true) {
                double peso = Double.parseDouble(campo1.getText());
                double resultado1 = peso * 0.37/10;
                resultado = new JLabel("Seu peso em Mercúrio é: " + String.format("%.2f", resultado1) + " kg");
                resultado.setBounds(50, 490, 389, 20);
                resultado.setForeground(new Color(255, 255, 255));
                resultado.setFont(new Font("Arial", Font.BOLD, 12));
                resultado.setVisible(true);
                add(resultado);
                
            }
        if(segundo.isSelected()==true){
            double peso = Double.parseDouble(campo1.getText());
            double resultado2 = peso * 0.88/10;
            resultado = new JLabel("Seu peso em Vênus é: " + String.format("%.2f", resultado2) + " kg");
            resultado.setBounds(50, 490, 389, 20);
            resultado.setForeground(new Color(255, 255, 255));
            resultado.setFont(new Font("Arial", Font.BOLD, 12));
            resultado.setVisible(true);
            add(resultado);
        }
        if(terceiro.isSelected()==true){
            double peso = Double.parseDouble(campo1.getText());
            double resultado3 = peso * 0.38/10;
            resultado = new JLabel("Seu peso em Marte é: " + String.format("%.2f", resultado3) + " kg");
            resultado.setBounds(50, 490, 389, 20);
            resultado.setForeground(new Color(255, 255, 255));
            resultado.setFont(new Font("Arial", Font.BOLD, 12));
            resultado.setVisible(true);
            add(resultado);
        }
        if(quarto.isSelected()==true){
            double peso = Double.parseDouble(campo1.getText());
            double resultado4 = peso * 2.64/10;
            resultado = new JLabel("Seu peso em Júpiter é: " + String.format("%.2f", resultado4) + " kg");
            resultado.setBounds(50, 490, 389, 20);
            resultado.setForeground(new Color(255, 255, 255));
            resultado.setFont(new Font("Arial", Font.BOLD, 12));
            resultado.setVisible(true);
            add(resultado);
        }
        if(quinto.isSelected()==true){
            double peso = Double.parseDouble(campo1.getText());
            double resultado5 = peso * 1.15/10;
            resultado = new JLabel("Seu peso em Saturno é: " + String.format("%.2f", resultado5) + " kg");
            resultado.setBounds(50, 490, 389, 20);
            resultado.setForeground(new Color(255, 255, 255));
            resultado.setFont(new Font("Arial", Font.BOLD, 12));
            resultado.setVisible(true);
            add(resultado);
        }
        if(sexto.isSelected()==true){
            double peso = Double.parseDouble(campo1.getText());
            double resultado6 = peso * 1.17/10;
            resultado = new JLabel("Seu peso em Urano é: " + String.format("%.2f", resultado6) + " kg");
            resultado.setBounds(50, 490, 389, 20);
            resultado.setForeground(new Color(255, 255, 255));
            resultado.setFont(new Font("Arial", Font.BOLD, 12));
            resultado.setVisible(true);
            add(resultado);
        }
        }

       });

       add(campo1);
       add(titulo1);
       add(titulo2);
       add(primeiro);
       add(segundo);
       add(terceiro);
       add(quarto);
       add(quinto);
       add(sexto);
       add(descobrir);
       add(resultado);


    }
}
