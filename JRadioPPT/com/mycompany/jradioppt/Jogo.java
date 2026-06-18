package com.mycompany.jradioppt;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import javax.swing.event.*;

public class Jogo extends JPanel{
    private JRadioButton primeiro, segundo, terceiro;
    private JLabel titulo1, resultado;
    private JButton descobrir;
    private ButtonGroup grupo;

    public Jogo(){
        setLayout(null);

       titulo1 = new JLabel("Escolha uma opção abaixo e jogue contra o computador");
       titulo1.setBounds(50, 20, 389, 35); 
       titulo1.setForeground(new Color(255, 255, 255));
       primeiro = new JRadioButton("Pedra");
       primeiro.setBounds(50, 55, 389, 35);
       segundo = new JRadioButton("Papel");
       segundo.setBounds(50, 105, 389, 35);
       terceiro = new JRadioButton("Tesoura");
       terceiro.setBounds(50, 155, 389, 35);
       resultado = new JLabel("Resultado");
       resultado.setBounds(50, 205, 389, 20);   
        resultado.setForeground(new Color(255, 255, 255));
        resultado.setFont(new Font("Arial", Font.BOLD, 12));
        resultado.setVisible(false);
       descobrir = new JButton("Descobrir");
       descobrir.setBounds(50, 230, 389, 35);

       primeiro.setMnemonic(KeyEvent.VK_M);
       segundo.setMnemonic(KeyEvent.VK_D);
       terceiro.setMnemonic(KeyEvent.VK_V);

       grupo = new ButtonGroup();
       grupo.add(primeiro);
       grupo.add(segundo);
       grupo.add(terceiro);
       descobrir.addActionListener(new ActionListener() {

        public void actionPerformed(ActionEvent e){
        int escolhaUsuario = -1;
        int escolhaComputador = randInt(0, 2);    
        if(primeiro.isSelected()){
           escolhaUsuario= 0;
        } else if(segundo.isSelected()){
            escolhaUsuario= 1;
        } else if(terceiro.isSelected()){
            escolhaUsuario= 2;
        } else {
            resultado.setText("Selecione uma opção");
            return;
        }
        if(escolhaUsuario == escolhaComputador){
            resultado.setVisible(true);
            resultado.setText("Empate!");
        } else if((escolhaUsuario == 0 && escolhaComputador == 2) || 
                  (escolhaUsuario == 1 && escolhaComputador == 0) || 
                  (escolhaUsuario == 2 && escolhaComputador == 1)){
            resultado.setVisible(true);        
            resultado.setText("Você ganhou!");
        } else {
            resultado.setVisible(true);
            resultado.setText("Você perdeu!");
        }
    }

    });

       add(titulo1);
       add(primeiro);
       add(segundo);
       add(terceiro);
       add(descobrir);
       add(resultado);
    }

public static int randInt(int min, int max) {
    java.util.Random rand = new java.util.Random();
    int randomNum = rand.nextInt((max - min) + 1) + min;
    return randomNum;

    }
}
